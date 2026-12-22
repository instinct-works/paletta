package com.instinct.balatta;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;

/** Colours, type and matte shapes. The palette itself lives in Theme. */
final class Ui {

    static Theme theme = Theme.light();

    private static Typeface displayFace;
    private static Typeface labelFace;
    private static Typeface plainFace;
    private static Typeface bodyFace;
    private static Typeface taglineFace;
    private static Typeface taglineMediumFace;
    private static Typeface taglineSemiboldFace;
    private static Typeface placeholderFace;
    private static Typeface bodyBoldFace;
    private static Typeface bodyMediumFace;
    private static Typeface oldEmojiFace;

    private Ui() {
    }

    /**
     * Every size in this app was taken from the approved render's stylesheet, where one unit
     * is one pixel of a 1080-wide frame. A dp is not that unit, so without a correction the
     * whole screen comes out 1.48 times too big against the reference. This scales the
     * density so that one stylesheet pixel lands on one screen pixel at any phone width:
     * 581.6 = 1080 / 1.8565, the dp width of the reference frame.
     */
    static Context fit(Context base) {
        try {
            android.util.DisplayMetrics dm = base.getResources().getDisplayMetrics();
            float fit = dm.widthPixels / (581.6f * dm.density);
            if (fit > 1.25f) {
                fit = 1.25f;
            }
            if (fit < 0.5f) {
                fit = 0.5f;
            }
            if (Math.abs(fit - 1f) < 0.01f) {
                return base;
            }
            android.content.res.Configuration cfg =
                    new android.content.res.Configuration(base.getResources().getConfiguration());
            cfg.densityDpi = Math.round(dm.densityDpi * fit);
            return base.createConfigurationContext(cfg);
        } catch (Exception ex) {
            return base;
        }
    }

    static void apply(Context c) {
        theme = Theme.current(c);
        if (bodyFace == null) {
            // Three roles, the owner's pick: Almarai for the names and headings, IBM Plex Sans
            // Arabic for every descriptive line, Cairo for the line under the wordmark. All
            // three are SIL OFL 1.1 and travel inside the app as gzipped base64 in res/raw
            // (the build has no aapt asset pass); the notices sit in assets/fonts.
            displayFace = raw(c, R.raw.font_almarai_bold, Typeface.DEFAULT_BOLD);
            labelFace = raw(c, R.raw.font_almarai_bold, Typeface.DEFAULT_BOLD);
            plainFace = raw(c, R.raw.font_almarai_regular, Typeface.DEFAULT);
            bodyFace = raw(c, R.raw.font_plex_regular, Typeface.DEFAULT);
            bodyBoldFace = raw(c, R.raw.font_plex_semibold, Typeface.DEFAULT_BOLD);
            bodyMediumFace = raw(c, R.raw.font_plex_medium, Typeface.DEFAULT);
            taglineFace = raw(c, R.raw.font_cairo_regular, Typeface.DEFAULT);
            taglineMediumFace = raw(c, R.raw.font_cairo_medium, Typeface.DEFAULT);
            taglineSemiboldFace = raw(c, R.raw.font_cairo_semibold, Typeface.DEFAULT);
            placeholderFace = raw(c, R.raw.font_cairo_placeholder, Typeface.DEFAULT);
        }
    }

