package com.instinct.balatta;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

import java.util.ArrayList;

/** The handovers: WhatsApp reads the pack from our provider, Telegram takes the files. */
final class Export {

    static final String WA_CONSUMER = "com.whatsapp";
    static final String WA_BUSINESS = "com.whatsapp.w4b";
    static final String TELEGRAM = "org.telegram.messenger";

    private Export() {
    }

    static boolean installed(Context context, String pkg) {
        try {
            context.getPackageManager().getPackageInfo(pkg, 0);
            return true;
        } catch (PackageManager.NameNotFoundException ex) {
            return false;
        } catch (Exception ex) {
            return false;
        }
    }

    static Intent whatsapp(PackStore pack) {
        Intent intent = new Intent("com.whatsapp.intent.action.ENABLE_STICKER_PACK");
        intent.putExtra("sticker_pack_id", PackStore.IDENTIFIER);
        intent.putExtra("sticker_pack_authority", StickerProvider.AUTHORITY);
        String name = pack.title == null ? "" : pack.title.trim();
        if (name.isEmpty()) {
            name = Lang.t("بالتة");
        }
        intent.putExtra("sticker_pack_name", name);
        return intent;
    }

    /** The sticker files as content URIs any app can read, with the grant attached. */
    private static ArrayList<Uri> shareUris(Context context, PackStore pack, String targetPackage) {
        ArrayList<Uri> uris = new ArrayList<Uri>();
        for (String name : pack.stickers) {
            Uri uri = ShareProvider.uriFor(name);
            uris.add(uri);
            if (targetPackage != null) {
                try {
                    context.grantUriPermission(targetPackage, uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                                    | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                } catch (Exception ignored) {
                    // A grant that fails leaves the read to the intent flags.
                }
            }
        }
        return uris;
    }

    private static void attachStreams(Intent intent, ArrayList<Uri> uris) {
        intent.putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris);
        if (!uris.isEmpty()) {
            ClipData clip = ClipData.newRawUri("stickers", uris.get(0));
            for (int i = 1; i < uris.size(); i++) {
                clip.addItem(new ClipData.Item(uris.get(i)));
            }
            intent.setClipData(clip);
        }
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
    }

    /**
     * Telegram's importer. Telegram's own sample does not work as shipped: the read
     * grant has to be handed to Telegram explicitly for every URI, otherwise it opens
     * and silently does nothing.
     */
    static Intent telegram(Context context, PackStore pack) {
        Intent intent = new Intent("org.telegram.messenger.CREATE_STICKER_PACK");
        ArrayList<Uri> uris = shareUris(context, pack, TELEGRAM);
        ArrayList<String> emojis = new ArrayList<String>();
        for (int i = 0; i < uris.size(); i++) {
            String emoji = i < pack.emojis.size() ? pack.emojis.get(i) : "";
            emojis.add(emoji == null || emoji.trim().isEmpty() ? "\uD83D\uDE42" : emoji);
        }
        attachStreams(intent, uris);
        intent.putStringArrayListExtra("STICKER_EMOJIS", emojis);
        intent.putExtra("IMPORTER", context.getPackageName());
        intent.setType("image/*");
        return intent;
    }

    /** The route that always works: hand the files to any app, e.g. Telegram's @Stickers. */
    static Intent shareFiles(Context context, PackStore pack) {
        Intent intent = new Intent(Intent.ACTION_SEND_MULTIPLE);
        ArrayList<Uri> uris = shareUris(context, pack, null);
        attachStreams(intent, uris);
        intent.setType("image/*");
        return intent;
    }

    /** Opens the @Stickers chat, where a pack can be made by hand in a few taps. */
    static Intent stickersBot() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/Stickers"));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        return intent;
    }
}
