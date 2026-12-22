package com.instinct.balatta;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/**
 * The questions the app never asked about a video: which piece of it becomes the sticker, and
 * whether the sound is kept. The sticker itself is always silent, because WhatsApp's animated
 * stickers carry no audio; keeping the sound saves the trimmed clip beside it as a video he can
 * send on its own.
 */
final class VideoOptions {

    interface Callback {
        void onReady(long startMs, long endMs, boolean keepSound);
    }

    private static final long MAX_MS = 10_000;
    private static final long MIN_MS = 500;

    private VideoOptions() {
    }

    static void show(final Activity a, final Uri uri, final Callback callback) {
        long duration = durationMs(a, uri);
        if (duration <= 0) {
            duration = MAX_MS;
        }
        final long total = duration;
        final long maxEnd = Math.min(total, MAX_MS);

        LinearLayout content = new LinearLayout(a);
        content.setOrientation(LinearLayout.VERTICAL);

        ImageView preview = new ImageView(a);
        preview.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap frame = firstFrame(a, uri);
        if (frame != null) {
            preview.setImageBitmap(frame);
        }
        Ui.roundClip(preview, Ui.dp(a, 14));
        LinearLayout.LayoutParams previewParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(a, 150));
        content.addView(preview, previewParams);

        final TextView range = new TextView(a);
        range.setTextSize(14);
        range.setTypeface(Ui.label());
        range.setTextColor(Ui.theme.ink);
        range.setGravity(Gravity.CENTER);
        range.setPadding(0, Ui.dp(a, 10), 0, 0);
        content.addView(range);

        final SeekBar from = bar(a);
        final SeekBar to = bar(a);
        from.setMax((int) total);
        to.setMax((int) total);
        from.setProgress(0);
        to.setProgress((int) maxEnd);

        content.addView(label(a, Lang.t("من")));
        content.addView(from);
        content.addView(label(a, Lang.t("لحد")));
        content.addView(to);

        final long[] window = new long[]{0, maxEnd};
        final Runnable paint = new Runnable() {
            @Override
            public void run() {
                long start = from.getProgress();
                long end = to.getProgress();
                if (end - start < MIN_MS) {
                    end = start + MIN_MS;
                    if (end > total) {
                        end = total;
                        start = Math.max(0, end - MIN_MS);
                        from.setProgress((int) start);
                    }
                    to.setProgress((int) end);
                }
                if (end - start > MAX_MS) {
                    end = start + MAX_MS;
                    to.setProgress((int) end);
                }
                window[0] = start;
                window[1] = end;
                range.setText(seconds(start) + "  ←  " + seconds(end)
                        + "   (" + seconds(end - start) + ")");
            }
        };

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                paint.run();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        };
        from.setOnSeekBarChangeListener(listener);
        to.setOnSeekBarChangeListener(listener);
        paint.run();

        TextView soundLabel = label(a, Lang.t("الصوت"));
        soundLabel.setPadding(0, Ui.dp(a, 12), 0, Ui.dp(a, 6));
        content.addView(soundLabel);

        final LinearLayout segment = new LinearLayout(a);
        segment.setOrientation(LinearLayout.HORIZONTAL);
        segment.setBackground(Ui.matte(Ui.theme.field, Ui.dp(a, 14)));
        int gap = Ui.dp(a, 3);
        segment.setPadding(gap, gap, gap, gap);
        final boolean[] keep = new boolean[]{false};
        final TextView mute = option(a, Lang.t("مكتوم"));
        final TextView sound = option(a, Lang.t("بصوته"));
        segment.addView(mute);
        segment.addView(sound);
        content.addView(segment);
        final Runnable paintSound = new Runnable() {
            @Override
            public void run() {
                mute.setTextColor(keep[0] ? Ui.theme.inkSoft : Ui.theme.onAccent);
                mute.setBackground(Ui.matte(keep[0] ? 0x00000000 : Ui.theme.accent,
                        Ui.dp(a, 12)));
                sound.setTextColor(keep[0] ? Ui.theme.onAccent : Ui.theme.inkSoft);
                sound.setBackground(Ui.matte(keep[0] ? Ui.theme.accent : 0x00000000,
                        Ui.dp(a, 12)));
            }
        };
        mute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                keep[0] = false;
                paintSound.run();
            }
        });
        sound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                keep[0] = true;
                paintSound.run();
            }
        });
        paintSound.run();

        TextView note = new TextView(a);
        note.setText(Lang.t("الستيكر نفسه من غير صوت، لأن واتساب كده. لو خليت الصوت، "
                + "بيتحفظ معاك المقطع بصوته كفيديو تقدر تبعته لوحده."));
        note.setTextSize(12);
        note.setTextColor(Ui.theme.inkSoft);
        note.setPadding(0, Ui.dp(a, 10), 0, 0);
        content.addView(note);

        Dialogs.build(a)
                .title(Lang.t("الفيديو"))
                .body(Lang.t("اختار الجزء اللي يعجبك، وقرر الصوت."))
                .content(content)
                .negative(Lang.t("إلغاء"), null)
                .positive(Lang.t("اعمل الستيكر"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        callback.onReady(window[0], window[1], keep[0]);
                    }
                })
                .show();
    }

    private static SeekBar bar(Activity a) {
        SeekBar bar = new SeekBar(a);
        bar.setProgressTintList(ColorStateList.valueOf(Ui.theme.accent));
        bar.setThumbTintList(ColorStateList.valueOf(Ui.theme.accent));
        bar.setPadding(Ui.dp(a, 4), Ui.dp(a, 6), Ui.dp(a, 4), Ui.dp(a, 6));
        return bar;
    }

    private static TextView label(Activity a, String text) {
        TextView view = new TextView(a);
        view.setText(text);
        view.setTextSize(13);
        view.setTypeface(Ui.label());
        view.setTextColor(Ui.theme.inkSoft);
        view.setPadding(0, Ui.dp(a, 6), 0, 0);
        return view;
    }

    private static TextView option(Activity a, String text) {
        TextView view = new TextView(a);
        view.setText(text);
        view.setTextSize(15);
        view.setTypeface(Ui.label());
        view.setGravity(Gravity.CENTER);
        view.setPadding(0, Ui.dp(a, 10), 0, Ui.dp(a, 10));
        view.setClickable(true);
        view.setLayoutParams(new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        return view;
    }

    private static String seconds(long ms) {
        return String.format(java.util.Locale.US, "%.1f", ms / 1000f);
    }

    private static long durationMs(Activity a, Uri uri) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(a, uri);
            String value = retriever.extractMetadata(
                    MediaMetadataRetriever.METADATA_KEY_DURATION);
            return value == null ? 0 : Long.parseLong(value);
        } catch (Throwable ex) {
            return 0;
        } finally {
            try {
                retriever.release();
            } catch (Throwable ignored) {
                // nothing to release
            }
        }
    }

    private static Bitmap firstFrame(Activity a, Uri uri) {
        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(a, uri);
            return retriever.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
        } catch (Throwable ex) {
            return null;
        } finally {
            try {
                retriever.release();
            } catch (Throwable ignored) {
                // nothing to release
            }
        }
    }
}
