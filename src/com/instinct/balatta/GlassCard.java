package com.instinct.balatta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

import java.io.File;

/**
 * A card cut out of the painting itself: a tiny copy of the backdrop stretched back up so it
 * reads as the soft blur the approved render has, darkened just enough to keep the cream type
 * as readable as it is there, with the same faint cream sheen and hairline edge.
 */
final class GlassCard extends Drawable {

    private static final int TINY = 26;

    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    private final Paint veil = new Paint(Paint.DITHER_FLAG);
    private final Paint sheen = new Paint(Paint.DITHER_FLAG);
    private final Paint edge = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private final RectF inner = new RectF();
    private final Path clip = new Path();
    private final float radius;
    private final Bitmap tiny;

    GlassCard(Context c, int radiusPx) {
        radius = radiusPx;
        tiny = backdrop(c);
        veil.setColor(0x9E14090A);
        edge.setStyle(Paint.Style.STROKE);
        edge.setStrokeWidth(Math.max(1f, radiusPx / 14f));
        edge.setColor(0x3DFFF5E1);
    }

    /** The painting (or his photo) shrunk to almost nothing, which is a cheap, even blur. */
    private static Bitmap backdrop(Context c) {
        try {
            String key = Prefs.backdrop(c);
            Bitmap source;
            if (Backdrop.PHOTO.equals(key) && Backdrop.hasPhoto(c)) {
                File f = Backdrop.photoFile(c);
                BitmapFactory.Options bounds = new BitmapFactory.Options();
                bounds.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(f.getAbsolutePath(), bounds);
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inSampleSize = Math.max(1, bounds.outWidth / (TINY * 4));
                source = BitmapFactory.decodeFile(f.getAbsolutePath(), o);
            } else {
                BitmapFactory.Options bounds = new BitmapFactory.Options();
                bounds.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(c.getResources(), Backdrop.drawable(key), bounds);
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inSampleSize = Math.max(1, bounds.outWidth / (TINY * 4));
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
            canvas.drawBitmap(tiny, null, rect, paint);
        }
        canvas.drawRect(rect, veil);
        if (sheen.getShader() == null) {
            sheen.setShader(new LinearGradient(rect.left, rect.top, rect.left, rect.bottom,
                    0x33FFF8E8, 0x12FFF8E8, Shader.TileMode.CLAMP));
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
        veil.setAlpha(alpha);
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