    /** A face carried in res/raw as gzipped base64: unpacked once into the cache, then loaded. */
    private static Typeface raw(Context c, int resId, Typeface fallback) {
        try {
            java.io.File file = new java.io.File(c.getCacheDir(), "face-" + resId + ".ttf");
            if (!file.exists() || file.length() == 0) {
                java.io.InputStream in = c.getResources().openRawResource(resId);
                java.io.ByteArrayOutputStream packed = new java.io.ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) > 0) packed.write(buf, 0, n);
                in.close();
                byte[] gz = android.util.Base64.decode(packed.toByteArray(),
                        android.util.Base64.DEFAULT);
                java.util.zip.GZIPInputStream un =
                        new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(gz));
                java.io.FileOutputStream out = new java.io.FileOutputStream(file);
                while ((n = un.read(buf)) > 0) out.write(buf, 0, n);
                out.close();
                un.close();
            }
            return Typeface.createFromFile(file.getAbsolutePath());
        } catch (Exception ex) {
            return fallback;
        }
    }

    private static Typeface asset(Context c, String path, Typeface fallback) {
        try {
            return Typeface.createFromAsset(c.getAssets(), path);
        } catch (Exception ex) {
            return fallback;
        }
    }

    /** Almarai Bold: the names, the headings, the card titles, the buttons. */
    static Typeface display() {
        return displayFace == null ? Typeface.create("serif", Typeface.BOLD) : displayFace;
    }

    static Typeface label() {
        return labelFace == null ? Typeface.DEFAULT_BOLD : labelFace;
    }

    /** Almarai Regular: the small field labels. */
    static Typeface plain() {
        return plainFace == null ? Typeface.DEFAULT : plainFace;
    }

    /** IBM Plex Sans Arabic: every descriptive line, at every size. */
    static Typeface body() {
        return bodyFace == null ? Typeface.DEFAULT : bodyFace;
    }

    /** Clips a view, and the picture it holds, to a rounded rect: his tiles are separate objects. */
    /** The same glass the home screen's cards wear, on any other screen's card. */
    static void glassCard(View card, final GlassCard glass) {
        card.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b,
                                       int ol, int ot, int or, int ob) {
                int[] at = new int[2];
                v.getLocationInWindow(at);
                View top = v.getRootView();
                glass.setWindow(at[0], at[1], top.getWidth(), top.getHeight());
            }
        });
    }

    static void roundClip(final View v, final int radiusPx) {
        if (android.os.Build.VERSION.SDK_INT < 21) {
            return;
        }
        v.setClipToOutline(true);
        v.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), radiusPx);
            }
        });
    }

    /**
     * Almarai draws about 8.4% smaller than the face it replaced at the same px, in width and in
     * line box alike. Lifting its size by the measured ratio puts both back on the old numbers:
     * his button label measures 161 px, and 1.116 * 1.09 = 1.216 against Alexandria's 1.219 line,
     * so the cards keep his geometry. Call it after the size is set.
     */
    static void lift(TextView v) {
        v.setTextSize(TypedValue.COMPLEX_UNIT_PX, v.getTextSize() * 1.09f);
    }

    /** The same for Cairo, whose ink runs about 10% under the old face at the same px. */
    static void liftTagline(TextView v) {
        v.setTextSize(TypedValue.COMPLEX_UNIT_PX, v.getTextSize() * 1.10f);
    }

    /** IBM Plex Sans Arabic SemiBold: his placeholder and typed field text, which carry 34%
     *  more ink than our regular face at the same height. */
    static Typeface bodyBold() {
        return bodyBoldFace == null ? Typeface.DEFAULT_BOLD : bodyBoldFace;
    }

    /** IBM Plex Sans Arabic Medium: his field placeholder, measured between our Regular and
     *  SemiBold at 529 ink pixels for مثال: عمر. */
    static Typeface bodyMedium() {
        return bodyMediumFace == null ? Typeface.DEFAULT : bodyMediumFace;
    }

    /** Cairo: the line under the wordmark. */
    static Typeface tagline() {
        return taglineFace == null ? Typeface.DEFAULT : taglineFace;
    }

    /** Cairo at weight 500: the placeholder's weight sits between Regular and Bold, and his own
     *  render carries it, so the app carries the same face rather than a faked heavier regular. */
    static Typeface taglineMedium() {
        return taglineMediumFace == null ? Typeface.DEFAULT : taglineMediumFace;
    }

    /** Cairo at weight 660: the placeholder's stroke width, measured against his render, sits
     *  above the 500 instance and below 700. */
    static Typeface taglineSemibold() {
        return taglineSemiboldFace == null ? Typeface.DEFAULT : taglineSemiboldFace;
    }

    /** The placeholder's face: Cairo at weight 590, the instance that lands his stroke width.
     *  It is not a named weight the family ships, so the asset carries the weight in its name. */
    static Typeface placeholder() {
        return placeholderFace == null ? Typeface.DEFAULT : placeholderFace;
    }

    /**
     * The emoji face: null means the phone's own emoji. The old style is the blob set, and it
     * only changes the drawing, never the character, so the tag we hand to WhatsApp stays the
     * real Unicode emoji.
     */
    static Typeface emoji(Context c) {
        if (!Prefs.EMOJI_STYLE_OLD.equals(Prefs.emojiStyle(c))) {
            return null;
        }
        if (oldEmojiFace == null) {
            oldEmojiFace = asset(c, "fonts/Blobmoji.ttf", null);
        }
        return oldEmojiFace;
    }

    /** For a view that draws nothing but emoji. */
    static void emojiFace(Context c, TextView view) {
        Typeface face = emoji(c);
        if (face != null) {
            view.setTypeface(face);
        }
    }

    /** For a label that mixes words and emoji: only the emoji are redrawn. */
    static void emojiSpans(Context c, TextView view) {
        final Typeface face = emoji(c);
        CharSequence text = view.getText();
        if (face == null || text == null || text.length() == 0) {
            return;
        }
        SpannableString out = new SpannableString(text);
        int i = 0;
        while (i < out.length()) {
            int cp = Character.codePointAt(out, i);
            int size = Character.charCount(cp);
            if (isEmoji(cp)) {
                int start = i;
                int end = i + size;
                // keep a joined sequence together: ZWJ, skin tones, keycaps and flags
                while (end < out.length()) {
                    int next = Character.codePointAt(out, end);
                    int nextSize = Character.charCount(next);
                    if (next == 0x200D || next == 0xFE0F || next == 0x20E3
                            || (next >= 0x1F3FB && next <= 0x1F3FF)
                            || (next >= 0xE0020 && next <= 0xE007F)
                            || (next >= 0x1F1E6 && next <= 0x1F1FF)) {
                        end += nextSize;
                    } else {
                        break;
                    }
                }
                out.setSpan(new FaceSpan(face), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                i = end;
            } else {
                i += size;
            }
        }
        view.setText(out);
    }

    private static boolean isEmoji(int cp) {
        return (cp >= 0x1F000 && cp <= 0x1FAFF)
                || (cp >= 0x2600 && cp <= 0x27BF)
                || (cp >= 0x2B00 && cp <= 0x2BFF)
                || (cp >= 0x2190 && cp <= 0x21FF)
                || (cp >= 0x1F1E6 && cp <= 0x1F1FF)
                || cp == 0x2764 || cp == 0x2728 || cp == 0x2615 || cp == 0x2B50 || cp == 0x26A1;
    }

    private static final class FaceSpan extends CharacterStyle {
        private final Typeface face;

        FaceSpan(Typeface face) {
            this.face = face;
        }

        @Override
        public void updateDrawState(TextPaint paint) {
            paint.setTypeface(face);
        }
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

    /** An empty box drawn as a dashed outline, for the "add pictures" tile. */
    static GradientDrawable dashed(int strokeColor, int radiusPx, int strokePx, int dashPx,
                                   int gapPx) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(0);
        d.setCornerRadius(radiusPx);
        d.setStroke(strokePx, strokeColor, dashPx, gapPx);
        return d;
    }

    /** The create button: the gold runs from bright at the top to deep at the bottom. */
    static GradientDrawable gold(int radiusPx) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFFF8B62E, 0xFFD98F0F});
        d.setShape(GradientDrawable.RECTANGLE);
        d.setCornerRadius(radiusPx);
        return d;
    }

    /** The outlined button that takes the pack back, as the approved render draws it. */
    static GradientDrawable undo(int radiusPx, int strokePx) {
        GradientDrawable d = matte(theme.dark ? 0x1AFFF8E8 : 0x0D5A080A, radiusPx);
        d.setStroke(strokePx, theme.dark ? 0x8CF1E4C3 : 0x595A080A);
        return d;
    }

    static GradientDrawable matteOutline(int fill, int strokeColor, int radiusPx, int strokePx) {
        GradientDrawable d = matte(fill, radiusPx);
        d.setStroke(strokePx, strokeColor);
        return d;
    }


    /** The render's top pill: a cream wash at 16% with a hairline cream edge. */
    static GradientDrawable pill(int radiusPx) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(0x29FFF8E8);
        d.setCornerRadius(radiusPx);
        d.setStroke(Math.max(1, Math.round(radiusPx / 37f)), 0x57FFF5E1);
        return d;
    }

    /** The render's step number: a gold disc, lighter at the top, darker at the bottom. */
    static GradientDrawable badgeGold(int radiusPx) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFFF2A516, 0xFFD98F0F});
        d.setShape(GradientDrawable.RECTANGLE);
        d.setCornerRadius(radiusPx);
        return d;
    }

    /** A transparent rounded box with a hairline edge, for the tiles' inner ring. */
    static GradientDrawable ring(int radiusPx, int color) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(0x00000000);
        d.setCornerRadius(radiusPx);
        d.setStroke(Math.max(1, Math.round(radiusPx / 26f)), color);
        return d;
    }

    /** A field with his inner shadow: a 32% black wash falling away from the top edge. */
    static android.graphics.drawable.LayerDrawable insetField(int fill, int stroke,
                                                              int radiusPx, int strokePx) {
        GradientDrawable box = matteOutline(fill, stroke, radiusPx, strokePx);
        GradientDrawable shade = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0x52000000, 0x14000000, 0x00000000});
        shade.setShape(GradientDrawable.RECTANGLE);
        shade.setCornerRadius(radiusPx);
        android.graphics.drawable.LayerDrawable layers =
                new android.graphics.drawable.LayerDrawable(
                        new android.graphics.drawable.Drawable[]{box, shade});
        layers.setLayerInset(1, strokePx, strokePx, strokePx, strokePx);
        return layers;
    }

    /** The render's add tile: a silvery cream wash under a dashed cream outline. */
    static GradientDrawable dashedFill(int fill, int strokeColor, int radiusPx, int strokePx,
                                       int dashPx, int gapPx) {
        GradientDrawable d = dashed(strokeColor, radiusPx, strokePx, dashPx, gapPx);
        d.setColor(fill);
        return d;
    }
}
