package com.instinct.balatta;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;

/**
 * The palette. Paper and paint by default, and the phone's own wallpaper colours when
 * Material You is on.
 */
final class Theme {

    final boolean dark;
    final int bg;
    final int scrim;
    final int card;
    final int field;
    final int ink;
    final int inkSoft;
    final int muted;
    final int accent;
    final int onAccent;
    final int accent2;
    final int outline;
    final int hairline;

    private Theme(boolean dark, int bg, int scrim, int card, int field, int ink, int inkSoft,
                  int muted, int accent, int onAccent, int accent2, int outline, int hairline) {
        this.dark = dark;
        this.bg = bg;
        this.scrim = scrim;
        this.card = card;
        this.field = field;
        this.ink = ink;
        this.inkSoft = inkSoft;
        this.muted = muted;
        this.accent = accent;
        this.onAccent = onAccent;
        this.accent2 = accent2;
        this.outline = outline;
        this.hairline = hairline;
    }

    static Theme current(Context c) {
        boolean dark = isDark(c);
        if (Prefs.materialYou(c) && Build.VERSION.SDK_INT >= 31) {
            Theme you = materialYou(c, dark);
            if (you != null) {
                return glass(you, c);
            }
        }
        return glass(dark ? dark() : light(), c);
    }

    /**
     * Glass over the painting. The style decides how much of the painting shows through
     * the cards; with the glass buttons off the screens are one flat colour and nothing
     * is translucent.
     */
    private static Theme glass(Theme t, Context c) {
        if (!Prefs.glass(c)) {
            // glass off: the page is the painting under a heavy veil, so the cards have to be
            // solid surfaces of their own. The dark palette's translucent cream read as a
            // lighter smear on the maroon page, which is the flat, ugly screen he sent back.
            if (t.dark) {
                return new Theme(true, t.bg, 0xCC120304, 0xFF40090C, 0xFF2E0608,
                        t.ink, t.inkSoft, t.muted, t.accent, t.onAccent, t.accent2,
                        0x40FFF5E1, 0x30F1E4C3);
            }
            return t;
        }
        String style = Prefs.glassStyle(c);
        int card;
        int field;
        int scrim;
        if (Prefs.GLASS_CLEAR.equals(style)) {
            card = alpha(t.card, 0x66);
            field = alpha(t.field, 0x4D);
            scrim = 0x26;
        } else if (Prefs.GLASS_FROSTED.equals(style)) {
            card = alpha(t.dark ? 0xFF302C38 : 0xFFFBF6EC, 0xE8);
            field = alpha(t.dark ? 0xFF3A3542 : 0xFFF1E8DA, 0xD0);
            scrim = 0xAA;
        } else if (Prefs.GLASS_TINTED.equals(style)) {
            card = alpha(mix(t.card, t.accent, 0.34f), 0xB8);
            field = alpha(mix(t.field, t.accent, 0.28f), 0xA6);
            scrim = 0x55;
        } else if (Prefs.GLASS_SMOKY.equals(style)) {
            card = alpha(t.dark ? 0xFF141218 : 0xFF2A2620, 0xC4);
            field = alpha(t.dark ? 0xFF1C1A22 : 0xFF3A342C, 0xB4);
            scrim = 0x8A;
        } else {
            // dark values already carry their own alpha (cream sheen, 36% field); light keeps
            // the near-opaque paper the approved light render has
            card = t.dark ? t.card : alpha(t.card, 0xF7);
            field = t.dark ? t.field : alpha(t.field, 0xF2);
            scrim = t.dark ? 0x66 : 0x4D;
        }
        int ink = t.ink;
        int inkSoft = t.inkSoft;
        int muted = t.muted;
        if (Prefs.GLASS_SMOKY.equals(style) && !t.dark) {
            ink = 0xFFF3EADC;
            inkSoft = 0xFFCEC2B2;
            muted = 0xFFA2958A;
        }
        return new Theme(t.dark, t.bg, scrim, card, field, ink, inkSoft, muted,
                t.accent, t.onAccent, t.accent2, t.outline, t.hairline);
    }

    /**
     * The same palette with the glass taken off. A dialog is its own little window with no
     * painting behind it, so anything translucent there turns into text floating over the
     * screen underneath: these surfaces are made solid by laying them on the page colour.
     */
    Theme solid() {
        int page = bg;
        int solidCard = over(card, page);
        return new Theme(dark, bg, scrim, solidCard, over(field, solidCard), ink, inkSoft, muted,
                accent, onAccent, accent2, outline, hairline);
    }

