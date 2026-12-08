package com.instinct.balatta;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;

import java.io.File;

/**
 * The provider WhatsApp reads the pack through. URI shapes and column names are
 * fixed by WhatsApp's sticker contract; do not rename them.
 */
public class StickerProvider extends ContentProvider {

    static final String AUTHORITY = "com.instinct.balatta.stickers";

    static final String PACK_IDENTIFIER = "sticker_pack_identifier";
    static final String PACK_NAME = "sticker_pack_name";
    static final String PACK_PUBLISHER = "sticker_pack_publisher";
    static final String PACK_ICON = "sticker_pack_icon";
    static final String PLAY_STORE_LINK = "android_play_store_link";
    static final String IOS_STORE_LINK = "ios_app_download_link";
    static final String PUBLISHER_EMAIL = "sticker_pack_publisher_email";
    static final String PUBLISHER_WEBSITE = "sticker_pack_publisher_website";
    static final String PRIVACY_POLICY = "sticker_pack_privacy_policy_website";
    static final String LICENSE = "sticker_pack_license_agreement_website";
    static final String IMAGE_DATA_VERSION = "image_data_version";
    static final String AVOID_CACHE = "whatsapp_will_not_cache_stickers";
    static final String ANIMATED = "animated_sticker_pack";

    static final String STICKER_FILE_NAME = "sticker_file_name";
    static final String STICKER_EMOJI = "sticker_emoji";
    static final String STICKER_ACCESSIBILITY = "sticker_accessibility_text";

    private static final String METADATA = "metadata";
    private static final String STICKERS = "stickers";
    private static final String STICKERS_ASSET = "stickers_asset";

    private static final int METADATA_ALL = 1;
    private static final int METADATA_ONE = 2;
    private static final int STICKERS_LIST = 3;
    private static final int STICKERS_ASSET_FILE = 4;

    private static final UriMatcher MATCHER = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        MATCHER.addURI(AUTHORITY, METADATA, METADATA_ALL);
        MATCHER.addURI(AUTHORITY, METADATA + "/*", METADATA_ONE);
        MATCHER.addURI(AUTHORITY, STICKERS + "/*", STICKERS_LIST);
        MATCHER.addURI(AUTHORITY, STICKERS_ASSET + "/*/*", STICKERS_ASSET_FILE);
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        PackStore pack = PackStore.load(context);
        int code = MATCHER.match(uri);
        if (code == METADATA_ALL || code == METADATA_ONE) {
            MatrixCursor cursor = new MatrixCursor(new String[]{
                    PACK_IDENTIFIER, PACK_NAME, PACK_PUBLISHER, PACK_ICON,
                    PLAY_STORE_LINK, IOS_STORE_LINK, PUBLISHER_EMAIL,
                    PUBLISHER_WEBSITE, PRIVACY_POLICY, LICENSE,
                    IMAGE_DATA_VERSION, AVOID_CACHE, ANIMATED});
            if (code == METADATA_ONE) {
                String identifier = uri.getLastPathSegment();
                if (identifier == null || !identifier.equals(PackStore.IDENTIFIER)) {
                    return cursor;
                }
            }
            cursor.addRow(new Object[]{
                    PackStore.IDENTIFIER,
                    TextUtils.isEmpty(pack.title) ? Lang.t("بالتة") : pack.title,
                    TextUtils.isEmpty(pack.author) ? Lang.t("بالتة") : pack.author,
                    pack.trayFile,
                    "",
                    "",
                    "",
                    "",
                    "",
                    "",
                    version(pack),
                    0,
                    pack.animated ? 1 : 0});
            return cursor;
        }
        if (code == STICKERS_LIST) {
            MatrixCursor cursor = new MatrixCursor(
                    new String[]{STICKER_FILE_NAME, STICKER_EMOJI, STICKER_ACCESSIBILITY});
            String identifier = uri.getLastPathSegment();
            if (identifier != null && identifier.equals(PackStore.IDENTIFIER)) {
                for (int i = 0; i < pack.stickers.size(); i++) {
                    String emoji = i < pack.emojis.size() ? pack.emojis.get(i) : "\uD83D\uDE42";
                    cursor.addRow(new Object[]{pack.stickers.get(i), emoji, ""});
                }
            }
            return cursor;
        }
        throw new IllegalArgumentException("unknown uri " + uri);
    }

    @Override
    public AssetFileDescriptor openAssetFile(Uri uri, String mode) {
        int code = MATCHER.match(uri);
        if (code != STICKERS_ASSET_FILE) {
            return null;
        }
        File file = resolve(uri);
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            ParcelFileDescriptor pfd = ParcelFileDescriptor.open(file,
                    ParcelFileDescriptor.MODE_READ_ONLY);
            return new AssetFileDescriptor(pfd, 0, file.length());
        } catch (Exception ex) {
            return null;
        }
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) {
        int code = MATCHER.match(uri);
        if (code != STICKERS_ASSET_FILE) {
            return null;
        }
        File file = resolve(uri);
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY);
        } catch (Exception ex) {
            return null;
        }
    }

    @Override
    public String getType(Uri uri) {
        int code = MATCHER.match(uri);
        if (code == METADATA_ALL) {
            return "vnd.android.cursor.dir/vnd." + AUTHORITY + "." + METADATA;
        }
        if (code == METADATA_ONE) {
            return "vnd.android.cursor.item/vnd." + AUTHORITY + "." + METADATA;
        }
        if (code == STICKERS_LIST) {
            return "vnd.android.cursor.dir/vnd." + AUTHORITY + "." + STICKERS;
        }
        if (code == STICKERS_ASSET_FILE) {
            return isTray(uri) ? "image/png" : "image/webp";
        }
        throw new IllegalArgumentException("unknown uri " + uri);
    }

    /** WhatsApp reads this column as an integer, so never hand it a string. */
    private int version(PackStore pack) {
        try {
            int value = Integer.parseInt(pack.dataVersion);
            return value > 0 ? value : 1;
        } catch (Exception ex) {
            return 1;
        }
    }

    private boolean isTray(Uri uri) {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        java.util.List<String> segments = uri.getPathSegments();
        if (segments.size() != 3) {
            return false;
        }
        return segments.get(2).equals(PackStore.load(context).trayFile);
    }

    private File resolve(Uri uri) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        java.util.List<String> segments = uri.getPathSegments();
        if (segments.size() != 3) {
            return null;
        }
        String identifier = segments.get(1);
        String fileName = segments.get(2);
        if (!PackStore.IDENTIFIER.equals(identifier) || fileName == null
                || fileName.contains("/") || fileName.contains("..")) {
            return null;
        }
        PackStore pack = PackStore.load(context);
        if (!fileName.equals(pack.trayFile) && !pack.stickers.contains(fileName)) {
            return null;
        }
        return PackStore.file(context, fileName);
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        throw new UnsupportedOperationException("read only");
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException("read only");
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException("read only");
    }
}
