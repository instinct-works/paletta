package com.instinct.balatta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * The pack: images encoded to WhatsApp's rules (512x512 WebP, 100KB) which are
 * also valid Telegram stickers (512px side, 512KB). Everything stays on the phone.
 */
final class PackStore {

    static final String IDENTIFIER = "balatta_main";
    static final int MAX_STICKERS = 30;
    static final int MIN_STICKERS = 3;
    static final int STICKER_PX = 512;
    static final int TRAY_PX = 96;
    static final int MAX_STICKER_BYTES = 100 * 1024;
    static final int MAX_TRAY_BYTES = 50 * 1024;

    /** What the last video attempt ended as, for the message shown to the user. */
    static int lastVideoCode;
    static long lastVideoBytes;
    static final String TAG = "balatta";

    static final String EMOJI_MANUAL = "manual";
    static final String EMOJI_RANDOM = "random";
    static final String EMOJI_NONE = "none";

    static final int ADDED = 1;
    static final int DUPLICATE = 0;
    static final int FAILED = -1;
    static final int FULL = -2;
    static final int ANIMATED_CONFLICT = -3;

    String title = "";
    String author = "";
    String trayFile = "tray.png";
    String dataVersion = "1";
    String emojiMode = EMOJI_MANUAL;
    boolean animated;
    final List<String> stickers = new ArrayList<String>();
    final List<String> emojis = new ArrayList<String>();
    /** Every emoji he picked for each sticker, in the order he picked them. */
    final List<List<String>> emojiSets = new ArrayList<List<String>>();
    final List<String> hashes = new ArrayList<String>();
    final List<String> sources = new ArrayList<String>();
    final List<Float> zooms = new ArrayList<Float>();
    final List<Float> cxs = new ArrayList<Float>();
    final List<Float> cys = new ArrayList<Float>();
    final List<String> mediaIds = new ArrayList<String>();

    private PackStore() {
    }

    static File dir(Context c) {
        File d = new File(c.getFilesDir(), "pack");
        if (!d.exists()) {
            d.mkdirs();
        }
        return d;
    }

    static File file(Context c, String name) {
        return new File(dir(c), name);
    }

    static PackStore load(Context c) {
        PackStore p = new PackStore();
        File meta = new File(dir(c), "pack.json");
        if (!meta.exists()) {
            return p;
        }
        try {
            JSONObject o = new JSONObject(readAll(meta));
            p.title = o.optString("title", "");
            p.author = o.optString("author", "");
            p.dataVersion = o.optString("dataVersion", "1");
            p.trayFile = o.optString("tray", "tray.png");
            p.emojiMode = o.optString("emojiMode", EMOJI_MANUAL);
            p.animated = o.optBoolean("animated", false);
            JSONArray a = o.optJSONArray("stickers");
            if (a != null) {
                for (int i = 0; i < a.length(); i++) {
                    String name = a.getString(i);
                    if (file(c, name).exists()) {
                        p.stickers.add(name);
                    }
                }
            }
            JSONArray e = o.optJSONArray("emojis");
            if (e != null) {
                for (int i = 0; i < e.length(); i++) {
                    p.emojis.add(e.getString(i));
                }
            }
            JSONArray sets = o.optJSONArray("emojiSets");
            if (sets != null) {
                for (int i = 0; i < sets.length(); i++) {
                    JSONArray one = sets.optJSONArray(i);
                    List<String> set = new ArrayList<String>();
                    if (one != null) {
                        for (int j = 0; j < one.length(); j++) {
                            set.add(one.getString(j));
                        }
                    }
                    p.emojiSets.add(set);
                }
            }
            JSONArray h = o.optJSONArray("hashes");
            if (h != null) {
                for (int i = 0; i < h.length(); i++) {
                    p.hashes.add(h.getString(i));
                }
            }
            while (p.hashes.size() < p.stickers.size()) {
                p.hashes.add("");
            }
            JSONArray so = o.optJSONArray("sources");
            if (so != null) {
                for (int i = 0; i < so.length(); i++) {
                    p.sources.add(so.getString(i));
                }
            }
            while (p.sources.size() < p.stickers.size()) {
                p.sources.add("");
            }
            JSONArray zo = o.optJSONArray("zooms");
            if (zo != null) {
                for (int i = 0; i < zo.length(); i++) {
                    p.zooms.add((float) zo.getDouble(i));
                }
            }
            while (p.zooms.size() < p.stickers.size()) {
                p.zooms.add(1f);
            }
            JSONArray cxo = o.optJSONArray("cxs");
            if (cxo != null) {
                for (int i = 0; i < cxo.length(); i++) {
                    p.cxs.add((float) cxo.getDouble(i));
                }
            }
            while (p.cxs.size() < p.stickers.size()) {
                p.cxs.add(0.5f);
            }
            JSONArray mi = o.optJSONArray("mediaIds");
            if (mi != null) {
                for (int i = 0; i < mi.length(); i++) {
                    p.mediaIds.add(mi.getString(i));
                }
            }
            while (p.mediaIds.size() < p.stickers.size()) {
                p.mediaIds.add("");
            }
            JSONArray cyo = o.optJSONArray("cys");
            if (cyo != null) {
                for (int i = 0; i < cyo.length(); i++) {
                    p.cys.add((float) cyo.getDouble(i));
                }
            }
            while (p.cys.size() < p.stickers.size()) {
                p.cys.add(0.5f);
            }
            while (p.emojis.size() < p.stickers.size()) {
                p.emojis.add(defaultEmoji(Prefs.emojiMode(c)));
            }
            // The set is the truth; the single emoji is what WhatsApp and Telegram take,
            // so it is always the first one he picked.
            while (p.emojiSets.size() < p.stickers.size()) {
                p.emojiSets.add(new ArrayList<String>());
            }
            while (p.emojiSets.size() > p.stickers.size()) {
                p.emojiSets.remove(p.emojiSets.size() - 1);
            }
            for (int i = 0; i < p.stickers.size(); i++) {
                List<String> set = p.emojiSets.get(i);
                if (set.isEmpty() && i < p.emojis.size() && p.emojis.get(i) != null
                        && !p.emojis.get(i).trim().isEmpty()) {
                    set.add(p.emojis.get(i));
                }
                if (i < p.emojis.size()) {
                    p.emojis.set(i, set.isEmpty() ? "" : set.get(0));
                }
            }
        } catch (Exception ex) {
            Log.w(TAG, "could not read pack.json", ex);
        }
        return p;
    }

