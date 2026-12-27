package io.github.jarczakpawel.fluidu1;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

final class Update {
    static final String TYPE = "application/vnd.android.package-archive";
    static final String FILE = "FluidU1-Android.apk";
    private static final int LARGEST = 64 << 20;
    private static final int PATIENCE_MS = 15000;

    private final Context context;
    private final Link link;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private volatile Runnable listener;
    private int code, size, have;
    private String name = "";
    private boolean loading, failed;
    private FileOutputStream out;

    private final Runnable changed = new Runnable() {
        @Override
        public void run() {
            Runnable listener = Update.this.listener;
            if (listener != null) {
                listener.run();
            }
        }
    };
    private final Runnable late = new Runnable() {
        @Override
        public void run() {
            fail();
        }
    };

    Update(Context context, Link link) {
        this.context = context;
        this.link = link;
    }

    static File file(Context context) {
        return new File(context.getFilesDir(), FILE);
    }

    void listen(Runnable listener) {
        this.listener = listener;
    }

    synchronized void offer(byte[] rx, int at, int length) {
        if (length < 9) {
            return;
        }
        int offered = Protocol.get32(rx, at), bytes = Protocol.get32(rx, at + 4), end = at + 8;
        while (end < at + length && rx[end] != 0) {
            end++;
        }
        try {
            name = new String(rx, at + 8, end - at - 8, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            name = "";
        }
        boolean valid = offered > own() && bytes > 0 && bytes <= LARGEST;
        code = valid ? offered : 0;
        size = bytes;
        handler.post(changed);
    }

    synchronized boolean ready() {
        return code > 0;
    }

    synchronized int code() {
        return code;
    }

    synchronized String name() {
        return name;
    }

    synchronized boolean loading() {
        return loading;
    }

    synchronized boolean failed() {
        return failed;
    }

    synchronized int percent() {
        return size > 0 ? (int) (have * 100L / size) : 0;
    }

    synchronized void start() {
        if (loading || code == 0) {
            return;
        }
        failed = false;
        have = 0;
        try {
            out = new FileOutputStream(file(context));
        } catch (IOException e) {
            fail();
            return;
        }
        loading = true;
        next();
    }

    private void next() {
        handler.removeCallbacks(late);
        handler.postDelayed(late, PATIENCE_MS);
        byte[] message = Protocol.message(Protocol.FROM_APP, 0, 0, 4);
        Protocol.put32(message, Protocol.HEADER, have);
        link.send(message);
        handler.post(changed);
    }

    synchronized void piece(byte[] rx, int at, int length) {
        if (!loading || length <= 8 || Protocol.get32(rx, at) != size || Protocol.get32(rx, at + 4) != have
                || length - 8 > size - have) {
            return;
        }
        try {
            out.write(rx, at + 8, length - 8);
            have += length - 8;
            if (have < size) {
                next();
                return;
            }
            out.close();
        } catch (IOException e) {
            fail();
            return;
        }
        out = null;
        loading = false;
        handler.removeCallbacks(late);
        handler.post(changed);
    }

    private synchronized void fail() {
        handler.removeCallbacks(late);
        loading = false;
        failed = true;
        have = 0;
        if (out != null) {
            try {
                out.close();
            } catch (IOException ignored) {
                failed = true;
            }
            out = null;
        }
        handler.post(changed);
    }

    synchronized void stop() {
        if (loading) {
            fail();
        }
        code = 0;
        handler.post(changed);
    }

    synchronized boolean complete() {
        return !loading && size > 0 && have == size && code > 0;
    }

    synchronized void install(Activity activity) {
        have = 0;
        File file = file(context);
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.setDataAndType(Uri.parse("content://" + context.getPackageName() + ".update/" + FILE), TYPE);
        } else {
            file.setReadable(true, false);
            intent.setDataAndType(Uri.fromFile(file), TYPE);
        }
        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            failed = true;
        }
    }

    void clean() {
        file(context).delete();
    }

    @SuppressWarnings("deprecation")
    private int own() {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            return Integer.MAX_VALUE;
        }
    }

    @SuppressWarnings("deprecation")
    String ownName() {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (android.content.pm.PackageManager.NameNotFoundException e) {
            return "";
        }
    }
}
