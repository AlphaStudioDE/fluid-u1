package io.github.jarczakpawel.fluidu1;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

import java.io.File;
import java.io.FileNotFoundException;

public final class UpdateProvider extends ContentProvider {
    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public String getType(Uri uri) {
        return Update.TYPE;
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        if (!"r".equals(mode)) {
            throw new FileNotFoundException(mode);
        }
        return ParcelFileDescriptor.open(Update.file(getContext()), ParcelFileDescriptor.MODE_READ_ONLY);
    }

    @Override
    public Cursor query(Uri uri, String[] columns, String where, String[] args, String order) {
        String[] names = columns != null ? columns : new String[]{"_display_name", "_size"};
        File file = Update.file(getContext());
        Object[] values = new Object[names.length];
        for (int i = 0; i < names.length; i++) {
            values[i] = "_display_name".equals(names[i]) ? Update.FILE : "_size".equals(names[i]) ? file.length() : null;
        }
        MatrixCursor cursor = new MatrixCursor(names, 1);
        cursor.addRow(values);
        return cursor;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int update(Uri uri, ContentValues values, String where, String[] args) {
        return 0;
    }

    @Override
    public int delete(Uri uri, String where, String[] args) {
        return 0;
    }
}
