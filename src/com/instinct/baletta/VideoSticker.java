package com.instinct.balatta;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Turns a picked video into an animated WebP at WhatsApp's limits: 512x512, under
 * 500KB, ten seconds at most.
 *
 * The frames come from the phone's own decoder and the phone's own WebP encoder. The
 * animation is assembled here, in the open WebP container format, so the app carries
 * no native library and has nothing to load wrong. The layout follows the reference
 * sticker the owner sent: VP8X with the animation and alpha flags, an ANIM chunk that
 * loops forever, and one full-canvas ANMF chunk per frame.
 */
final class VideoSticker {

    static final int OK = 0;
    static final int NO_LIB = 1;
    static final int NO_DECODE = 2;
    static final int TOO_BIG = 3;
    static final int OTHER = 4;

    static final int MAX_BYTES = 500 * 1024;
    static final long MAX_MS = 10_000;
    private static final int BUDGET = 470 * 1024;
    private static final int MAX_FRAMES = 120;

    /** The smallest animation the last run produced, for the message when nothing fits. */
    static long bestBytes;

    private VideoSticker() {
    }

    static int encode(Context c, Uri video, File out) {
        return encode(c, video, out, 0, -1);
    }

    /** The same, over one segment of the video: fromMs to toMs, -1 meaning "to the end". */
    static int encode(Context c, Uri video, File out, long fromMs, long toMs) {
        bestBytes = 0;
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        File temp = null;
        try {
            try {
                retriever.setDataSource(c, video);
            } catch (Throwable direct) {
                temp = copy(c, video);
                if (temp == null) {
                    return NO_DECODE;
                }
                retriever.setDataSource(temp.getAbsolutePath());
            }
            long durationMs = duration(retriever);
            if (durationMs <= 0 && temp == null) {
                // Some pickers hand over a stream the retriever cannot time. A copy on
                // disk usually works where the descriptor did not.
                temp = copy(c, video);
                if (temp != null) {
                    try {
                        retriever.release();
                    } catch (Throwable ignored) {
                        // nothing left to release
                    }
                    retriever = new MediaMetadataRetriever();
                    retriever.setDataSource(temp.getAbsolutePath());
                    durationMs = duration(retriever);
                }
            }
            if (durationMs <= 0) {
                return NO_DECODE;
            }

            long startMs = Math.max(0, Math.min(fromMs, Math.max(0, durationMs - 300)));
            long endMs = toMs <= startMs ? durationMs : Math.min(toMs, durationMs);
            long usable = Math.min(endMs - startMs, MAX_MS);
            // Smoothness first: aim for about 72 frames like the reference sticker,
            // then give up frames only when the quality needed to fit gets too low.
            int start = Math.round(72_000f / usable);
            start = Math.max(4, Math.min(25, start));
            float[] factors = {1f, 1f, 1f, 0.85f, 0.7f, 0.55f, 0.4f};
            int[] qualities = {50, 38, 28, 22, 20, 18, 16};
            int decoded = 0;
            for (int i = 0; i < factors.length; i++) {
                int rate = Math.max(4, Math.round(start * factors[i]));
                int frames = (int) Math.max(3, usable * rate / 1000);
                frames = Math.min(frames, MAX_FRAMES);
                long step = Math.max(1, usable / frames);
                List<byte[]> encoded = encodeFrames(retriever, startMs, usable, frames, step,
                        qualities[i]);
                if (encoded == null) {
                    continue;
                }
                decoded = encoded.size();
                byte[] animation = buildAnimation(encoded, (int) Math.max(20, step),
                        PackStore.STICKER_PX, PackStore.STICKER_PX);
                if (animation == null) {
                    continue;
                }
                if (bestBytes == 0 || animation.length < bestBytes) {
                    bestBytes = animation.length;
                }
                if (animation.length <= MAX_BYTES && writeFile(out, animation)) {
                    return OK;
                }
            }
            return decoded > 0 ? TOO_BIG : NO_DECODE;
        } catch (Throwable ex) {
            return OTHER;
        } finally {
            try {
                retriever.release();
            } catch (Throwable ignored) {
                // the retriever may already be gone
            }
            if (temp != null) {
                temp.delete();
            }
        }
    }

    private static long duration(MediaMetadataRetriever retriever) {
        try {
            String text = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            return text == null ? 0 : Long.parseLong(text.trim());
        } catch (Throwable ex) {
            return 0;
        }
    }

