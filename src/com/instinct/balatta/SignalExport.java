package com.instinct.balatta;

import android.content.Context;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Signal has no way to upload a pack from a phone, so the app hands over the finished
 * pack: one file per sticker at Signal's own limits, a cover, the emoji map and the
 * steps. It goes into Signal's creator on a computer, once.
 */
final class SignalExport {

    static final String ZIP_NAME = "export_signal.zip";

    private SignalExport() {
    }

    static File build(Context c) throws Exception {
        PackStore pack = PackStore.load(c);
        if (pack.stickers.isEmpty()) {
            return null;
        }
        File zipFile = PackStore.file(c, ZIP_NAME);
        if (zipFile.exists()) {
            zipFile.delete();
        }
        ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(zipFile));
        StringBuilder emojiMap = new StringBuilder();
        for (int i = 0; i < pack.stickers.size(); i++) {
            String name = two(i + 1) + ".webp";
            File source = PackStore.file(c, pack.stickers.get(i));
            if (!source.exists()) {
                continue;
            }
            addFile(zip, "stickers/" + name, source);
            // every emoji he picked for this sticker, so he can choose one on the desktop
            StringBuilder picked = new StringBuilder();
            for (String one : pack.emojisFor(i)) {
                if (picked.length() > 0) {
                    picked.append(' ');
                }
                picked.append(one);
            }
            emojiMap.append(name).append("  ").append(picked.toString()).append('\n');
        }
        // Signal's cover is 512x512 PNG or WebP; the first sticker already is one.
        addFile(zip, "cover.webp", PackStore.file(c, pack.stickers.get(0)));
        addText(zip, "emoji.txt", emojiMap.toString());
        addText(zip, "STEPS.txt", steps(pack));
        zip.close();
        return zipFile;
    }

    private static String two(int value) {
        return value < 10 ? "0" + value : String.valueOf(value);
    }

    private static String steps(PackStore pack) {
        String title = pack.title == null || pack.title.trim().isEmpty()
                ? Lang.t("بالتة") : pack.title.trim();
        String author = pack.author == null || pack.author.trim().isEmpty()
                ? Lang.t("بالتة") : pack.author.trim();
        return Lang.t("حزمة سيجنال — بالتة\n")
                + "=================\n\n"
                + Lang.t("الاسم: ") + title + "\n"
                + Lang.t("الصاحب: ") + author + "\n"
                + Lang.t("عدد الملصقات: ") + pack.stickers.size() + "\n\n"
                + Lang.t("الخطوات (مرة واحدة، من على كمبيوتر):\n")
                + Lang.t("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n")
                + Lang.t("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ")
                + Lang.t("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n")
                + Lang.t("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n")
                + Lang.t("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n")
                + Lang.t("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n")
                + Lang.t("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n")
                + Lang.t("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n")
                + Lang.t("ملاحظات:\n")
                + Lang.t("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ")
                + Lang.t("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n")
                + Lang.t("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ")
                + Lang.t("راجعها قبل الرفع.\n")
                + Lang.t("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n")                + Lang.t("- كل التجهيز حصل على تليفونك من غير إنترنت. الإنترنت محتاج بس وقت الرفع من سيجنال ديسكتوب.\n");
    }

    private static void addFile(ZipOutputStream zip, String path, File file) throws Exception {
        if (file == null || !file.exists()) {
            return;
        }
        ZipEntry entry = new ZipEntry(path);
        zip.putNextEntry(entry);
        FileInputStream in = new FileInputStream(file);
        byte[] buffer = new byte[32 * 1024];
        int read;
        while ((read = in.read(buffer)) > 0) {
            zip.write(buffer, 0, read);
        }
        in.close();
        zip.closeEntry();
    }

    private static void addText(ZipOutputStream zip, String path, String text) throws Exception {
        zip.putNextEntry(new ZipEntry(path));
        OutputStreamWriter writer = new OutputStreamWriter(zip, "UTF-8");
        writer.write(text);
        writer.flush();
        zip.closeEntry();
    }
}
