package com.instinct.balatta;

import java.util.HashMap;
import java.util.Map;

/**
 * French. Same keys as the Arabic original, so a missing line reads in English
 * rather than showing the wrong language.
 */
final class LangFr {

    private static final Map<String, String> FR = new HashMap<String, String>();

    private LangFr() {
    }

    static String get(String arabic) {
        return FR.get(arabic);
    }

    private static void fr(String arabic, String french) {
        FR.put(arabic, french);
    }

    static {
        fr("ظبّط الصورة",
                "Cadrer la photo");
        fr("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Fais glisser la photo pour choisir la partie qui devient le sticker, et pince pour zoomer.");
        fr("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "C'est le carré qui est envoyé. L'original reste sur ton téléphone.");
        fr("زي الأصل",
                "Comme l'original");
        fr("تم",
                "Fait");
        fr("بيحفظ…",
                "Enregistrement…");
        fr("مقدرتش أحفظ. جرّب تاني.",
                "Impossible d'enregistrer. Réessaie.");
        fr("تمام",
                "OK");
        fr("إلغاء",
                "Annuler");
        fr("بالتة",
                "Paletta");
        fr("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "J'ai besoin de l'accès aux photos pour les afficher. Sans ça, je ne peux pas lire la galerie.");
        fr("صور تليفونك",
                "Tes photos");
        fr("صور",
                "Photos");
        fr("فيديو",
                "Vidéo");
        fr("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Touche les photos que tu veux. Celles avec ✓ sont déjà dans le pack.");
        fr("أضف الصور",
                "Ajouter des photos");
        fr("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "Pas de vidéo dans la galerie, ou je n'y arrive pas.");
        fr("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "Pas de photos dans la galerie, ou je n'y arrive pas.");
        fr("أضف ",
                "Ajouter ");
        fr(" صورة",
                " photo");
        fr("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Commence par des photos : touche + et choisis celles que tu aimes.");
        fr("الحزمة جاهزة على تليفونك.",
                "Le pack est prêt sur ton téléphone.");
        fr("١",
                "1");
        fr("اختار صورك",
                "Choisis tes photos");
        fr("٢",
                "2");
        fr("اعمل حزمة واحدة",
                "Fais un seul pack");
        fr("اسم الحزمة",
                "Nom du pack");
        fr("مثال: ستيكرز الشلة",
                "Par exemple : les stickers de la bande");
        fr("الاسم اللي يتكتب تحت الحزمة",
                "Le nom affiché sous le pack");
        fr("اسمك أو اسم الشلة",
                "Ton nom ou celui de la bande");
        fr("أنشئ حزمة الملصقات",
                "Créer le pack de stickers");
        fr("٣",
                "3");
        fr("شارك",
                "Partager");
        fr("واتساب",
                "WhatsApp");
        fr("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "Le pack est lu depuis l'app sur ton téléphone, sans envoi.");
        fr("أضِف على واتساب",
                "Ajouter à WhatsApp");
        fr("تيليجرام",
                "Telegram");
        fr("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "Telegram crée le pack dans ton compte quand tu confirmes.");
        fr("أرسِل لتليجرام",
                "Envoyer à Telegram");
        fr("سيجنال",
                "Signal");
        fr("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "Signal n'a pas d'envoi depuis le téléphone. L'app prépare le pack pour un ordinateur.");
        fr("جهّز حزمة سيجنال",
                "Préparer le pack Signal");
        fr("الخطوات وليه لازم كمبيوتر",
                "Les étapes, et pourquoi un ordinateur est nécessaire");
        fr("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "Les photos restent sur ton téléphone. Quand tu les envoies toi-même à Telegram, elles arrivent à Telegram, ");
        fr("وغير كده مفيش سيرفر ومفيش حساب.",
                "sinon il n'y a ni serveur ni compte.");
        fr("أضف صور",
                "Ajouter des photos");
        fr("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Atelier de stickers — WhatsApp · Telegram · Signal");
        fr("مسح",
                "Vider");
        fr(" من ",
                " sur ");
        fr(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · touche une photo pour changer son emoji, touche ✕ pour la retirer");
        fr("جاهز",
                "Prêt");
        fr("محتاج ٣ صور",
                "Il faut 3 photos");
        fr("محتاج صور",
                "Il faut des photos");
        fr("جاهز للتصدير",
                "Prêt à exporter");
        fr("كمّل الحزمة",
                "Terminer le pack");
        fr("مفيش حاجة تتمسح.",
                "Rien à vider.");
        fr("اتمسح كله. ابدأ من جديد.",
                "Tout est vidé. Recommence.");
        fr("أمسح كل الصور؟",
                "Vider toutes les photos ?");
        fr("هتمسح ",
                "Ça retire ");
        fr(" ملصق من الحزمة. الاسم زي ما هو.",
                " stickers du pack. Le nom reste.");
        fr("لا",
                "Non");
        fr("امسح",
                "Vider");
        fr("متسألنيش تاني",
                "Ne me demande plus");
        fr("أشيل الصورة دي من الحزمة؟",
                "Retirer cette photo du pack ?");
        fr("سيبها",
                "La garder");
        fr("شيلها",
                "Retirer");
        fr("اتشالت. الحزمة اتحدّثت.",
                "Retirée. Le pack est à jour.");
        fr("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "Les 30 sont pris. Retires-en un avant d'ajouter.");
        fr("مش قادر أفتح الاستوديو.",
                "Je n'arrive pas à ouvrir la galerie.");
        fr("الصورة اتظبطت.",
                "Cadrage mis à jour.");
        fr("تمت الإضافة",
                "Ajoutée");
        fr("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Ajouté à WhatsApp. Ouvre WhatsApp et choisis-le dans les stickers.");
        fr("واتساب رفض",
                "WhatsApp a refusé");
        fr("واتساب رفض الحزمة",
                "WhatsApp a refusé le pack");
        fr("\n\nالفحص من جوه التطبيق:\n",
                "\n\nVérifié dans l'app :\n");
        fr("واتساب رفض الحزمة.",
                "WhatsApp a refusé le pack.");
        fr("اتلغت",
                "Annulé");
        fr("الإضافة اتلغت، والحزمة زي ما هي.",
                "Annulé, et le pack n'a pas changé.");
        fr("بجهز الصور…",
                "Préparation des photos…");
        fr("تم إنشاء ٠ من ",
                "Fait 0 sur ");
        fr(" ملصق",
                " stickers");
        fr("تم إنشاء ",
                "Fait ");
        fr("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Ces photos sont déjà dans le pack, donc pas de doublon.");
        fr("مقدرتش أضيف الصور. جرب صور تانية.",
                "Je n'ai pas pu ajouter les photos. Essaies-en d'autres.");
        fr("اتضاف ",
                "Ajoutées ");
        fr("، واتخطى ",
                ", ignorées ");
        fr(" مكرر.",
                " doublons.");
        fr(" ملصق.",
                " stickers.");
        fr("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "Préparation de la vidéo… (ça peut prendre quelques secondes)");
        fr("بسحب الفريمات وأعمل WebP متحرك",
                "Je transforme les images en WebP animé");
        fr("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Vidéo animée ajoutée. Le pack est animé, et ça ne marche que sur WhatsApp.");
        fr("الفيديو ده موجود في الحزمة أصلاً.",
                "Cette vidéo est déjà dans le pack.");
        fr("مقدرتش أطلع الستيكر من الفيديو ده.",
                "Je n'ai pas pu faire de sticker avec cette vidéo.");
        fr("مشكلة في النسخة",
                "Un problème dans cette version");
        fr("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "L'encodeur vidéo manque dans la version sur ton téléphone, donc aucune vidéo ");
        fr("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "ne sera convertie. C'est un défaut de la version, pas de la vidéo, et ce sera corrigé dans la suivante.");
        fr("مقدرتش أقرأ الفيديو",
                "Je n'ai pas pu lire la vidéo");
        fr("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "L'app n'arrive pas à ouvrir cette vidéo. Essaie une vidéo de la galerie du téléphone, ");
        fr("مش من تطبيق تاني.",
                "pas d'une autre app.");
        fr("الفيديو تقيل على واتساب",
                "La vidéo est trop lourde pour WhatsApp");
        fr("أصغر نسخة طلعت ",
                "La plus petite version fait ");
        fr(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB, et WhatsApp autorise 500 KB pour un sticker animé. ");
        fr("جرّب فيديو أقصر أو حركة أهدى.",
                "Essaie une vidéo plus courte ou un mouvement plus calme.");
        fr("الفيديو مش نافع",
                "Cette vidéo ne marche pas");
        fr("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Quelque chose a raté pendant la conversion. Essaie une autre vidéo, et si ça recommence envoie-moi la vidéo.");
        fr("الحزمة فيها صور ثابتة",
                "Le pack contient des photos fixes");
        fr("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "WhatsApp exige un pack tout animé ou tout fixe. ");
        fr("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "Je vide les photos fixes et je commence un pack animé ?");
        fr("امسح وابدأ",
                "Vider et commencer");
        fr("الحزمة اتفضت. أضف فيديوهات.",
                "Le pack est vide. Ajoute des vidéos.");
        fr("محتاج صور الأول.",
                "Il faut d'abord des photos.");
        fr("الحزمة جاهزة: ",
                "Le pack est prêt : ");
        fr("الحزمة فيها حاجة ناقصة",
                "Il manque quelque chose");
        fr("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Corrige les points ci-dessus et réessaie.");
        fr("محتاج ٣ صور على الأقل قبل الإرسال.",
                "Il faut au moins 3 photos avant d'envoyer.");
        fr("مفيش واتساب على الجهاز.",
                "Il n'y a pas de WhatsApp sur ce téléphone.");
        fr("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "WhatsApp demande : ajouter le pack ? · ");
        fr("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "WhatsApp a refusé de s'ouvrir. Réessaie après avoir mis WhatsApp à jour.");
        fr("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "Un pack animé, c'est WhatsApp seulement. Telegram veut de la vidéo WebM, pas du WebP animé.");
        fr("مفيش تليجرام على الجهاز.",
                "Il n'y a pas de Telegram sur ce téléphone.");
        fr("تم الفتح",
                "Ouvert");
        fr("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "Telegram devrait ouvrir son écran de pack. Si rien n'apparaît, utilise la méthode manuelle.");
        fr("تعذّر الفتح",
                "Impossible d'ouvrir");
        fr("تليجرام مقبلش الطلب ده.",
                "Telegram n'a pas accepté cette demande.");
        fr("تيليجرام — الطريقة اليدوية",
                "Telegram — la méthode manuelle");
        fr("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "Celle-ci marche toujours, parce que tout se passe dans Telegram :\n\n");
        fr("١) اضغط \"",
                "1) Touche \"");
        fr("٢) ابعت /newpack واكتب اسم الحزمة.\n",
                "2) Envoie /newpack et tape le nom du pack.\n");
        fr("٣) ارجع هنا واضغط \"",
                "3) Reviens ici et touche \"");
        fr("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", choisis Telegram ← @Stickers, et envoie toutes les photos.\n");
        fr("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) Enfin, envoie /publish, choisis un emoji, et le pack est à toi.");
        fr("افتح @Stickers",
                "Ouvrir @Stickers");
        fr("مش لاقي تيليجرام يفتح الرابط.",
                "Je ne trouve pas Telegram pour ouvrir le lien.");
        fr("إغلاق",
                "Fermer");
        fr("شارك الصور",
                "Partager les photos");
        fr("مفيش صور تتبعت.",
                "Il n'y a pas de photos à envoyer.");
        fr("ابعت الصور لـ",
                "Envoyer les photos à");
        fr("اختار تيليجرام، وبعدها @Stickers.",
                "Choisis Telegram, puis @Stickers.");
        fr("مفيش تطبيق يقدر يستقبل الصور.",
                "Aucune app ne peut recevoir les photos.");
        fr("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "L'emoji, c'est ce que les gens cherchent dans WhatsApp. Choisis-en un :");
        fr("الإيموجي اتغير.",
                "Emoji changé.");
        fr("صورة ",
                "Photo ");
        fr("شيل الصورة",
                "Retirer");
        fr("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "Signal veut les stickers animés en APNG, ce n'est pas encore pris en charge. Fais-le avec des photos.");
        fr("بيجهّز…",
                "Préparation…");
        fr("بجهّز حزمة سيجنال…",
                "Préparation du pack Signal…");
        fr("تعذّر",
                "Échec");
        fr("مقدرتش أجهز الملف.",
                "Je n'ai pas pu préparer le fichier.");
        fr("مقدرتش أجهز الملف: ",
                "Je n'ai pas pu préparer le fichier : ");
        fr("تم التجهيز",
                "Prêt");
        fr("الملف جاهز: ",
                "Le fichier est prêt : ");
        fr(" كيلو.",
                " KB.");
        fr("حزمة سيجنال جاهزة",
                "Le pack Signal est prêt");
        fr("الملف فيه:\n",
                "Le fichier contient :\n");
        fr("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· chaque sticker à part, 512x512 et moins de 300 KB\n");
        fr("· صورة غلاف\n",
                "· une image de couverture\n");
        fr("· ملف الإيموجي اللي اخترته لكل ملصق\n",
                "· le fichier des emojis avec ton choix pour chaque sticker\n");
        fr("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· un STEPS.txt avec les étapes, le nom et l'auteur\n\n");
        fr("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Envoie le fichier sur un ordinateur (Drive, ou WhatsApp à toi-même), puis : ");
        fr("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← fais glisser les fichiers du ");
        fr("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "dossier stickers ← choisis l'emoji ← tape le nom ← Upload.\n\n");
        fr("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "Après l'envoi tu obtiens un lien ; ouvre-le sur ton téléphone et le pack s'installe.");
        fr("شارك الملف",
                "Partager le fichier");
        fr("حزمة سيجنال — بالتة",
                "Pack Signal — Paletta");
        fr("ابعت الملف لـ",
                "Envoyer le fichier à");
        fr("اختار درايف أو واتساب لنفسك.",
                "Choisis Drive, ou WhatsApp à toi-même.");
        fr("مفيش تطبيق يقدر يبعت الملف.",
                "Aucune app ne peut envoyer le fichier.");
        fr("سيجنال — ليه كمبيوتر؟",
                "Signal — pourquoi un ordinateur ?");
        fr("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "Signal le dit lui-même : le pack est créé par le Signal Sticker Pack Creator, ");
        fr("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "que Signal Desktop ouvre, et le bureau doit d'abord être lié à ton téléphone. ");
        fr("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "Il n'y a pas d'envoi depuis Android, et les méthodes qui font semblant se connectent à ta place avec ton compte et ton numéro, ce n'est pas ");
        fr("حاجة أعملها في حسابك.\n\n",
                "quelque chose que je ferai dans ton compte.\n\n");
        fr("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "Donc l'app fait ce que le téléphone peut faire : elle prépare tout le pack aux ");
        fr("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "dimensions de Signal (512x512, chaque fichier sous 300 KB, une couverture, et un emoji par sticker). ");
        fr("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "Le reste, c'est une séance sur un ordinateur : lie le bureau avec un QR depuis ton téléphone, ");
        fr("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, fais glisser les fichiers, choisis l'emoji, ");
        fr("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "tape le nom, Upload. Après ça le pack est sur ton téléphone et l'ordinateur n'est plus nécessaire.\n\n");
        fr("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "À noter : une fois envoyé, un pack ne peut être ni modifié ni supprimé.");
        fr("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "Signal n'est pas comme les autres : le pack est créé sur leurs serveurs, donc l'app ");
        fr("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "devrait se lier à ton Signal comme le fait Signal Desktop, un scan de QR depuis un autre ");
        fr("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "écran, puis se délier.\n\nCe n'est pas encore dans cette version. WhatsApp et Telegram marchent ");
        fr("من غير أي ربط.",
                "sans aucune liaison.");
        fr("- عدد الستيكرز ",
                "- le nombre de stickers ");
        fr(" ولازم بين ٣ و٣٠\n",
                " et il doit être entre 3 et 30\n");
        fr("- اسم الباك فاضي\n",
                "- le nom du pack est vide\n");
        fr("- اسم الباك أطول من ١٢٨ حرف\n",
                "- le nom du pack dépasse 128 caractères\n");
        fr("- اسم صاحب الباك فاضي\n",
                "- le nom de l'auteur est vide\n");
        fr("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- le nom de l'auteur dépasse 128 caractères\n");
        fr("- معرّف الباك فيه حروف مرفوضة\n",
                "- l'identifiant du pack contient des caractères que WhatsApp refuse\n");
        fr("- صورة الباك (tray) مش موجودة\n",
                "- la couverture (tray) du pack manque\n");
        fr("- صورة الباك أكبر من ٥٠ كيلو (",
                "- la couverture du pack dépasse 50 KB (");
        fr(" كيلو)\n",
                " KB)\n");
        fr("- صورة الباك مقاسها ",
                "- la couverture du pack mesure ");
        fr(" ولازم بين ٢٤ و٥١٢\n",
                " et elle doit être entre 24 et 512\n");
        fr("ستيكر ",
                "Sticker ");
        fr(" مش موجود\n",
                " manque\n");
        fr(" أكبر من ",
                " dépasse ");
        fr(" كيلو (",
                " KB (");
        fr(" مش WebP سليم\n",
                " n'est pas un WebP valide\n");
        fr(" مقاسه ",
                " mesure ");
        fr(" ولازم ٥١٢×٥١٢\n",
                " et il doit être 512x512\n");
        fr(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                " n'a pas d'emoji, et WhatsApp en veut un par sticker\n");
        fr("- صورة الباك بتتقرأ من التطبيق التاني كـ ",
                "- la couverture apparaît aux autres apps comme ");
        fr(" ومفروض image/png\n",
                " et ça devrait être image/png\n");
        fr("- ستيكر ",
                "- le sticker ");
        fr(" بيتقرأ كـ ",
                " apparaît comme ");
        fr(" ومفروض image/webp\n",
                " et ça devrait être image/webp\n");
        fr(" مش مقروء للتطبيقات التانية (",
                " n'est pas lisible par les autres apps (");
        fr(" بايت)\n",
                " octets)\n");
        fr(" ستيكر · أكبر ستيكر ",
                " stickers · plus gros sticker ");
        fr(" كيلو · صورة الباك ",
                " KB · couverture du pack ");
        fr("الإعدادات",
                "Réglages");
        fr("الشكل",
                "Apparence");
        fr("الثيم",
                "Thème");
        fr("ألوان الموبايل (Material You)",
                "Couleurs du téléphone (Material You)");
        fr("شغّال",
                "Activé");
        fr("مطفي",
                "Désactivé");
        fr("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "Les couleurs du téléphone (Material You) demandent Android 12 ou plus récent.");
        fr("تقني",
                "Technique");
        fr("قصّ الخلفية",
                "Découpe du fond");
        fr("مطفي — الصورة زي ما هي",
                "Désactivé — la photo telle quelle");
        fr("خفيف — بيشيل الخلفية السادة",
                "Léger — enlève un fond uni");
        fr("قوي — بيشيل خلفيات أغمق",
                "Fort — enlève les fonds plus sombres");
        fr("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "La couverture du pack fait 96x96 — la taille demandée par WhatsApp, et elle ne change pas.");
        fr("جودة الملصق",
                "Qualité des stickers");
        fr("أعلى جودة — تحت ١٠٠ كيلو",
                "Qualité maximale — moins de 100 KB");
        fr("متوازن — أصغر شوية",
                "Équilibré — un peu plus petit");
        fr("أصغر حجم — للصور الكتير",
                "Le plus petit — pour beaucoup de photos");
        fr("إطار أبيض حوالين الملصق",
                "Contour blanc autour du sticker");
        fr("إيموجي الملصق الجديد",
                "Emoji pour un nouveau sticker");
        fr("يدوي — 🙂 وبعدها تغيّره بنفسك",
                "Manuel — 🙂 et tu le changes toi-même");
        fr("عشوائي — كل صورة بإيموجي مختلف",
                "Aléatoire — un emoji différent à chaque fois");
        fr("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "Aucun — Telegram seulement, WhatsApp exige un emoji");
        fr("الحزمة",
                "Le pack");
        fr("امسح كل الصور",
                "Vider toutes les photos");
        fr("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "Ça retire toutes les photos du pack dans l'app. Sûr ?");
        fr("عن التطبيق",
                "À propos");
        fr("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — un seul pack de stickers pour WhatsApp, Telegram et Signal.");
        fr("افتح الإعدادات",
                "Ouvrir les réglages");
        fr("جرّب تاني",
                "Réessayer");
        fr("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "Les photos restent sur ton téléphone. Le pack est lu directement dans l'app, ");
        fr("ومفيش سيرفر ولا حساب.",
                "et il n'y a ni serveur ni compte.");
        fr("فاتح",
                "Clair");
        fr("غامق",
                "Sombre");
        fr("زي النظام",
                "Comme le système");
        fr("قوي",
                "Fort");
        fr("خفيف",
                "Léger");
        fr("أعلى جودة",
                "Qualité maximale");
        fr("متوازن",
                "Équilibré");
        fr("أصغر حجم",
                "Le plus petit");
        fr("عشوائي",
                "Aléatoire");
        fr("بدون",
                "Aucun");
        fr("يدوي",
                "Manuel");
        fr("حزمة سيجنال — بالتة\n",
                "Pack Signal — Paletta\n");
        fr("الاسم: ",
                "Nom : ");
        fr("الصاحب: ",
                "Auteur : ");
        fr("عدد الملصقات: ",
                "Nombre de stickers : ");
        fr("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "Les étapes (une fois, depuis un ordinateur) :\n");
        fr("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Télécharge Signal Desktop sur signal.org/download et lance-le.\n");
        fr("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Lie-le à ton téléphone : sur ton téléphone Signal ← Settings ← Linked devices ← ");
        fr("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Link new device, et scanne le code à l'écran.\n");
        fr("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) Dans Signal Desktop : File ← Create/Upload Sticker Pack. Une page de navigateur s'ouvre.\n");
        fr("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Fais glisser tous les fichiers du dossier stickers sur la page en une fois.\n");
        fr("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Choisis un emoji pour chaque sticker (emoji.txt contient celui que tu as choisi).\n");
        fr("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Tape le nom et l'auteur ci-dessus, puis Upload.\n");
        fr("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) Après l'envoi tu obtiens le lien du pack. Ouvre-le sur ton téléphone et le pack s'installe.\n\n");
        fr("ملاحظات:\n",
                "Notes :\n");
        fr("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- Signal accepte WebP ou PNG, 512x512, chaque fichier sous 300 KB. ");
        fr("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "Les fichiers du dossier sont faits exactement à cette taille.\n");
        fr("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- Le pack n'est lié à aucun compte, mais une fois envoyé il ne peut être ni modifié ni supprimé. ");
        fr("راجعها قبل الرفع.\n",
                "Vérifie-le avant d'envoyer.\n");
        fr("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Les stickers animés dans Signal doivent être en APNG, ce que cette version ne gère pas.\n");
        fr("اختار شكل التطبيق. بيتغير على طول.",
                "Choisis l'allure de l'app. Ça change tout de suite.");
        fr("فاتح — ورق وحبر",
                "Clair — papier et encre");
        fr("غامق — ليل",
                "Sombre — nuit");
        fr("زي النظام — بيمشي مع تليفونك",
                "Comme le système — suit ton téléphone");
        fr("أضِف",
                "Ajouter");
        fr("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Prend les couleurs de ton fond d'écran au lieu du papier et de l'encre.");
        fr("اختار اللغة",
                "Choisir la langue");
        fr("اللغة",
                "Langue");
        fr("لغة التطبيق",
                "Langue de l'app");
        fr("قريبًا",
                "bientôt");
        fr("الترجمة للغة دي لسه. هتيجي في تحديث.",
                "Cette langue n'est pas encore traduite. Elle arrive dans une mise à jour.");
        fr("بالتة بتتكلم عربي. تحب تغيّر اللغة؟",
                "Paletta parle arabe. Tu veux une autre langue ?");
    }

    static {
        // Appearance screen and painted icons, December 2026.
        fr("المظهر",
                "Apparence");
        fr("وضع المظهر",
                "Mode d'apparence");
        fr("أزرار زجاجية فوق الخلفية",
                "Boutons en verre sur le fond");
        fr("ألوان ديناميكية",
                "Couleurs dynamiques");
        fr("بتاخد ألوان من نظام تليفونك",
                "Utilise les couleurs du système de ton téléphone");
        fr("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "Les couleurs dynamiques demandent Android 12 ou plus récent.");
        fr("الخلفية",
                "Fond");
        fr("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "S'affiche derrière les boutons en verre. Le tableau est celui par défaut, ou choisis une photo de ton téléphone.");
        fr("صورة من تليفونك",
                "Photo de ton téléphone");
        fr("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "Je n'ai pas pu lire cette image. Essaie-en une autre.");
        fr("ستايل الزجاج",
                "Style du verre");
        fr("قد إيه اللوحة بتبان من ورا الأزرار.",
                "Combien du tableau se voit derrière les boutons.");
        fr("شفاف",
                "Transparent");
        fr("مجمّد",
                "Givré");
        fr("ملوّن",
                "Teinté");
        fr("دخاني",
                "Fumé");
        fr("الافتراضي",
                "Par défaut");
        fr("أيقونة التطبيق",
                "Icône de l'app");
        fr("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "Toutes peintes à l'huile. Choisis celle qui te plaît, l'icône change tout de suite.");
        fr("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Icône changée. Regarde ton écran d'accueil.");
        fr("مقدرتش أغير الأيقونة على التليفون ده.",
                "Je n'ai pas pu changer l'icône sur ce téléphone.");
        fr("اللوحة",
                "Le tableau");
        fr("ليل",
                "Nuit");
        fr("ذهبي",
                "Doré");
        fr("عنّابي",
                "Rouge sang");
        fr("صورتك",
                "Ta photo");
        fr("شمس",
                "Tournesol");
        fr("قطة",
                "Chat");
        fr("زنبق",
                "Lys");
        fr("الأساسية",
                "Principale");
        fr("من غير زجاج",
                "Sans verre");
        fr("زجاج شفاف",
                "Verre transparent");
        fr("زجاج مجمّد",
                "Verre givré");
        fr("زجاج ملوّن",
                "Verre teinté");
        fr("زجاج دخاني",
                "Verre fumé");
        fr("زجاج افتراضي",
                "Verre par défaut");
    }
    static {
        fr("أساسي",
                "Essentiel");
        fr("الملصقات",
                "Stickers");
        fr("عام",
                "Général");
        fr("من صورة... لملصق",
                "D'une photo... à un sticker");
        fr("أنشئ الحزمة",
                "Créer le pack");
        fr("شكل الإيموجي",
                "Style des emoji");
        fr("عادي",
                "Normal");
        fr("قديم",
                "Ancien");
        fr("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "Ça change seulement l'apparence des emoji dans l'app. Ce qui est envoyé à WhatsApp, Telegram et Signal reste le même caractère, et chaque app le dessine à sa façon.");
    }
}