    void save(Context c) {
        try {
            JSONObject o = new JSONObject();
            o.put("title", title);
            o.put("author", author);
            o.put("tray", trayFile);
            // WhatsApp reads this column as an int, so it has to stay a small number that
            // goes up when the pack changes. A timestamp overflows an int and WhatsApp then
            // keeps its cached copy of the pack.
            int next = 1;
            try {
                next = Integer.parseInt(dataVersion) + 1;
            } catch (Exception ignored) {
                next = 1;
            }
            if (next < 1 || next > 1000000) {
                next = 1;
            }
            dataVersion = String.valueOf(next);
            o.put("dataVersion", dataVersion);
            o.put("emojiMode", emojiMode);
            o.put("animated", animated);
            JSONArray a = new JSONArray();
            for (String s : stickers) {
                a.put(s);
            }
            o.put("stickers", a);
            JSONArray e = new JSONArray();
            for (String s : emojis) {
                e.put(s);
            }
            o.put("emojis", e);
            JSONArray sets = new JSONArray();
            for (int i = 0; i < stickers.size(); i++) {
                JSONArray one = new JSONArray();
                if (i < emojiSets.size()) {
                    for (String s3 : emojiSets.get(i)) {
                        one.put(s3);
                    }
                }
                sets.put(one);
            }
            o.put("emojiSets", sets);
            JSONArray h = new JSONArray();
            for (String s2 : hashes) {
                h.put(s2);
            }
            o.put("hashes", h);
            JSONArray so = new JSONArray();
            for (String s2 : sources) {
                so.put(s2);
            }
            o.put("sources", so);
            JSONArray zo = new JSONArray();
            for (Float f : zooms) {
                zo.put(f.doubleValue());
            }
            o.put("zooms", zo);
            JSONArray cxo = new JSONArray();
            for (Float f : cxs) {
                cxo.put(f.doubleValue());
            }
            o.put("cxs", cxo);
            JSONArray cyo = new JSONArray();
            for (Float f : cys) {
                cyo.put(f.doubleValue());
            }
            o.put("cys", cyo);
            JSONArray mi = new JSONArray();
            for (String s2 : mediaIds) {
                mi.put(s2);
            }
            o.put("mediaIds", mi);
            FileOutputStream fos = new FileOutputStream(new File(dir(c), "pack.json"));
            fos.write(o.toString().getBytes("UTF-8"));
            fos.close();
        } catch (Exception ex) {
            Log.w(TAG, "could not write pack.json", ex);
        }
    }

