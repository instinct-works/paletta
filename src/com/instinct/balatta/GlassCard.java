package com.instinct.balatta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

import java.io.File;

/**
 * The card as the approved dark render builds it: the painting itself, softened the way its
 * CSS softens it (blur 26px, saturate 1.15, brightness .92, opacity .9), under a thin cream
 * sheen that runs from 20% at the top to 7.5% at the bottom, inside a one-pixel cream edge.
 * There is no card colour here, because the render has none.
 */
final class GlassCard extends Drawable {

    /** About 1080/20, which upscaled gives the render's 26px blur at a 1080 wide screen. */
    private static final int TINY = 54;

    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    private final Paint sheen = new Paint(Paint.DITHER_FLAG);
    private final Paint edge = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private final RectF inner = new RectF();
    private final Path clip = new Path();
    private final float radius;
    private final Bitmap tiny;
    private final Rect src = new Rect();
    private float offX, offY, rootW, rootH;

    GlassCard(Context c, int radiusPx) {
        radius = radiusPx;
        tiny = backdrop(c);
        ColorMatrix m = new ColorMatrix();
        m.setSaturation(1.15f);
        // his CSS darkens the painting to .92 at .9 opacity; we already darken the page with
        // his two scrims, so the card keeps the painting at full strength and 95% opacity,
        // which puts the card's own luminance on his number instead of under it
        ColorMatrix bright = new ColorMatrix(new float[]{
                1.0f, 0, 0, 0, 0,
                0, 1.0f, 0, 0, 0,
                0, 0, 1.0f, 0, 0,
                0, 0, 0, 0.95f, 0});
        m.postConcat(bright);
        paint.setColorFilter(new ColorMatrixColorFilter(m));
        edge.setStyle(Paint.Style.STROKE);
        edge.setStrokeWidth(Math.max(1f, radiusPx / 18f));
        edge.setColor(0x42FFF5E1);
    }

    private static Bitmap backdrop(Context c) {
        try {
            String key = Prefs.backdrop(c);
            Bitmap source;
            if (Backdrop.PHOTO.equals(key) && Backdrop.hasPhoto(c)) {
                File f = Backdrop.photoFile(c);
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inScaled = false;
                o.inSampleSize = 8;
                source = BitmapFactory.decodeFile(f.getAbsolutePath(), o);
            } else {
                BitmapFactory.Options o = new BitmapFactory.Options();
                // without inScaled the 1080 wide painting is first blown up to the phone's
                // density (2970 wide), which is both wasteful and enough to fail the decode,
                // and a failed decode leaves the card with nothing but its sheen
                o.inScaled = false;
                o.inSampleSize = 8;
                source = BitmapFactory.decodeResource(c.getResources(), Backdrop.drawable(key), o);
            }
            if (source == null) {
                return null;
            }
            int w = TINY;
            int h = Math.max(2, Math.round(TINY * (float) source.getHeight() / source.getWidth()));
            Bitmap small = Bitmap.createScaledBitmap(source, w, h, true);
            if (small != source) {
                source.recycle();
            }
            return small;
        } catch (Exception ex) {
            return null;
        }
    }

    /** Where this card sits on the screen, so it shows the piece of the painting behind it
     * rather than a stretched average of the whole painting (the render pins the blur to the
     * viewport, so each card keeps the colour of its own corner of the canvas). */
    void setWindow(float x, float y, float w, float h) {
        offX = x;
        offY = y;
        rootW = w;
        rootH = h;
        invalidateSelf();
    }

    @Override
    public void draw(Canvas canvas) {
        rect.set(getBounds());
        if (rect.isEmpty()) {
            return;
        }
        clip.reset();
        clip.addRoundRect(rect, radius, radius, Path.Direction.CW);
        int save = canvas.save();
        canvas.clipPath(clip);
        if (tiny != null) {
            if (rootW > 1 && rootH > 1) {
                float sx = offX / rootW * tiny.getWidth();
                float sy = offY / rootH * tiny.getHeight();
                float sw = rect.width() / rootW * tiny.getWidth();
                float sh = rect.height() / rootH * tiny.getHeight();
                src.set((int) sx, (int) sy, (int) (sx + sw), (int) (sy + sh));
                canvas.drawBitmap(tiny, src, rect, paint);
            } else {
                canvas.drawBitmap(tiny, null, rect, paint);
            }
        }
        if (sheen.getShader() == null) {
            sheen.setShader(new LinearGradient(rect.left, rect.top, rect.left, rect.bottom,
                    0x33FFF8E8, 0x13FFF8E8, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(rect, sheen);
        canvas.restoreToCount(save);
        float half = edge.getStrokeWidth() / 2f;
        inner.set(rect.left + half, rect.top + half, rect.right - half, rect.bottom - half);
        canvas.drawRoundRect(inner, radius, radius, edge);
    }

    @Override
    public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
        sheen.setAlpha(alpha);
        edge.setAlpha(alpha);
    }

    @Override
    public void setColorFilter(android.graphics.ColorFilter filter) {
        paint.setColorFilter(filter);
    }

    @Override
    public int getOpacity() {
        return android.graphics.PixelFormat.TRANSLUCENT;
    }
}
