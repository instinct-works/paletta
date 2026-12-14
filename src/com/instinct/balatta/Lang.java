package com.instinct.balatta;

import android.content.Context;

import java.util.HashMap;
import java.util.Map;

/**
 * The app's languages, in the same list and order as سُكات: Arabic, English, Spanish,
 * Italian, Portuguese, Persian, Chinese, Japanese, French, German. Each one is shown in
 * its own script. Arabic is the app's own text; English is translated; the rest are
 * listed and will be filled in one pass each.
 */
final class Lang {

    static final String AR = "ar";
    static final String EN = "en";

    static final String[] CODES = {"ar", "en", "es", "it", "pt", "fa", "zh", "ja", "fr", "de"};
    static final String[] NAMES = {"العربية", "English", "Español", "Italiano", "Português",
            "فارسی", "中文", "日本語", "Français", "Deutsch"};
    static final boolean[] READY = {true, true, true, true, true, true, true, true,
            true, true};

    private static final Map<String, String> ENGLISH = new HashMap<String, String>();

    private static String current = AR;

    private Lang() {
    }

    static void apply(Context c) {
        current = Prefs.language(c);
        if (current == null || current.isEmpty()) {
            current = AR;
        }
    }

    static String code(Context c) {
        String value = Prefs.language(c);
        return value == null || value.isEmpty() ? AR : value;
    }

    static void set(Context c, String code) {
        Prefs.setLanguage(c, code);
        current = code;
    }

    static boolean chosen(Context c) {
        String value = Prefs.language(c);
        return value != null && !value.isEmpty();
    }

    static boolean rtl(Context c) {
        String code = code(c);
        return AR.equals(code) || "fa".equals(code);
    }

    static int index(Context c) {
        String code = code(c);
        for (int i = 0; i < CODES.length; i++) {
            if (CODES[i].equals(code)) {
                return i;
            }
        }
        return 0;
    }

    private static void m(String arabic, String english) {
        ENGLISH.put(arabic, english);
    }

