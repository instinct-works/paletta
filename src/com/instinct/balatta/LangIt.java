package com.instinct.balatta;

import java.util.HashMap;
import java.util.Map;

/**
 * Italian. Same keys as the Arabic original, so a missing line reads in English
 * rather than showing the wrong language.
 */
final class LangIt {

    private static final Map<String, String> IT = new HashMap<String, String>();

    private LangIt() {
    }

    static String get(String arabic) {
        return IT.get(arabic);
    }

    private static void it(String arabic, String italian) {
        IT.put(arabic, italian);
    }

    static {
        it("ظبّط الصورة",
                "Inquadra la foto");
        it("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Trascina la foto per scegliere la parte che diventa lo sticker, e pizzica per ingrandire.");
        it("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "Il quadrato è quello che viene inviato. L'originale resta sul tuo telefono.");
        it("زي الأصل",
                "Come l'originale");
        it("تم",
                "Fatto");
        it("بيحفظ…",
                "Salvataggio…");
        it("مقدرتش أحفظ. جرّب تاني.",
                "Non sono riuscito a salvare. Riprova.");
        it("تمام",
                "OK");
        it("إلغاء",
                "Annulla");
        it("بالتة",
                "Paletta");
        it("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "Mi serve l'accesso alle foto per mostrarle. Senza il permesso non posso leggere la galleria.");
        it("صور تليفونك",
                "Le tue foto");
        it("صور",
                "Foto");
        it("فيديو",
                "Video");
        it("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Tocca le foto che vuoi. Quelle con ✓ sono già nel pack.");
        it("أضف الصور",
                "Aggiungi foto");
        it("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "Nessun video nella galleria, o non riesco ad arrivarci.");
        it("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "Nessuna foto nella galleria, o non riesco ad arrivarci.");
        it("أضف ",
                "Aggiungi ");
        it(" صورة",
                " foto");
        it("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Inizia dalle foto: tocca + e scegli quelle che ti piacciono.");
        it("الحزمة جاهزة على تليفونك.",
                "Il pack è pronto sul tuo telefono.");
        it("١",
                "1");
        it("اختار صورك",
                "Scegli le foto");
        it("٢",
                "2");
        it("اعمل حزمة واحدة",
                "Fai un solo pack");
        it("اسم الحزمة",
                "Nome del pack");
        it("مثال: ستيكرز الشلة",
                "Per esempio: sticker del gruppo");
        it("الاسم اللي يتكتب تحت الحزمة",
                "Il nome che si vede sotto il pack");
        it("اسمك أو اسم الشلة",
                "Il tuo nome o quello del gruppo");
        it("أنشئ حزمة الملصقات",
                "Crea il pack di sticker");
        it("٣",
                "3");
        it("شارك",
                "Condividi");
        it("واتساب",
                "WhatsApp");
        it("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "Il pack viene letto dall'app sul tuo telefono, senza caricarlo.");
        it("أضِف على واتساب",
                "Aggiungi a WhatsApp");
        it("تيليجرام",
                "Telegram");
        it("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "Telegram crea il pack nel tuo account quando confermi.");
        it("أرسِل لتليجرام",
                "Invia a Telegram");
        it("سيجنال",
                "Signal");
        it("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "Signal non ha il caricamento dal telefono. L'app prepara il pack per il computer.");
        it("جهّز حزمة سيجنال",
                "Prepara il pack di Signal");
        it("الخطوات وليه لازم كمبيوتر",
                "I passaggi, e perché serve un computer");
        it("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "Le foto restano sul tuo telefono. Quando le mandi tu a Telegram arrivano a Telegram, ");
        it("وغير كده مفيش سيرفر ومفيش حساب.",
                "e per il resto non c'è nessun server e nessun account.");
        it("أضف صور",
                "Aggiungi foto");
        it("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Studio di sticker — WhatsApp · Telegram · Signal");
        it("مسح",
                "Svuota");
        it(" من ",
                " di ");
        it(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · tocca una foto per cambiare emoji, tocca ✕ per toglierla");
        it("جاهز",
                "Pronto");
        it("محتاج ٣ صور",
                "Servono 3 foto");
        it("محتاج صور",
                "Servono foto");
        it("جاهز للتصدير",
                "Pronto per l'esportazione");
        it("كمّل الحزمة",
                "Completa il pack");
        it("مفيش حاجة تتمسح.",
                "Non c'è niente da svuotare.");
        it("اتمسح كله. ابدأ من جديد.",
                "Svuotato tutto. Ricomincia.");
        it("أمسح كل الصور؟",
                "Cancellare tutte le foto?");
        it("هتمسح ",
                "Questo cancella ");
        it(" ملصق من الحزمة. الاسم زي ما هو.",
                " sticker dal pack. Il nome resta.");
        it("لا",
                "No");
        it("امسح",
                "Cancella");
        it("متسألنيش تاني",
                "Non chiedermelo più");
        it("أشيل الصورة دي من الحزمة؟",
                "Togliere questa foto dal pack?");
        it("سيبها",
                "Lasciala");
        it("شيلها",
                "Toglila");
        it("اتشالت. الحزمة اتحدّثت.",
                "Tolta. Il pack è aggiornato.");
        it("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "Tutti e 30 sono occupati. Togline uno prima di aggiungere.");
        it("مش قادر أفتح الاستوديو.",
                "Non riesco ad aprire la galleria.");
        it("الصورة اتظبطت.",
                "Inquadratura salvata.");
        it("تمت الإضافة",
                "Aggiunto");
        it("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Aggiunto a WhatsApp. Apri WhatsApp e scegliilo tra gli sticker.");
        it("واتساب رفض",
                "WhatsApp ha rifiutato");
        it("واتساب رفض الحزمة",
                "WhatsApp ha rifiutato il pack");
        it("\n\nالفحص من جوه التطبيق:\n",
                "\n\nControllato dentro l'app:\n");
        it("واتساب رفض الحزمة.",
                "WhatsApp ha rifiutato il pack.");
        it("اتلغت",
                "Annullato");
        it("الإضافة اتلغت، والحزمة زي ما هي.",
                "Annullato, e il pack resta com'è.");
        it("بجهز الصور…",
                "Preparo le foto…");
        it("تم إنشاء ٠ من ",
                "Fatti 0 di ");
        it(" ملصق",
                " sticker");
        it("تم إنشاء ",
                "Fatti ");
        it("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Quelle foto sono già nel pack, non si ripetono.");
        it("مقدرتش أضيف الصور. جرب صور تانية.",
                "Non sono riuscito ad aggiungere le foto. Provane altre.");
        it("اتضاف ",
                "Aggiunti: ");
        it("، واتخطى ",
                ", saltati: ");
        it(" مكرر.",
                " duplicati.");
        it(" ملصق.",
                " sticker.");
        it("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "Preparo il video… (può volerci qualche secondo)");
        it("بسحب الفريمات وأعمل WebP متحرك",
                "Estraggo i fotogrammi in un WebP animato");
        it("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Video animato aggiunto. Il pack ora è animato, e vale solo su WhatsApp.");
        it("الفيديو ده موجود في الحزمة أصلاً.",
                "Quel video è già nel pack.");
        it("مقدرتش أطلع الستيكر من الفيديو ده.",
                "Non sono riuscito a fare uno sticker con quel video.");
        it("مشكلة في النسخة",
                "Un problema in questa versione");
        it("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "Il codificatore video non c'è nella versione sul tuo telefono, quindi nessun video ");
        it("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "verrà convertito. È un difetto della build, non del video, e si sistema nella prossima versione.");
        it("مقدرتش أقرأ الفيديو",
                "Non sono riuscito a leggere il video");
        it("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "L'app non riesce ad aprire questo video. Provane uno dalla galleria del telefono, ");
        it("مش من تطبيق تاني.",
                "non da un'altra app.");
        it("الفيديو تقيل على واتساب",
                "Il video è troppo pesante per WhatsApp");
        it("أصغر نسخة طلعت ",
                "La versione più piccola è uscita a ");
        it(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB, e WhatsApp lascia 500 KB per uno sticker animato. ");
        it("جرّب فيديو أقصر أو حركة أهدى.",
                "Prova un video più corto o con meno movimento.");
        it("الفيديو مش نافع",
                "Quel video non va bene");
        it("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Qualcosa è andato storto durante la conversione. Prova un altro video, e se succede di nuovo mandami il video.");
        it("الحزمة فيها صور ثابتة",
                "Il pack ha foto ferme");
        it("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "WhatsApp vuole il pack tutto animato o tutto fermo. ");
        it("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "Cancello le foto ferme e comincio un pack animato?");
        it("امسح وابدأ",
                "Cancella e inizia");
        it("الحزمة اتفضت. أضف فيديوهات.",
                "Il pack è vuoto. Aggiungi video.");
        it("محتاج صور الأول.",
                "Prima servono le foto.");
        it("الحزمة جاهزة: ",
                "Il pack è pronto: ");
        it("الحزمة فيها حاجة ناقصة",
                "Al pack manca qualcosa");
        it("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Sistema i punti qui sopra e riprova.");
        it("محتاج ٣ صور على الأقل قبل الإرسال.",
                "Servono almeno 3 foto prima di inviare.");
        it("مفيش واتساب على الجهاز.",
                "Su questo telefono non c'è WhatsApp.");
        it("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "WhatsApp chiede: aggiungere il pack? · ");
        it("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "WhatsApp ha rifiutato di aprire. Riprova dopo aver aggiornato WhatsApp.");
        it("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "Un pack animato vale solo su WhatsApp. Telegram vuole video WebM, non WebP animato.");
        it("مفيش تليجرام على الجهاز.",
                "Su questo telefono non c'è Telegram.");
        it("تم الفتح",
                "Aperto");
        it("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "Telegram dovrebbe aprire la schermata del pack. Se non appare niente, usa il modo manuale.");
        it("تعذّر الفتح",
                "Non si è aperto");
        it("تليجرام مقبلش الطلب ده.",
                "Telegram non ha accettato questa richiesta.");
        it("تيليجرام — الطريقة اليدوية",
                "Telegram — il modo manuale");
        it("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "Questo modo funziona sempre perché succede dentro Telegram:\n\n");
        it("١) اضغط \"",
                "1) Tocca \"");
        it("٢) ابعت /newpack واكتب اسم الحزمة.\n",
                "2) Manda /newpack e scrivi il nome del pack.\n");
        it("٣) ارجع هنا واضغط \"",
                "3) Torna qui e tocca \"");
        it("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", scegli Telegram ← @Stickers e manda tutte le foto.\n");
        it("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) Alla fine manda /publish, scegli un emoji, e il pack è tuo.");
        it("افتح @Stickers",
                "Apri @Stickers");
        it("مش لاقي تيليجرام يفتح الرابط.",
                "Non trovo Telegram per aprire il link.");
        it("إغلاق",
                "Chiudi");
        it("شارك الصور",
                "Condividi le foto");
        it("مفيش صور تتبعت.",
                "Non ci sono foto da mandare.");
        it("ابعت الصور لـ",
                "Manda le foto a");
        it("اختار تيليجرام، وبعدها @Stickers.",
                "Scegli Telegram, poi @Stickers.");
        it("مفيش تطبيق يقدر يستقبل الصور.",
                "Nessuna app può ricevere le foto.");
        it("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "L'emoji è quello che la gente cerca in WhatsApp. Scegline uno:");
        it("الإيموجي اتغير.",
                "Emoji cambiato.");
        it("صورة ",
                "Foto ");
        it("شيل الصورة",
                "Togli la foto");
        it("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "Signal vuole sticker animati in APNG, e qui non c'è ancora. Fallo con le foto.");
        it("بيجهّز…",
                "Preparo…");
        it("بجهّز حزمة سيجنال…",
                "Preparo il pack di Signal…");
        it("تعذّر",
                "Non riuscito");
        it("مقدرتش أجهز الملف.",
                "Non sono riuscito a preparare il file.");
        it("مقدرتش أجهز الملف: ",
                "Non sono riuscito a preparare il file: ");
        it("تم التجهيز",
                "Pronto");
        it("الملف جاهز: ",
                "Il file è pronto: ");
        it(" كيلو.",
                " KB.");
        it("حزمة سيجنال جاهزة",
                "Il pack di Signal è pronto");
        it("الملف فيه:\n",
                "Il file contiene:\n");
        it("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· ogni sticker da solo, 512x512 e sotto i 300 KB\n");
        it("· صورة غلاف\n",
                "· un'immagine di copertina\n");
        it("· ملف الإيموجي اللي اخترته لكل ملصق\n",
                "· il file degli emoji con la tua scelta per ogni sticker\n");
        it("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· un STEPS.txt con i passaggi, il nome e l'autore\n\n");
        it("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Manda il file a un computer (Drive, o WhatsApp a te stesso), poi: ");
        it("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← trascina i file da ");
        it("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "la cartella stickers ← scegli l'emoji ← scrivi il nome ← Upload.\n\n");
        it("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "Dopo il caricamento avrai un link; aprilo sul telefono e il pack si installa.");
        it("شارك الملف",
                "Condividi il file");
        it("حزمة سيجنال — بالتة",
                "Pack di Signal — Paletta");
        it("ابعت الملف لـ",
                "Manda il file a");
        it("اختار درايف أو واتساب لنفسك.",
                "Scegli Drive, o WhatsApp a te stesso.");
        it("مفيش تطبيق يقدر يبعت الملف.",
                "Nessuna app può mandare il file.");
        it("سيجنال — ليه كمبيوتر؟",
                "Signal — perché un computer?");
        it("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "Signal lo dice: il pack si crea nel Signal Sticker Pack Creator, ");
        it("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "che apre Signal Desktop, e il desktop deve prima essere collegato al tuo telefono. ");
        it("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "Non esiste un caricamento da Android, e i modi che lo fingono entrano con il tuo account e il tuo numero, e non è ");
        it("حاجة أعملها في حسابك.\n\n",
                "una cosa che faccio io nel tuo account.\n\n");
        it("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "Quindi l'app fa quello che si può dal telefono: prepara il pack intero alla misura ");
        it("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "di Signal (512x512, ogni file sotto i 300 KB, una copertina e un emoji per ogni sticker). ");
        it("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "Il resto è una sessione su un computer: collegare il desktop con un codice QR dal telefono, ");
        it("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, trascinare i file, scegliere l'emoji, ");
        it("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "scrivere il nome, Upload. Dopo, il pack è sul tuo telefono e il computer non serve più.\n\n");
        it("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "Nota: una volta caricato, un pack non si può modificare né cancellare.");
        it("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "Signal non è come gli altri: il pack si crea sui loro server, quindi l'app ");
        it("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "dovrebbe collegarsi al tuo Signal come fa Signal Desktop — una scansione QR da un altro ");
        it("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "schermo, e poi scollegare.\n\nQuesto non c'è ancora in questa versione. WhatsApp e Telegram funzionano ");
        it("من غير أي ربط.",
                "senza nessun collegamento.");
        it("- عدد الستيكرز ",
                "- numero di sticker ");
        it(" ولازم بين ٣ و٣٠\n",
                "  e deve stare tra 3 e 30\n");
        it("- اسم الباك فاضي\n",
                "- il nome del pack è vuoto\n");
        it("- اسم الباك أطول من ١٢٨ حرف\n",
                "- il nome del pack supera i 128 caratteri\n");
        it("- اسم صاحب الباك فاضي\n",
                "- l'autore è vuoto\n");
        it("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- l'autore supera i 128 caratteri\n");
        it("- معرّف الباك فيه حروف مرفوضة\n",
                "- l'id del pack ha caratteri che WhatsApp rifiuta\n");
        it("- صورة الباك (tray) مش موجودة\n",
                "- manca la copertina del pack (tray)\n");
        it("- صورة الباك أكبر من ٥٠ كيلو (",
                "- la copertina del pack supera i 50 KB (");
        it(" كيلو)\n",
                " KB)\n");
        it("- صورة الباك مقاسها ",
                "- la copertina del pack misura ");
        it(" ولازم بين ٢٤ و٥١٢\n",
                "  e deve stare tra 24 e 512\n");
        it("ستيكر ",
                "Sticker ");
        it(" مش موجود\n",
                "  manca\n");
        it(" أكبر من ",
                "  supera ");
        it(" كيلو (",
                " KB (");
        it(" مش WebP سليم\n",
                "  non è un WebP valido\n");
        it(" مقاسه ",
                "  misura ");
        it(" ولازم ٥١٢×٥١٢\n",
                "  e deve essere 512x512\n");
        it(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                "  non ha emoji, e WhatsApp ne vuole uno per sticker\n");
        it("- صورة الباك بتتقرأ من التطبيق التاني كـ ",
                "- la copertina si legge nelle altre app come ");
        it(" ومفروض image/png\n",
                "  e dovrebbe essere image/png\n");
        it("- ستيكر ",
                "- sticker ");
        it(" بيتقرأ كـ ",
                "  si legge come ");
        it(" ومفروض image/webp\n",
                "  e dovrebbe essere image/webp\n");
        it(" مش مقروء للتطبيقات التانية (",
                "  non è leggibile dalle altre app (");
        it(" بايت)\n",
                " byte)\n");
        it(" ستيكر · أكبر ستيكر ",
                " sticker · sticker più grande ");
        it(" كيلو · صورة الباك ",
                " KB · copertina del pack ");
        it("الإعدادات",
                "Impostazioni");
        it("الشكل",
                "Aspetto");
        it("الثيم",
                "Tema");
        it("ألوان الموبايل (Material You)",
                "Colori del telefono (Material You)");
        it("شغّال",
                "Attivo");
        it("مطفي",
                "Spento");
        it("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "I colori del telefono (Material You) richiedono Android 12 o più recente.");
        it("تقني",
                "Tecnico");
        it("قصّ الخلفية",
                "Taglio dello sfondo");
        it("مطفي — الصورة زي ما هي",
                "Spento — la foto com'è");
        it("خفيف — بيشيل الخلفية السادة",
                "Leggero — toglie uno sfondo uniforme");
        it("قوي — بيشيل خلفيات أغمق",
                "Forte — toglie sfondi più scuri");
        it("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "La copertina del pack è 96x96 — la misura che chiede WhatsApp, e non cambia.");
        it("جودة الملصق",
                "Qualità dello sticker");
        it("أعلى جودة — تحت ١٠٠ كيلو",
                "Massima qualità — sotto i 100 KB");
        it("متوازن — أصغر شوية",
                "Equilibrata — un po' più piccola");
        it("أصغر حجم — للصور الكتير",
                "La più piccola — per molte foto");
        it("إطار أبيض حوالين الملصق",
                "Bordo bianco intorno allo sticker");
        it("إيموجي الملصق الجديد",
                "Emoji dello sticker nuovo");
        it("يدوي — 🙂 وبعدها تغيّره بنفسك",
                "Manuale — 🙂 e lo cambi tu");
        it("عشوائي — كل صورة بإيموجي مختلف",
                "Casuale — un emoji diverso ogni volta");
        it("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "Nessuno — solo Telegram, WhatsApp vuole un emoji");
        it("الحزمة",
                "Il pack");
        it("امسح كل الصور",
                "Cancella tutte le foto");
        it("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "Questo cancella tutte le foto del pack dall'app. Sicuro?");
        it("عن التطبيق",
                "Sull'app");
        it("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — un pack di sticker per WhatsApp, Telegram e Signal.");
        it("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "Le foto restano sul tuo telefono. Il pack viene letto direttamente dall'app, ");
        it("ومفيش سيرفر ولا حساب.",
                "e non c'è nessun server e nessun account.");
        it("فاتح",
                "Chiaro");
        it("غامق",
                "Scuro");
        it("زي النظام",
                "Come il sistema");
        it("قوي",
                "Forte");
        it("خفيف",
                "Leggero");
        it("أعلى جودة",
                "Massima qualità");
        it("متوازن",
                "Equilibrata");
        it("أصغر حجم",
                "La più piccola");
        it("عشوائي",
                "Casuale");
        it("بدون",
                "Nessuno");
        it("يدوي",
                "Manuale");
        it("حزمة سيجنال — بالتة\n",
                "Pack di Signal — Paletta\n");
        it("الاسم: ",
                "Nome: ");
        it("الصاحب: ",
                "Autore: ");
        it("عدد الملصقات: ",
                "Numero di sticker: ");
        it("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "I passaggi (una volta, da un computer):\n");
        it("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Scarica Signal Desktop da signal.org/download e aprilo.\n");
        it("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Collegalo al telefono: sul telefono Signal ← Impostazioni ← Dispositivi collegati ← ");
        it("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Collega un nuovo dispositivo, e scansiona il codice sullo schermo.\n");
        it("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) In Signal Desktop: File ← Create/Upload Sticker Pack. Si apre una pagina nel browser.\n");
        it("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Trascina tutti i file della cartella stickers in una volta sulla pagina.\n");
        it("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Scegli un emoji per ogni sticker (il file emoji.txt ha quello che hai scelto per ognuno).\n");
        it("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Scrivi il nome e l'autore qui sopra, poi Upload.\n");
        it("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) Dopo il caricamento avrai il link del pack. Aprilo sul telefono e il pack si installa lì.\n\n");
        it("ملاحظات:\n",
                "Note:\n");
        it("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- Signal accetta WebP o PNG, 512x512, ogni file sotto i 300 KB. ");
        it("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "I file nella cartella sono fatti esattamente a quella misura.\n");
        it("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- Il pack non è legato a nessun account, ma una volta caricato non si può modificare né cancellare. ");
        it("راجعها قبل الرفع.\n",
                "Controllalo prima di caricarlo.\n");
        it("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Gli sticker animati di Signal devono essere APNG, e questa versione non lo fa.\n");
        it("اختار شكل التطبيق. بيتغير على طول.",
                "Scegli l'aspetto dell'app. Cambia subito.");
        it("فاتح — ورق وحبر",
                "Chiaro — carta e inchiostro");
        it("غامق — ليل",
                "Scuro — notte");
        it("زي النظام — بيمشي مع تليفونك",
                "Come il sistema — segue il telefono");
        it("أضِف",
                "Aggiungi");
        it("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Prende i colori del tuo sfondo invece di carta e inchiostro.");
        it("اختار اللغة",
                "Scegli la lingua");
        it("اللغة",
                "Lingua");
        it("لغة التطبيق",
                "Lingua dell'app");
        it("قريبًا",
                "presto");
        it("الترجمة للغة دي لسه. هتيجي في تحديث.",
                "Questa lingua non è ancora tradotta. Arriva in un aggiornamento.");
        it("بالتة بتتكلم عربي. تحب تغيّر اللغة؟",
                "Paletta parla arabo. Vuoi un'altra lingua?");
        it("افتح الإعدادات",
                "Apri le impostazioni");
        it("جرّب تاني",
                "Riprova");
    }

    static {
        // Appearance screen and painted icons, December 2026.
        it("المظهر",
                "Aspetto");
        it("وضع المظهر",
                "Modalità aspetto");
        it("أزرار زجاجية فوق الخلفية",
                "Pulsanti in vetro sopra lo sfondo");
        it("ألوان ديناميكية",
                "Colori dinamici");
        it("بتاخد ألوان من نظام تليفونك",
                "Usa i colori del sistema del tuo telefono");
        it("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "I colori dinamici richiedono Android 12 o successivo.");
        it("الخلفية",
                "Sfondo");
        it("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "Si vede dietro i pulsanti in vetro. Il dipinto è quello predefinito, oppure scegli una foto dal telefono.");
        it("صورة من تليفونك",
                "Foto dal tuo telefono");
        it("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "Non sono riuscito a leggere quell'immagine. Provane un'altra.");
        it("ستايل الزجاج",
                "Stile del vetro");
        it("قد إيه اللوحة بتبان من ورا الأزرار.",
                "Quanto si vede del dipinto dietro i pulsanti.");
        it("شفاف",
                "Trasparente");
        it("مجمّد",
                "Smerigliato");
        it("ملوّن",
                "Colorato");
        it("دخاني",
                "Fumé");
        it("الافتراضي",
                "Predefinito");
        it("أيقونة التطبيق",
                "Icona dell'app");
        it("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "Tutti dipinti a olio. Scegli quello che ti piace; l'icona cambia subito.");
        it("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Icona cambiata. Guarda la schermata iniziale.");
        it("مقدرتش أغير الأيقونة على التليفون ده.",
                "Non sono riuscito a cambiare l'icona su questo telefono.");
        it("اللوحة",
                "Il dipinto");
        it("ليل",
                "Notte");
        it("ذهبي",
                "Dorato");
        it("عنّابي",
                "Rosso sangue");
        it("صورتك",
                "La tua foto");
        it("شمس",
                "Girasole");
        it("قطة",
                "Gatto");
        it("زنبق",
                "Giglio");
        it("الأساسية",
                "Principale");
        it("من غير زجاج",
                "Senza vetro");
        it("زجاج شفاف",
                "Vetro trasparente");
        it("زجاج مجمّد",
                "Vetro smerigliato");
        it("زجاج ملوّن",
                "Vetro colorato");
        it("زجاج دخاني",
                "Vetro fumé");
        it("زجاج افتراضي",
                "Vetro predefinito");
    }
    static {
        it("أساسي",
                "Base");
        it("الملصقات",
                "Sticker");
        it("عام",
                "Generale");
        it("من صورة... لملصق",
                "Da una foto... a uno sticker");
        it("أنشئ الحزمة",
                "Crea il pacchetto");
        it("شكل الإيموجي",
                "Stile emoji");
        it("عادي",
                "Normale");
        it("قديم",
                "Vecchio");
        it("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "Cambia solo come si vedono gli emoji dentro l'app. Quello che viene inviato a WhatsApp, Telegram e Signal è lo stesso carattere, e ogni app lo disegna a modo suo.");
    }
}