    static String defaultEmoji(String mode) {
        if (EMOJI_NONE.equals(mode)) {
            return "";
        }
        if (EMOJI_RANDOM.equals(mode)) {
            return randomEmoji();
        }
        return "\uD83D\uDE42";
    }

    /** The emoji a new sticker starts with, as a set of one (or none). */
    static List<String> defaultSet(String mode) {
        List<String> set = new ArrayList<String>();
        String one = defaultEmoji(mode);
        if (one != null && !one.trim().isEmpty()) {
            set.add(one);
        }
        return set;
    }

    static String randomEmoji() {
        int index = (int) (Math.random() * EmojiData.ALL.length);
        if (index < 0 || index >= EmojiData.ALL.length) {
            index = 0;
        }
        return EmojiData.ALL[index];
    }

    /** The emojis he picked for one sticker, never null. */
    List<String> emojisFor(int index) {
        if (index >= 0 && index < emojiSets.size() && !emojiSets.get(index).isEmpty()) {
            return emojiSets.get(index);
        }
        List<String> one = new ArrayList<String>();
        if (index >= 0 && index < emojis.size() && emojis.get(index) != null
                && !emojis.get(index).trim().isEmpty()) {
            one.add(emojis.get(index));
        }
        return one;
    }

    static void setEmojis(Context c, int index, List<String> set) {
        PackStore p = load(c);
        if (index < 0 || index >= p.stickers.size()) {
            return;
        }
        while (p.emojis.size() <= index) {
            p.emojis.add("");
        }
        while (p.emojiSets.size() <= index) {
            p.emojiSets.add(new ArrayList<String>());
        }
        List<String> clean = new ArrayList<String>();
        if (set != null) {
            for (String s : set) {
                if (s != null && !s.trim().isEmpty()) {
                    clean.add(s);
                }
            }
        }
        p.emojiSets.set(index, clean);
        p.emojis.set(index, clean.isEmpty() ? "" : clean.get(0));
        p.save(c);
    }

    static void setEmojiMode(Context c, String mode) {
        PackStore p = load(c);
        p.emojiMode = mode;
        p.save(c);
    }

    /**
     * Adds one image, encoded to a 512x512 WebP under the size limit. Returns ADDED,
     * DUPLICATE (the same picture is already in the pack), FULL, or FAILED.
     */
    static int addImage(Context c, Uri uri) {
        return addImage(c, uri, "");
    }

    static int addImage(Context c, Uri uri, String mediaId) {
        PackStore p = load(c);
        if (p.stickers.size() >= MAX_STICKERS) {
            return FULL;
        }
        InputStream in = null;
        try {
            in = c.getContentResolver().openInputStream(uri);
            Bitmap src = decode(in, SOURCE_PX);
            if (src == null) {
                return FAILED;
            }
            String sourceName = "src" + (p.stickers.size() + 1) + "_"
                    + System.currentTimeMillis() + ".jpg";
            writeJpeg(src, file(c, sourceName));
            Bitmap square = buildSticker(src, 1f, 0.5f, 0.5f,
                    Prefs.cutoutTolerance(c), Prefs.stroke(c));
            if (square != src) {
                src.recycle();
            }
            File out = file(c, "tmp_" + System.currentTimeMillis() + ".webp");
            boolean ok = writeWebp(square, out, Prefs.quality(c));
            if (!ok) {
                square.recycle();
                out.delete();
                return FAILED;
            }
            String hash = sha256(out);
            if (hash != null && p.hashes.contains(hash)) {
                square.recycle();
                out.delete();
                return DUPLICATE;
            }
            String name = "s" + (p.stickers.size() + 1) + "_" + System.currentTimeMillis() + ".webp";
            File finalFile = file(c, name);
            if (finalFile.exists()) {
                finalFile.delete();
            }
            if (!out.renameTo(finalFile)) {
                square.recycle();
                out.delete();
                return FAILED;
            }
            p.stickers.add(name);
            p.hashes.add(hash == null ? "" : hash);
            p.sources.add(sourceName);
            p.zooms.add(1f);
            p.cxs.add(0.5f);
            p.cys.add(0.5f);
            p.mediaIds.add(mediaId == null ? "" : mediaId);
            List<String> start = defaultSet(Prefs.emojiMode(c));
            p.emojis.add(start.isEmpty() ? "" : start.get(0));
            p.emojiSets.add(start);
            if (p.stickers.size() == 1) {
                writeTray(c, p, square);
            }
            square.recycle();
            p.save(c);
            return ADDED;
        } catch (Exception ex) {
            Log.w(TAG, "add image failed", ex);
            return FAILED;
        } finally {
            closeQuietly(in);
        }
    }