    static {
        m("ظبّط الصورة", "Adjust the picture");
        m("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Drag the picture to choose the part that becomes the sticker, and pinch to zoom.");
        m("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "The square is what gets sent. The original stays on your phone.");
        m("زي الأصل", "As the original");
        m("تم", "Done");
        m("بيحفظ…", "Saving…");
        m("مقدرتش أحفظ. جرّب تاني.", "Could not save. Try again.");
        m("تمام", "OK");
        m("إلغاء", "Cancel");
        m("بالتة", "Paletta");
        m("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "I need photo access to show them. Without it I cannot read the gallery.");
        m("صور تليفونك", "Your photos");
        m("صور", "Photos");
        m("فيديو", "Video");
        m("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Tap the pictures you want. Anything with ✓ is already in the pack.");
        m("أضف الصور", "Add pictures");
        m("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "No video in the gallery, or I cannot reach it.");
        m("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "No pictures in the gallery, or I cannot reach them.");
        m("أضف ", "Add ");
        m(" صورة", " picture");
        m("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Start with pictures: tap + and pick the ones you like.");
        m("الحزمة جاهزة على تليفونك.", "The pack is ready on your phone.");
        m("١", "1");
        m("اختار صورك", "Pick your pictures");
        m("٢", "2");
        m("اعمل حزمة واحدة", "Make one pack");
        m("اسم الحزمة", "Pack name");
        m("مثال: ستيكز الشلة", "For example: the crew stickers");
        m("الاسم اللي يتكتب تحت الحزمة", "The name shown under the pack");
        m("اسمك أو اسم الشلة", "Your name or the crew's");
        m("أنشئ حزمة الملصقات", "Create the sticker pack");
        m("٣", "3");
        m("شارك", "Share");
        m("شارك الحزمة", "Share the pack");
        m("واتساب", "WhatsApp");
        m("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "The pack is read from the app on your phone, with no upload.");
        m("أضِف على واتساب", "Add to WhatsApp");
        m("تيليجرام", "Telegram");
        m("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "Telegram makes the pack in your account once you confirm.");
        m("أرسِل لتليجرام", "Send to Telegram");
        m("سيجنال", "Signal");
        m("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "Signal has no upload from the phone. The app prepares the pack for a computer.");
        m("جهّز حزمة سيجنال", "Prepare the Signal pack");
        m("الخطوات وليه لازم كمبيوتر", "The steps, and why a computer is needed");
        m("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "Pictures stay on your phone. When you send them to Telegram yourself they reach Telegram, ");
        m("وغير كده مفيش سيرفر ومفيش حساب.", "otherwise there is no server and no account.");
        m("أضف صور", "Add pictures");
        m("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Sticker studio — WhatsApp · Telegram · Signal");
        m("مسح", "Clear");
        m(" من ", " of ");
        m(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · tap a picture to change its emoji, tap ✕ to remove it");
        m("جاهز", "Ready");
        m("محتاج ٣ صور", "Needs 3 pictures");
        m("محتاج صور", "Needs pictures");
        m("جاهز للتصدير", "Ready to export");
        m("كمّل الحزمة", "Finish the pack");
        m("مفيش حاجة تتمسح.", "Nothing to clear.");
        m("اتمسح كله. ابدأ من جديد.", "All cleared. Start again.");
        m("أمسح كل الصور؟", "Clear all pictures?");
        m("هتمسح ", "This clears ");
        m(" ملصق من الحزمة. الاسم زي ما هو.", " stickers from the pack. The name stays.");
        m("لا", "No");
        m("امسح", "Clear");
        m("متسألنيش تاني", "Don't ask me again");
        m("أشيل الصورة دي من الحزمة؟", "Remove this picture from the pack?");
        m("سيبها", "Keep it");
        m("شيلها", "Remove");
        m("اتشالت. الحزمة اتحدّثت.", "Removed. The pack is updated.");
        m("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "All 30 are used. Remove one before adding.");
        m("مش قادر أفتح الاستوديو.", "I cannot open the gallery.");
        m("الصورة اتظبطت.", "Picture adjusted.");
        m("تمت الإضافة", "Added");
        m("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Added to WhatsApp. Open WhatsApp and pick it from the stickers.");
        m("واتساب رفض", "WhatsApp refused");
        m("واتساب رفض الحزمة", "WhatsApp refused the pack");
        m("\n\nالفحص من جوه التطبيق:\n", "\n\nChecked inside the app:\n");
        m("واتساب رفض الحزمة.", "WhatsApp refused the pack.");
        m("اتلغت", "Cancelled");
        m("الإضافة اتلغت، والحزمة زي ما هي.", "Cancelled, and the pack is unchanged.");
        m("بجهز الصور…", "Preparing the pictures…");
        m("تم إنشاء ٠ من ", "Made 0 of ");
        m(" ملصق", " stickers");
        m("تم إنشاء ", "Made ");
        m("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Those pictures are already in the pack, so they are not repeated.");
        m("مقدرتش أضيف الصور. جرب صور تانية.", "I could not add the pictures. Try others.");
        m("اتضاف ", "Added ");
        m("، واتخطى ", ", skipped ");
        m(" مكرر.", " duplicates.");
        m(" ملصق.", " stickers.");
        m("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "Preparing the video… (this can take a few seconds)");
        m("بسحب الفريمات وأعمل WebP متحرك", "Pulling the frames into an animated WebP");
        m("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Animated video added. The pack is animated now, and that is WhatsApp only.");
        m("الفيديو ده موجود في الحزمة أصلاً.", "That video is already in the pack.");
        m("مقدرتش أطلع الستيكر من الفيديو ده.", "I could not make a sticker from that video.");
        m("مشكلة في النسخة", "A problem in this build");
        m("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "The video encoder is missing from the build on your phone, so no video ");
        m("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "will convert. That is a build fault, not the video, and it gets fixed in the next build.");
        m("مقدرتش أقرأ الفيديو", "I could not read the video");
        m("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "The app cannot open this video. Try one from the phone gallery itself, ");
        m("مش من تطبيق تاني.", "not from another app.");
        m("الفيديو تقيل على واتساب", "The video is too heavy for WhatsApp");
        m("أصغر نسخة طلعت ", "The smallest version came out at ");
        m(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB, and WhatsApp allows 500 KB for an animated sticker. ");
        m("جرّب فيديو أقصر أو حركة أهدى.", "Try a shorter video or calmer motion.");
        m("الفيديو مش نافع", "That video does not work");
        m("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Something went wrong while converting. Try another video, and if it happens again send me the video itself.");
        m("الحزمة فيها صور ثابتة", "The pack has still pictures");
        m("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "WhatsApp requires a pack to be all animated or all still. ");
        m("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "Shall I clear the still pictures and start an animated pack?");
        m("امسح وابدأ", "Clear and start");
        m("الحزمة اتفضت. أضف فيديوهات.", "The pack is empty. Add videos.");
        m("محتاج صور الأول.", "You need pictures first.");
        m("الحزمة جاهزة: ", "The pack is ready: ");
        m("الحزمة فيها حاجة ناقصة", "Something is missing");
        m("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Fix the items above and then try again.");
        m("محتاج ٣ صور على الأقل قبل الإرسال.", "You need at least 3 pictures before sending.");
        m("مفيش واتساب على الجهاز.", "There is no WhatsApp on this phone.");
        m("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "WhatsApp is asking: add the pack? · ");
        m("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "WhatsApp refused to open. Try again after updating WhatsApp.");
        m("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "An animated pack is WhatsApp only. Telegram wants WebM video, not animated WebP.");
        m("مفيش تليجرام على الجهاز.", "There is no Telegram on this phone.");
        m("تم الفتح", "Opened");
        m("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "Telegram should open its pack screen. If nothing appears, use the manual way.");
        m("تعذّر الفتح", "Could not open");
        m("تليجرام مقبلش الطلب ده.", "Telegram did not accept that request.");
        m("تيليجرام — الطريقة اليدوية", "Telegram — the manual way");
        m("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "This way always works because it happens inside Telegram itself:\n\n");
        m("١) اضغط \"", "1) Tap \"");
        m("٢) ابعت /newpack واكتب اسم الحزمة.\n", "2) Send /newpack and type the pack name.\n");
        m("٣) ارجع هنا واضغط \"", "3) Come back here and tap \"");
        m("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", choose Telegram ← @Stickers, and send all the pictures.\n");
        m("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) Finally send /publish, pick an emoji, and the pack is yours.");
        m("افتح @Stickers", "Open @Stickers");
        m("مش لاقي تيليجرام يفتح الرابط.", "I cannot find Telegram to open the link.");
        m("إغلاق", "Close");
        m("شارك الصور", "Share the pictures");
        m("مفيش صور تتبعت.", "There are no pictures to send.");
        m("ابعت الصور لـ", "Send the pictures to");
        m("اختار تيليجرام، وبعدها @Stickers.", "Choose Telegram, then @Stickers.");
        m("مفيش تطبيق يقدر يستقبل الصور.", "No app can receive the pictures.");
        m("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "The emoji is what people search in WhatsApp. Pick one:");
        m("الإيموجي اتغير.", "Emoji changed.");
        m("صورة ", "Picture ");
        m("شيل الصورة", "Remove");
        m("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "Signal wants animated stickers as APNG, which is not supported yet. Make it from pictures.");
        m("بيجهّز…", "Preparing…");
        m("بجهّز حزمة سيجنال…", "Preparing the Signal pack…");
        m("تعذّر", "Failed");
        m("مقدرتش أجهز الملف.", "I could not prepare the file.");
        m("مقدرتش أجهز الملف: ", "I could not prepare the file: ");
        m("تم التجهيز", "Ready");
        m("الملف جاهز: ", "The file is ready: ");
        m(" كيلو.", " KB.");
        m("حزمة سيجنال جاهزة", "The Signal pack is ready");
        m("الملف فيه:\n", "The file holds:\n");
        m("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· every sticker on its own, 512x512 and under 300 KB\n");
        m("· صورة غلاف\n", "· a cover image\n");
        m("· ملف الإيموجي اللي اخترته لكل ملصق\n", "· the emoji file with your pick for each sticker\n");
        m("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· a STEPS.txt with the steps, the name and the author\n\n");
        m("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Send the file to a computer (Drive, or WhatsApp to yourself), then: ");
        m("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← drag the files from ");
        m("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "the stickers folder ← pick the emoji ← type the name ← Upload.\n\n");
        m("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "After uploading you get a link; open it on your phone and the pack installs.");
        m("شارك الملف", "Share the file");
        m("حزمة سيجنال — بالتة", "Signal pack — Paletta");
        m("ابعت الملف لـ", "Send the file to");
        m("اختار درايف أو واتساب لنفسك.", "Choose Drive, or WhatsApp to yourself.");
        m("مفيش تطبيق يقدر يبعت الملف.", "No app can send the file.");
        m("سيجنال — ليه كمبيوتر؟", "Signal — why a computer?");
        m("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "Signal itself says the pack is made by the Signal Sticker Pack Creator, ");
        m("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "which Signal Desktop opens, and the desktop has to be linked to your phone first. ");
        m("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "There is no upload from Android, and the routes that fake it sign in as you with your account and number, which is not ");
        m("حاجة أعملها في حسابك.\n\n", "something I will do in your account.\n\n");
        m("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "So the app does what the phone can: it prepares the whole pack to Signal's ");
        m("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "size (512x512, every file under 300 KB, a cover, and an emoji for each sticker). ");
        m("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "The rest is one session on a computer: link the desktop with a QR code from your phone, ");
        m("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, drag the files, pick the emoji, ");
        m("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "type the name, Upload. After that the pack is on your phone and the computer is not needed again.\n\n");
        m("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "Note: once uploaded, a pack cannot be edited or deleted.");
        m("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "Signal is not like the others: the pack is made on their servers, so the app ");
        m("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "would have to link to your Signal the way Signal Desktop does, one QR scan from another ");
        m("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "screen, and then unlink.\n\nThat is not in this build yet. WhatsApp and Telegram work ");
        m("من غير أي ربط.", "with no linking at all.");
        m("- عدد الستيكرز ", "- sticker count ");
        m(" ولازم بين ٣ و٣٠\n", " and it has to be between 3 and 30\n");
        m("- اسم الباك فاضي\n", "- the pack name is empty\n");
        m("- اسم الباك أطول من ١٢٨ حرف\n", "- the pack name is longer than 128 characters\n");
        m("- اسم صاحب الباك فاضي\n", "- the author name is empty\n");
        m("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- the author name is longer than 128 characters\n");
        m("- معرّف الباك فيه حروف مرفوضة\n", "- the pack id has characters WhatsApp rejects\n");
        m("- صورة الباك (tray) مش موجودة\n", "- the pack cover (tray) is missing\n");
        m("- صورة الباك أكبر من ٥٠ كيلو (", "- the pack cover is over 50 KB (");
        m(" كيلو)\n", " KB)\n");
        m("- صورة الباك مقاسها ", "- the pack cover measures ");
        m(" ولازم بين ٢٤ و٥١٢\n", " and it has to be between 24 and 512\n");
        m("ستيكر ", "Sticker ");
        m(" مش موجود\n", " is missing\n");
        m(" أكبر من ", " is over ");
        m(" كيلو (", " KB (");
        m(" مش WebP سليم\n", " is not a valid WebP\n");
        m(" مقاسه ", " measures ");
        m(" ولازم ٥١٢×٥١٢\n", " and it has to be 512x512\n");
        m(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                " has no emoji, and WhatsApp needs one per sticker\n");
        m("- صورة الباك بتتقرأ من التطبيق التاني كـ ", "- the cover reads to another app as ");
        m(" ومفروض image/png\n", " and it should be image/png\n");
        m("- ستيكر ", "- sticker ");
        m(" بيتقرأ كـ ", " reads as ");
        m(" ومفروض image/webp\n", " and it should be image/webp\n");
        m(" مش مقروء للتطبيقات التانية (", " is not readable by other apps (");
        m(" بايت)\n", " bytes)\n");
        m(" ستيكر · أكبر ستيكر ", " stickers · biggest sticker ");
        m(" كيلو · صورة الباك ", " KB · pack cover ");
        m("الإعدادات", "Settings");
        m("الشكل", "Appearance");
        m("الثيم", "Theme");
        m("ألوان الموبايل (Material You)", "Phone colours (Material You)");
        m("شغّال", "On");
        m("مطفي", "Off");
        m("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "Phone colours (Material You) need Android 12 or newer.");
        m("تقني", "Technical");
        m("قصّ الخلفية", "Background cut");
        m("مطفي — الصورة زي ما هي", "Off — the picture as it is");
        m("خفيف — بيشيل الخلفية السادة", "Light — removes a flat background");
        m("قوي — بيشيل خلفيات أغمق", "Strong — removes darker backgrounds");
        m("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "Pack cover is 96x96 — the size WhatsApp asks for, and it does not change.");
        m("جودة الملصق", "Sticker quality");
        m("أعلى جودة — تحت ١٠٠ كيلو", "Highest quality — under 100 KB");
        m("متوازن — أصغر شوية", "Balanced — a bit smaller");
        m("أصغر حجم — للصور الكتير", "Smallest — for many pictures");
        m("إطار أبيض حوالين الملصق", "White outline around the sticker");
        m("إيموجي الملصق الجديد", "Emoji for a new sticker");
        m("يدوي — 🙂 وبعدها تغيّره بنفسك", "Manual — 🙂 and you change it yourself");
        m("عشوائي — كل صورة بإيموجي مختلف", "Random — a different emoji each time");
        m("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "None — Telegram only, WhatsApp requires an emoji");
        m("الحزمة", "The pack");
        m("امسح كل الصور", "Clear all pictures");
        m("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "This clears every picture in the pack from the app. Sure?");
        m("عن التطبيق", "About");
        m("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — one sticker pack for WhatsApp, Telegram and Signal.");
        m("افتح الإعدادات", "Open settings");
        m("جرّب تاني", "Try again");
        m("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "Pictures stay on your phone. The pack is read straight from the app, ");
        m("ومفيش سيرفر ولا حساب.", "and there is no server and no account.");
        m("فاتح", "Light");
        m("غامق", "Dark");
        m("زي النظام", "Like the system");
        m("قوي", "Strong");
        m("خفيف", "Light");
        m("أعلى جودة", "Highest quality");
        m("متوازن", "Balanced");
        m("أصغر حجم", "Smallest");
        m("عشوائي", "Random");
        m("بدون", "None");
        m("يدوي", "Manual");
        m("حزمة سيجنال — بالتة\n", "Signal pack — Paletta\n");
        m("الاسم: ", "Name: ");
        m("الصاحب: ", "Author: ");
        m("عدد الملصقات: ", "Sticker count: ");
        m("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "The steps (once, from a computer):\n");
        m("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Download Signal Desktop from signal.org/download and run it.\n");
        m("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Link it to your phone: on your phone Signal ← Settings ← Linked devices ← ");
        m("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Link new device, and scan the code on the screen.\n");
        m("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) In Signal Desktop: File ← Create/Upload Sticker Pack. A browser page opens.\n");
        m("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Drag every file from the stickers folder onto the page at once.\n");
        m("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Pick an emoji for each sticker (emoji.txt holds the one you chose for each).\n");
        m("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Type the name and author above, then Upload.\n");
        m("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) After uploading you get the pack link. Open it on your phone and the pack installs there.\n\n");
        m("ملاحظات:\n", "Notes:\n");
        m("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- Signal accepts WebP or PNG, 512x512, each file under 300 KB. ");
        m("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "The files in the folder are made to exactly that size.\n");
        m("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- The pack is not tied to an account, but once uploaded it cannot be edited or deleted. ");
        m("راجعها قبل الرفع.\n", "Check it before uploading.\n");
        m("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Animated stickers in Signal have to be APNG, which this build does not support.\n");
        m("اختار شكل التطبيق. بيتغير على طول.", "Choose the app's look. It changes at once.");
        m("فاتح — ورق وحبر", "Light — paper and ink");
        m("غامق — ليل", "Dark — night");
        m("زي النظام — بيمشي مع تليفونك", "Like the system — follows your phone");
        m("أضِف", "Add");
        m("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Takes your wallpaper colours instead of paper and ink.");
        m("اختار اللغة", "Choose the language");
        m("اللغة", "Language");
        m("لغة التطبيق", "App language");
        m("قريبًا", "soon");
        m("الترجمة للغة دي لسه. هتيجي في تحديث.", "This language is not translated yet. It comes in an update.");
        m("بالتة بتتكلم عربي. تحب تغيّر اللغة؟", "Balatta speaks Arabic. Want another language?");
    }

    /**
     * The language list, in سُكات's order, each name in its own script. A language
     * that has no translation yet says so instead of pretending.
     */
    static void pick(final android.app.Activity activity, final boolean required) {
        final android.app.Dialog[] holder = new android.app.Dialog[1];
        android.widget.LinearLayout column = new android.widget.LinearLayout(activity);
        column.setOrientation(android.widget.LinearLayout.VERTICAL);
        for (int i = 0; i < CODES.length; i++) {
            final String code = CODES[i];
            final boolean active = READY[i];
            android.widget.TextView row = new android.widget.TextView(activity);
            row.setText(active ? NAMES[i] : NAMES[i] + "   ·   " + t("قريبًا"));
            row.setTextSize(16);
            row.setTypeface(Ui.label());
            row.setTextColor(active ? Ui.theme.ink : Ui.theme.muted);
            row.setPadding(Ui.dp(activity, 16), Ui.dp(activity, 14),
                    Ui.dp(activity, 16), Ui.dp(activity, 14));
            row.setBackground(code.equals(code(activity))
                    ? Ui.matteOutline(Ui.theme.field, Ui.theme.accent, Ui.dp(activity, 16),
                    Math.max(2, Ui.dp(activity, 1.5f)))
                    : Ui.matte(Ui.theme.field, Ui.dp(activity, 16)));
            android.widget.LinearLayout.LayoutParams params =
                    new android.widget.LinearLayout.LayoutParams(
                            android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                            android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
            params.bottomMargin = Ui.dp(activity, 8);
            row.setLayoutParams(params);
            row.setClickable(true);
            row.setOnClickListener(new android.view.View.OnClickListener() {
                @Override
                public void onClick(android.view.View v) {
                    if (!active) {
                        return;
                    }
                    set(activity, code);
                    if (holder[0] != null) {
                        holder[0].dismiss();
                    }
                    activity.recreate();
                }
            });
            column.addView(row);
        }
        Dialogs.Builder builder = Dialogs.build(activity)
                .title(t("اختار اللغة"))
                .content(column)
                .scroll();
        if (!required) {
            builder.negative(t("إلغاء"), null);
        }
        holder[0] = builder.show();
        if (required) {
            holder[0].setCancelable(false);
            holder[0].setCanceledOnTouchOutside(false);
        }
    }

    /** The app's own Arabic text, in the language the person chose. */
    static {
        // Appearance screen, painted icons and glass, December 2026.
        m("المظهر", "Appearance");
        m("وضع المظهر", "Appearance mode");
        m("أزرار زجاجية فوق الخلفية", "Glass buttons over the background");
        m("ألوان ديناميكية", "Dynamic colors");
        m("بتاخد ألوان من نظام تليفونك", "Use colors from your phone's system");
        m("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "Dynamic colors need Android 12 or newer.");
        m("الخلفية", "Background");
        m("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "Shows behind the glass buttons. The painting is the default, or pick a photo from your phone.");
        m("صورة من تليفونك", "Photo from your phone");
        m("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "I could not read that picture. Try another one.");
        m("ستايل الزجاج", "Glass style");
        m("قد إيه اللوحة بتبان من ورا الأزرار.",
                "How much of the painting shows through the buttons.");
        m("شفاف", "Clear");
        m("مجمّد", "Frosted");
        m("ملوّن", "Tinted");
        m("دخاني", "Smoky");
        m("الافتراضي", "Default");
        m("أيقونة التطبيق", "App icon");
        m("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "All painted in oils. Pick the one you like; the icon changes straight away.");
        m("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Icon changed. Look at your home screen.");
        m("مقدرتش أغير الأيقونة على التليفون ده.",
                "I could not change the icon on this phone.");
        m("اللوحة", "The painting");
        m("ليل", "Night");
        m("ذهبي", "Golden");
        m("عنّابي", "Oxblood");
        m("صورتك", "Your photo");
        m("شمس", "Sunflower");
        m("قطة", "Cat");
        m("زنبق", "Lily");
        m("الأساسية", "Main");
        m("من غير زجاج", "No glass");
        m("زجاج شفاف", "Clear glass");
        m("زجاج مجمّد", "Frosted glass");
        m("زجاج ملوّن", "Tinted glass");
        m("زجاج دخاني", "Smoky glass");
        m("زجاج افتراضي", "Default glass");
    }

    static String t(String arabic) {
        if (EN.equals(current)) {
            String english = ENGLISH.get(arabic);
            return english != null ? english : arabic;
        }
        String own = LangMore.get(current, arabic);
        if (own != null) {
            return own;
        }
        if (AR.equals(current)) {
            return arabic;
        }
        // A language that is still being filled in reads in English rather than Arabic.
        String english = ENGLISH.get(arabic);
        return english != null ? english : arabic;
    }
    static {
        m("أساسي", "Basic");
        m("الملصقات", "Stickers");
        m("عام", "General");
        m("من صورة... لملصق",
                "From a photo... to a sticker");
        m("أنشئ الحزمة",
                "Create the pack");
        m("شكل الإيموجي",
                "Emoji style");
        m("عادي",
                "Normal");
        m("قديم",
                "Old");
        m("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "This only changes how emoji look inside the app. What gets sent to WhatsApp, Telegram and Signal is the same character, and each app draws it its own way.");
    }
}
