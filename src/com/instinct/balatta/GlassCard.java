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

    /** The painting is worked at half the 1080 px frame, so the blur keeps his texture. */
    private static final int WORK = 540;
    /** His CSS blurs 26 px of a 1080 wide frame; at half scale that is a sigma of 13. */
    private static final float SIGMA = 13f;
    private static String cacheKey;
    private static Bitmap cache;

    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    private final Paint sheen = new Paint(Paint.DITHER_FLAG);
    private final Paint edge = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint shine = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private final RectF inner = new RectF();
    private final RectF wide = new RectF();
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
        // his CSS, exactly: blur 26px, saturate 1.15, brightness .92, drawn at .9 opacity
        ColorMatrix bright = new ColorMatrix(new float[]{
                0.92f, 0, 0, 0, 0,
                0, 0.92f, 0, 0, 0,
                0, 0, 0.92f, 0, 0,
                0, 0, 0, 0.90f, 0});
        m.postConcat(bright);
        paint.setColorFilter(new ColorMatrixColorFilter(m));
        edge.setStyle(Paint.Style.STROKE);
        edge.setStrokeWidth(Math.max(1f, radiusPx / 18f));
        edge.setColor(0x42FFF5E1);
    }

    private static Bitmap backdrop(Context c) {
        try {
            String key = Prefs.backdrop(c);
            if (key != null && key.equals(cacheKey) && cache != null && !cache.isRecycled()) {
                return cache;
            }
            Bitmap source;
            if (Backdrop.PHOTO.equals(key) && Backdrop.hasPhoto(c)) {
                source = decodeFile(Backdrop.photoFile(c).getAbsolutePath());
            } else {
                source = decodeRes(c.getResources(), Backdrop.drawable(key));
            }
            if (source == null) {
                return null;
            }
            int w = WORK;
            int h = Math.max(2, Math.round(w * (float) source.getHeight() / source.getWidth()));
            Bitmap work = Bitmap.createScaledBitmap(source, w, h, true);
            if (work != source) {
                source.recycle();
            }
            // createScaledBitmap hands back an immutable bitmap, and setPixels refuses those,
            // which silently left the card with nothing but its sheen
            work = work.copy(Bitmap.Config.ARGB_8888, true);
            if (work == null) {
                return null;
            }
            blur(work, SIGMA);
            cacheKey = key;
            cache = work;
            return work;
        } catch (Exception ex) {
            return null;
        }
    }

    private static Bitmap decodeFile(String path) {
        BitmapFactory.Options o = new BitmapFactory.Options();
        o.inScaled = false;
        o.inSampleSize = 2;
        return BitmapFactory.decodeFile(path, o);
    }

    private static Bitmap decodeRes(android.content.res.Resources res, int id) {
        BitmapFactory.Options o = new BitmapFactory.Options();
        // without inScaled the 1080 wide painting is first blown up to the phone's density
        // (2970 wide), which is both wasteful and enough to fail the decode, and a failed
        // decode leaves the card with nothing but its sheen
        o.inScaled = false;
        o.inSampleSize = 2;
        return BitmapFactory.decodeResource(res, id, o);
    }

    /** A true separable Gaussian: one pass across, one down, his 26 px blur at half scale. */
    private static void blur(Bitmap b, float sigma) {
        int w = b.getWidth();
        int h = b.getHeight();
        int[] kernel = kernel(sigma);
        int r = kernel.length / 2;
        int[] px = new int[w * h];
        int[] tmp = new int[px.length];
        b.getPixels(px, 0, w, 0, 0, w, h);
        gaussH(px, tmp, kernel, r, w, h);
        gaussV(tmp, px, kernel, r, w, h);
        b.setPixels(px, 0, w, 0, 0, w, h);
    }

    /** Integer weights, cut at three sigma, normalised by their own sum at each pixel. */
    private static int[] kernel(float sigma) {
        int r = (int) Math.ceil(3f * sigma);
        int[] k = new int[r * 2 + 1];
        float twoSigma = 2f * sigma * sigma;
        for (int i = -r; i <= r; i++) {
            k[i + r] = Math.max(1, Math.round(1000f * (float) Math.exp(-(i * i) / twoSigma)));
        }
        return k;
    }

    private static void gaussH(int[] in, int[] out, int[] k, int r, int w, int h) {
        for (int y = 0; y < h; y++) {
            int row = y * w;
            for (int x = 0; x < w; x++) {
                int a = 0, rr = 0, gg = 0, bb = 0, sum = 0;
                for (int i = -r; i <= r; i++) {
                    int xx = x + i;
                    if (xx < 0) {
                        xx = 0;
                    } else if (xx >= w) {
                        xx = w - 1;
                    }
                    int wt = k[i + r];
                    int col = in[row + xx];
                    a += wt * ((col >>> 24) & 0xff);
                    rr += wt * ((col >> 16) & 0xff);
                    gg += wt * ((col >> 8) & 0xff);
                    bb += wt * (col & 0xff);
                    sum += wt;
                }
                out[row + x] = ((a / sum) << 24) | ((rr / sum) << 16) | ((gg / sum) << 8) | (bb / sum);
            }
        }
    }

    private static void gaussV(int[] in, int[] out, int[] k, int r, int w, int h) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                int a = 0, rr = 0, gg = 0, bb = 0, sum = 0;
                for (int i = -r; i <= r; i++) {
                    int yy = y + i;
                    if (yy < 0) {
                        yy = 0;
                    } else if (yy >= h) {
                        yy = h - 1;
                    }
                    int wt = k[i + r];
                    int col = in[yy * w + x];
                    a += wt * ((col >>> 24) & 0xff);
                    rr += wt * ((col >> 16) & 0xff);
                    gg += wt * ((col >> 8) & 0xff);
                    bb += wt * (col & 0xff);
                    sum += wt;
                }
                out[y * w + x] = ((a / sum) << 24) | ((rr / sum) << 16) | ((gg / sum) << 8) | (bb / sum);
            }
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
                // three mappings were measured on the whole frame: this proportional read
                // 11.37, a cover-crop read 11.89, and a read widened by the render's 40 px
                // inset bleed 11.47. The plain proportional read is the best of the three,
                // so it stays; the card's remaining colour gap is not in the slice.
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
        // his inset 0 1px 0 rgba(255,255,255,.24): a hairline of light along the top edge
        shine.setColor(0x3DFFFFFF);
        shine.setStrokeWidth(Math.max(1f, edge.getStrokeWidth()));
        float lift = rect.top + half;
        canvas.drawLine(rect.left + radius * 0.55f, lift, rect.right - radius * 0.55f, lift, shine);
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
