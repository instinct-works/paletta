package com.instinct.balatta;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/**
 * Runs WhatsApp's own sticker rules against the pack before we hand it over, so a
 * refusal names the exact rule instead of leaving us guessing.
 */
final class PackCheck {

    static final String IDENTIFIER_PATTERN = "[\\w-.,'\\s]+";

    private PackCheck() {
    }

    static boolean ok(Context context) {
        return problems(context).isEmpty();
    }

    static String problems(Context context) {
        StringBuilder out = new StringBuilder();
        PackStore pack = PackStore.load(context);

        if (pack.stickers.size() < PackStore.MIN_STICKERS || pack.stickers.size() > PackStore.MAX_STICKERS) {
            out.append(Lang.t("- عدد الستيكرز ")).append(pack.stickers.size())
                    .append(Lang.t(" ولازم بين ٣ و٣٠\n"));
        }
        String title = pack.title == null ? "" : pack.title.trim();
        String author = pack.author == null ? "" : pack.author.trim();
        if (title.isEmpty()) {
            out.append(Lang.t("- اسم الباك فاضي\n"));
        } else if (title.length() > 128) {
            out.append(Lang.t("- اسم الباك أطول من ١٢٨ حرف\n"));
        }
        if (author.isEmpty()) {
            out.append(Lang.t("- اسم صاحب الباك فاضي\n"));
        } else if (author.length() > 128) {
            out.append(Lang.t("- اسم صاحب الباك أطول من ١٢٨ حرف\n"));
        }
        if (!PackStore.IDENTIFIER.matches(IDENTIFIER_PATTERN) || PackStore.IDENTIFIER.contains("..")) {
            out.append(Lang.t("- معرّف الباك فيه حروف مرفوضة\n"));
        }

        File tray = PackStore.file(context, pack.trayFile);
        if (!tray.exists()) {
            out.append(Lang.t("- صورة الباك (tray) مش موجودة\n"));
        } else {
            if (tray.length() > PackStore.MAX_TRAY_BYTES) {
                out.append(Lang.t("- صورة الباك أكبر من ٥٠ كيلو (")).append(tray.length() / 1024).append(Lang.t(" كيلو)\n"));
            }
            BitmapFactory.Options bounds = bounds(tray);
            if (bounds.outWidth < 24 || bounds.outWidth > 512
                    || bounds.outHeight < 24 || bounds.outHeight > 512) {
                out.append(Lang.t("- صورة الباك مقاسها ")).append(bounds.outWidth).append("×")
                        .append(bounds.outHeight).append(Lang.t(" ولازم بين ٢٤ و٥١٢\n"));
            }
        }

        for (int i = 0; i < pack.stickers.size(); i++) {
            String name = pack.stickers.get(i);
            File file = PackStore.file(context, name);
            String label = Lang.t("ستيكر ") + (i + 1);
            if (!file.exists()) {
                out.append("- ").append(label).append(Lang.t(" مش موجود\n"));
                continue;
            }
            long cap = pack.animated ? 500 * 1024 : PackStore.MAX_STICKER_BYTES;
            if (file.length() > cap) {
                out.append("- ").append(label).append(Lang.t(" أكبر من "))
                        .append(cap / 1024).append(Lang.t(" كيلو ("))
                        .append(file.length() / 1024).append(Lang.t(" كيلو)\n"));
            }
            if (!pack.animated && !isWebp(file)) {
                out.append("- ").append(label).append(Lang.t(" مش WebP سليم\n"));
            }
            BitmapFactory.Options bounds = bounds(file);
            if (bounds.outWidth != PackStore.STICKER_PX || bounds.outHeight != PackStore.STICKER_PX) {
                out.append("- ").append(label).append(Lang.t(" مقاسه ")).append(bounds.outWidth).append("×")
                        .append(bounds.outHeight).append(Lang.t(" ولازم ٥١٢×٥١٢\n"));
            }
            String emoji = i < pack.emojis.size() ? pack.emojis.get(i) : "";
            if (emoji == null || emoji.trim().isEmpty()) {
                out.append("- ").append(label).append(Lang.t(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n"));
            }
        }
        out.append(providerProblems(context));
        return out.toString();
    }

    /**
     * Reads the pack the way another app does: through the content provider. A file
     * that is fine on disk but unreadable (or the wrong type) through the provider is
     * exactly what makes WhatsApp refuse a pack, so it is checked separately.
     */
    static String providerProblems(Context context) {
        StringBuilder out = new StringBuilder();
        PackStore pack = PackStore.load(context);
        String base = "content://" + StickerProvider.AUTHORITY + "/stickers_asset/"
                + PackStore.IDENTIFIER + "/";
        String trayType = context.getContentResolver().getType(Uri.parse(base + pack.trayFile));
        if (!"image/png".equals(trayType)) {
            out.append(Lang.t("- صورة الباك بتتقرأ من التطبيق التاني كـ ")).append(trayType)
                    .append(Lang.t(" ومفروض image/png\n"));
        }
        for (int i = 0; i < pack.stickers.size(); i++) {
            String name = pack.stickers.get(i);
            Uri uri = Uri.parse(base + name);
            String type = context.getContentResolver().getType(uri);
            if (!"image/webp".equals(type)) {
                out.append(Lang.t("- ستيكر ")).append(i + 1).append(Lang.t(" بيتقرأ كـ ")).append(type)
                        .append(Lang.t(" ومفروض image/webp\n"));
            }
            long read = readLength(context, uri);
            long onDisk = PackStore.file(context, name).length();
            if (read != onDisk) {
                out.append(Lang.t("- ستيكر ")).append(i + 1).append(Lang.t(" مش مقروء للتطبيقات التانية ("))
                        .append(read).append(Lang.t(" من ")).append(onDisk).append(Lang.t(" بايت)\n"));
            }
        }
        return out.toString();
    }

    private static long readLength(Context context, Uri uri) {
        InputStream in = null;
        try {
            in = context.getContentResolver().openInputStream(uri);
            if (in == null) {
                return -1;
            }
            byte[] buf = new byte[16 * 1024];
            long total = 0;
            int n;
            while ((n = in.read(buf)) > 0) {
                total += n;
            }
            return total;
        } catch (Exception ex) {
            return -1;
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    static String summary(Context context) {
        PackStore pack = PackStore.load(context);
        long biggest = 0;
        for (String name : pack.stickers) {
            File file = PackStore.file(context, name);
            if (file.exists() && file.length() > biggest) {
                biggest = file.length();
            }
        }
        File tray = PackStore.file(context, pack.trayFile);
        BitmapFactory.Options trayBounds = bounds(tray);
        return pack.stickers.size() + Lang.t(" ستيكر · أكبر ستيكر ") + (biggest / 1024)
                + Lang.t(" كيلو · صورة الباك ") + trayBounds.outWidth + "×" + trayBounds.outHeight;
    }

    private static BitmapFactory.Options bounds(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return options;
    }

    private static boolean isWebp(File file) {
        byte[] header = new byte[12];
        FileInputStream in = null;
        try {
            in = new FileInputStream(file);
            int read = in.read(header);
            if (read < 12) {
                return false;
            }
            return header[0] == 'R' && header[1] == 'I' && header[2] == 'F' && header[3] == 'F'
                    && header[8] == 'W' && header[9] == 'E' && header[10] == 'B' && header[11] == 'P';
        } catch (Exception ex) {
            return false;
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Exception ignored) {
                }
            }
        }
    }
}
