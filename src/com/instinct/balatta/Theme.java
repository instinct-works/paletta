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
                return you;
            }
        }
        return dark ? dark() : light();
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
                + "|" + Prefs.language(c);
    }

    /** Paper, charcoal ink, teal and violet. */
    static Theme light() {
        return new Theme(false,
                0xFFE9E0D0, 0xE8E9E0D0, 0xFFF7F0E5, 0xFFDED3C0,
                0xFF343D39, 0xFF6B6257, 0xFF8C8377,
                0xFF3D5A56, 0xFFF7F0E5, 0xFF4A3E61,
                0x552A2420, 0x332A2420);
    }

    static Theme dark() {
        return new Theme(true,
                0xFF17151A, 0xE817151A, 0xFF221F27, 0xFF2C2833,
                0xFFEFE7D9, 0xFFB3A99E, 0xFF837A73,
                0xFF6E9A92, 0xFF14121A, 0xFF9A8BB4,
                0x55EFE7D9, 0x33EFE7D9);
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
