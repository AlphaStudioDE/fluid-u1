package io.github.jarczakpawel.fluidu1;

import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

final class Notice extends LinearLayout {
    private final Update update;
    private final TextView title, text, later, now;
    private final LinearLayout buttons;

    Notice(final MainActivity activity, Update update) {
        super(activity);
        this.update = update;
        setOrientation(VERTICAL);
        setPadding(dp(20), dp(16), dp(20), dp(16));
        setBackgroundDrawable(shape(Panel.BACK, dp(14)));
        setClickable(true);
        setVisibility(GONE);
        title = label(19, Panel.TEXT);
        text = label(15, Panel.SOFT);
        text.setPadding(0, dp(6), 0, dp(14));
        buttons = new LinearLayout(activity);
        later = button(Panel.CARD, Panel.TEXT);
        later.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.updateLater();
            }
        });
        now = button(Panel.ACCENT, Panel.DARK);
        now.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Notice.this.update.start();
            }
        });
        buttons.addView(later, new LayoutParams(0, dp(48), 1));
        buttons.addView(new View(activity), new LayoutParams(dp(10), 1));
        buttons.addView(now, new LayoutParams(0, dp(48), 1));
        addView(title);
        addView(text);
        addView(buttons);
    }

    @Override
    protected void onMeasure(int width, int height) {
        int all = MeasureSpec.getSize(width);
        super.onMeasure(MeasureSpec.makeMeasureSpec(Math.min(dp(440), all), MeasureSpec.EXACTLY), height);
    }

    FrameLayout.LayoutParams place() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-1, -2);
        params.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        params.setMargins(dp(12), dp(12), dp(12), dp(12));
        return params;
    }

    void show(boolean on) {
        setVisibility(on ? VISIBLE : GONE);
        if (!on) {
            return;
        }
        Words.turn(this);
        boolean loading = update.loading();
        title.setText(Words.text(getContext(), R.string.update_title));
        text.setText(loading ? Words.text(getContext(), R.string.update_loading) + "  " + update.percent() + " %"
                : update.failed() ? Words.text(getContext(), R.string.update_failed)
                : String.format(Words.text(getContext(), R.string.update_text), update.ownName(), update.name()));
        later.setText(Words.text(getContext(), R.string.update_later));
        now.setText(Words.text(getContext(), R.string.update_now));
        buttons.setVisibility(loading ? GONE : VISIBLE);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private TextView label(int size, int color) {
        TextView view = new TextView(getContext());
        view.setTextSize(size);
        view.setTextColor(color);
        return view;
    }

    @SuppressWarnings("deprecation")
    private TextView button(int back, int color) {
        TextView view = label(16, color);
        view.setGravity(Gravity.CENTER);
        view.setMaxLines(2);
        view.setBackgroundDrawable(shape(back, dp(10)));
        return view;
    }

    private static GradientDrawable shape(int color, float radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        return shape;
    }
}
