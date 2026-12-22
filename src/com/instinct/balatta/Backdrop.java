package com.instinct.balatta;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/**
 * The painted backdrop behind the glass, and the photo he picked from his phone.
 * When the glass buttons are off there is no backdrop at all: the screen is one flat colour.
 */
final class Backdrop {

    static final String PAINT = "paint";
    static final String NIGHT = "night";
    static final String BOREAS = "boreas";
    static final String OXBLOOD = "oxblood";
    static final String PHOTO = "photo";

    static final String[] KEYS = {PAINT, BOREAS, NIGHT, OXBLOOD, PHOTO};

    private Backdrop() {
    }

    static int drawable(String key) {
        if (NIGHT.equals(key)) {
            return R.drawable.bg_night;
        }
        if (BOREAS.equals(key)) {
            return R.drawable.bg_boreas;
        }
        if (OXBLOOD.equals(key)) {
            return R.drawable.bg_oxblood;
        }
        return R.drawable.bg_paint;
    }

    static String label(String key) {
        if (NIGHT.equals(key)) {
            return Lang.t("ليل");
        }
        if (BOREAS.equals(key)) {
            return Lang.t("سماء");
        }
        if (OXBLOOD.equals(key)) {
            return Lang.t("عنّابي");
        }
        if (PHOTO.equals(key)) {
            return Lang.t("صورتك");
        }
        return Lang.t("اللوحة");
    }

    static File photoFile(Context c) {
        return new File(c.getFilesDir(), "backdrop.jpg");
    }

    static boolean hasPhoto(Context c) {
        File f = photoFile(c);
        return f.exists() && f.length() > 0;
    }

    /** Puts the chosen painting (or photo) and its scrim behind everything else on the screen. */
    static void attach(Activity activity, FrameLayout root) {
        boolean glass = Prefs.glass(activity);
        String key = Prefs.backdrop(activity);
        ImageView image = new ImageView(activity);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (PHOTO.equals(key) && hasPhoto(activity)) {
            Bitmap bitmap = read(activity, photoFile(activity));
            if (bitmap != null) {
                image.setImageBitmap(bitmap);
            } else {
                image.setImageResource(drawable(PAINT));
            }
        } else {
            image.setImageResource(drawable(key));
        }
        root.addView(image, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        if (!glass) {
            // glass off: the painting still sits behind everything, under a heavy veil, so the
            // page keeps the app's texture instead of the flat maroon he called ugly. The cards
            // are solid surfaces in this mode (see Theme), so the veil only has to carry the page.
            View veil = new View(activity);
            if (Ui.theme.dark) {
                GradientDrawable heavy = new GradientDrawable(
                        GradientDrawable.Orientation.TOP_BOTTOM,
                        new int[]{0xE6120304, 0xD0120304, 0xE8120304});
                veil.setBackground(heavy);
            } else {
                veil.setBackgroundColor(0xE6F5EEE5);
            }
            root.addView(veil, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            return;
        }
        if (!Ui.theme.dark) {
            // light mode is the same painting under a cream wash: heavy at the top and at the
            // bottom so the header and the closing button read, thinner through the middle
            View wash = new View(activity);
            GradientDrawable cream = new GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{0xF0F5EEE5, 0x8CF5EEE5, 0xE6F5EEE5});
            wash.setBackground(cream);
            root.addView(wash, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        } else {
            // dark: the render's two scrims, same colours and heights as its CSS:
            // rgba(34,2,4,.9) down from the top, rgba(34,2,4,.94) up from the bottom
            root.setBackgroundColor(0xFF5A080A);
            View veil = new View(activity);
            GradientDrawable shade = new GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{0xE6220204, 0x99220204, 0x00220204});
            veil.setBackground(shade);
            FrameLayout.LayoutParams veilParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 300));
            veilParams.gravity = android.view.Gravity.TOP;
            root.addView(veil, veilParams);

            View foot = new View(activity);
            GradientDrawable shadeFoot = new GradientDrawable(
                    GradientDrawable.Orientation.BOTTOM_TOP,
                    new int[]{0xF0220204, 0x99220204, 0x00220204});
            foot.setBackground(shadeFoot);
            FrameLayout.LayoutParams footParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(activity, 232));
            footParams.gravity = android.view.Gravity.BOTTOM;
            root.addView(foot, footParams);
            if (PHOTO.equals(key)) {
                // his own picture can be bright anywhere, so it keeps a full veil as well
                View flat = new View(activity);
                flat.setBackgroundColor(0x59000000);
                root.addView(flat, new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            }
        }
    }

    /** A small version of the same backdrop, for the thumbnail row. */
    static void thumbnail(Activity activity, ImageView view, String key) {
        view.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (PHOTO.equals(key) && hasPhoto(activity)) {
            Bitmap bitmap = read(activity, photoFile(activity));
            if (bitmap != null) {
                view.setImageBitmap(bitmap);
                return;
            }
        }
        view.setImageResource(drawable(key));
    }

    /** Copies the picture he picked into the app, scaled down, so it survives a restart. */
    static boolean savePhoto(Context c, InputStream in) {
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            byte[] data = readAll(in);
            if (data == null) {
                return false;
            }
            BitmapFactory.decodeByteArray(data, 0, data.length, bounds);
            int sample = 1;
            int longest = Math.max(bounds.outWidth, bounds.outHeight);
            while (longest / sample > 1600) {
                sample *= 2;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = sample;
            Bitmap bitmap = BitmapFactory.decodeByteArray(data, 0, data.length, options);
            if (bitmap == null) {
                return false;
            }
            FileOutputStream out = new FileOutputStream(photoFile(c));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 88, out);
            out.close();
            bitmap.recycle();
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    private static byte[] readAll(InputStream in) {
        try {
            java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
            byte[] chunk = new byte[8192];
            int n;
            while ((n = in.read(chunk)) > 0) {
                buffer.write(chunk, 0, n);
            }
            in.close();
            return buffer.toByteArray();
        } catch (Exception ex) {
            return null;
        }
    }

    private static Bitmap read(Context c, File file) {
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), bounds);
            int sample = 1;
            int longest = Math.max(bounds.outWidth, bounds.outHeight);
            while (longest / sample > 1600) {
                sample *= 2;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = sample;
            return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (Exception ex) {
            return null;
        }
    }
}
