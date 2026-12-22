package com.instinct.balatta;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Outline;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.InputStream;

/**
 * Appearance: the way سُكات does it. Light or dark, glass buttons over a painted background,
 * the phone's own colours, the background itself, five glass styles, and the launcher icon.
 */
public class AppearanceActivity extends Activity {

    private static final int REQ_PHOTO = 9101;

    private LinearLayout column;
    private ScrollView scrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Ui.apply(this);
        Lang.apply(this);
        getWindow().getDecorView().setLayoutDirection(Lang.rtl(this)
                ? android.view.View.LAYOUT_DIRECTION_RTL
                : android.view.View.LAYOUT_DIRECTION_LTR);
        setTheme(Ui.theme.dark
                ? android.R.style.Theme_Material_NoActionBar
                : android.R.style.Theme_Material_Light_NoActionBar);
        systemBars();
        setContentView(build());
    }

    @Override
    protected void onResume() {
        super.onResume();
        Ui.apply(this);
    }

    private void systemBars() {
        Inset.systemBars(this, Ui.theme.dark);
    }

    private View build() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        Backdrop.attach(this, root);

        ScrollView scroll = new ScrollView(this);
        scrollView = scroll;
        scroll.setFillViewport(true);
        column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 18);
        column.setPadding(pad, Ui.dp(this, 24), pad, Ui.dp(this, 32));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Inset.pad(scroll, 0, 0, 0, 0);

        fill(column);
        return root;
    }

    private void refresh() {
        Ui.apply(this);
        if (column == null) {
            return;
        }
        final int keep = scrollView == null ? 0 : scrollView.getScrollY();
        column.removeAllViews();
        fill(column);
        if (scrollView != null) {
            scrollView.post(new Runnable() {
                @Override
                public void run() {
                    scrollView.scrollTo(0, keep);
                }
            });
        }
    }

    private void fill(LinearLayout target) {
        target.addView(header(Lang.t("المظهر")));

        target.addView(modeCard());
        target.addView(iconCard());
        target.addView(backgroundCard());
        target.addView(glassCard());
        target.addView(emojiCard());

        TextView footer = new TextView(this);
        footer.setText(Lang.t("بالتة") + " · " + versionName());
        footer.setTextSize(11);
        footer.setTextColor(Ui.theme.inkSoft);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, Ui.dp(this, 18), 0, 0);
        target.addView(footer);
    }

    // ------------------------------------------------------------------ header

    private View header(String text) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, 0, 0, Ui.dp(this, 16));

        TextView title = new TextView(this);
        title.setText(text);
        title.setTextSize(28);
        title.setTypeface(Ui.display());
        title.setTextColor(Ui.theme.ink);
        row.addView(title, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView back = new TextView(this);
        back.setText("←");
        back.setTextSize(18);
        back.setTextColor(Ui.theme.ink);
        back.setGravity(Gravity.CENTER);
        back.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 18),
                Math.max(1, Ui.dp(this, 1))));
        back.setClickable(true);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        row.addView(back, new LinearLayout.LayoutParams(Ui.dp(this, 40), Ui.dp(this, 40)));
        return row;
    }

    // ------------------------------------------------------------------ emoji style

    private View emojiCard() {
        LinearLayout card = card();
        card.addView(cardTitle(Lang.t("شكل الإيموجي")));
        card.addView(cardNote(Lang.t(
                "الشكل ده بيبان في كل حتة جوه بالتة. اللي بيتبعت لواتساب وتيليجرام وسيجنال هو نفس الحرف، وكل تطبيق بيرسمه بطريقته.")));

        TextView sample = new TextView(this);
        sample.setText("\uD83D\uDE00 \uD83D\uDE02 \uD83E\uDD70 \uD83D\uDC4D \uD83D\uDD25 \uD83C\uDF89");
        sample.setTextSize(22);
        // a fixed box for the sample: the old face carries taller metrics than the system one,
        // so the card used to grow or shrink with the choice and the page moved under him
        sample.setIncludeFontPadding(false);
        sample.setGravity(Gravity.CENTER_VERTICAL);
        sample.setPadding(0, Ui.dp(this, 2), 0, Ui.dp(this, 10));
        Ui.emojiFace(this, sample);
        card.addView(sample, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 36)));

        LinearLayout segment = new LinearLayout(this);
        segment.setOrientation(LinearLayout.HORIZONTAL);
        segment.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 14)));
        int gap = Ui.dp(this, 3);
        segment.setPadding(gap, gap, gap, gap);

        String current = Prefs.emojiStyle(this);
        segment.addView(emojiSegment(Lang.t("عادي"), Prefs.EMOJI_STYLE_NORMAL,
                Prefs.EMOJI_STYLE_NORMAL.equals(current)));
        segment.addView(emojiSegment(Lang.t("قديم"), Prefs.EMOJI_STYLE_OLD,
                Prefs.EMOJI_STYLE_OLD.equals(current)));
        card.addView(segment);
        return card;
    }

    private View emojiSegment(String label, final String style, boolean selected) {
        TextView view = new TextView(this);
        view.setText(label);
        view.setTextSize(14);
        view.setTypeface(Ui.label());
        view.setGravity(Gravity.CENTER);
        view.setTextColor(selected ? Ui.theme.onAccent : Ui.theme.inkSoft);
        view.setBackground(Ui.matte(selected ? Ui.theme.accent : 0x00000000, Ui.dp(this, 12)));
        view.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 10));
        view.setClickable(true);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setEmojiStyle(AppearanceActivity.this, style);
                // stay exactly where his finger is: rebuild in place, keep the scroll
                refresh();
            }
        });
        view.setLayoutParams(new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        return view;
    }

    // ------------------------------------------------------------------ cards

    private LinearLayout card() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        surface(card, 20);
        int p = Ui.dp(this, 14);
        card.setPadding(p, p, p, p);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = Ui.dp(this, 14);
        card.setLayoutParams(params);
        return card;
    }

    /** The home screen's glass, so these cards read the same as the ones they change. */
    private void surface(LinearLayout card, int radiusDp) {
        if (Ui.theme.dark && Prefs.glass(this)) {
            GlassCard glass = new GlassCard(this, Ui.dp(this, radiusDp));
            card.setBackground(glass);
            Ui.glassCard(card, glass);
        } else {
            card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, radiusDp)));
        }
    }

    private TextView cardTitle(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(17);
        view.setTypeface(Ui.display());
        view.setTextColor(Ui.theme.ink);
        return view;
    }

    private TextView cardNote(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(12);
        view.setTextColor(Ui.theme.inkSoft);
        view.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 10));
        return view;
    }

    // ------------------------------------------------------------------ mode

    private View modeCard() {
        LinearLayout card = card();
        card.addView(cardTitle(Lang.t("وضع المظهر")));

        LinearLayout segment = new LinearLayout(this);
        segment.setOrientation(LinearLayout.HORIZONTAL);
        segment.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 14)));
        int gap = Ui.dp(this, 3);
        segment.setPadding(gap, gap, gap, gap);
        LinearLayout.LayoutParams segmentParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        segmentParams.topMargin = Ui.dp(this, 10);
        card.addView(segment, segmentParams);

        segment.addView(segmentButton(Lang.t("فاتح"), Prefs.THEME_LIGHT,
                Prefs.THEME_LIGHT.equals(Prefs.theme(this))));
        segment.addView(segmentButton(Lang.t("غامق"), Prefs.THEME_DARK,
                Prefs.THEME_DARK.equals(Prefs.theme(this))));
        segment.addView(segmentButton(Lang.t("زي النظام"), Prefs.THEME_SYSTEM,
                Prefs.THEME_SYSTEM.equals(Prefs.theme(this))));

        card.addView(divider());

        card.addView(switchRow(Lang.t("أزرار زجاجية فوق الخلفية"), null, Prefs.glass(this),
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Prefs.setGlass(AppearanceActivity.this, !Prefs.glass(AppearanceActivity.this));
                        recreate();
                    }
                }));

        if (Build.VERSION.SDK_INT >= 31) {
            card.addView(switchRow(Lang.t("ألوان ديناميكية"),
                    Lang.t("بتاخد ألوان من نظام تليفونك"), Prefs.materialYou(this),
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Prefs.setMaterialYou(AppearanceActivity.this,
                                    !Prefs.materialYou(AppearanceActivity.this));
                            recreate();
                        }
                    }));
        } else {
            card.addView(cardNote(Lang.t("ألوان ديناميكية محتاجة أندرويد ١٢ أو أحدث.")));
        }
        return card;
    }

    private View segmentButton(String label, final String mode, boolean selected) {
        TextView view = new TextView(this);
        view.setText(label);
        view.setTextSize(14);
        view.setTypeface(Ui.label());
        view.setGravity(Gravity.CENTER);
        view.setTextColor(selected ? Ui.theme.onAccent : Ui.theme.inkSoft);
        view.setBackground(Ui.matte(selected ? Ui.theme.accent : 0x00000000, Ui.dp(this, 12)));
        view.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 10));
        view.setClickable(true);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setTheme(AppearanceActivity.this, mode);
                recreate();
            }
        });
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        view.setLayoutParams(params);
        return view;
    }

    private View divider() {
        View line = new View(this);
        line.setBackgroundColor(Ui.theme.hairline);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, Ui.dp(this, 1)));
        params.topMargin = Ui.dp(this, 12);
        line.setLayoutParams(params);
        return line;
    }

    private View switchRow(String label, String sub, boolean on, View.OnClickListener listener) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 2));
        row.setClickable(true);
        row.setOnClickListener(listener);

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        row.addView(texts, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(15);
        name.setTextColor(Ui.theme.ink);
        texts.addView(name);

        if (sub != null) {
            TextView note = new TextView(this);
            note.setText(sub);
            note.setTextSize(11);
            note.setTextColor(Ui.theme.inkSoft);
            note.setPadding(0, Ui.dp(this, 2), 0, 0);
            texts.addView(note);
        }

        row.addView(toggle(on));
        return row;
    }

    private View toggle(boolean on) {
        FrameLayout box = new FrameLayout(this);
        box.setBackground(Ui.matte(on ? Ui.theme.accent : Ui.theme.outline, Ui.dp(this, 16)));
        FrameLayout.LayoutParams boxParams = new FrameLayout.LayoutParams(Ui.dp(this, 50),
                Ui.dp(this, 30));

        View knob = new View(this);
        knob.setBackground(Ui.matte(on ? 0xFFFFFFFF : Ui.theme.card, Ui.dp(this, 12)));
        FrameLayout.LayoutParams knobParams = new FrameLayout.LayoutParams(Ui.dp(this, 24),
                Ui.dp(this, 24));
        knobParams.gravity = (on ? Gravity.END : Gravity.START) | Gravity.CENTER_VERTICAL;
        knobParams.setMarginStart(Ui.dp(this, 3));
        knobParams.setMarginEnd(Ui.dp(this, 3));
        box.addView(knob, knobParams);
        box.setLayoutParams(boxParams);
        return box;
    }

    // ------------------------------------------------------------------ background

    private View backgroundCard() {
        LinearLayout card = card();
        card.addView(cardTitle(Lang.t("الخلفية")));
        card.addView(cardNote(Lang.t("بتظهر ورا الأزرار الزجاجية. اللوحة هي الافتراضية، "
                + "أو اختار صورة من تليفونك.")));

        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, 0, Ui.dp(this, 4), 0);
        scroll.addView(row, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String chosen = Prefs.backdrop(this);
        String[] keys = {Backdrop.PAINT, Backdrop.BOREAS, Backdrop.NIGHT, Backdrop.OXBLOOD};
        for (final String key : keys) {
            ImageView image = new ImageView(this);
            Backdrop.thumbnail(this, image, key);
            round(image, Ui.dp(this, 12));
            row.addView(tile(image, Backdrop.label(key), key.equals(chosen),
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Prefs.setBackdrop(AppearanceActivity.this, key);
                            recreate();
                        }
                    }));
        }
        if (Backdrop.hasPhoto(this)) {
            ImageView image = new ImageView(this);
            Backdrop.thumbnail(this, image, Backdrop.PHOTO);
            round(image, Ui.dp(this, 12));
            row.addView(tile(image, Backdrop.label(Backdrop.PHOTO),
                    Backdrop.PHOTO.equals(chosen), new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Prefs.setBackdrop(AppearanceActivity.this, Backdrop.PHOTO);
                            recreate();
                        }
                    }));
        }
        row.addView(addTile());
        card.addView(scroll);

        TextView pick = new TextView(this);
        pick.setText(Lang.t("صورة من تليفونك"));
        pick.setTextSize(14);
        pick.setTypeface(Ui.label());
        pick.setGravity(Gravity.CENTER);
        pick.setTextColor(Ui.theme.ink);
        pick.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 14),
                Math.max(1, Ui.dp(this, 1))));
        pick.setClickable(true);
        pick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickPhoto();
            }
        });
        LinearLayout.LayoutParams pickParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 46));
        pickParams.topMargin = Ui.dp(this, 12);
        card.addView(pick, pickParams);
        return card;
    }

    private View tile(View content, String label, boolean selected, View.OnClickListener listener) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER_HORIZONTAL);
        item.setPadding(Ui.dp(this, 3), 0, Ui.dp(this, 3), 0);
        item.setClickable(true);
        item.setOnClickListener(listener);

        FrameLayout frame = new FrameLayout(this);
        frame.setPadding(Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3));
        frame.setBackground(Ui.matteOutline(0x00000000, selected ? Ui.theme.accent
                : 0x00000000, Ui.dp(this, 15), Ui.dp(this, 2)));
        frame.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        item.addView(frame, new LinearLayout.LayoutParams(Ui.dp(this, 62), Ui.dp(this, 90)));

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(10);
        name.setTextColor(selected ? Ui.theme.ink : Ui.theme.inkSoft);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, Ui.dp(this, 4), 0, 0);
        name.setMaxLines(1);
        item.addView(name);
        return item;
    }

    private View addTile() {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER_HORIZONTAL);
        item.setPadding(Ui.dp(this, 3), 0, Ui.dp(this, 3), 0);
        item.setClickable(true);
        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickPhoto();
            }
        });

        TextView plus = new TextView(this);
        plus.setText("+");
        plus.setTextSize(26);
        plus.setTextColor(Ui.theme.inkSoft);
        plus.setGravity(Gravity.CENTER);
        plus.setBackground(Ui.matteOutline(Ui.theme.field, Ui.theme.outline, Ui.dp(this, 15),
                Math.max(1, Ui.dp(this, 1))));
        item.addView(plus, new LinearLayout.LayoutParams(Ui.dp(this, 62), Ui.dp(this, 90)));

        TextView name = new TextView(this);
        name.setText("");
        name.setTextSize(10);
        item.addView(name);
        return item;
    }

    private void pickPhoto() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        try {
            startActivityForResult(intent, REQ_PHOTO);
        } catch (Exception ex) {
            Toast.makeText(this, Lang.t("مش قادر أفتح الاستوديو."), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_PHOTO || resultCode != RESULT_OK || data == null) {
            return;
        }
        Uri uri = data.getData();
        if (uri == null) {
            return;
        }
        try {
            InputStream in = getContentResolver().openInputStream(uri);
            boolean saved = Backdrop.savePhoto(this, in);
            if (saved) {
                Prefs.setBackdrop(this, Backdrop.PHOTO);
                recreate();
            } else {
                Toast.makeText(this, Lang.t("مقدرتش أقرأ الصورة. جرّب صورة تانية."),
                        Toast.LENGTH_SHORT).show();
            }
        } catch (Exception ex) {
            Toast.makeText(this, Lang.t("مقدرتش أقرأ الصورة. جرّب صورة تانية."),
                    Toast.LENGTH_SHORT).show();
        }
    }

    // ------------------------------------------------------------------ glass style

    private View glassCard() {
        LinearLayout card = card();
        card.addView(cardTitle(Lang.t("ستايل الزجاج")));
        card.addView(cardNote(Lang.t("قد إيه اللوحة بتبان من ورا الأزرار.")));

        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        scroll.addView(row, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String chosen = Prefs.glassStyle(this);
        String[] keys = {Prefs.GLASS_DEFAULT, Prefs.GLASS_CLEAR, Prefs.GLASS_FROSTED,
                Prefs.GLASS_TINTED, Prefs.GLASS_SMOKY};
        for (final String key : keys) {
            row.addView(styleTile(key, key.equals(chosen)));
        }
        card.addView(scroll);
        return card;
    }

    private View styleTile(final String key, boolean selected) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER_HORIZONTAL);
        item.setPadding(Ui.dp(this, 3), 0, Ui.dp(this, 3), 0);
        item.setClickable(true);
        item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setGlassStyle(AppearanceActivity.this, key);
                // rebuild in place: recreate() restarted the screen at the top of the page,
                // which made him scroll back down for every style he wanted to try
                refresh();
            }
        });

        FrameLayout frame = new FrameLayout(this);
        frame.setPadding(Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3));
        frame.setBackground(Ui.matteOutline(0x00000000, selected ? Ui.theme.accent
                : 0x00000000, Ui.dp(this, 14), Ui.dp(this, 2)));

        ImageView image = new ImageView(this);
        Backdrop.thumbnail(this, image, Prefs.backdrop(this));
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        round(image, Ui.dp(this, 11));
        frame.addView(image, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        View glass = new View(this);
        glass.setBackground(Ui.matte(glassColour(key), Ui.dp(this, 11)));
        frame.addView(glass, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        View bar = new View(this);
        bar.setBackground(Ui.matte(Ui.theme.ink, Ui.dp(this, 3)));
        FrameLayout.LayoutParams barParams = new FrameLayout.LayoutParams(Ui.dp(this, 26),
                Ui.dp(this, 5));
        barParams.gravity = Gravity.CENTER;
        frame.addView(bar, barParams);

        item.addView(frame, new LinearLayout.LayoutParams(Ui.dp(this, 62), Ui.dp(this, 62)));

        TextView name = new TextView(this);
        name.setText(glassLabel(key));
        name.setTextSize(10);
        name.setTextColor(selected ? Ui.theme.ink : Ui.theme.inkSoft);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, Ui.dp(this, 4), 0, 0);
        item.addView(name);
        return item;
    }

    private int glassColour(String key) {
        Theme t = Theme.current(this);
        if (Prefs.GLASS_CLEAR.equals(key)) {
            return (t.card & 0x00FFFFFF) | 0x66000000;
        }
        if (Prefs.GLASS_FROSTED.equals(key)) {
            return (t.dark ? 0xFF302C38 : 0xFFFBF6EC) | 0xE8000000;
        }
        if (Prefs.GLASS_TINTED.equals(key)) {
            return (t.accent & 0x00FFFFFF) | 0x99000000;
        }
        if (Prefs.GLASS_SMOKY.equals(key)) {
            return 0xC4141218;
        }
        return (t.card & 0x00FFFFFF) | 0xD9000000;
    }

    private String glassLabel(String key) {
        if (Prefs.GLASS_CLEAR.equals(key)) {
            return Lang.t("شفاف");
        }
        if (Prefs.GLASS_FROSTED.equals(key)) {
            return Lang.t("مجمّد");
        }
        if (Prefs.GLASS_TINTED.equals(key)) {
            return Lang.t("ملوّن");
        }
        if (Prefs.GLASS_SMOKY.equals(key)) {
            return Lang.t("دخاني");
        }
        return Lang.t("الافتراضي");
    }

    // ------------------------------------------------------------------ icon

    private View iconCard() {
        LinearLayout card = card();
        card.addView(cardTitle(Lang.t("أيقونة التطبيق")));
        card.addView(cardNote(Lang.t("كلها مرسومة بالزيت. اختار اللي يعجبك، والأيقونة "
                + "بتتغير على طول.")));

        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        scroll.addView(row, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String chosen = Prefs.icon(this);
        for (final String key : LauncherIcon.KEYS) {
            ImageView image = new ImageView(this);
            image.setImageResource(LauncherIcon.icon(key));
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            round(image, Ui.dp(this, 14));
            row.addView(iconTile(image, LauncherIcon.label(key), key.equals(chosen),
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            boolean ok = LauncherIcon.apply(AppearanceActivity.this, key);
                            Toast.makeText(AppearanceActivity.this, Lang.t(ok
                                    ? "الأيقونة اتغيرت. شوف الشاشة الرئيسية."
                                    : "مقدرتش أغير الأيقونة على التليفون ده."),
                                    Toast.LENGTH_SHORT).show();
                            refresh();
                        }
                    }));
        }
        card.addView(scroll);
        return card;
    }

    private View iconTile(View content, String label, boolean selected,
                          View.OnClickListener listener) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER_HORIZONTAL);
        item.setPadding(Ui.dp(this, 3), 0, Ui.dp(this, 3), 0);
        item.setClickable(true);
        item.setOnClickListener(listener);

        FrameLayout frame = new FrameLayout(this);
        frame.setPadding(Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3));
        frame.setBackground(Ui.matteOutline(0x00000000, selected ? Ui.theme.accent
                : 0x00000000, Ui.dp(this, 17), Ui.dp(this, 2)));
        frame.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        item.addView(frame, new LinearLayout.LayoutParams(Ui.dp(this, 62), Ui.dp(this, 62)));

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(10);
        name.setTextColor(selected ? Ui.theme.ink : Ui.theme.inkSoft);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, Ui.dp(this, 4), 0, 0);
        item.addView(name);
        return item;
    }

    // ------------------------------------------------------------------ helpers

    private void round(View view, final int radiusPx) {
        view.setClipToOutline(true);
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline outline) {
                outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(), radiusPx);
            }
        });
    }

    private String versionName() {
        try {
            String v = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            return v == null ? "" : v;
        } catch (Exception e) {
            return "";
        }
    }
}
