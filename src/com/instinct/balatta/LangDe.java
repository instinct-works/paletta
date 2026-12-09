package com.instinct.balatta;

import java.util.HashMap;
import java.util.Map;

/**
 * German. Same keys as the Arabic original, so a missing line reads in English
 * rather than showing the wrong language.
 */
final class LangDe {

    private static final Map<String, String> DE = new HashMap<String, String>();

    private LangDe() {
    }

    static String get(String arabic) {
        return DE.get(arabic);
    }

    private static void de(String arabic, String german) {
        DE.put(arabic, german);
    }

    static {
        de("ظبّط الصورة",
                "Bild zuschneiden");
        de("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Zieh das Bild, um den Teil für den Sticker zu wählen, und zoom mit zwei Fingern.");
        de("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "Das Quadrat wird gesendet. Das Original bleibt auf deinem Handy.");
        de("زي الأصل",
                "Wie das Original");
        de("تم",
                "Fertig");
        de("بيحفظ…",
                "Speichern…");
        de("مقدرتش أحفظ. جرّب تاني.",
                "Konnte nicht speichern. Versuch es noch einmal.");
        de("تمام",
                "OK");
        de("إلغاء",
                "Abbrechen");
        de("بالتة",
                "Paletta");
        de("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "Ich brauche Zugriff auf die Fotos, um sie zu zeigen. Ohne die Erlaubnis komme ich nicht in die Galerie.");
        de("صور تليفونك",
                "Deine Fotos");
        de("صور",
                "Fotos");
        de("فيديو",
                "Video");
        de("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Tippe die Bilder an, die du willst. Was ein ✓ hat, ist schon im Pack.");
        de("أضف الصور",
                "Fotos hinzufügen");
        de("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "Keine Videos in der Galerie, oder ich komme nicht dran.");
        de("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "Keine Fotos in der Galerie, oder ich komme nicht dran.");
        de("أضف ",
                "");
        de(" صورة",
                " Fotos hinzufügen");
        de("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Fang mit Fotos an: tippe + und wähle die Bilder, die dir gefallen.");
        de("الحزمة جاهزة على تليفونك.",
                "Das Pack ist auf deinem Handy fertig.");
        de("١",
                "1");
        de("اختار صورك",
                "Wähle deine Fotos");
        de("٢",
                "2");
        de("اعمل حزمة واحدة",
                "Ein Pack daraus machen");
        de("اسم الحزمة",
                "Pack-Name");
        de("مثال: ستيكرز الشلة",
                "Zum Beispiel: Sticker der Crew");
        de("الاسم اللي يتكتب تحت الحزمة",
                "Der Name, der unter dem Pack steht");
        de("اسمك أو اسم الشلة",
                "Dein Name oder der der Crew");
        de("أنشئ حزمة الملصقات",
                "Sticker-Pack erstellen");
        de("٣",
                "3");
        de("شارك",
                "Teilen");
        de("واتساب",
                "WhatsApp");
        de("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "Das Pack wird direkt aus der App auf deinem Handy gelesen, ohne Upload.");
        de("أضِف على واتساب",
                "Zu WhatsApp hinzufügen");
        de("تيليجرام",
                "Telegram");
        de("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "Telegram legt das Pack in deinem Konto an, sobald du bestätigst.");
        de("أرسِل لتليجرام",
                "An Telegram senden");
        de("سيجنال",
                "Signal");
        de("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "Signal kennt keinen Upload vom Handy. Die App bereitet das Pack für den Computer vor.");
        de("جهّز حزمة سيجنال",
                "Signal-Pack vorbereiten");
        de("الخطوات وليه لازم كمبيوتر",
                "Die Schritte, und warum ein Computer nötig ist");
        de("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "Die Fotos bleiben auf deinem Handy. Wenn du sie selbst an Telegram schickst, kommen sie bei Telegram an, ");
        de("وغير كده مفيش سيرفر ومفيش حساب.",
                "ansonsten gibt es keinen Server und kein Konto.");
        de("أضف صور",
                "Fotos hinzufügen");
        de("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Sticker-Studio — WhatsApp · Telegram · Signal");
        de("مسح",
                "Leeren");
        de(" من ",
                " von ");
        de(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · tippe ein Bild an, um sein Emoji zu ändern, tippe auf ✕, um es zu entfernen");
        de("جاهز",
                "Fertig");
        de("محتاج ٣ صور",
                "Braucht 3 Fotos");
        de("محتاج صور",
                "Braucht Fotos");
        de("جاهز للتصدير",
                "Bereit zum Export");
        de("كمّل الحزمة",
                "Pack fertigstellen");
        de("مفيش حاجة تتمسح.",
                "Es gibt nichts zu leeren.");
        de("اتمسح كله. ابدأ من جديد.",
                "Alles geleert. Fang neu an.");
        de("أمسح كل الصور؟",
                "Alle Fotos löschen?");
        de("هتمسح ",
                "Das löscht ");
        de(" ملصق من الحزمة. الاسم زي ما هو.",
                " Sticker aus dem Pack. Der Name bleibt.");
        de("لا",
                "Nein");
        de("امسح",
                "Löschen");
        de("متسألنيش تاني",
                "Nicht mehr fragen");
        de("أشيل الصورة دي من الحزمة؟",
                "Dieses Foto aus dem Pack entfernen?");
        de("سيبها",
                "Behalten");
        de("شيلها",
                "Entfernen");
        de("اتشالت. الحزمة اتحدّثت.",
                "Entfernt. Das Pack ist aktualisiert.");
        de("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "Alle 30 sind belegt. Entferne eines, bevor du hinzufügst.");
        de("مش قادر أفتح الاستوديو.",
                "Ich komme nicht in die Galerie.");
        de("الصورة اتظبطت.",
                "Zuschnitt gespeichert.");
        de("تمت الإضافة",
                "Hinzugefügt");
        de("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Zu WhatsApp hinzugefügt. Öffne WhatsApp und wähle es bei den Stickern.");
        de("واتساب رفض",
                "WhatsApp hat abgelehnt");
        de("واتساب رفض الحزمة",
                "WhatsApp hat das Pack abgelehnt");
        de("\n\nالفحص من جوه التطبيق:\n",
                "\n\nIn der App geprüft:\n");
        de("واتساب رفض الحزمة.",
                "WhatsApp hat das Pack abgelehnt.");
        de("اتلغت",
                "Abgebrochen");
        de("الإضافة اتلغت، والحزمة زي ما هي.",
                "Abgebrochen, und das Pack bleibt unverändert.");
        de("بجهز الصور…",
                "Bilder werden vorbereitet…");
        de("تم إنشاء ٠ من ",
                "Erstellt: 0 von ");
        de(" ملصق",
                " Stickern");
        de("تم إنشاء ",
                "Erstellt: ");
        de("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Diese Fotos sind schon im Pack und werden nicht wiederholt.");
        de("مقدرتش أضيف الصور. جرب صور تانية.",
                "Ich konnte die Fotos nicht hinzufügen. Versuch andere.");
        de("اتضاف ",
                "Hinzugefügt: ");
        de("، واتخطى ",
                ", übersprungen: ");
        de(" مكرر.",
                " Duplikate.");
        de(" ملصق.",
                " Sticker.");
        de("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "Video wird vorbereitet… (das kann ein paar Sekunden dauern)");
        de("بسحب الفريمات وأعمل WebP متحرك",
                "Frames werden geholt, animiertes WebP entsteht");
        de("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Animiertes Video hinzugefügt. Das Pack ist jetzt animiert, und das geht nur bei WhatsApp.");
        de("الفيديو ده موجود في الحزمة أصلاً.",
                "Dieses Video ist schon im Pack.");
        de("مقدرتش أطلع الستيكر من الفيديو ده.",
                "Aus diesem Video konnte ich keinen Sticker machen.");
        de("مشكلة في النسخة",
                "Ein Fehler in dieser Version");
        de("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "Der Video-Encoder fehlt in der Version auf deinem Handy, also wird kein Video ");
        de("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "umgewandelt. Das ist ein Fehler im Build, nicht im Video, und er wird in der nächsten Version behoben.");
        de("مقدرتش أقرأ الفيديو",
                "Ich konnte das Video nicht lesen");
        de("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "Die App kann dieses Video nicht öffnen. Versuch eines aus der Galerie des Handys, ");
        de("مش من تطبيق تاني.",
                "nicht aus einer anderen App.");
        de("الفيديو تقيل على واتساب",
                "Das Video ist zu groß für WhatsApp");
        de("أصغر نسخة طلعت ",
                "Die kleinste Version war ");
        de(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB groß, und WhatsApp erlaubt 500 KB für einen animierten Sticker. ");
        de("جرّب فيديو أقصر أو حركة أهدى.",
                "Versuch ein kürzeres Video oder ruhigere Bewegung.");
        de("الفيديو مش نافع",
                "Das Video taugt nicht");
        de("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Beim Umwandeln ist etwas schiefgegangen. Versuch ein anderes Video, und wenn es wieder passiert, schick mir das Video selbst.");
        de("الحزمة فيها صور ثابتة",
                "Das Pack enthält stehende Bilder");
        de("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "WhatsApp verlangt, dass ein Pack ganz animiert oder ganz stehend ist. ");
        de("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "Soll ich die stehenden Bilder löschen und ein animiertes Pack anfangen?");
        de("امسح وابدأ",
                "Löschen und anfangen");
        de("الحزمة اتفضت. أضف فيديوهات.",
                "Das Pack ist leer. Füge Videos hinzu.");
        de("محتاج صور الأول.",
                "Du brauchst zuerst Fotos.");
        de("الحزمة جاهزة: ",
                "Das Pack ist fertig: ");
        de("الحزمة فيها حاجة ناقصة",
                "Im Pack fehlt etwas");
        de("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Behebe die Punkte oben und versuch es dann noch einmal.");
        de("محتاج ٣ صور على الأقل قبل الإرسال.",
                "Du brauchst mindestens 3 Fotos, bevor du sendest.");
        de("مفيش واتساب على الجهاز.",
                "Auf diesem Handy ist kein WhatsApp.");
        de("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "WhatsApp fragt: Pack hinzufügen? · ");
        de("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "WhatsApp hat das Öffnen abgelehnt. Versuch es nach einem WhatsApp-Update noch einmal.");
        de("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "Ein animiertes Pack geht nur bei WhatsApp. Telegram will WebM-Video, kein animiertes WebP.");
        de("مفيش تليجرام على الجهاز.",
                "Auf diesem Handy ist kein Telegram.");
        de("تم الفتح",
                "Geöffnet");
        de("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "Telegram sollte den Pack-Bildschirm öffnen. Wenn nichts kommt, nimm den manuellen Weg.");
        de("تعذّر الفتح",
                "Öffnen fehlgeschlagen");
        de("تليجرام مقبلش الطلب ده.",
                "Telegram hat diese Anfrage nicht angenommen.");
        de("تيليجرام — الطريقة اليدوية",
                "Telegram — der manuelle Weg");
        de("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "Dieser Weg klappt immer, weil er in Telegram selbst passiert:\n\n");
        de("١) اضغط \"",
                "1) Tippe auf \"");
        de("٢) ابعت /newpack واكتب اسم الحزمة.\n",
                "2) Schick /newpack und tippe den Pack-Namen.\n");
        de("٣) ارجع هنا واضغط \"",
                "3) Komm hierher zurück und tippe auf \"");
        de("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", wähle Telegram ← @Stickers und schick alle Fotos.\n");
        de("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) Schick zum Schluss /publish, wähle ein Emoji, und das Pack gehört dir.");
        de("افتح @Stickers",
                "@Stickers öffnen");
        de("مش لاقي تيليجرام يفتح الرابط.",
                "Ich finde kein Telegram, das den Link öffnet.");
        de("إغلاق",
                "Schließen");
        de("شارك الصور",
                "Fotos teilen");
        de("مفيش صور تتبعت.",
                "Es gibt keine Fotos zum Senden.");
        de("ابعت الصور لـ",
                "Schick die Fotos an");
        de("اختار تيليجرام، وبعدها @Stickers.",
                "Wähle Telegram, dann @Stickers.");
        de("مفيش تطبيق يقدر يستقبل الصور.",
                "Keine App kann die Fotos empfangen.");
        de("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "Das Emoji ist, wonach Leute in WhatsApp suchen. Wähle eines:");
        de("الإيموجي اتغير.",
                "Emoji geändert.");
        de("صورة ",
                "Bild ");
        de("شيل الصورة",
                "Foto entfernen");
        de("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "Signal will animierte Sticker als APNG, und das geht hier noch nicht. Mach ihn aus Fotos.");
        de("بيجهّز…",
                "Wird vorbereitet…");
        de("بجهّز حزمة سيجنال…",
                "Signal-Pack wird vorbereitet…");
        de("تعذّر",
                "Fehlgeschlagen");
        de("مقدرتش أجهز الملف.",
                "Ich konnte die Datei nicht vorbereiten.");
        de("مقدرتش أجهز الملف: ",
                "Ich konnte die Datei nicht vorbereiten: ");
        de("تم التجهيز",
                "Fertig");
        de("الملف جاهز: ",
                "Die Datei ist fertig: ");
        de(" كيلو.",
                " KB.");
        de("حزمة سيجنال جاهزة",
                "Signal-Pack ist fertig");
        de("الملف فيه:\n",
                "Die Datei enthält:\n");
        de("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· jeden Sticker einzeln, 512x512 und unter 300 KB\n");
        de("· صورة غلاف\n",
                "· ein Titelbild\n");
        de("· ملف الإيموجي اللي اخترته لكل ملصق\n",
                "· die Emoji-Datei mit deiner Wahl für jeden Sticker\n");
        de("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· eine STEPS.txt mit den Schritten, dem Namen und dem Autor\n\n");
        de("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Schick die Datei an einen Computer (Drive, oder WhatsApp an dich selbst), dann: ");
        de("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← zieh die Dateien aus ");
        de("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "dem Ordner stickers hinein ← wähle das Emoji ← tippe den Namen ← Upload.\n\n");
        de("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "Nach dem Hochladen bekommst du einen Link; öffne ihn auf deinem Handy und das Pack wird installiert.");
        de("شارك الملف",
                "Datei teilen");
        de("حزمة سيجنال — بالتة",
                "Signal-Pack — Paletta");
        de("ابعت الملف لـ",
                "Schick die Datei an");
        de("اختار درايف أو واتساب لنفسك.",
                "Wähle Drive, oder WhatsApp an dich selbst.");
        de("مفيش تطبيق يقدر يبعت الملف.",
                "Keine App kann die Datei senden.");
        de("سيجنال — ليه كمبيوتر؟",
                "Signal — warum ein Computer?");
        de("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "Signal selbst sagt: das Pack entsteht im Signal Sticker Pack Creator, ");
        de("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "den Signal Desktop öffnet, und der Desktop muss zuerst mit deinem Handy verbunden sein. ");
        de("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "Einen Upload von Android gibt es nicht, und Wege, die ihn vortäuschen, melden sich mit deinem Konto und deiner Nummer an, und das ist nicht ");
        de("حاجة أعملها في حسابك.\n\n",
                "etwas, das ich in deinem Konto mache.\n\n");
        de("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "Die App macht also, was vom Handy aus geht: sie bereitet das ganze Pack in Signals ");
        de("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "Größe vor (512x512, jede Datei unter 300 KB, ein Titelbild und ein Emoji für jeden Sticker). ");
        de("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "Der Rest ist eine Sitzung am Computer: den Desktop mit einem QR-Code vom Handy verbinden, ");
        de("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, die Dateien hineinziehen, das Emoji wählen, ");
        de("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "den Namen tippen, Upload. Danach ist das Pack auf deinem Handy und der Computer wird nicht mehr gebraucht.\n\n");
        de("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "Zu beachten: ein hochgeladenes Pack lässt sich weder ändern noch löschen.");
        de("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "Signal ist nicht wie die anderen: das Pack entsteht auf ihren Servern, also müsste die App ");
        de("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "sich mit deinem Signal verbinden wie Signal Desktop — ein QR-Scan von einem anderen ");
        de("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "Bildschirm, und danach die Verbindung trennen.\n\nDas gibt es in dieser Version noch nicht. WhatsApp und Telegram laufen ");
        de("من غير أي ربط.",
                "ganz ohne Verbindung.");
        de("- عدد الستيكرز ",
                "- Sticker-Anzahl ");
        de(" ولازم بين ٣ و٣٠\n",
                "  und sie muss zwischen 3 und 30 liegen\n");
        de("- اسم الباك فاضي\n",
                "- der Pack-Name ist leer\n");
        de("- اسم الباك أطول من ١٢٨ حرف\n",
                "- der Pack-Name ist länger als 128 Zeichen\n");
        de("- اسم صاحب الباك فاضي\n",
                "- der Autor ist leer\n");
        de("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- der Autor ist länger als 128 Zeichen\n");
        de("- معرّف الباك فيه حروف مرفوضة\n",
                "- die Pack-ID enthält Zeichen, die WhatsApp ablehnt\n");
        de("- صورة الباك (tray) مش موجودة\n",
                "- das Pack-Cover (tray) fehlt\n");
        de("- صورة الباك أكبر من ٥٠ كيلو (",
                "- das Pack-Cover ist über 50 KB (");
        de(" كيلو)\n",
                " KB)\n");
        de("- صورة الباك مقاسها ",
                "- das Pack-Cover misst ");
        de(" ولازم بين ٢٤ و٥١٢\n",
                "  und muss zwischen 24 und 512 liegen\n");
        de("ستيكر ",
                "Sticker ");
        de(" مش موجود\n",
                "  fehlt\n");
        de(" أكبر من ",
                "  ist über ");
        de(" كيلو (",
                " KB (");
        de(" مش WebP سليم\n",
                "  ist kein gültiges WebP\n");
        de(" مقاسه ",
                "  misst ");
        de(" ولازم ٥١٢×٥١٢\n",
                "  und muss 512x512 sein\n");
        de(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                "  hat kein Emoji, und WhatsApp braucht eines pro Sticker\n");
        de("- صورة الباك بتتقرأ من التطبيق التاني كـ ",
                "- das Pack-Cover liest sich für andere Apps als ");
        de(" ومفروض image/png\n",
                "  und sollte image/png sein\n");
        de("- ستيكر ",
                "- Sticker ");
        de(" بيتقرأ كـ ",
                "  liest sich als ");
        de(" ومفروض image/webp\n",
                "  und sollte image/webp sein\n");
        de(" مش مقروء للتطبيقات التانية (",
                "  ist für andere Apps nicht lesbar (");
        de(" بايت)\n",
                " Bytes)\n");
        de(" ستيكر · أكبر ستيكر ",
                " Sticker · größter Sticker ");
        de(" كيلو · صورة الباك ",
                " KB · Pack-Cover ");
        de("الإعدادات",
                "Einstellungen");
        de("الشكل",
                "Aussehen");
        de("الثيم",
                "Design");
        de("ألوان الموبايل (Material You)",
                "Handy-Farben (Material You)");
        de("شغّال",
                "An");
        de("مطفي",
                "Aus");
        de("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "Handy-Farben (Material You) brauchen Android 12 oder neuer.");
        de("تقني",
                "Technisch");
        de("قصّ الخلفية",
                "Hintergrund entfernen");
        de("مطفي — الصورة زي ما هي",
                "Aus — das Bild bleibt, wie es ist");
        de("خفيف — بيشيل الخلفية السادة",
                "Leicht — entfernt einen einfarbigen Hintergrund");
        de("قوي — بيشيل خلفيات أغمق",
                "Stark — entfernt auch dunklere Hintergründe");
        de("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "Das Pack-Cover ist 96x96 — die Größe, die WhatsApp verlangt, und sie ändert sich nicht.");
        de("جودة الملصق",
                "Sticker-Qualität");
        de("أعلى جودة — تحت ١٠٠ كيلو",
                "Höchste Qualität — unter 100 KB");
        de("متوازن — أصغر شوية",
                "Ausgewogen — etwas kleiner");
        de("أصغر حجم — للصور الكتير",
                "Kleinste Datei — für viele Fotos");
        de("إطار أبيض حوالين الملصق",
                "Weißer Rand um den Sticker");
        de("إيموجي الملصق الجديد",
                "Emoji für einen neuen Sticker");
        de("يدوي — 🙂 وبعدها تغيّره بنفسك",
                "Manuell — 🙂 und du änderst es selbst");
        de("عشوائي — كل صورة بإيموجي مختلف",
                "Zufällig — jedes Mal ein anderes Emoji");
        de("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "Keins — nur Telegram, WhatsApp verlangt ein Emoji");
        de("الحزمة",
                "Das Pack");
        de("امسح كل الصور",
                "Alle Fotos löschen");
        de("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "Das löscht alle Fotos des Packs aus der App. Sicher?");
        de("عن التطبيق",
                "Über die App");
        de("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — ein Sticker-Pack für WhatsApp, Telegram und Signal.");
        de("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "Die Fotos bleiben auf deinem Handy. Das Pack wird direkt aus der App gelesen, ");
        de("ومفيش سيرفر ولا حساب.",
                "und es gibt keinen Server und kein Konto.");
        de("فاتح",
                "Hell");
        de("غامق",
                "Dunkel");
        de("زي النظام",
                "Wie das System");
        de("قوي",
                "Stark");
        de("خفيف",
                "Leicht");
        de("أعلى جودة",
                "Höchste Qualität");
        de("متوازن",
                "Ausgewogen");
        de("أصغر حجم",
                "Kleinste Datei");
        de("عشوائي",
                "Zufällig");
        de("بدون",
                "Keins");
        de("يدوي",
                "Manuell");
        de("حزمة سيجنال — بالتة\n",
                "Signal-Pack — Paletta\n");
        de("الاسم: ",
                "Name: ");
        de("الصاحب: ",
                "Autor: ");
        de("عدد الملصقات: ",
                "Sticker-Anzahl: ");
        de("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "Die Schritte (einmal, an einem Computer):\n");
        de("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Lade Signal Desktop von signal.org/download und starte es.\n");
        de("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Verbinde es mit deinem Handy: auf dem Handy Signal ← Einstellungen ← Verknüpfte Geräte ← ");
        de("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Neues Gerät verknüpfen, und scanne den Code auf dem Bildschirm.\n");
        de("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) In Signal Desktop: File ← Create/Upload Sticker Pack. Es öffnet sich eine Seite im Browser.\n");
        de("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Zieh alle Dateien aus dem Ordner stickers auf einmal auf die Seite.\n");
        de("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Wähle ein Emoji für jeden Sticker (die Datei emoji.txt enthält deine Wahl für jeden).\n");
        de("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Tippe den Namen und den Autor von oben ein, dann Upload.\n");
        de("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) Nach dem Hochladen bekommst du den Link zum Pack. Öffne ihn auf deinem Handy, dort wird das Pack installiert.\n\n");
        de("ملاحظات:\n",
                "Hinweise:\n");
        de("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- Signal nimmt WebP oder PNG, 512x512, jede Datei unter 300 KB. ");
        de("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "Die Dateien im Ordner haben genau diese Größe.\n");
        de("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- Das Pack hängt an keinem Konto, lässt sich aber nach dem Hochladen nicht mehr ändern oder löschen. ");
        de("راجعها قبل الرفع.\n",
                "Prüf es vor dem Hochladen.\n");
        de("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Animierte Sticker bei Signal müssen APNG sein, und das kann diese Version nicht.\n");
        de("اختار شكل التطبيق. بيتغير على طول.",
                "Wähle das Aussehen der App. Es ändert sich sofort.");
        de("فاتح — ورق وحبر",
                "Hell — Papier und Tinte");
        de("غامق — ليل",
                "Dunkel — Nacht");
        de("زي النظام — بيمشي مع تليفونك",
                "Wie das System — folgt deinem Handy");
        de("أضِف",
                "Hinzufügen");
        de("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Nimmt die Farben deines Hintergrunds statt Papier und Tinte.");
        de("اختار اللغة",
                "Sprache wählen");
        de("اللغة",
                "Sprache");
        de("لغة التطبيق",
                "App-Sprache");
        de("قريبًا",
                "bald");
        de("الترجمة للغة دي لسه. هتيجي في تحديث.",
                "Diese Sprache ist noch nicht übersetzt. Sie kommt in einem Update.");
        de("بالتة بتتكلم عربي. تحب تغيّر اللغة؟",
                "Paletta spricht Arabisch. Möchtest du eine andere Sprache?");
        de("افتح الإعدادات",
                "Einstellungen öffnen");
        de("جرّب تاني",
                "Nochmal versuchen");
    }

    static {
        // Appearance screen and painted icons, December 2026.
        de("المظهر",
                "Aussehen");
        de("وضع المظهر",
                "Erscheinungsbild");
        de("أزرار زجاجية فوق الخلفية",
                "Glasknöpfe über dem Hintergrund");
        de("ألوان ديناميكية",
                "Dynamische Farben");
        de("بتاخد ألوان من نظام تليفونك",
                "Nimmt die Farben deines Systems");
        de("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "Dynamische Farben brauchen Android 12 oder neuer.");
        de("الخلفية",
                "Hintergrund");
        de("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "Zeigt sich hinter den Glasknöpfen. Das Gemälde ist die Vorgabe, oder wähle ein Foto von deinem Handy.");
        de("صورة من تليفونك",
                "Foto von deinem Handy");
        de("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "Ich konnte das Bild nicht lesen. Versuch ein anderes.");
        de("ستايل الزجاج",
                "Glasstil");
        de("قد إيه اللوحة بتبان من ورا الأزرار.",
                "Wie viel vom Gemälde hinter den Knöpfen durchscheint.");
        de("شفاف",
                "Klar");
        de("مجمّد",
                "Mattert");
        de("ملوّن",
                "Getönt");
        de("دخاني",
                "Rauchig");
        de("الافتراضي",
                "Standard");
        de("أيقونة التطبيق",
                "App-Symbol");
        de("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "Alle in Öl gemalt. Wähle das, das dir gefällt; das Symbol ändert sich sofort.");
        de("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Symbol geändert. Schau auf deinen Startbildschirm.");
        de("مقدرتش أغير الأيقونة على التليفون ده.",
                "Ich konnte das Symbol auf diesem Handy nicht ändern.");
        de("اللوحة",
                "Das Gemälde");
        de("ليل",
                "Nacht");
        de("ذهبي",
                "Golden");
        de("عنّابي",
                "Blutrot");
        de("صورتك",
                "Dein Foto");
        de("شمس",
                "Sonnenblume");
        de("قطة",
                "Katze");
        de("زنبق",
                "Lilie");
        de("الأساسية",
                "Hauptsymbol");
        de("من غير زجاج",
                "Ohne Glas");
        de("زجاج شفاف",
                "Klares Glas");
        de("زجاج مجمّد",
                "Mattertes Glas");
        de("زجاج ملوّن",
                "Getöntes Glas");
        de("زجاج دخاني",
                "Rauchiges Glas");
        de("زجاج افتراضي",
                "Standardglas");
    }
    static {
        de("أساسي",
                "Grundlagen");
        de("الملصقات",
                "Sticker");
        de("عام",
                "Allgemein");
        de("من صورة... لملصق",
                "Vom Foto... zum Sticker");
        de("أنشئ الحزمة",
                "Paket erstellen");
        de("شكل الإيموجي",
                "Emoji-Stil");
        de("عادي",
                "Normal");
        de("قديم",
                "Alt");
        de("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "Das ändert nur, wie Emoji in der App aussehen. An WhatsApp, Telegram und Signal geht dasselbe Zeichen, und jede App zeichnet es auf ihre Art.");
    }
}
