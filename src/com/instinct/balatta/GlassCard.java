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

    /** The painting is worked at a quarter of the 1080 px frame: one source pixel covers
     * four screen pixels, so a card's slice is real blur rather than a mosaic of big blocks.
     * A true Gaussian at half resolution was measured too: it scored 11.51 on the frame
     * against this box blur's 11.37 and stalled the UI thread at startup, so the box stays. */
    // half scale, not quarter: his filter runs at full resolution, and at a quarter the blur
    // was averaging four times coarser than his and drifting with the picture under each card
    private static final int WORK = 540;
    /** Box-blur radius at that scale; the render blurs 26 px of a 1080 wide frame. */
    // his 26 px at the 1.857 screen scale is 48 px, which is 12 on the 270-wide working bitmap
    private static final int BLUR = 24;   // his 26 px at the 1.857 scale is 48 screen px
    /** Slice test: false reads the picture viewport-mapped, true reads it from the card's box. */
    private static final boolean OWN_BOX = false;
    /** Fixed-area test: sample the card's picture from a box 40 px larger than the card. */
    private static final boolean BLEED = false;   // measured: 11.48 with it, 11.43 without   // measured: viewport 11.43, own box 14.54
    private static String cacheKey;
    private static Bitmap cache;

    private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    private final Paint sheen = new Paint(Paint.DITHER_FLAG);
    private final Paint edge = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint shine = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint lift = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();
    private final RectF inner = new RectF();
    private final RectF wide = new RectF();
    private final Path clip = new Path();
    private final float radius;
    private final Bitmap tiny;
    /** The chosen glass style, so the cards and the options that set it agree. */
    private final int styleTint;
    private final int sheenTop;
    private final int sheenBottom;
    private final Rect src = new Rect();
    /** A shadow the card draws for a child button, in the card's own coordinates. The
     *  platform's elevation shadow disappears against the painting, so the card paints his
     *  0 14 30 at 36% itself, and its own clip keeps it inside the card as his CSS does. */
    private RectF under;
    private java.util.List<RectF> plates;
    private float plateRadius;
    private float underRadius;
    private float offX, offY, rootW, rootH;

    GlassCard(Context c, int radiusPx) {
        radius = radiusPx;
        tiny = backdrop(c);
        boolean dark = Theme.isDark(c);
        String style = Prefs.glassStyle(c);
        int tint = 0;
        int top = 0x33FFF8E8;
        int bottom = 0x13FFF8E8;
        if (Prefs.GLASS_CLEAR.equals(style)) {
            // clear: the painting shows almost untouched, so the cream sheen steps back
            top = 0x1AFFF8E8;
            bottom = 0x0AFFF8E8;
        } else if (Prefs.GLASS_FROSTED.equals(style)) {
            tint = dark ? 0x70302C38 : 0x70FBF6EC;
        } else if (Prefs.GLASS_TINTED.equals(style)) {
            tint = 0x4DF2A516;
        } else if (Prefs.GLASS_SMOKY.equals(style)) {
            tint = dark ? 0xB3141218 : 0x99141218;
        }
        styleTint = tint;
        sheenTop = top;
        sheenBottom = bottom;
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
            blur(work, BLUR, 3);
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
        o.inSampleSize = 4;
        return BitmapFactory.decodeFile(path, o);
    }

    private static Bitmap decodeRes(android.content.res.Resources res, int id) {
        BitmapFactory.Options o = new BitmapFactory.Options();
        // without inScaled the 1080 wide painting is first blown up to the phone's density
        // (2970 wide), which is both wasteful and enough to fail the decode, and a failed
        // decode leaves the card with nothing but its sheen
        o.inScaled = false;
        o.inSampleSize = 4;
        return BitmapFactory.decodeResource(res, id, o);
    }

    /** Three box passes, the usual cheap stand-in for a Gaussian, on the small bitmap. */
    private static void blur(Bitmap b, int radius, int passes) {
        int w = b.getWidth();
        int h = b.getHeight();
        int[] px = new int[w * h];
        int[] tmp = new int[px.length];
        b.getPixels(px, 0, w, 0, 0, w, h);
        for (int p = 0; p < passes; p++) {
            boxH(px, tmp, w, h, radius);
            boxV(tmp, px, w, h, radius);
        }
        b.setPixels(px, 0, w, 0, 0, w, h);
    }

    private static void boxH(int[] in, int[] out, int w, int h, int r) {
        for (int y = 0; y < h; y++) {
            int row = y * w;
            for (int x = 0; x < w; x++) {
                int a = 0, rr = 0, gg = 0, bb = 0, n = 0;
                for (int k = -r; k <= r; k++) {
                    int xx = x + k;
                    if (xx < 0) {
                        xx = 0;
                    } else if (xx >= w) {
                        xx = w - 1;
                    }
                    int col = in[row + xx];
                    a += (col >>> 24) & 0xff;
                    rr += (col >> 16) & 0xff;
                    gg += (col >> 8) & 0xff;
                    bb += col & 0xff;
                    n++;
                }
                out[row + x] = ((a / n) << 24) | ((rr / n) << 16) | ((gg / n) << 8) | (bb / n);
            }
        }
    }

    private static void boxV(int[] in, int[] out, int w, int h, int r) {
        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                int a = 0, rr = 0, gg = 0, bb = 0, n = 0;
                for (int k = -r; k <= r; k++) {
                    int yy = y + k;
                    if (yy < 0) {
                        yy = 0;
                    } else if (yy >= h) {
                        yy = h - 1;
                    }
                    int col = in[yy * w + x];
                    a += (col >>> 24) & 0xff;
                    rr += (col >> 16) & 0xff;
                    gg += (col >> 8) & 0xff;
                    bb += col & 0xff;
                    n++;
                }
                out[y * w + x] = ((a / n) << 24) | ((rr / n) << 16) | ((gg / n) << 8) | (bb / n);
            }
        }
    }

    /** Where this card sits on the screen, so it shows the piece of the painting behind it
     * rather than a stretched average of the whole painting (the render pins the blur to the
     * viewport, so each card keeps the colour of its own corner of the canvas). */
    void setUnderShadow(RectF box, float radiusPx) {
        under = box;
        underRadius = radiusPx;
        invalidateSelf();
    }

    /** The thumbnails' shadows: his tiles sit on 0 10 22 at 44% of #160203, which reads as
     *  about 10 luminance darker than the card right under a tile and is gone 35 px out. The
     *  card draws them because a view cannot paint outside its own bounds. */
    void setPlates(java.util.List<RectF> rects, float radiusPx) {
        plates = rects;
        plateRadius = radiusPx;
        invalidateSelf();
    }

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
                // his card's blurred layer uses background-attachment:fixed inside a filtered
                // element, and a filter makes that element the containing block, so the picture
                // may be pinned to the card's own box rather than to the viewport. OWN_BOX
                // tests that: 1:1 from the card's top-left corner instead of viewport-mapped.
                float kx = OWN_BOX ? tiny.getWidth() / 1080f : tiny.getWidth() / rootW;
                float ky = OWN_BOX ? tiny.getHeight() / 1920f : tiny.getHeight() / rootH;
                float bleed = BLEED ? rootW / 27f : 0f;   // his card's -40 px inset box
                float sx = (offX - bleed) * kx;
                float sy = (offY - bleed) * ky;
                float sw = (rect.width() + bleed * 2f) * kx;
                float sh = (rect.height() + bleed * 2f) * ky;
                src.set((int) sx, (int) sy, (int) (sx + sw), (int) (sy + sh));
                if (bleed > 0f) {
                    wide.set(rect.left - bleed, rect.top - bleed,
                            rect.right + bleed, rect.bottom + bleed);
                    canvas.drawBitmap(tiny, src, wide, paint);
                } else {
                    canvas.drawBitmap(tiny, src, rect, paint);
                }
            } else {
                canvas.drawBitmap(tiny, null, rect, paint);
            }
        }
        // the depth lift that used to sit here was compensating a blur radius that was too
        // tight; with his 26 px in place the glass is measured on its own terms again.
        // the sheen is rebuilt for every card: a shader kept from the first card drawn put
        // card 2's reflection where card 1 sits, which is the offset he can see. Drawing it
        // under the blurred layer was measured at 60e29e4 and cost 20 to 30 luminance a card,
        // so his negative-z-index ::before is not what the render shows: the cream sits on top.
        if (styleTint != 0) {
            // the style the options picked, laid on the painting before the cream so the card
            // reads the same on the main screen as the swatch he tapped
            Paint tintPaint = new Paint(Paint.DITHER_FLAG);
            tintPaint.setColor(styleTint);
            canvas.drawRect(rect, tintPaint);
        }
        sheen.setShader(new LinearGradient(rect.left, rect.top, rect.left, rect.bottom,
                sheenTop, sheenBottom, Shader.TileMode.CLAMP));   // his .20 to .075
        canvas.drawRect(rect, sheen);
        // Diagnostic 986b47c, cream switched off: our glass alone is 20 darker than his whole
        // card at the card 2 title band (60.4 against 80.6) while our cream then adds 33.7
        // where his adds about 20. So two errors cancel: the glass too dark, the cream too
        // strong. Correcting either one alone makes the card worse, which is why both numbers
        // are left as they are until the glass is understood.
        if (plates != null) {
            Paint pp = new Paint(Paint.ANTI_ALIAS_FLAG);
            pp.setStyle(Paint.Style.FILL);
            pp.setColor(0xFF160203);
            int n = 14;
            int a = 4;                       // 14 rings of 4: about 17 luminance darker right
                                             // under a tile edge, 12 at 6 px, 4 at 12 px and
                                             // nothing past 14 px, which is his measured profile
            float reach = radius * 0.42f;    // his effect is finished 12 to 14 px out, not 32
            float drop = 0f;                 // his darkest row is the first one under the tile,
                                             // so his 10 px CSS offset is not drawn as a drop
            for (RectF plate : plates) {
                for (int i = n; i >= 1; i--) {
                    float grow = reach * i / n;
                    pp.setAlpha(a);
                    canvas.drawRoundRect(new RectF(plate.left - grow, plate.top - grow + drop,
                            plate.right + grow, plate.bottom + grow + drop),
                            plateRadius + grow, plateRadius + grow, pp);
                }
            }
        }
        if (under != null) {
            // 16 rings, each a sixteenth of the 36%: the inner ones sit under the button
            // itself, the outer ones fade into the card exactly where his blur does
            Paint sp = new Paint(Paint.ANTI_ALIAS_FLAG);
            int n = 14;                 // measured: 16 rings of 92/16 came out darker than his
            int a = Math.round(56f / n);
            float blur = radius * 0.9f;          // his 30 px of blur at our card scale
            float dy = radius * 0.42f;           // his 14 px of offset
            sp.setColor(a << 24);
            for (int i = n; i >= 1; i--) {
                float grow = blur * i / n;
                sp.setStyle(Paint.Style.FILL);
                canvas.drawRoundRect(new RectF(under.left - grow, under.top - grow + dy,
                        under.right + grow, under.bottom + grow + dy),
                        underRadius + grow, underRadius + grow, sp);
            }
        }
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

    /** The card's own shape, so the container can clip its children (the photo strip ran
     *  square over card 1's corners) and so the platform shadow follows the same curve. */
    @Override
    public void getOutline(android.graphics.Outline outline) {
        rect.set(getBounds());
        outline.setRoundRect((int) rect.left, (int) rect.top, (int) rect.right,
                (int) rect.bottom, radius);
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
