package com.instinct.balatta;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;

import java.io.File;
import java.nio.ByteBuffer;

/**
 * The trimmed piece of a video, sound and all, copied out as its own MP4. The sticker itself
 * cannot carry audio (WhatsApp's animated stickers are silent), so when he asks to keep the
 * sound this is what keeps it: the same window of the clip, its own tracks copied rather than
 * re-encoded, which is fast and loses nothing.
 */
final class ClipTrim {

    private ClipTrim() {
    }

    static boolean save(Context c, Uri uri, File out, long fromMs, long toMs) {
        MediaExtractor extractor = new MediaExtractor();
        MediaMuxer muxer = null;
        try {
            extractor.setDataSource(c, uri, null);
            int tracks = extractor.getTrackCount();
            int[] map = new int[tracks];
            int added = 0;
            for (int i = 0; i < tracks; i++) {
                map[i] = -1;
            }
            muxer = new MediaMuxer(out.getAbsolutePath(),
                    MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
            for (int i = 0; i < tracks; i++) {
                MediaFormat format = extractor.getTrackFormat(i);
                String mime = format.getString(MediaFormat.KEY_MIME);
                if (mime == null) {
                    continue;
                }
                if (!mime.startsWith("video/") && !mime.startsWith("audio/")) {
                    continue;
                }
                map[i] = muxer.addTrack(format);
                added++;
            }
            if (added == 0) {
                return false;
            }
            muxer.start();
            long fromUs = fromMs * 1000;
            long toUs = toMs <= 0 ? Long.MAX_VALUE : toMs * 1000;
            ByteBuffer buffer = ByteBuffer.allocateDirect(1 << 20);
            MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
            for (int i = 0; i < tracks; i++) {
                if (map[i] < 0) {
                    continue;
                }
                extractor.selectTrack(i);
                extractor.seekTo(fromUs, MediaExtractor.SEEK_TO_NEXT_SYNC);
                while (true) {
                    int size = extractor.readSampleData(buffer, 0);
                    if (size < 0) {
                        break;
                    }
                    long time = extractor.getSampleTime();
                    if (time > toUs) {
                        break;
                    }
                    info.offset = 0;
                    info.size = size;
                    info.presentationTimeUs = Math.max(0, time - fromUs);
                    info.flags = extractor.getSampleFlags()
                            == MediaExtractor.SAMPLE_FLAG_SYNC ? MediaCodec.BUFFER_FLAG_KEY_FRAME : 0;
                    muxer.writeSampleData(map[i], buffer, info);
                    if (!extractor.advance()) {
                        break;
                    }
                }
                extractor.unselectTrack(i);
            }
            return out.length() > 0;
        } catch (Throwable ex) {
            return false;
        } finally {
            try {
                extractor.release();
            } catch (Throwable ignored) {
                // nothing to release
            }
            if (muxer != null) {
                try {
                    muxer.stop();
                } catch (Throwable ignored) {
                    // never started
                }
                try {
                    muxer.release();
                } catch (Throwable ignored) {
                    // nothing to release
                }
            }
        }
    }
}
