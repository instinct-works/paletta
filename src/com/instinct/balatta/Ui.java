package com.instinct.balatta;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;

/** Colours, type and matte shapes. The palette itself lives in Theme. */
final class Ui {

    static Theme theme = Theme.light();

    private Ui() {
    }

    static void apply(Context c) {
        theme = Theme.current(c);
    }

    static int dp(Context c, float v) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v,
                c.getResources().getDisplayMetrics()));
    }

    static GradientDrawable matte(int color, int radiusPx) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(color);
        d.setCornerRadius(radiusPx);
        return d;
    }

    static GradientDrawable matteOutline(int fill, int strokeColor, int radiusPx, int strokePx) {
        GradientDrawable d = matte(fill, radiusPx);
        d.setStroke(strokePx, strokeColor);
        return d;
    }

    static Typeface display() {
        return Typeface.create("serif", Typeface.BOLD);
    }

    static Typeface label() {
        return Typeface.create("sans-serif-medium", Typeface.NORMAL);
    }

    static Typeface body() {
        return Typeface.create("sans-serif", Typeface.NORMAL);
    }
}
