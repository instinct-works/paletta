package com.instinct.balatta;

import java.util.HashMap;
import java.util.Map;

/**
 * Portuguese. Same keys as the Arabic original, so a missing line reads in English
 * rather than showing the wrong language.
 */
final class LangPt {

    private static final Map<String, String> PT = new HashMap<String, String>();

    private LangPt() {
    }

    static String get(String arabic) {
        return PT.get(arabic);
    }

    private static void pt(String arabic, String portuguese) {
        PT.put(arabic, portuguese);
    }

    static {
        pt("ظبّط الصورة",
                "Enquadrar a foto");
        pt("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Arrasta a foto para escolher a parte que vira o sticker, e belisca para ampliar.");
        pt("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "O quadrado é o que é enviado. O original fica no teu telefone.");
        pt("زي الأصل",
                "Como o original");
        pt("تم",
                "Feito");
        pt("بيحفظ…",
                "A guardar…");
        pt("مقدرتش أحفظ. جرّب تاني.",
                "Não consegui guardar. Tenta outra vez.");
        pt("تمام",
                "OK");
        pt("إلغاء",
                "Cancelar");
        pt("بالتة",
                "Paletta");
        pt("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "Preciso de acesso às fotos para as mostrar. Sem a permissão não consigo ler a galeria.");
        pt("صور تليفونك",
                "As tuas fotos");
        pt("صور",
                "Fotos");
        pt("فيديو",
                "Vídeo");
        pt("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Toca nas fotos que quiseres. O que tem ✓ já está no pack.");
        pt("أضف الصور",
                "Adicionar fotos");
        pt("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "Não há vídeos na galeria, ou não consigo chegar a eles.");
        pt("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "Não há fotos na galeria, ou não consigo chegar a elas.");
        pt("أضف ",
                "Adicionar ");
        pt(" صورة",
                " fotos");
        pt("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Começa pelas fotos: toca em + e escolhe as que gostas.");
        pt("الحزمة جاهزة على تليفونك.",
                "O pack está pronto no teu telefone.");
        pt("١",
                "1");
        pt("اختار صورك",
                "Escolhe as fotos");
        pt("٢",
                "2");
        pt("اعمل حزمة واحدة",
                "Faz um só pack");
        pt("اسم الحزمة",
                "Nome do pack");
        pt("مثال: ستيكرز الشلة",
                "Por exemplo: stickers do grupo");
        pt("الاسم اللي يتكتب تحت الحزمة",
                "O nome que aparece por baixo do pack");
        pt("اسمك أو اسم الشلة",
                "O teu nome ou o do grupo");
        pt("أنشئ حزمة الملصقات",
                "Criar o pack de stickers");
        pt("٣",
                "3");
        pt("شارك",
                "Partilhar");
        pt("واتساب",
                "WhatsApp");
        pt("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "O pack é lido da app no teu telefone, sem carregar nada.");
        pt("أضِف على واتساب",
                "Adicionar ao WhatsApp");
        pt("تيليجرام",
                "Telegram");
        pt("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "O Telegram cria o pack na tua conta quando confirmas.");
        pt("أرسِل لتليجرام",
                "Enviar para o Telegram");
        pt("سيجنال",
                "Signal");
        pt("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "O Signal não tem envio pelo telefone. A app prepara o pack para o computador.");
        pt("جهّز حزمة سيجنال",
                "Preparar o pack do Signal");
        pt("الخطوات وليه لازم كمبيوتر",
                "Os passos, e porque é preciso um computador");
        pt("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "As fotos ficam no teu telefone. Quando as envias tu ao Telegram, chegam ao Telegram, ");
        pt("وغير كده مفيش سيرفر ومفيش حساب.",
                "e fora isso não há servidor nem conta.");
        pt("أضف صور",
                "Adicionar fotos");
        pt("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Estúdio de stickers — WhatsApp · Telegram · Signal");
        pt("مسح",
                "Limpar");
        pt(" من ",
                " de ");
        pt(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · toca numa foto para mudar o emoji, toca em ✕ para a tirar");
        pt("جاهز",
                "Pronto");
        pt("محتاج ٣ صور",
                "Faltam 3 fotos");
        pt("محتاج صور",
                "Faltam fotos");
        pt("جاهز للتصدير",
                "Pronto para exportar");
        pt("كمّل الحزمة",
                "Terminar o pack");
        pt("مفيش حاجة تتمسح.",
                "Não há nada para limpar.");
        pt("اتمسح كله. ابدأ من جديد.",
                "Tudo limpo. Começa de novo.");
        pt("أمسح كل الصور؟",
                "Apagar todas as fotos?");
        pt("هتمسح ",
                "Isto apaga ");
        pt(" ملصق من الحزمة. الاسم زي ما هو.",
                " stickers do pack. O nome fica.");
        pt("لا",
                "Não");
        pt("امسح",
                "Apagar");
        pt("متسألنيش تاني",
                "Não perguntar outra vez");
        pt("أشيل الصورة دي من الحزمة؟",
                "Tirar esta foto do pack?");
        pt("سيبها",
                "Deixa-a");
        pt("شيلها",
                "Tira-a");
        pt("اتشالت. الحزمة اتحدّثت.",
                "Removida. O pack está atualizado.");
        pt("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "Os 30 estão usados. Tira um antes de adicionar.");
        pt("مش قادر أفتح الاستوديو.",
                "Não consigo abrir a galeria.");
        pt("الصورة اتظبطت.",
                "Enquadramento guardado.");
        pt("تمت الإضافة",
                "Adicionado");
        pt("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Adicionado ao WhatsApp. Abre o WhatsApp e escolhe-o nos stickers.");
        pt("واتساب رفض",
                "O WhatsApp recusou");
        pt("واتساب رفض الحزمة",
                "O WhatsApp recusou o pack");
        pt("\n\nالفحص من جوه التطبيق:\n",
                "\n\nVerificado dentro da app:\n");
        pt("واتساب رفض الحزمة.",
                "O WhatsApp recusou o pack.");
        pt("اتلغت",
                "Cancelado");
        pt("الإضافة اتلغت، والحزمة زي ما هي.",
                "Cancelado, e o pack fica como está.");
        pt("بجهز الصور…",
                "A preparar as fotos…");
        pt("تم إنشاء ٠ من ",
                "Feitos 0 de ");
        pt(" ملصق",
                " stickers");
        pt("تم إنشاء ",
                "Feitos ");
        pt("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Essas fotos já estão no pack, não se repetem.");
        pt("مقدرتش أضيف الصور. جرب صور تانية.",
                "Não consegui adicionar as fotos. Tenta outras.");
        pt("اتضاف ",
                "Adicionados: ");
        pt("، واتخطى ",
                ", saltados: ");
        pt(" مكرر.",
                " repetidos.");
        pt(" ملصق.",
                " stickers.");
        pt("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "A preparar o vídeo… (pode levar alguns segundos)");
        pt("بسحب الفريمات وأعمل WebP متحرك",
                "A extrair os fotogramas para WebP animado");
        pt("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Vídeo animado adicionado. O pack agora é animado, e isso só vale no WhatsApp.");
        pt("الفيديو ده موجود في الحزمة أصلاً.",
                "Esse vídeo já está no pack.");
        pt("مقدرتش أطلع الستيكر من الفيديو ده.",
                "Não consegui fazer um sticker com esse vídeo.");
        pt("مشكلة في النسخة",
                "Um problema nesta versão");
        pt("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "O codificador de vídeo não está na versão do teu telefone, por isso nenhum vídeo ");
        pt("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "vai ser convertido. É uma falha da compilação, não do vídeo, e fica resolvida na próxima versão.");
        pt("مقدرتش أقرأ الفيديو",
                "Não consegui ler o vídeo");
        pt("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "A app não consegue abrir este vídeo. Tenta um da galeria do telefone, ");
        pt("مش من تطبيق تاني.",
                "não de outra app.");
        pt("الفيديو تقيل على واتساب",
                "O vídeo é pesado demais para o WhatsApp");
        pt("أصغر نسخة طلعت ",
                "A menor versão saiu com ");
        pt(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB, e o WhatsApp deixa 500 KB para um sticker animado. ");
        pt("جرّب فيديو أقصر أو حركة أهدى.",
                "Tenta um vídeo mais curto ou com menos movimento.");
        pt("الفيديو مش نافع",
                "Esse vídeo não serve");
        pt("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Algo falhou ao converter o vídeo. Tenta outro, e se voltar a acontecer manda-me o vídeo.");
        pt("الحزمة فيها صور ثابتة",
                "O pack tem fotos paradas");
        pt("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "O WhatsApp quer o pack todo animado ou todo parado. ");
        pt("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "Apago as fotos paradas e começo um pack animado?");
        pt("امسح وابدأ",
                "Apagar e começar");
        pt("الحزمة اتفضت. أضف فيديوهات.",
                "O pack está vazio. Adiciona vídeos.");
        pt("محتاج صور الأول.",
                "Primeiro precisas de fotos.");
        pt("الحزمة جاهزة: ",
                "O pack está pronto: ");
        pt("الحزمة فيها حاجة ناقصة",
                "Falta algo no pack");
        pt("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Resolve os pontos acima e tenta outra vez.");
        pt("محتاج ٣ صور على الأقل قبل الإرسال.",
                "Precisas de pelo menos 3 fotos antes de enviar.");
        pt("مفيش واتساب على الجهاز.",
                "Não há WhatsApp neste telefone.");
        pt("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "O WhatsApp pergunta: adicionar o pack? · ");
        pt("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "O WhatsApp recusou abrir. Tenta depois de atualizar o WhatsApp.");
        pt("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "Um pack animado só existe no WhatsApp. O Telegram quer vídeo WebM, não WebP animado.");
        pt("مفيش تليجرام على الجهاز.",
                "Não há Telegram neste telefone.");
        pt("تم الفتح",
                "Aberto");
        pt("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "O Telegram devia abrir o ecrã do pack. Se não aparecer nada, usa o modo manual.");
        pt("تعذّر الفتح",
                "Não abriu");
        pt("تليجرام مقبلش الطلب ده.",
                "O Telegram não aceitou esse pedido.");
        pt("تيليجرام — الطريقة اليدوية",
                "Telegram — o modo manual");
        pt("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "Este modo funciona sempre porque acontece dentro do Telegram:\n\n");
        pt("١) اضغط \"",
                "1) Toca em \"");
        pt("٢) ابعت /newpack واكتب اسم الحزمة.\n",
                "2) Envia /newpack e escreve o nome do pack.\n");
        pt("٣) ارجع هنا واضغط \"",
                "3) Volta aqui e toca em \"");
        pt("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", escolhe Telegram ← @Stickers e envia todas as fotos.\n");
        pt("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) No fim envia /publish, escolhe um emoji, e o pack é teu.");
        pt("افتح @Stickers",
                "Abrir @Stickers");
        pt("مش لاقي تيليجرام يفتح الرابط.",
                "Não encontro o Telegram para abrir o link.");
        pt("إغلاق",
                "Fechar");
        pt("شارك الصور",
                "Partilhar as fotos");
        pt("مفيش صور تتبعت.",
                "Não há fotos para enviar.");
        pt("ابعت الصور لـ",
                "Envia as fotos a");
        pt("اختار تيليجرام، وبعدها @Stickers.",
                "Escolhe Telegram, e depois @Stickers.");
        pt("مفيش تطبيق يقدر يستقبل الصور.",
                "Nenhuma app pode receber as fotos.");
        pt("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "O emoji é o que as pessoas procuram no WhatsApp. Escolhe um:");
        pt("الإيموجي اتغير.",
                "Emoji mudado.");
        pt("صورة ",
                "Foto ");
        pt("شيل الصورة",
                "Tirar a foto");
        pt("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "O Signal quer stickers animados em APNG, e isso ainda não existe. Faz com fotos.");
        pt("بيجهّز…",
                "A preparar…");
        pt("بجهّز حزمة سيجنال…",
                "A preparar o pack do Signal…");
        pt("تعذّر",
                "Falhou");
        pt("مقدرتش أجهز الملف.",
                "Não consegui preparar o ficheiro.");
        pt("مقدرتش أجهز الملف: ",
                "Não consegui preparar o ficheiro: ");
        pt("تم التجهيز",
                "Pronto");
        pt("الملف جاهز: ",
                "O ficheiro está pronto: ");
        pt(" كيلو.",
                " KB.");
        pt("حزمة سيجنال جاهزة",
                "O pack do Signal está pronto");
        pt("الملف فيه:\n",
                "O ficheiro tem:\n");
        pt("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· cada sticker sozinho, 512x512 e abaixo de 300 KB\n");
        pt("· صورة غلاف\n",
                "· uma imagem de capa\n");
        pt("· ملف الإيموجي اللي اخترته لكل ملصق\n",
                "· o ficheiro de emojis com a tua escolha para cada sticker\n");
        pt("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· um STEPS.txt com os passos, o nome e o autor\n\n");
        pt("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Manda o ficheiro para um computador (Drive, ou WhatsApp para ti), e depois: ");
        pt("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← arrasta os ficheiros da ");
        pt("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "pasta stickers ← escolhe o emoji ← escreve o nome ← Upload.\n\n");
        pt("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "Depois de carregar tens um link; abre-o no telefone e o pack instala-se.");
        pt("شارك الملف",
                "Partilhar o ficheiro");
        pt("حزمة سيجنال — بالتة",
                "Pack do Signal — Paletta");
        pt("ابعت الملف لـ",
                "Envia o ficheiro a");
        pt("اختار درايف أو واتساب لنفسك.",
                "Escolhe Drive, ou WhatsApp para ti.");
        pt("مفيش تطبيق يقدر يبعت الملف.",
                "Nenhuma app pode enviar o ficheiro.");
        pt("سيجنال — ليه كمبيوتر؟",
                "Signal — porque um computador?");
        pt("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "O próprio Signal diz: o pack é criado no Signal Sticker Pack Creator, ");
        pt("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "que o Signal Desktop abre, e o desktop tem de estar ligado ao teu telefone primeiro. ");
        pt("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "Não há envio a partir do Android, e os modos que o fingem entram com a tua conta e o teu número, e isso não é ");
        pt("حاجة أعملها في حسابك.\n\n",
                "algo que eu faça na tua conta.\n\n");
        pt("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "Por isso a app faz o que se pode do telefone: prepara o pack inteiro no tamanho ");
        pt("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "do Signal (512x512, cada ficheiro abaixo de 300 KB, uma capa e um emoji para cada sticker). ");
        pt("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "O resto é uma sessão num computador: ligar o desktop com um código QR do teu telefone, ");
        pt("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, arrastar os ficheiros, escolher o emoji, ");
        pt("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "escrever o nome, Upload. Depois o pack está no teu telefone e o computador já não é preciso.\n\n");
        pt("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "Atenção: depois de carregado, um pack não se pode editar nem apagar.");
        pt("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "O Signal não é como os outros: o pack é criado nos servidores deles, por isso a app ");
        pt("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "teria de se ligar ao teu Signal como o Signal Desktop faz — um QR de outro ");
        pt("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "ecrã, e depois desligar.\n\nIsso ainda não está nesta versão. O WhatsApp e o Telegram funcionam ");
        pt("من غير أي ربط.",
                "sem qualquer ligação.");
        pt("- عدد الستيكرز ",
                "- número de stickers ");
        pt(" ولازم بين ٣ و٣٠\n",
                "  e tem de ficar entre 3 e 30\n");
        pt("- اسم الباك فاضي\n",
                "- o nome do pack está vazio\n");
        pt("- اسم الباك أطول من ١٢٨ حرف\n",
                "- o nome do pack passa de 128 caracteres\n");
        pt("- اسم صاحب الباك فاضي\n",
                "- o autor está vazio\n");
        pt("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- o autor passa de 128 caracteres\n");
        pt("- معرّف الباك فيه حروف مرفوضة\n",
                "- o id do pack tem caracteres que o WhatsApp recusa\n");
        pt("- صورة الباك (tray) مش موجودة\n",
                "- falta a capa do pack (tray)\n");
        pt("- صورة الباك أكبر من ٥٠ كيلو (",
                "- a capa do pack passa de 50 KB (");
        pt(" كيلو)\n",
                " KB)\n");
        pt("- صورة الباك مقاسها ",
                "- a capa do pack mede ");
        pt(" ولازم بين ٢٤ و٥١٢\n",
                "  e tem de ficar entre 24 e 512\n");
        pt("ستيكر ",
                "Sticker ");
        pt(" مش موجود\n",
                "  falta\n");
        pt(" أكبر من ",
                "  passa de ");
        pt(" كيلو (",
                " KB (");
        pt(" مش WebP سليم\n",
                "  não é um WebP válido\n");
        pt(" مقاسه ",
                "  mede ");
        pt(" ولازم ٥١٢×٥١٢\n",
                "  e tem de ser 512x512\n");
        pt(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                "  não tem emoji, e o WhatsApp precisa de um por sticker\n");
        pt("- صورة الباك بتتقرأ من التطبيق التاني كـ ",
                "- a capa é lida nas outras apps como ");
        pt(" ومفروض image/png\n",
                "  e devia ser image/png\n");
        pt("- ستيكر ",
                "- sticker ");
        pt(" بيتقرأ كـ ",
                "  é lido como ");
        pt(" ومفروض image/webp\n",
                "  e devia ser image/webp\n");
        pt(" مش مقروء للتطبيقات التانية (",
                "  não é legível por outras apps (");
        pt(" بايت)\n",
                " bytes)\n");
        pt(" ستيكر · أكبر ستيكر ",
                " stickers · maior sticker ");
        pt(" كيلو · صورة الباك ",
                " KB · capa do pack ");
        pt("الإعدادات",
                "Definições");
        pt("الشكل",
                "Aspeto");
        pt("الثيم",
                "Tema");
        pt("ألوان الموبايل (Material You)",
                "Cores do telefone (Material You)");
        pt("شغّال",
                "Ligado");
        pt("مطفي",
                "Desligado");
        pt("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "As cores do telefone (Material You) precisam de Android 12 ou mais recente.");
        pt("تقني",
                "Técnico");
        pt("قصّ الخلفية",
                "Corte do fundo");
        pt("مطفي — الصورة زي ما هي",
                "Desligado — a foto como está");
        pt("خفيف — بيشيل الخلفية السادة",
                "Leve — tira um fundo liso");
        pt("قوي — بيشيل خلفيات أغمق",
                "Forte — tira fundos mais escuros");
        pt("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "A capa do pack é 96x96 — o tamanho que o WhatsApp pede, e não muda.");
        pt("جودة الملصق",
                "Qualidade do sticker");
        pt("أعلى جودة — تحت ١٠٠ كيلو",
                "Qualidade máxima — abaixo de 100 KB");
        pt("متوازن — أصغر شوية",
                "Equilibrada — um pouco menor");
        pt("أصغر حجم — للصور الكتير",
                "A menor — para muitas fotos");
        pt("إطار أبيض حوالين الملصق",
                "Contorno branco à volta do sticker");
        pt("إيموجي الملصق الجديد",
                "Emoji do sticker novo");
        pt("يدوي — 🙂 وبعدها تغيّره بنفسك",
                "Manual — 🙂 e mudas tu");
        pt("عشوائي — كل صورة بإيموجي مختلف",
                "Aleatório — um emoji diferente de cada vez");
        pt("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "Nenhum — só Telegram, o WhatsApp pede um emoji");
        pt("الحزمة",
                "O pack");
        pt("امسح كل الصور",
                "Apagar todas as fotos");
        pt("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "Isto apaga todas as fotos do pack da app. Tens a certeza?");
        pt("عن التطبيق",
                "Sobre a app");
        pt("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — um pack de stickers para WhatsApp, Telegram e Signal.");
        pt("افتح الإعدادات",
                "Abrir definições");
        pt("جرّب تاني",
                "Tentar de novo");
        pt("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "As fotos ficam no teu telefone. O pack é lido diretamente da app, ");
        pt("ومفيش سيرفر ولا حساب.",
                "e não há servidor nem conta.");
        pt("فاتح",
                "Claro");
        pt("غامق",
                "Escuro");
        pt("زي النظام",
                "Como o sistema");
        pt("قوي",
                "Forte");
        pt("خفيف",
                "Leve");
        pt("أعلى جودة",
                "Qualidade máxima");
        pt("متوازن",
                "Equilibrada");
        pt("أصغر حجم",
                "A menor");
        pt("عشوائي",
                "Aleatório");
        pt("بدون",
                "Nenhum");
        pt("يدوي",
                "Manual");
        pt("حزمة سيجنال — بالتة\n",
                "Pack do Signal — Paletta\n");
        pt("الاسم: ",
                "Nome: ");
        pt("الصاحب: ",
                "Autor: ");
        pt("عدد الملصقات: ",
                "Número de stickers: ");
        pt("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "Os passos (uma vez, num computador):\n");
        pt("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Descarrega o Signal Desktop de signal.org/download e abre-o.\n");
        pt("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Liga-o ao telefone: no telefone Signal ← Definições ← Dispositivos ligados ← ");
        pt("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Ligar um dispositivo novo, e lê o código no ecrã.\n");
        pt("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) No Signal Desktop: File ← Create/Upload Sticker Pack. Abre-se uma página no navegador.\n");
        pt("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Arrasta todos os ficheiros da pasta stickers de uma vez para a página.\n");
        pt("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Escolhe um emoji para cada sticker (o ficheiro emoji.txt tem o que escolheste para cada um).\n");
        pt("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Escreve o nome e o autor acima, e depois Upload.\n");
        pt("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) Depois de carregar tens o link do pack. Abre-o no telefone e o pack instala-se aí.\n\n");
        pt("ملاحظات:\n",
                "Notas:\n");
        pt("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- O Signal aceita WebP ou PNG, 512x512, cada ficheiro abaixo de 300 KB. ");
        pt("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "Os ficheiros na pasta estão feitos exatamente nesse tamanho.\n");
        pt("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- O pack não está preso a nenhuma conta, mas depois de carregado não se pode editar nem apagar. ");
        pt("راجعها قبل الرفع.\n",
                "Vê-o antes de carregar.\n");
        pt("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Os stickers animados do Signal têm de ser APNG, e esta versão não faz isso.\n");
        pt("اختار شكل التطبيق. بيتغير على طول.",
                "Escolhe o aspeto da app. Muda logo.");
        pt("فاتح — ورق وحبر",
                "Claro — papel e tinta");
        pt("غامق — ليل",
                "Escuro — noite");
        pt("زي النظام — بيمشي مع تليفونك",
                "Como o sistema — segue o telefone");
        pt("أضِف",
                "Adicionar");
        pt("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Usa as cores do teu fundo em vez de papel e tinta.");
        pt("اختار اللغة",
                "Escolher a língua");
        pt("اللغة",
                "Língua");
        pt("لغة التطبيق",
                "Língua da app");
        pt("قريبًا",
                "em breve");
        pt("الترجمة للغة دي لسه. هتيجي في تحديث.",
                "Esta língua ainda não está traduzida. Chega numa atualização.");
        pt("بالتة بتتكلم عربي. تحب تغيّر اللغة؟",
                "O Paletta fala árabe. Queres outra língua?");
    }

    static {
        // Appearance screen and painted icons, December 2026.
        pt("المظهر",
                "Aparência");
        pt("وضع المظهر",
                "Modo de aparência");
        pt("أزرار زجاجية فوق الخلفية",
                "Botões de vidro sobre o fundo");
        pt("ألوان ديناميكية",
                "Cores dinâmicas");
        pt("بتاخد ألوان من نظام تليفونك",
                "Usa as cores do sistema do teu telefone");
        pt("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "As cores dinâmicas precisam de Android 12 ou mais recente.");
        pt("الخلفية",
                "Fundo");
        pt("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "Aparece atrás dos botões de vidro. A pintura é a predefinida, ou escolhe uma foto do telefone.");
        pt("صورة من تليفونك",
                "Foto do teu telefone");
        pt("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "Não consegui ler essa imagem. Tenta outra.");
        pt("ستايل الزجاج",
                "Estilo do vidro");
        pt("قد إيه اللوحة بتبان من ورا الأزرار.",
                "Quanto da pintura se vê atrás dos botões.");
        pt("شفاف",
                "Transparente");
        pt("مجمّد",
                "Fosco");
        pt("ملوّن",
                "Tingido");
        pt("دخاني",
                "Fumado");
        pt("الافتراضي",
                "Predefinido");
        pt("أيقونة التطبيق",
                "Ícone da app");
        pt("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "Todos pintados a óleo. Escolhe o que gostares; o ícone muda logo.");
        pt("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Ícone alterado. Vê o ecrã inicial.");
        pt("مقدرتش أغير الأيقونة على التليفون ده.",
                "Não consegui mudar o ícone neste telefone.");
        pt("اللوحة",
                "A pintura");
        pt("ليل",
                "Noite");
        pt("ذهبي",
                "Dourado");
        pt("عنّابي",
                "Vermelho sangue");
        pt("صورتك",
                "A tua foto");
        pt("شمس",
                "Girassol");
        pt("قطة",
                "Gato");
        pt("زنبق",
                "Lírio");
        pt("الأساسية",
                "Principal");
        pt("من غير زجاج",
                "Sem vidro");
        pt("زجاج شفاف",
                "Vidro transparente");
        pt("زجاج مجمّد",
                "Vidro fosco");
        pt("زجاج ملوّن",
                "Vidro tingido");
        pt("زجاج دخاني",
                "Vidro fumado");
        pt("زجاج افتراضي",
                "Vidro predefinido");
    }
    static {
        pt("أساسي",
                "Básico");
        pt("الملصقات",
                "Stickers");
        pt("عام",
                "Geral");
        pt("من صورة... لملصق",
                "De uma foto... a um sticker");
        pt("أنشئ الحزمة",
                "Criar o pacote");
        pt("شكل الإيموجي",
                "Estilo de emoji");
        pt("عادي",
                "Normal");
        pt("قديم",
                "Antigo");
        pt("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "Isto só muda como os emoji aparecem dentro do app. O que é enviado para WhatsApp, Telegram e Signal é o mesmo caractere, e cada app desenha do seu jeito.");
    }
}
