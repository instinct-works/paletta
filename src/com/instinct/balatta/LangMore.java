package com.instinct.balatta;

import java.util.HashMap;
import java.util.Map;

/**
 * Spanish. Same keys as the Arabic original, so a missing line reads in English
 * rather than showing the wrong language.
 */
final class LangMore {

    private static final Map<String, String> ES = new HashMap<String, String>();

    private LangMore() {
    }

    static String get(String code, String arabic) {
        if ("es".equals(code)) {
            return ES.get(arabic);
        }
        if ("de".equals(code)) {
            return LangDe.get(arabic);
        }
        if ("it".equals(code)) {
            return LangIt.get(arabic);
        }
        if ("pt".equals(code)) {
            return LangPt.get(arabic);
        }
        if ("fa".equals(code)) {
            return LangFa.get(arabic);
        }
        if ("zh".equals(code)) {
            return LangZh.get(arabic);
        }
        if ("ja".equals(code)) {
            return LangJa.get(arabic);
        }
        if ("fr".equals(code)) {
            return LangFr.get(arabic);
        }
        return null;
    }

    private static void es(String arabic, String spanish) {
        ES.put(arabic, spanish);
    }

    static {
        es("ظبّط الصورة",
                "Encuadrar la foto");
        es("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين.",
                "Arrastra la foto para elegir la parte que será el sticker, y pellizca para acercar.");
        es("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك.",
                "El cuadrado es lo que se envía. El original se queda en tu teléfono.");
        es("زي الأصل",
                "Como el original");
        es("تم",
                "Hecho");
        es("بيحفظ…",
                "Guardando…");
        es("مقدرتش أحفظ. جرّب تاني.",
                "No se pudo guardar. Inténtalo otra vez.");
        es("تمام",
                "OK");
        es("إلغاء",
                "Cancelar");
        es("بالتة",
                "Paletta");
        es("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.",
                "Necesito acceso a las fotos para mostrarlas. Sin el permiso no puedo leer la galería.");
        es("صور تليفونك",
                "Tus fotos");
        es("صور",
                "Fotos");
        es("فيديو",
                "Vídeo");
        es("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة.",
                "Toca las fotos que quieras. Lo que tiene ✓ ya está en el pack.");
        es("أضف الصور",
                "Añadir fotos");
        es("مفيش فيديو في الاستوديو، أو مش قادر أوصله.",
                "No hay vídeos en la galería, o no puedo llegar a ellos.");
        es("مفيش صور في الاستوديو، أو مش قادر أوصلها.",
                "No hay fotos en la galería, o no puedo llegar a ellas.");
        es("أضف ",
                "Añadir ");
        es(" صورة",
                " fotos");
        es("ابدأ بصور: اضغط + واختار الصور اللي تحبها.",
                "Empieza con fotos: toca + y elige las que te gusten.");
        es("الحزمة جاهزة على تليفونك.",
                "El pack está listo en tu teléfono.");
        es("١",
                "1");
        es("اختار صورك",
                "Elige tus fotos");
        es("٢",
                "2");
        es("اعمل حزمة واحدة",
                "Haz un solo pack");
        es("اسم الحزمة",
                "Nombre del pack");
        es("مثال: ستيكرز الشلة",
                "Por ejemplo: stickers del grupo");
        es("الاسم اللي يتكتب تحت الحزمة",
                "El nombre que se ve debajo del pack");
        es("اسمك أو اسم الشلة",
                "Tu nombre o el del grupo");
        es("أنشئ حزمة الملصقات",
                "Crear el pack de stickers");
        es("٣",
                "3");
        es("شارك",
                "Compartir");
        es("واتساب",
                "WhatsApp");
        es("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع.",
                "El pack se lee desde la app en tu teléfono, sin subirlo.");
        es("أضِف على واتساب",
                "Añadir a WhatsApp");
        es("تيليجرام",
                "Telegram");
        es("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد.",
                "Telegram crea el pack en tu cuenta cuando lo confirmas.");
        es("أرسِل لتليجرام",
                "Enviar a Telegram");
        es("سيجنال",
                "Signal");
        es("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر.",
                "Signal no tiene subida desde el teléfono. La app prepara el pack para el ordenador.");
        es("جهّز حزمة سيجنال",
                "Preparar el pack de Signal");
        es("الخطوات وليه لازم كمبيوتر",
                "Los pasos, y por qué hace falta un ordenador");
        es("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ",
                "Las fotos se quedan en tu teléfono. Cuando las envías tú mismo a Telegram, llegan a Telegram, ");
        es("وغير كده مفيش سيرفر ومفيش حساب.",
                "y por lo demás no hay servidor ni cuenta.");
        es("أضف صور",
                "Añadir fotos");
        es("ستوديو ستيكرز — واتساب · تليجرام · سيجنال",
                "Estudio de stickers — WhatsApp · Telegram · Signal");
        es("مسح",
                "Vaciar");
        es(" من ",
                " de ");
        es(" · دوس على الصورة تغيّر إيموجيها، ودوس على ✕ تشيلها",
                " · toca una foto para cambiar su emoji, toca ✕ para quitarla");
        es("جاهز",
                "Listo");
        es("محتاج ٣ صور",
                "Faltan 3 fotos");
        es("محتاج صور",
                "Faltan fotos");
        es("جاهز للتصدير",
                "Listo para exportar");
        es("كمّل الحزمة",
                "Terminar el pack");
        es("مفيش حاجة تتمسح.",
                "No hay nada que vaciar.");
        es("اتمسح كله. ابدأ من جديد.",
                "Todo vaciado. Empieza de nuevo.");
        es("أمسح كل الصور؟",
                "¿Borrar todas las fotos?");
        es("هتمسح ",
                "Esto borra ");
        es(" ملصق من الحزمة. الاسم زي ما هو.",
                " stickers del pack. El nombre se queda.");
        es("لا",
                "No");
        es("امسح",
                "Borrar");
        es("متسألنيش تاني",
                "No volver a preguntar");
        es("أشيل الصورة دي من الحزمة؟",
                "¿Quitar esta foto del pack?");
        es("سيبها",
                "Déjala");
        es("شيلها",
                "Quitarla");
        es("اتشالت. الحزمة اتحدّثت.",
                "Quitada. El pack está actualizado.");
        es("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف.",
                "Los 30 están usados. Quita uno antes de añadir.");
        es("مش قادر أفتح الاستوديو.",
                "No puedo abrir la galería.");
        es("الصورة اتظبطت.",
                "Encuadre guardado.");
        es("تمت الإضافة",
                "Añadido");
        es("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز.",
                "Añadido a WhatsApp. Abre WhatsApp y elígelo en los stickers.");
        es("واتساب رفض",
                "WhatsApp lo rechazó");
        es("واتساب رفض الحزمة",
                "WhatsApp rechazó el pack");
        es("\n\nالفحص من جوه التطبيق:\n",
                "\n\nComprobado dentro de la app:\n");
        es("واتساب رفض الحزمة.",
                "WhatsApp rechazó el pack.");
        es("اتلغت",
                "Cancelado");
        es("الإضافة اتلغت، والحزمة زي ما هي.",
                "Cancelado, y el pack se queda igual.");
        es("بجهز الصور…",
                "Preparando las fotos…");
        es("تم إنشاء ٠ من ",
                "Hechos 0 de ");
        es(" ملصق",
                " stickers");
        es("تم إنشاء ",
                "Hechos ");
        es("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر.",
                "Esas fotos ya están en el pack, no se repiten.");
        es("مقدرتش أضيف الصور. جرب صور تانية.",
                "No pude añadir las fotos. Prueba con otras.");
        es("اتضاف ",
                "Añadidos: ");
        es("، واتخطى ",
                ", saltados: ");
        es(" مكرر.",
                " repetidos.");
        es(" ملصق.",
                " stickers.");
        es("بجهّز الفيديو… (ممكن ياخد كام ثانية)",
                "Preparando el vídeo… (puede tardar unos segundos)");
        es("بسحب الفريمات وأعمل WebP متحرك",
                "Sacando los fotogramas a un WebP animado");
        es("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس.",
                "Vídeo animado añadido. El pack es animado ahora, y eso solo vale en WhatsApp.");
        es("الفيديو ده موجود في الحزمة أصلاً.",
                "Ese vídeo ya está en el pack.");
        es("مقدرتش أطلع الستيكر من الفيديو ده.",
                "No pude hacer un sticker con ese vídeo.");
        es("مشكلة في النسخة",
                "Un fallo en esta versión");
        es("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ",
                "El codificador de vídeo no está en la versión de tu teléfono, así que ningún vídeo ");
        es("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية.",
                "se va a convertir. Es un fallo de la compilación, no del vídeo, y se arregla en la próxima versión.");
        es("مقدرتش أقرأ الفيديو",
                "No pude leer el vídeo");
        es("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ",
                "La app no puede abrir este vídeo. Prueba uno de la galería del teléfono, ");
        es("مش من تطبيق تاني.",
                "no de otra app.");
        es("الفيديو تقيل على واتساب",
                "El vídeo pesa demasiado para WhatsApp");
        es("أصغر نسخة طلعت ",
                "La versión más pequeña salió en ");
        es(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ",
                " KB, y WhatsApp deja 500 KB para un sticker animado. ");
        es("جرّب فيديو أقصر أو حركة أهدى.",
                "Prueba un vídeo más corto o con menos movimiento.");
        es("الفيديو مش نافع",
                "Ese vídeo no sirve");
        es("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه.",
                "Algo falló al convertir el vídeo. Prueba otro, y si vuelve a pasar mándame el vídeo.");
        es("الحزمة فيها صور ثابتة",
                "El pack tiene fotos fijas");
        es("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ",
                "WhatsApp pide que el pack sea todo animado o todo fijo. ");
        es("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟",
                "¿Borro las fotos fijas y empiezo un pack animado?");
        es("امسح وابدأ",
                "Borrar y empezar");
        es("الحزمة اتفضت. أضف فيديوهات.",
                "El pack está vacío. Añade vídeos.");
        es("محتاج صور الأول.",
                "Primero necesitas fotos.");
        es("الحزمة جاهزة: ",
                "El pack está listo: ");
        es("الحزمة فيها حاجة ناقصة",
                "Al pack le falta algo");
        es("ظبط الحاجات اللي فوق وبعدين جرّب تاني.",
                "Arregla lo de arriba y vuelve a intentarlo.");
        es("محتاج ٣ صور على الأقل قبل الإرسال.",
                "Necesitas al menos 3 fotos antes de enviar.");
        es("مفيش واتساب على الجهاز.",
                "No hay WhatsApp en este teléfono.");
        es("واتساب بيسأل: تحب تضيف الحزمة؟ · ",
                "WhatsApp pregunta: ¿añadir el pack? · ");
        es("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب.",
                "WhatsApp se negó a abrir. Inténtalo tras actualizar WhatsApp.");
        es("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك.",
                "Un pack animado es solo de WhatsApp. Telegram quiere vídeo WebM, no WebP animado.");
        es("مفيش تليجرام على الجهاز.",
                "No hay Telegram en este teléfono.");
        es("تم الفتح",
                "Abierto");
        es("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية.",
                "Telegram debería abrir su pantalla de packs. Si no aparece nada, usa la forma manual.");
        es("تعذّر الفتح",
                "No se pudo abrir");
        es("تليجرام مقبلش الطلب ده.",
                "Telegram no aceptó esa petición.");
        es("تيليجرام — الطريقة اليدوية",
                "Telegram — la forma manual");
        es("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n",
                "Esta forma siempre funciona porque pasa dentro de Telegram:\n\n");
        es("١) اضغط \"",
                "1) Toca \"");
        es("٢) ابعت /newpack واكتب اسم الحزمة.\n",
                "2) Envía /newpack y escribe el nombre del pack.\n");
        es("٣) ارجع هنا واضغط \"",
                "3) Vuelve aquí y toca \"");
        es("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n",
                ", elige Telegram ← @Stickers y envía todas las fotos.\n");
        es("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك.",
                "4) Por último envía /publish, elige un emoji, y el pack es tuyo.");
        es("افتح @Stickers",
                "Abrir @Stickers");
        es("مش لاقي تيليجرام يفتح الرابط.",
                "No encuentro Telegram para abrir el enlace.");
        es("إغلاق",
                "Cerrar");
        es("شارك الصور",
                "Compartir las fotos");
        es("مفيش صور تتبعت.",
                "No hay fotos que enviar.");
        es("ابعت الصور لـ",
                "Envía las fotos a");
        es("اختار تيليجرام، وبعدها @Stickers.",
                "Elige Telegram, y luego @Stickers.");
        es("مفيش تطبيق يقدر يستقبل الصور.",
                "Ninguna app puede recibir las fotos.");
        es("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:",
                "El emoji es lo que la gente busca en WhatsApp. Elige uno:");
        es("الإيموجي اتغير.",
                "Emoji cambiado.");
        es("صورة ",
                "Foto ");
        es("شيل الصورة",
                "Quitar la foto");
        es("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور.",
                "Signal quiere stickers animados en APNG, y eso aún no está. Hazlo con fotos.");
        es("بيجهّز…",
                "Preparando…");
        es("بجهّز حزمة سيجنال…",
                "Preparando el pack de Signal…");
        es("تعذّر",
                "Falló");
        es("مقدرتش أجهز الملف.",
                "No pude preparar el archivo.");
        es("مقدرتش أجهز الملف: ",
                "No pude preparar el archivo: ");
        es("تم التجهيز",
                "Listo");
        es("الملف جاهز: ",
                "El archivo está listo: ");
        es(" كيلو.",
                " KB.");
        es("حزمة سيجنال جاهزة",
                "El pack de Signal está listo");
        es("الملف فيه:\n",
                "El archivo tiene:\n");
        es("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n",
                "· cada sticker suelto, 512x512 y menos de 300 KB\n");
        es("· صورة غلاف\n",
                "· una imagen de portada\n");
        es("· ملف الإيموجي اللي اخترته لكل ملصق\n",
                "· el archivo de emojis con tu elección para cada sticker\n");
        es("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n",
                "· un STEPS.txt con los pasos, el nombre y el autor\n\n");
        es("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ",
                "Manda el archivo a un ordenador (Drive, o WhatsApp a ti mismo), y luego: ");
        es("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ",
                "Signal Desktop ← File ← Create/Upload Sticker Pack ← arrastra los archivos de ");
        es("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n",
                "la carpeta stickers ← elige el emoji ← escribe el nombre ← Upload.\n\n");
        es("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت.",
                "Tras subirlo tendrás un enlace; ábrelo en tu teléfono y el pack se instala.");
        es("شارك الملف",
                "Compartir el archivo");
        es("حزمة سيجنال — بالتة",
                "Pack de Signal — Paletta");
        es("ابعت الملف لـ",
                "Envía el archivo a");
        es("اختار درايف أو واتساب لنفسك.",
                "Elige Drive, o WhatsApp a ti mismo.");
        es("مفيش تطبيق يقدر يبعت الملف.",
                "Ninguna app puede enviar el archivo.");
        es("سيجنال — ليه كمبيوتر؟",
                "Signal — ¿por qué un ordenador?");
        es("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ",
                "Signal lo dice: el pack se crea en el Signal Sticker Pack Creator, ");
        es("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ",
                "que abre Signal Desktop, y el escritorio tiene que estar vinculado a tu teléfono primero. ");
        es("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ",
                "No hay subida desde Android, y las formas que lo fingen entran con tu cuenta y tu número, y eso no es ");
        es("حاجة أعملها في حسابك.\n\n",
                "algo que yo haga en tu cuenta.\n\n");
        es("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ",
                "Así que la app hace lo que se puede desde el teléfono: prepara el pack entero al tamaño ");
        es("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ",
                "de Signal (512x512, cada archivo por debajo de 300 KB, una portada y un emoji para cada sticker). ");
        es("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ",
                "Lo demás es una sesión en un ordenador: vincular el escritorio con un código QR desde tu teléfono, ");
        es("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ",
                "File ← Create/Upload Sticker Pack, arrastrar los archivos, elegir el emoji, ");
        es("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n",
                "escribir el nombre, Upload. Después el pack está en tu teléfono y el ordenador ya no hace falta.\n\n");
        es("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح.",
                "Ojo: una vez subido, un pack no se puede editar ni borrar.");
        es("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ",
                "Signal no es como los otros: el pack se crea en sus servidores, así que la app ");
        es("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ",
                "tendría que conectarse a tu Signal como hace Signal Desktop — un escaneo QR desde otra ");
        es("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ",
                "pantalla, y luego desconectar.\n\nEso no está en esta versión todavía. WhatsApp y Telegram funcionan ");
        es("من غير أي ربط.",
                "sin ninguna conexión.");
        es("- عدد الستيكرز ",
                "- número de stickers ");
        es(" ولازم بين ٣ و٣٠\n",
                "  y tiene que estar entre 3 y 30\n");
        es("- اسم الباك فاضي\n",
                "- el nombre del pack está vacío\n");
        es("- اسم الباك أطول من ١٢٨ حرف\n",
                "- el nombre del pack pasa de 128 caracteres\n");
        es("- اسم صاحب الباك فاضي\n",
                "- el autor está vacío\n");
        es("- اسم صاحب الباك أطول من ١٢٨ حرف\n",
                "- el autor pasa de 128 caracteres\n");
        es("- معرّف الباك فيه حروف مرفوضة\n",
                "- el id del pack tiene caracteres que WhatsApp rechaza\n");
        es("- صورة الباك (tray) مش موجودة\n",
                "- falta la portada del pack (tray)\n");
        es("- صورة الباك أكبر من ٥٠ كيلو (",
                "- la portada del pack pasa de 50 KB (");
        es(" كيلو)\n",
                " KB)\n");
        es("- صورة الباك مقاسها ",
                "- la portada del pack mide ");
        es(" ولازم بين ٢٤ و٥١٢\n",
                "  y tiene que estar entre 24 y 512\n");
        es("ستيكر ",
                "Sticker ");
        es(" مش موجود\n",
                "  falta\n");
        es(" أكبر من ",
                "  pasa de ");
        es(" كيلو (",
                " KB (");
        es(" مش WebP سليم\n",
                "  no es un WebP válido\n");
        es(" مقاسه ",
                "  mide ");
        es(" ولازم ٥١٢×٥١٢\n",
                "  y tiene que ser 512x512\n");
        es(" من غير إيموجي، وواتساب محتاج إيموجي لكل ستيكر\n",
                "  no tiene emoji, y WhatsApp necesita uno por sticker\n");
        es("- صورة الباك بتتقرأ من التطبيق التاني كـ ",
                "- la portada se lee en otras apps como ");
        es(" ومفروض image/png\n",
                "  y debería ser image/png\n");
        es("- ستيكر ",
                "- sticker ");
        es(" بيتقرأ كـ ",
                "  se lee como ");
        es(" ومفروض image/webp\n",
                "  y debería ser image/webp\n");
        es(" مش مقروء للتطبيقات التانية (",
                "  no es legible por otras apps (");
        es(" بايت)\n",
                " bytes)\n");
        es(" ستيكر · أكبر ستيكر ",
                " stickers · sticker más grande ");
        es(" كيلو · صورة الباك ",
                " KB · portada del pack ");
        es("الإعدادات",
                "Ajustes");
        es("الشكل",
                "Aspecto");
        es("الثيم",
                "Tema");
        es("ألوان الموبايل (Material You)",
                "Colores del teléfono (Material You)");
        es("شغّال",
                "Activado");
        es("مطفي",
                "Desactivado");
        es("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث.",
                "Los colores del teléfono (Material You) necesitan Android 12 o más nuevo.");
        es("تقني",
                "Técnico");
        es("قصّ الخلفية",
                "Recorte del fondo");
        es("مطفي — الصورة زي ما هي",
                "Desactivado — la foto tal cual");
        es("خفيف — بيشيل الخلفية السادة",
                "Ligero — quita un fondo liso");
        es("قوي — بيشيل خلفيات أغمق",
                "Fuerte — quita fondos más oscuros");
        es("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير.",
                "La portada del pack es 96x96 — el tamaño que pide WhatsApp, y no cambia.");
        es("جودة الملصق",
                "Calidad del sticker");
        es("أعلى جودة — تحت ١٠٠ كيلو",
                "Máxima calidad — menos de 100 KB");
        es("متوازن — أصغر شوية",
                "Equilibrada — algo más pequeña");
        es("أصغر حجم — للصور الكتير",
                "La más pequeña — para muchas fotos");
        es("إطار أبيض حوالين الملصق",
                "Borde blanco alrededor del sticker");
        es("إيموجي الملصق الجديد",
                "Emoji del sticker nuevo");
        es("يدوي — 🙂 وبعدها تغيّره بنفسك",
                "Manual — 🙂 y lo cambias tú");
        es("عشوائي — كل صورة بإيموجي مختلف",
                "Aleatorio — un emoji distinto cada vez");
        es("بدون — تيليجرام بس، واتساب بيطلب إيموجي",
                "Ninguno — solo Telegram, WhatsApp pide un emoji");
        es("الحزمة",
                "El pack");
        es("امسح كل الصور",
                "Borrar todas las fotos");
        es("هتمسح كل صور الحزمة من التطبيق. متأكد؟",
                "Esto borra todas las fotos del pack de la app. ¿Seguro?");
        es("عن التطبيق",
                "Sobre la app");
        es("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.",
                "Paletta — un pack de stickers para WhatsApp, Telegram y Signal.");
        es("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ",
                "Las fotos se quedan en tu teléfono. El pack se lee directamente de la app, ");
        es("ومفيش سيرفر ولا حساب.",
                "y no hay servidor ni cuenta.");
        es("فاتح",
                "Claro");
        es("غامق",
                "Oscuro");
        es("زي النظام",
                "Como el sistema");
        es("قوي",
                "Fuerte");
        es("خفيف",
                "Ligero");
        es("أعلى جودة",
                "Máxima calidad");
        es("متوازن",
                "Equilibrada");
        es("أصغر حجم",
                "La más pequeña");
        es("عشوائي",
                "Aleatorio");
        es("بدون",
                "Ninguno");
        es("يدوي",
                "Manual");
        es("حزمة سيجنال — بالتة\n",
                "Pack de Signal — Paletta\n");
        es("الاسم: ",
                "Nombre: ");
        es("الصاحب: ",
                "Autor: ");
        es("عدد الملصقات: ",
                "Número de stickers: ");
        es("الخطوات (مرة واحدة، من على كمبيوتر):\n",
                "Los pasos (una vez, desde un ordenador):\n");
        es("١) نزّل سيجنال ديسكتوب من signal.org/download وشغّله.\n",
                "1) Descarga Signal Desktop de signal.org/download y ábrelo.\n");
        es("٢) اربطه بتليفونك: من تليفونك سيجنال ← الإعدادات ← الأجهزة المرتبطة ← ",
                "2) Vincúlalo a tu teléfono: en tu teléfono Signal ← Ajustes ← Dispositivos vinculados ← ");
        es("ربط جهاز جديد، وامسح الكود اللي على الشاشة.\n",
                "Vincular un dispositivo nuevo, y escanea el código de la pantalla.\n");
        es("٣) من سيجنال ديسكتوب: File ← Create/Upload Sticker Pack. هيفتح صفحة في المتصفح.\n",
                "3) En Signal Desktop: File ← Create/Upload Sticker Pack. Se abre una página en el navegador.\n");
        es("٤) اسحب ملفات مجلد stickers كلها مرة واحدة على الصفحة.\n",
                "4) Arrastra todos los archivos de la carpeta stickers de una vez a la página.\n");
        es("٥) اختار إيموجي لكل ملصق (الملف emoji.txt فيه الإيموجي اللي اخترته لكل واحد).\n",
                "5) Elige un emoji para cada sticker (el archivo emoji.txt tiene el que elegiste para cada uno).\n");
        es("٦) اكتب الاسم والصاحب اللي فوق، وبعدين Upload.\n",
                "6) Escribe el nombre y el autor de arriba, y luego Upload.\n");
        es("٧) بعد الرفع هتلاقي لينك الحزمة. افتحه على تليفونك، والحزمة تتثبت هناك.\n\n",
                "7) Tras subirlo tendrás el enlace del pack. Ábrelo en tu teléfono y el pack se instala ahí.\n\n");
        es("ملاحظات:\n",
                "Notas:\n");
        es("- سيجنال بيقبل ملفات WebP أو PNG، ٥١٢×٥١٢، وكل ملف أقل من ٣٠٠ كيلو. ",
                "- Signal acepta WebP o PNG, 512x512, cada archivo por debajo de 300 KB. ");
        es("الملفات اللي في المجلد معمولة على المقاس ده بالظبط.\n",
                "Los archivos de la carpeta están hechos justo a esa medida.\n");
        es("- الحزمة مش مربوطة بحساب، لكن بعد ما تترفع مش ممكن تتعدل أو تتمسح. ",
                "- El pack no está atado a ninguna cuenta, pero una vez subido no se puede editar ni borrar. ");
        es("راجعها قبل الرفع.\n",
                "Revísalo antes de subirlo.\n");
        es("- الستيكرز المتحركة في سيجنال لازم APNG، ومش مدعومة في النسخة دي.\n",
                "- Los stickers animados de Signal tienen que ser APNG, y esta versión no lo hace.\n");
        es("اختار شكل التطبيق. بيتغير على طول.",
                "Elige el aspecto de la app. Cambia al momento.");
        es("فاتح — ورق وحبر",
                "Claro — papel y tinta");
        es("غامق — ليل",
                "Oscuro — noche");
        es("زي النظام — بيمشي مع تليفونك",
                "Como el sistema — sigue a tu teléfono");
        es("أضِف",
                "Añadir");
        es("بياخد ألوان خلفية تليفونك بدل الورق والحبر.",
                "Toma los colores de tu fondo en vez de papel y tinta.");
        es("اختار اللغة",
                "Elegir el idioma");
        es("اللغة",
                "Idioma");
        es("لغة التطبيق",
                "Idioma de la app");
        es("قريبًا",
                "pronto");
        es("الترجمة للغة دي لسه. هتيجي في تحديث.",
                "Este idioma aún no está traducido. Llega en una actualización.");
        es("بالتة بتتكلم عربي. تحب تغيّر اللغة؟",
                "Paletta habla árabe. ¿Quieres otro idioma?");
        es("افتح الإعدادات",
                "Abrir los ajustes");
        es("جرّب تاني",
                "Reintentar");
    }

