package com.pocketnt.app;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

final class StartView extends View {
    private static final float END = 2.2f, FADE = 0.25f;
    private static final int[][] DIRECTIONS = {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}};

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint back = new Paint();
    private final Shader[] glass = {
            pane(0xFFFFFFFF, 0xFFEADDFF), pane(0xFFEADDFF, 0xFFD0BCFF),
            pane(0xFFD0BCFF, 0xFF9A67EA), pane(0xFFEFB8C8, 0xFFD0BCFF)
    };
    private final boolean moves = ValueAnimator.areAnimatorsEnabled();
    private long since;
    private boolean ready;
    private float leaving = -1;

    StartView(Context context) {
        super(context);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    void ready() {
        post(() -> ready = true);
    }

    private static Shader pane(int from, int to) {
        return new LinearGradient(-36, -36, 36, 36, from, to, Shader.TileMode.CLAMP);
    }

    private static float part(float value, float from, float to) {
        return Math.max(0, Math.min(1, (value - from) / (to - from)));
    }

    private static float soft(float value, float from, float to) {
        float x = part(value, from, to);
        return x * x * (3 - 2 * x);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        back.setShader(new LinearGradient(0, 0, w, h,
                new int[] {getContext().getColor(R.color.start), getContext().getColor(R.color.splash_mid),
                        getContext().getColor(R.color.splash_glow)},
                new float[] {0, .55f, 1}, Shader.TileMode.CLAMP));
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN && leaving < 0) leaving = seconds();
        invalidate();
        return true;
    }

    private float seconds() {
        return since == 0 ? 0 : (SystemClock.uptimeMillis() - since) / 1000f;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (since == 0) since = SystemClock.uptimeMillis();
        float now = seconds();
        if (leaving < 0 && ready && (now >= END || !moves)) leaving = now;
        if (leaving >= 0) {
            setAlpha(1 - part(now, leaving, leaving + FADE));
            if (now >= leaving + FADE) {
                post(() -> {
                    if (getParent() instanceof ViewGroup) ((ViewGroup) getParent()).removeView(this);
                });
                return;
            }
        }
        canvas.drawPaint(back);
        float t = moves ? Math.min(now, END) : END;
        float unit = Math.min(getWidth(), getHeight()) / 340f;
        canvas.save();
        canvas.translate(getWidth() / 2f, getHeight() / 2f);
        canvas.scale(unit, unit);
        float pulse = 1 + .015f * (float) Math.sin(t * 3);
        canvas.scale(pulse, pulse);
        for (int i = 0; i < DIRECTIONS.length; i++) {
            int[] direction = DIRECTIONS[i];
            float k = soft(t, .1f + i * .14f, .75f + i * .14f);
            float x = (i % 2 == 0 ? -46 : 46) + direction[0] * 150 * (1 - k);
            float y = (i < 2 ? -46 : 46) + direction[1] * 150 * (1 - k);
            canvas.save();
            canvas.translate(x, y);
            canvas.rotate((1 - k) * direction[0] * 18);
            float scale = .65f + .35f * k;
            canvas.scale(scale, scale);
            paint.setColor(0xFFFFFFFF);
            paint.setShader(glass[i]);
            canvas.drawRoundRect(-36, -36, 36, 36, 18, 18, paint);
            canvas.restore();
        }
        canvas.restore();
        paint.setShader(null);
        if (leaving < 0) postInvalidateOnAnimation();
    }
}
