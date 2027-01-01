package com.pocketnt.app;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.TextView;

import java.util.concurrent.atomic.AtomicInteger;

final class DesktopFpsOverlay extends TextView {
    private static final long INTERVAL_MS = 1000;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final AtomicInteger frames = new AtomicInteger();
    private volatile boolean attached;
    private long started;

    DesktopFpsOverlay(Context context) {
        super(context);
        setTextColor(context.getColor(R.color.ink));
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        setTypeface(Typeface.DEFAULT_BOLD);
        setGravity(Gravity.CENTER);
        int horizontal = dp(10), vertical = dp(5);
        setPadding(horizontal, vertical, horizontal, vertical);
        setBackground(MaterialYou.shape(context.getColor(R.color.bar), dp(16)));
        setFocusable(false);
        setClickable(false);
        setText(context.getString(R.string.desktop_fps, 0));
    }

    void onFrame() {
        if (attached) frames.incrementAndGet();
    }

    void close() {
        attached = false;
        main.removeCallbacks(refresh);
    }

    private final Runnable refresh = new Runnable() {
        @Override
        public void run() {
            if (!attached) return;
            long now = SystemClock.uptimeMillis();
            long elapsed = Math.max(1, now - started);
            int fps = Math.round(frames.getAndSet(0) * 1000f / elapsed);
            setText(getContext().getString(R.string.desktop_fps, fps));
            started = now;
            main.postDelayed(this, INTERVAL_MS);
        }
    };

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        attached = true;
        frames.set(0);
        started = SystemClock.uptimeMillis();
        main.removeCallbacks(refresh);
        main.postDelayed(refresh, INTERVAL_MS);
    }

    @Override
    protected void onDetachedFromWindow() {
        close();
        frames.set(0);
        super.onDetachedFromWindow();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