    /** Adds a video as an animated sticker. A pack is either all static or all animated. */
    static int addVideo(Context c, Uri video, String mediaId) {
        return addVideo(c, video, mediaId, 0, -1);
    }

    static int addVideo(Context c, Uri video, String mediaId, long fromMs, long toMs) {
        PackStore p = load(c);
        if (p.stickers.size() >= MAX_STICKERS) {
            return FULL;
        }
        if (!p.stickers.isEmpty() && !p.animated) {
            return ANIMATED_CONFLICT;
        }
        File tmp = file(c, "tmp_video.webp");
        try {
            int code = VideoSticker.encode(c, video, tmp, fromMs, toMs);
            lastVideoCode = code;
            lastVideoBytes = VideoSticker.bestBytes;
            if (code != VideoSticker.OK) {
                tmp.delete();
                return FAILED;
            }
            String hash = sha256(tmp);
            if (hash != null && p.hashes.contains(hash)) {
                tmp.delete();
                return DUPLICATE;
            }
            String name = "v" + (p.stickers.size() + 1) + "_"
                    + System.currentTimeMillis() + ".webp";
            File out = file(c, name);
            if (out.exists()) {
                out.delete();
            }
            if (!tmp.renameTo(out)) {
                tmp.delete();
                return FAILED;
            }
            p.stickers.add(name);
            p.hashes.add(hash == null ? "" : hash);
            p.sources.add("");
            p.zooms.add(1f);
            p.cxs.add(0.5f);
            p.cys.add(0.5f);
            p.mediaIds.add(mediaId == null ? "" : mediaId);
            List<String> start = defaultSet(Prefs.emojiMode(c));
            p.emojis.add(start.isEmpty() ? "" : start.get(0));
            p.emojiSets.add(start);
            p.animated = true;
            if (p.stickers.size() == 1) {
                Bitmap first = BitmapFactory.decodeFile(out.getAbsolutePath());
                if (first != null) {
                    writeTray(c, p, first);
                    first.recycle();
                }
            }
            p.save(c);
            return ADDED;
        } catch (Exception ex) {
            Log.w(TAG, "add video failed", ex);
            tmp.delete();
            return FAILED;
        }
    }

    static void removeHash(Context c, int index) {
        PackStore p = load(c);
        if (index >= 0 && index < p.hashes.size()) {
            p.hashes.remove(index);
            p.save(c);
        }
    }

