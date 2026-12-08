package com.instinct.balatta;

import android.content.Context;
import android.content.SharedPreferences;

/** Everything the app remembers between runs. */
final class Prefs {

    private static final String NAME = "balatta";
    private static final String KEY_THEME = "theme";
    private static final String KEY_MATERIAL_YOU = "material_you";
    private static final String KEY_EMOJI_MODE = "emoji_mode";
    private static final String KEY_CUTOUT = "cutout";
    private static final String KEY_TRAY_PX = "tray_px";
    private static final String KEY_QUALITY = "quality";
    private static final String KEY_STROKE = "stroke";
    private static final String KEY_SKIP_CLEAR = "skip_clear_confirm";
    private static final String KEY_LANGUAGE = "language";

    static final String THEME_SYSTEM = "system";
    static final String THEME_LIGHT = "light";
    static final String THEME_DARK = "dark";

    static final String CUTOUT_MEDIUM = "medium";
    static final String CUTOUT_OFF = "off";
    static final String CUTOUT_STRONG = "strong";

    private Prefs() {
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    static String theme(Context c) {
        return prefs(c).getString(KEY_THEME, THEME_SYSTEM);
    }

    static void setTheme(Context c, String value) {
        prefs(c).edit().putString(KEY_THEME, value).apply();
    }

    static boolean materialYou(Context c) {
        return prefs(c).getBoolean(KEY_MATERIAL_YOU, false);
    }

    static void setMaterialYou(Context c, boolean value) {
        prefs(c).edit().putBoolean(KEY_MATERIAL_YOU, value).apply();
    }

    static String emojiMode(Context c) {
        return prefs(c).getString(KEY_EMOJI_MODE, PackStore.EMOJI_MANUAL);
    }

    static void setEmojiMode(Context c, String value) {
        prefs(c).edit().putString(KEY_EMOJI_MODE, value).apply();
    }

    static String cutout(Context c) {
        return prefs(c).getString(KEY_CUTOUT, CUTOUT_MEDIUM);
    }

    static void setCutout(Context c, String value) {
        prefs(c).edit().putString(KEY_CUTOUT, value).apply();
    }

    static int cutoutTolerance(Context c) {
        String value = cutout(c);
        if (CUTOUT_OFF.equals(value)) {
            return 0;
        }
        if (CUTOUT_STRONG.equals(value)) {
            return 48;
        }
        return 30;
    }

    static String language(Context c) {
        return prefs(c).getString(KEY_LANGUAGE, "");
    }

    static void setLanguage(Context c, String value) {
        prefs(c).edit().putString(KEY_LANGUAGE, value).apply();
    }

    static boolean skipClearConfirm(Context c) {
        return prefs(c).getBoolean(KEY_SKIP_CLEAR, false);
    }

    static void setSkipClearConfirm(Context c, boolean value) {
        prefs(c).edit().putBoolean(KEY_SKIP_CLEAR, value).apply();
    }

    static int trayPx(Context c) {
        return prefs(c).getInt(KEY_TRAY_PX, 96);
    }

    static void setTrayPx(Context c, int value) {
        prefs(c).edit().putInt(KEY_TRAY_PX, value).apply();
    }

    static int quality(Context c) {
        return prefs(c).getInt(KEY_QUALITY, 85);
    }

    static boolean stroke(Context c) {
        return prefs(c).getBoolean(KEY_STROKE, false);
    }

    static void setStroke(Context c, boolean value) {
        prefs(c).edit().putBoolean(KEY_STROKE, value).apply();
    }

    static void setQuality(Context c, int value) {
        prefs(c).edit().putInt(KEY_QUALITY, value).apply();
    }
}