    /** Frames as single-image WebP files, or null when they cannot fit the budget. */
    private static List<byte[]> encodeFrames(MediaMetadataRetriever retriever, long fromMs,
                                             long usable, int frames, long step, int quality) {
        Bitmap.CompressFormat format = Build.VERSION.SDK_INT >= 30
                ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
        List<byte[]> out = new ArrayList<byte[]>();
        long total = 0;
        for (int i = 0; i < frames; i++) {
            long at = fromMs + Math.min(usable - 1, i * step);
            Bitmap frame = retriever.getFrameAtTime(at * 1000, MediaMetadataRetriever.OPTION_CLOSEST);
            if (frame == null) {
                frame = retriever.getFrameAtTime(at * 1000,
                        MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
            }
            if (frame == null) {
                continue;
            }
            Bitmap square = PackStore.render(frame, 1f, 0.5f, 0.5f, PackStore.STICKER_PX);
            frame.recycle();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            square.compress(format, quality, buffer);
            square.recycle();
            byte[] bytes = buffer.toByteArray();
            if (bytes.length == 0) {
                continue;
            }
            total += bytes.length;
            if (total > BUDGET) {
                return null;
            }
            out.add(bytes);
        }
        return out.size() >= 2 ? out : null;
    }

    private static boolean writeFile(File out, byte[] data) {
        FileOutputStream stream = null;
        try {
            stream = new FileOutputStream(out);
            stream.write(data);
            stream.flush();
            return true;
        } catch (Throwable ex) {
            return false;
        } finally {
            close(stream);
        }
    }

    // ---- the WebP animation container ------------------------------------------------

    private static byte[] buildAnimation(List<byte[]> frames, int frameMs, int width, int height) {
        boolean[] alpha = new boolean[1];
        List<byte[]> payloads = new ArrayList<byte[]>();
        for (byte[] frame : frames) {
            byte[] chunks = frameChunks(frame, alpha);
            if (chunks == null) {
                return null;
            }
            payloads.add(chunks);
        }
        if (payloads.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream body = new ByteArrayOutputStream();
        int flags = 0x02 | (alpha[0] ? 0x10 : 0);
        chunkHeader(body, "VP8X", 10);
        body.write(flags);
        body.write(0);
        body.write(0);
        body.write(0);
        u24(body, width - 1);
        u24(body, height - 1);
        chunkHeader(body, "ANIM", 6);
        body.write(0);
        body.write(0);
        body.write(0);
        body.write(0);
        body.write(0);
        body.write(0);
        for (int i = 0; i < payloads.size(); i++) {
            byte[] chunks = payloads.get(i);
            int size = 16 + chunks.length;
            chunkHeader(body, "ANMF", size);
            u24(body, 0);
            u24(body, 0);
            u24(body, width - 1);
            u24(body, height - 1);
            u24(body, frameMs);
            // The first frame replaces the canvas, the rest blend over it, which is
            // what the reference sticker does.
            body.write(i == 0 ? 0x02 : 0x00);
            body.write(chunks, 0, chunks.length);
            if ((size & 1) == 1) {
                body.write(0);
            }
        }
        byte[] content = body.toByteArray();
        ByteArrayOutputStream file = new ByteArrayOutputStream();
        file.write('R');
        file.write('I');
        file.write('F');
        file.write('F');
        u32(file, 4 + content.length);
        file.write('W');
        file.write('E');
        file.write('B');
        file.write('P');
        file.write(content, 0, content.length);
        return file.toByteArray();
    }

    /** The picture data of one frame file, ready to sit inside an ANMF chunk. */
    private static byte[] frameChunks(byte[] webp, boolean[] alpha) {
        if (webp.length < 16
                || webp[0] != 'R' || webp[1] != 'I' || webp[2] != 'F' || webp[3] != 'F'
                || webp[8] != 'W' || webp[9] != 'E' || webp[10] != 'B' || webp[11] != 'P') {
            return null;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int pos = 12;
        while (pos + 8 <= webp.length) {
            int size = le32(webp, pos + 4);
            if (size < 0 || pos + 8 + size > webp.length) {
                return null;
            }
            boolean keep = false;
            if (webp[pos] == 'A' && webp[pos + 1] == 'L' && webp[pos + 2] == 'P'
                    && webp[pos + 3] == 'H') {
                keep = true;
                alpha[0] = true;
            } else if (webp[pos] == 'V' && webp[pos + 1] == 'P' && webp[pos + 2] == '8') {
                keep = true;
            }
            if (keep) {
                out.write(webp, pos, 8 + size);
                if ((size & 1) == 1) {
                    out.write(0);
                }
            }
            pos += 8 + size + (size & 1);
        }
        return out.size() > 0 ? out.toByteArray() : null;
    }

    private static void chunkHeader(ByteArrayOutputStream out, String fourcc, int size) {
        for (int i = 0; i < 4; i++) {
            out.write(fourcc.charAt(i));
        }
        u32(out, size);
    }

    private static void u24(ByteArrayOutputStream out, int value) {
        out.write(value & 0xFF);
        out.write((value >>> 8) & 0xFF);
        out.write((value >>> 16) & 0xFF);
    }

    private static void u32(ByteArrayOutputStream out, int value) {
        out.write(value & 0xFF);
        out.write((value >>> 8) & 0xFF);
        out.write((value >>> 16) & 0xFF);
        out.write((value >>> 24) & 0xFF);
    }

    private static int le32(byte[] data, int at) {
        return (data[at] & 0xFF) | ((data[at + 1] & 0xFF) << 8)
                | ((data[at + 2] & 0xFF) << 16) | ((data[at + 3] & 0xFF) << 24);
    }

    // ---- reading the video ----------------------------------------------------------

    private static File copy(Context c, Uri video) {
        InputStream in = null;
        FileOutputStream out = null;
        try {
            in = c.getContentResolver().openInputStream(video);
            if (in == null) {
                return null;
            }
            File file = File.createTempFile("balatta_video", ".mp4", c.getCacheDir());
            out = new FileOutputStream(file);
            byte[] buffer = new byte[64 * 1024];
            int n;
            while ((n = in.read(buffer)) > 0) {
                out.write(buffer, 0, n);
            }
            out.flush();
            return file;
        } catch (Throwable ex) {
            return null;
        } finally {
            close(in);
            close(out);
        }
    }

    private static void close(Closeable stream) {
        try {
            if (stream != null) {
                stream.close();
            }
        } catch (Throwable ignored) {
            // nothing to do about a failed close
        }
    }
}