    private static String sha256(File file) {
        FileInputStream in = null;
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            in = new FileInputStream(file);
            byte[] buf = new byte[32 * 1024];
            int n;
            while ((n = in.read(buf)) > 0) {
                digest.update(buf, 0, n);
            }
            byte[] sum = digest.digest();
            StringBuilder sb = new StringBuilder(sum.length * 2);
            for (byte b : sum) {
                sb.append(Character.forDigit((b >> 4) & 0xF, 16));
                sb.append(Character.forDigit(b & 0xF, 16));
            }
            return sb.toString();
        } catch (Exception ex) {
            return null;
        } finally {
            closeQuietly(in);
        }
    }

    static void remove(Context c, int index) {
        PackStore p = load(c);
        if (index < 0 || index >= p.stickers.size()) {
            return;
        }
        File f = file(c, p.stickers.remove(index));
        if (p.sources.size() > index) {
            File srcFile = file(c, p.sources.remove(index));
            if (srcFile.exists()) {
                srcFile.delete();
            }
        }
        if (p.zooms.size() > index) {
            p.zooms.remove(index);
        }
        if (p.cxs.size() > index) {
            p.cxs.remove(index);
        }
        if (p.cys.size() > index) {
            p.cys.remove(index);
        }
        if (p.mediaIds.size() > index) {
            p.mediaIds.remove(index);
        }
        if (p.emojis.size() > index) {
            p.emojis.remove(index);
        }
        if (p.emojiSets.size() > index) {
            p.emojiSets.remove(index);
        }
        if (p.hashes.size() > index) {
            p.hashes.remove(index);
        }
        if (f.exists()) {
            f.delete();
        }
        if (p.stickers.isEmpty()) {
            File tray = file(c, p.trayFile);
            if (tray.exists()) {
                tray.delete();
            }
        } else {
            Bitmap first = BitmapFactory.decodeFile(file(c, p.stickers.get(0)).getAbsolutePath());
            if (first != null) {
                writeTray(c, p, first);
                first.recycle();
            }
        }
        p.save(c);
    }

    /**
     * Empties the pack but keeps the name and the author, which is what the screen
     * promises. Everything else in the folder goes.
     */
    static void clear(Context c) {
        PackStore kept = load(c);
        String keepTitle = kept.title == null ? "" : kept.title;
        String keepAuthor = kept.author == null ? "" : kept.author;
        File[] files = dir(c).listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.getName().equals("pack.json")) {
                    continue;
                }
                f.delete();
            }
        }
        PackStore fresh = new PackStore();
        fresh.title = keepTitle;
        fresh.author = keepAuthor;
        fresh.save(c);
    }

    boolean ready() {
        return stickers.size() >= MIN_STICKERS;
    }

    static final int SOURCE_PX = 1024;

    /** The square of the source a sticker shows, for a given zoom and centre. */
    static Rect cropRect(int w, int h, float zoom, float cx, float cy) {
        float z = Math.max(1f, Math.min(6f, zoom));
        int side = (int) Math.max(1, Math.min(w, h) / z);
        int left = (int) (cx * w - side / 2f);
        int top = (int) (cy * h - side / 2f);
        left = Math.max(0, Math.min(w - side, left));
        top = Math.max(0, Math.min(h - side, top));
        return new Rect(left, top, left + side, top + side);
    }

    /** Draws that square as a 512x512 sticker. */
    static Bitmap render(Bitmap src, float zoom, float cx, float cy, int size) {
        Rect from = cropRect(src.getWidth(), src.getHeight(), zoom, cx, cy);
        Bitmap out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);
        canvas.drawColor(Color.TRANSPARENT);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(src, from, new Rect(0, 0, size, size), paint);
        return out;
    }

    /**
     * The one pipeline every sticker goes through: frame it, cut it out, trim the empty
     * space, fit the subject inside 480 of 512 so there is a 16px margin, and
     * optionally outline the contour in white so it reads on a dark chat.
     */
    static Bitmap buildSticker(Bitmap src, float zoom, float cx, float cy,
                               int tolerance, boolean stroke) {
        Bitmap framed = render(src, zoom, cx, cy, STICKER_PX);
        cutout(framed, tolerance);
        Bitmap master = master(framed);
        if (master != framed) {
            framed.recycle();
        }
        if (stroke) {
            Bitmap outlined = withStroke(master);
            if (outlined != null) {
                if (outlined != master) {
                    master.recycle();
                }
                master = outlined;
            }
        }
        return master;
    }

    /** Trims the transparent border and fits the subject inside 480x480, centred. */
    static Bitmap master(Bitmap framed) {
        int w = framed.getWidth();
        int h = framed.getHeight();
        int[] px = new int[w * h];
        framed.getPixels(px, 0, w, 0, 0, w, h);
        int minX = w;
        int minY = h;
        int maxX = -1;
        int maxY = -1;
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                if ((px[y * w + x] >>> 24) > 8) {
                    if (x < minX) {
                        minX = x;
                    }
                    if (x > maxX) {
                        maxX = x;
                    }
                    if (y < minY) {
                        minY = y;
                    }
                    if (y > maxY) {
                        maxY = y;
                    }
                }
            }
        }
        if (maxX < minX || maxY < minY) {
            return framed;
        }
        int subjectW = maxX - minX + 1;
        int subjectH = maxY - minY + 1;
        int limit = STICKER_PX - 2 * 16;
        float scale = Math.min((float) limit / subjectW, (float) limit / subjectH);
        int drawW = Math.max(1, Math.round(subjectW * scale));
        int drawH = Math.max(1, Math.round(subjectH * scale));
        Bitmap out = Bitmap.createBitmap(STICKER_PX, STICKER_PX, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);
        canvas.drawColor(Color.TRANSPARENT);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        int left = (STICKER_PX - drawW) / 2;
        int top = (STICKER_PX - drawH) / 2;
        canvas.drawBitmap(framed, new Rect(minX, minY, maxX + 1, maxY + 1),
                new Rect(left, top, left + drawW, top + drawH), paint);
        return out;
    }

    /** Draws an 8px white contour under the sticker so it stays visible on dark. */
    static Bitmap withStroke(Bitmap master) {
        int w = master.getWidth();
        int h = master.getHeight();
        int[] px = new int[w * h];
        master.getPixels(px, 0, w, 0, 0, w, h);
        byte[] alpha = new byte[w * h];
        for (int i = 0; i < px.length; i++) {
            alpha[i] = (byte) ((px[i] >>> 24) > 100 ? 1 : 0);
        }
        byte[] grown = alpha;
        for (int step = 0; step < 8; step++) {
            byte[] next = new byte[w * h];
            for (int y = 0; y < h; y++) {
                int row = y * w;
                for (int x = 0; x < w; x++) {
                    int i = row + x;
                    if (grown[i] == 1) {
                        next[i] = 1;
                        continue;
                    }
                    boolean hit = (x > 0 && grown[i - 1] == 1)
                            || (x < w - 1 && grown[i + 1] == 1)
                            || (y > 0 && grown[i - w] == 1)
                            || (y < h - 1 && grown[i + w] == 1);
                    next[i] = (byte) (hit ? 1 : 0);
                }
            }
            grown = next;
        }
        Bitmap mask = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        int[] maskPixels = new int[w * h];
        for (int i = 0; i < maskPixels.length; i++) {
            maskPixels[i] = grown[i] == 1 ? 0xFFFFFFFF : 0x00000000;
        }
        mask.setPixels(maskPixels, 0, w, 0, 0, w, h);
        Bitmap out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);
        canvas.drawColor(Color.TRANSPARENT);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        canvas.drawBitmap(mask, 0, 0, paint);
        canvas.drawBitmap(master, 0, 0, paint);
        mask.recycle();
        return out;
    }

    /** Re-renders one sticker from its saved source with a new framing. */
    static boolean reframe(Context c, int index, float zoom, float cx, float cy) {
        PackStore p = load(c);
        if (index < 0 || index >= p.stickers.size()) {
            return false;
        }
        Bitmap src = null;
        try {
            String sourceName = index < p.sources.size() ? p.sources.get(index) : "";
            File sourceFile = sourceName == null || sourceName.isEmpty()
                    ? null : file(c, sourceName);
            if (sourceFile == null || !sourceFile.exists()) {
                sourceFile = file(c, p.stickers.get(index));
            }
            src = BitmapFactory.decodeFile(sourceFile.getAbsolutePath());
            if (src == null) {
                return false;
            }
            Bitmap square = buildSticker(src, zoom, cx, cy,
                    Prefs.cutoutTolerance(c), Prefs.stroke(c));
            File tmp = file(c, "tmp_" + System.currentTimeMillis() + ".webp");
            boolean ok = writeWebp(square, tmp, Prefs.quality(c));
            square.recycle();
            if (!ok) {
                tmp.delete();
                return false;
            }
            File out = file(c, p.stickers.get(index));
            if (out.exists()) {
                out.delete();
            }
            if (!tmp.renameTo(out)) {
                tmp.delete();
                return false;
            }
            while (p.zooms.size() <= index) {
                p.zooms.add(1f);
            }
            while (p.cxs.size() <= index) {
                p.cxs.add(0.5f);
            }
            while (p.cys.size() <= index) {
                p.cys.add(0.5f);
            }
            while (p.hashes.size() <= index) {
                p.hashes.add("");
            }
            p.zooms.set(index, zoom);
            p.cxs.set(index, cx);
            p.cys.set(index, cy);
            String hash = sha256(out);
            p.hashes.set(index, hash == null ? "" : hash);
            if (index == 0) {
                Bitmap first = BitmapFactory.decodeFile(out.getAbsolutePath());
                if (first != null) {
                    writeTray(c, p, first);
                    first.recycle();
                }
            }
            p.save(c);
            return true;
        } catch (Exception ex) {
            Log.w(TAG, "reframe failed", ex);
            return false;
        } finally {
            if (src != null) {
                src.recycle();
            }
        }
    }

    private static void writeJpeg(Bitmap b, File out) {
        try {
            FileOutputStream fos = new FileOutputStream(out);
            b.compress(Bitmap.CompressFormat.JPEG, 88, fos);
            fos.flush();
            fos.close();
        } catch (Exception ex) {
            Log.w(TAG, "source write failed", ex);
        }
    }

    /** Softens the cut-out edge by a pixel so it does not look like scissors. */
    private static void featherAlpha(Bitmap bitmap) {
        int w = bitmap.getWidth();
        int h = bitmap.getHeight();
        int[] px = new int[w * h];
        bitmap.getPixels(px, 0, w, 0, 0, w, h);
        int[] alpha = new int[w * h];
        for (int i = 0; i < px.length; i++) {
            alpha[i] = (px[i] >>> 24);
        }
        for (int y = 1; y < h - 1; y++) {
            for (int x = 1; x < w - 1; x++) {
                int i = y * w + x;
                int a = alpha[i];
                if (a == 255 || a == 0) {
                    int sum = alpha[i - 1] + alpha[i + 1] + alpha[i - w] + alpha[i + w];
                    int avg = sum / 4;
                    if (a == 255 && avg < 200) {
                        px[i] = (avg << 24) | (px[i] & 0x00FFFFFF);
                    } else if (a == 0 && avg > 55) {
                        px[i] = (avg << 24) | (px[i] & 0x00FFFFFF);
                    }
                }
            }
        }
        bitmap.setPixels(px, 0, w, 0, 0, w, h);
        featherAlpha(bitmap);
    }

    private static Bitmap decode(InputStream in, int targetPx) {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        byte[] all = readBytes(in);
        if (all == null) {
            return null;
        }
        BitmapFactory.decodeByteArray(all, 0, all.length, bounds);
        int sample = 1;
        int longest = Math.max(bounds.outWidth, bounds.outHeight);
        while (longest / (sample * 2) >= targetPx) {
            sample *= 2;
        }
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inSampleSize = sample;
        opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return BitmapFactory.decodeByteArray(all, 0, all.length, opts);
    }

    private static Bitmap centerSquare(Bitmap src, int size) {
        int w = src.getWidth();
        int h = src.getHeight();
        int side = Math.min(w, h);
        int left = (w - side) / 2;
        int top = (h - side) / 2;
        Bitmap out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(out);
        canvas.drawColor(Color.TRANSPARENT);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(src, new Rect(left, top, left + side, top + side),
                new Rect(0, 0, size, size), paint);
        return out;
    }

    /**
     * Plain-background cut-out: flood fills from the four corners with a colour
     * tolerance and clears what it reaches. Harmless on busy photos, and it turns
     * a photo on a plain wall into a real sticker.
     */
    static void cutout(Bitmap bitmap, int tolerance) {
        if (tolerance <= 0) {
            return;
        }
        int w = bitmap.getWidth();
        int h = bitmap.getHeight();
        int[] px = new int[w * h];
        bitmap.getPixels(px, 0, w, 0, 0, w, h);
        boolean[] seen = new boolean[w * h];
        java.util.ArrayDeque<Integer> queue = new java.util.ArrayDeque<Integer>();
        int[] seeds = {0, w - 1, (h - 1) * w, h * w - 1};
        for (int seed : seeds) {
            if (seen[seed]) {
                continue;
            }
            int base = px[seed];
            if ((base >>> 24) == 0) {
                continue;
            }
            seen[seed] = true;
            queue.add(seed);
            while (!queue.isEmpty()) {
                int index = queue.poll();
                int color = px[index];
                if (!similar(color, base, tolerance)) {
                    continue;
                }
                px[index] = color & 0x00FFFFFF;
                int x = index % w;
                int y = index / w;
                if (x > 0 && !seen[index - 1]) {
                    seen[index - 1] = true;
                    queue.add(index - 1);
                }
                if (x < w - 1 && !seen[index + 1]) {
                    seen[index + 1] = true;
                    queue.add(index + 1);
                }
                if (y > 0 && !seen[index - w]) {
                    seen[index - w] = true;
                    queue.add(index - w);
                }
                if (y < h - 1 && !seen[index + w]) {
                    seen[index + w] = true;
                    queue.add(index + w);
                }
            }
        }
        bitmap.setPixels(px, 0, w, 0, 0, w, h);
    }

    private static boolean similar(int a, int b, int tolerance) {
        int dr = Math.abs(((a >> 16) & 0xFF) - ((b >> 16) & 0xFF));
        int dg = Math.abs(((a >> 8) & 0xFF) - ((b >> 8) & 0xFF));
        int db = Math.abs((a & 0xFF) - (b & 0xFF));
        return dr <= tolerance && dg <= tolerance && db <= tolerance;
    }

    private static boolean writeWebp(Bitmap b, File out, int startQuality) throws Exception {
        int start = Math.min(85, Math.max(20, startQuality));
        java.util.List<Integer> chosen = new ArrayList<Integer>();
        for (int q = start; q >= 20; q -= 5) {
            chosen.add(q);
        }
        chosen.add(15);
        int[] qualities = new int[chosen.size()];
        for (int i = 0; i < chosen.size(); i++) {
            qualities[i] = chosen.get(i);
        }
        // WEBP (lossy below quality 100) keeps the alpha channel, which is what makes
        // a cut-out a sticker instead of a square photo.
        Bitmap.CompressFormat format = Bitmap.CompressFormat.WEBP;
        for (int q : qualities) {
            FileOutputStream fos = new FileOutputStream(out);
            b.compress(format, q, fos);
            fos.flush();
            fos.close();
            if (out.length() > 0 && out.length() <= MAX_STICKER_BYTES) {
                return true;
            }
        }
        return out.length() > 0 && out.length() <= MAX_STICKER_BYTES;
    }

    /** Paper behind the cover, so a cutout sticker does not read as a shape on black. */
    private static final int TRAY_PAPER = 0xFFF7F0E5;
    private static final int TRAY_EDGE = 0x554A3E61;

    /**
     * The pack's cover: the first sticker on a matte paper tile with a hairline edge,
     * so it reads as a small painting instead of a cutout floating on nothing.
     */
    private static void writeTray(Context c, PackStore p, Bitmap sticker) {
        int px = TRAY_PX;
        Bitmap tray = Bitmap.createBitmap(px, px, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(tray);
        canvas.drawColor(TRAY_PAPER);
        Bitmap cover = cover(sticker, px);
        if (cover != null) {
            canvas.drawBitmap(cover, 0, 0, null);
            if (cover != sticker) {
                cover.recycle();
            }
        }
        Paint edge = new Paint(Paint.ANTI_ALIAS_FLAG);
        edge.setStyle(Paint.Style.STROKE);
        edge.setStrokeWidth(Math.max(1f, px / 40f));
        edge.setColor(TRAY_EDGE);
        float inset = edge.getStrokeWidth() / 2f;
        canvas.drawRect(inset, inset, px - inset, px - inset, edge);
        writePng(tray, file(c, p.trayFile));
        tray.recycle();
    }

    /** Fills the square with the picture, cropping the overflow instead of boxing it in. */
    private static Bitmap cover(Bitmap src, int px) {
        int width = src.getWidth();
        int height = src.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        if (width == px && height == px) {
            return src;
        }
        float scale = Math.max(px / (float) width, px / (float) height);
        int scaledW = Math.max(px, Math.round(width * scale));
        int scaledH = Math.max(px, Math.round(height * scale));
        Bitmap scaled = Bitmap.createScaledBitmap(src, scaledW, scaledH, true);
        Bitmap out = Bitmap.createBitmap(scaled, (scaledW - px) / 2, (scaledH - px) / 2, px, px);
        if (out != scaled) {
            scaled.recycle();
        }
        return out;
    }

    private static void writePng(Bitmap b, File out) {
        try {
            int[] qualities = {100, 90, 80, 70};
            for (int q : qualities) {
                FileOutputStream fos = new FileOutputStream(out);
                b.compress(Bitmap.CompressFormat.PNG, q, fos);
                fos.flush();
                fos.close();
                if (out.length() > 0 && out.length() <= MAX_TRAY_BYTES) {
                    return;
                }
            }
        } catch (Exception ex) {
            Log.w(TAG, "tray write failed", ex);
        }
    }

    private static byte[] readBytes(InputStream in) {
        try {
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            byte[] buf = new byte[16 * 1024];
            int n;
            while ((n = in.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            return bos.toByteArray();
        } catch (Exception ex) {
            return null;
        }
    }

    private static String readAll(File f) throws Exception {
        FileInputStream fis = new FileInputStream(f);
        byte[] data = readBytes(fis);
        fis.close();
        return data == null ? "" : new String(data, "UTF-8");
    }

    private static void closeQuietly(InputStream in) {
        if (in != null) {
            try {
                in.close();
            } catch (Exception ignored) {
            }
        }
    }
}