    /** Puts a see-through colour on top of a solid one. */
    private static int over(int front, int back) {
        int a = (front >>> 24) & 0xFF;
        if (a == 0xFF) {
            return front;
        }
        float f = a / 255f;
        int r = Math.round(((front >> 16) & 0xFF) * f + ((back >> 16) & 0xFF) * (1f - f));
        int g = Math.round(((front >> 8) & 0xFF) * f + ((back >> 8) & 0xFF) * (1f - f));
        int b = Math.round((front & 0xFF) * f + (back & 0xFF) * (1f - f));
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int alpha(int color, int a) {
        return (color & 0x00FFFFFF) | (a << 24);
    }

    private static int mix(int a, int b, float f) {
        int ar = (a >> 16) & 0xFF;
        int ag = (a >> 8) & 0xFF;
        int ab = a & 0xFF;
        int br = (b >> 16) & 0xFF;
        int bg = (b >> 8) & 0xFF;
        int bb = b & 0xFF;
        int r = Math.round(ar + (br - ar) * f);
        int g = Math.round(ag + (bg - ag) * f);
        int bl = Math.round(ab + (bb - ab) * f);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static boolean isDark(Context c) {
        String mode = Prefs.theme(c);
        if (Prefs.THEME_DARK.equals(mode)) {
            return true;
        }
        if (Prefs.THEME_LIGHT.equals(mode)) {
            return false;
        }
        int uiMode = c.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        return uiMode == Configuration.UI_MODE_NIGHT_YES;
    }

    /**
     * Everything that changes how a screen looks, language included, so a screen left
     * behind can tell it has to rebuild itself. Without the language, changing it left
     * the other screens in the old language until the app restarted.
     */
    static String signature(Context c) {
        return Prefs.theme(c) + "|" + Prefs.materialYou(c) + "|" + isDark(c)
                + "|" + Prefs.language(c) + "|" + Prefs.glass(c)
                + "|" + Prefs.glassStyle(c) + "|" + Prefs.backdrop(c)
                + "|" + Prefs.emojiStyle(c);
    }

    /** Cream paper, warm brown ink, and one gold accent, like the approved mockups. */
    static Theme light() {
        return new Theme(false,
                0xFFF1E4D2, 0xE8F1E4D2, 0xFFFBF5EA, 0xFFEDE2CF,
                0xFF4A2318, 0xFF7C5A48, 0xFFA0846F,
                0xFFE39C1E, 0xFF3A1B12, 0xFFE39C1E,
                0x554A2318, 0x2A4A2318);
    }

    /**
     * The dark palette, taken off the approved render rather than chosen here: cream type
     * #F1E4C3, gold #F2A516, the oxblood page #5A080A, fields at 36% of #1C0204, borders at
     * 18% and 15% of the cream. The cards are not a colour at all: see GlassCard, which lays
     * the painting itself under a thin cream sheen exactly as the render does.
     */
    static Theme dark() {
        return new Theme(true,
                0xFF5A080A, 0xCC14090A, 0x21FFF8E8, 0x5C1C0204,
                0xFFF1E4C3, 0xB3F1E4C3, 0x99F1E4C3,
                0xFFF2A516, 0xFF3B0406, 0xFFF2A516,
                0x2EFFF5E1, 0x26F1E4C3);
    }

    private static Theme materialYou(Context c, boolean dark) {
        try {
            int accent = system(c, dark ? android.R.color.system_accent1_300
                    : android.R.color.system_accent1_600);
            int accent2 = system(c, dark ? android.R.color.system_accent2_300
                    : android.R.color.system_accent2_600);
            int bg = system(c, dark ? android.R.color.system_neutral1_900
                    : android.R.color.system_neutral1_50);
            int card = system(c, dark ? android.R.color.system_neutral1_800
                    : android.R.color.system_neutral1_100);
            int field = system(c, dark ? android.R.color.system_neutral2_800
                    : android.R.color.system_neutral2_100);
            int ink = system(c, dark ? android.R.color.system_neutral1_50
                    : android.R.color.system_neutral1_900);
            int inkSoft = system(c, dark ? android.R.color.system_neutral2_300
                    : android.R.color.system_neutral2_700);
            int muted = system(c, dark ? android.R.color.system_neutral2_500
                    : android.R.color.system_neutral2_500);
            int onAccent = system(c, dark ? android.R.color.system_neutral1_900
                    : android.R.color.system_neutral1_50);
            int outline = dark ? 0x55EFE7D9 : 0x552A2420;
            int hairline = dark ? 0x33EFE7D9 : 0x332A2420;
            int scrim = (bg & 0x00FFFFFF) | 0xE8000000;
            return new Theme(dark, bg, scrim, card, field, ink, inkSoft, muted,
                    accent, onAccent, accent2, outline, hairline);
        } catch (Exception ex) {
            return null;
        }
    }

    private static int system(Context c, int id) {
        return c.getResources().getColor(id, c.getTheme());
    }
}
