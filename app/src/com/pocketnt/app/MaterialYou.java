package com.pocketnt.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.Window;
import android.widget.Button;

final class MaterialYou {
    private MaterialYou() { }

    static GradientDrawable shape(int color, float radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        return shape;
    }

    static RippleDrawable ripple(Context context, int fill, float radius) {
        return new RippleDrawable(ColorStateList.valueOf(context.getColor(R.color.ripple)),
                shape(fill, radius), shape(Color.WHITE, radius));
    }

    static void button(Button button, int fill, int ink, float radius) {
        button.setAllCaps(false);
        button.setTextColor(ink);
        button.setBackground(ripple(button.getContext(), fill, radius));
    }

    static boolean dark(Context context) {
        return (context.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
    }

    static void bars(Activity activity, boolean dark) {
        Window window = activity.getWindow();
        int color = activity.getColor(R.color.back);
        window.setStatusBarColor(color);
        window.setNavigationBarColor(color);
        if (Build.VERSION.SDK_INT >= 29) window.setNavigationBarContrastEnforced(false);
        Older.colourBars(window, dark);
    }
}