    static {
        // Appearance screen and painted icons, December 2026.
        es("المظهر",
                "Apariencia");
        es("وضع المظهر",
                "Modo de apariencia");
        es("أزرار زجاجية فوق الخلفية",
                "Botones de cristal sobre el fondo");
        es("ألوان ديناميكية",
                "Colores dinámicos");
        es("بتاخد ألوان من نظام تليفونك",
                "Usa los colores del sistema de tu teléfono");
        es("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.",
                "Los colores dinámicos necesitan Android 12 o posterior.");
        es("الخلفية",
                "Fondo");
        es("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، أو اختار صورة من تليفونك.",
                "Se ve detrás de los botones de cristal. El cuadro es el de por defecto, o elige una foto de tu teléfono.");
        es("صورة من تليفونك",
                "Foto de tu teléfono");
        es("مقدرتش أقرأ الصورة. جرّب صورة تانية.",
                "No pude leer esa imagen. Prueba con otra.");
        es("ستايل الزجاج",
                "Estilo del cristal");
        es("قد إيه اللوحة بتبان من ورا الأزرار.",
                "Cuánto se ve del cuadro detrás de los botones.");
        es("شفاف",
                "Transparente");
        es("مجمّد",
                "Escarchado");
        es("ملوّن",
                "Tintado");
        es("دخاني",
                "Ahumado");
        es("الافتراضي",
                "Predeterminado");
        es("أيقونة التطبيق",
                "Icono de la app");
        es("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة بتتغير على طول.",
                "Todos pintados al óleo. Elige el que te guste; el icono cambia al momento.");
        es("الأيقونة اتغيرت. شوف الشاشة الرئيسية.",
                "Icono cambiado. Mira la pantalla de inicio.");
        es("مقدرتش أغير الأيقونة على التليفون ده.",
                "No pude cambiar el icono en este teléfono.");
        es("اللوحة",
                "El cuadro");
        es("ليل",
                "Noche");
        es("ذهبي",
                "Dorado");
        es("عنّابي",
                "Rojo sangre");
        es("صورتك",
                "Tu foto");
        es("شمس",
                "Girasol");
        es("قطة",
                "Gato");
        es("زنبق",
                "Lirio");
        es("الأساسية",
                "Principal");
        es("من غير زجاج",
                "Sin cristal");
        es("زجاج شفاف",
                "Cristal transparente");
        es("زجاج مجمّد",
                "Cristal escarchado");
        es("زجاج ملوّن",
                "Cristal tintado");
        es("زجاج دخاني",
                "Cristal ahumado");
        es("زجاج افتراضي",
                "Cristal predeterminado");
    }
    static {
        es("أساسي",
                "Básico");
        es("الملصقات",
                "Stickers");
        es("عام",
                "General");
        es("من صورة... لملصق",
                "De una foto... a un sticker");
        es("أنشئ الحزمة",
                "Crear el paquete");
        es("شكل الإيموجي",
                "Estilo de emoji");
        es("عادي",
                "Normal");
        es("قديم",
                "Antiguo");
        es("الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.",
                "Esto solo cambia cómo se ven los emoji dentro de la app. Lo que se envía a WhatsApp, Telegram y Signal es el mismo carácter, y cada app lo dibuja a su manera.");
    }
}
