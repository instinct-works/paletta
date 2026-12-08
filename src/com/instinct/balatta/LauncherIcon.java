package com.instinct.balatta;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

/**
 * The launcher icon he picks in Appearance. Every variant is an activity-alias in the
 * manifest with the same launcher intent filter; exactly one of them is enabled, so the
 * home screen shows one icon and Android re-reads its artwork when the choice changes.
 */
final class LauncherIcon {

    static final String MAIN = "main";
    static final String SUNFLOWER = "sunflower";
    static final String CAT = "cat";
    static final String LILY = "lily";
    static final String STARRY = "starry";

    static final String[] KEYS = {MAIN, SUNFLOWER, CAT, LILY, STARRY};

    private static final String[] ALIASES = {
            "com.instinct.balatta.IconMain",
            "com.instinct.balatta.IconSunflower",
            "com.instinct.balatta.IconCat",
            "com.instinct.balatta.IconLily",
            "com.instinct.balatta.IconStarry"
    };

    private static final int[] ICONS = {
            R.mipmap.ic_launcher,
            R.mipmap.ic_launcher_sunflower,
            R.mipmap.ic_launcher_cat,
            R.mipmap.ic_launcher_lily,
            R.mipmap.ic_launcher_starry
    };

    private LauncherIcon() {
    }

    static int icon(String key) {
        return ICONS[index(key)];
    }

    static String label(String key) {
        switch (index(key)) {
            case 1:
                return Lang.t("شمس");
            case 2:
                return Lang.t("قطة");
            case 3:
                return Lang.t("زنبق");
            case 4:
                return Lang.t("ليل");
            default:
                return Lang.t("الأساسية");
        }
    }

    static int index(String key) {
        for (int i = 0; i < KEYS.length; i++) {
            if (KEYS[i].equals(key)) {
                return i;
            }
        }
        return 0;
    }

    /** Turns the chosen alias on first, then the others off, so a failure never leaves no icon. */
    static boolean apply(Context c, String key) {
        int keep = index(key);
        PackageManager pm = c.getPackageManager();
        try {
            pm.setComponentEnabledSetting(new ComponentName(c, ALIASES[keep]),
                    PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                    PackageManager.DONT_KILL_APP);
            for (int i = 0; i < ALIASES.length; i++) {
                if (i == keep) {
                    continue;
                }
                pm.setComponentEnabledSetting(new ComponentName(c, ALIASES[i]),
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                        PackageManager.DONT_KILL_APP);
            }
            Prefs.setIcon(c, KEYS[keep]);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
}
