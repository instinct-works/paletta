package com.instinct.balatta;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

import java.io.File;

/**
 * A plain read-only window onto the sticker files for other apps (Telegram, the
 * share sheet). No readPermission here on purpose: the WhatsApp provider is locked
 * to WhatsApp, and Telegram has to be able to open these URIs with the grant we
 * hand it.
 */
public class ShareProvider extends ContentProvider {

    static final String AUTHORITY = "com.instinct.balatta.share";

    static Uri uriFor(String fileName) {
        return Uri.parse("content://" + AUTHORITY + "/" + Uri.encode(fileName));
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        String name = uri.getLastPathSegment();
        if (name != null && name.toLowerCase().endsWith(".png")) {
            return "image/png";
        }
        if (name != null && name.toLowerCase().endsWith(".zip")) {
            return "application/zip";
        }
        return "image/webp";
    }

    @Override
    public AssetFileDescriptor openAssetFile(Uri uri, String mode) {
        File file = resolve(uri);
        if (file == null) {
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
        File file = resolve(uri);
        if (file == null) {
            return null;
        }
        try {
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY);
        } catch (Exception ex) {
            return null;
        }
    }

    private File resolve(Uri uri) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String name = uri.getLastPathSegment();
        if (name == null || name.isEmpty() || name.contains("/") || name.contains("..")) {
            return null;
        }
        PackStore pack = PackStore.load(context);
        if (!name.equals(pack.trayFile) && !pack.stickers.contains(name)
                && !name.startsWith("export_")) {
            return null;
        }
        File file = PackStore.file(context, name);
        return file.exists() ? file : null;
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
