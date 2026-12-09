package com.instinct.balatta;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;
import java.util.ArrayList;

/** One screen: pick the pictures, name the pack, share it three ways. */
public class MainActivity extends Activity {

    private static final int REQ_PICK = 11;
    private static final int REQ_WHATSAPP = 12;
    private static final int REQ_SETTINGS = 13;
    private static final int REQ_CROP = 14;
    private static final int REQ_GALLERY = 15;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private PackStore pack;
    private EditText titleInput;
    private EditText authorInput;
    private GridLayout grid;
    private TextView count;
    private TextView progress;
    private TextView status;
    private TextView whatsappState;
    private TextView telegramState;
    private TextView signalState;
    private TextView bottomAction;
    private String themeSignature;
    private boolean busy;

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
        themeSignature = Theme.signature(this);
        applySystemBars();
        pack = PackStore.load(this);
        setContentView(buildScreen());
        renderAll();
        if (!Lang.chosen(this)) {
            handler.post(new Runnable() {
                @Override
                public void run() {
                    Lang.pick(MainActivity.this, true);
                }
            });
        }
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("ابدأ بصور: اضغط + واختار الصور اللي تحبها."));
        } else {
            setStatus(Lang.t("الحزمة جاهزة على تليفونك."));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!Theme.signature(this).equals(themeSignature)) {
            recreate();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveFields();
    }

    private void applySystemBars() {
        Inset.systemBars(this, Ui.theme.dark);
    }

    // ---------------------------------------------------------------- screen

    private View buildScreen() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);

        Backdrop.attach(this, root);

        // The list and the bottom action are two rows of one column, so the button can never
        // land on top of the cards above it.
        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        root.addView(shell, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 20);
        column.setPadding(pad, Ui.dp(this, 26), pad, Ui.dp(this, 24));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        shell.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        column.addView(buildHeader());

        // 1 — pictures
        column.addView(sectionHeader(Lang.t("١"), Lang.t("اختار صورك")));
        column.addView(buildGrid(), blockWrap());
        count = new TextView(this);
        count.setTextSize(12);
        count.setTextColor(Ui.theme.inkSoft);
        count.setPadding(0, Ui.dp(this, 8), 0, 0);
        column.addView(count);
        progress = new TextView(this);
        progress.setTextSize(12);
        progress.setTextColor(Ui.theme.accent);
        progress.setPadding(0, Ui.dp(this, 6), 0, 0);
        progress.setVisibility(View.GONE);
        column.addView(progress);

        // 2 — one pack
        column.addView(sectionHeader(Lang.t("٢"), Lang.t("اعمل حزمة واحدة")));
        column.addView(fieldLabel(Lang.t("اسم الحزمة")));
        titleInput = input(Lang.t("مثال: ستيكرز الشلة"));
        titleInput.setText(pack.title);
        column.addView(titleInput);
        column.addView(fieldLabel(Lang.t("الاسم اللي يتكتب تحت الحزمة")));
        authorInput = input(Lang.t("اسمك أو اسم الشلة"));
        authorInput.setText(pack.author);
        column.addView(authorInput);
        column.addView(primaryButton(Lang.t("أنشئ حزمة الملصقات"), Ui.theme.accent, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createPack();
            }
        }), topGap(16));

        // 3 — share
        column.addView(sectionHeader(Lang.t("٣"), Lang.t("شارك")));
        column.addView(shareCard(Lang.t("واتساب"), Lang.t("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع."),
                Lang.t("أضِف على واتساب"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        addToWhatsApp();
                    }
                }, 1));

        column.addView(shareCard(Lang.t("تيليجرام"), Lang.t("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد."),
                Lang.t("أرسِل لتليجرام"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        sendToTelegram();
                    }
                }, 2));

        LinearLayout signalCard = shareCard(Lang.t("سيجنال"),
                Lang.t("سيجنال مفيش فيه رفع من التليفون. التطبيق بيجهّزلك الحزمة جاهزة للكمبيوتر."),
                Lang.t("جهّز حزمة سيجنال"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        exportSignal();
                    }
                }, 3);
        TextView signalSteps = linkText(Lang.t("الخطوات وليه لازم كمبيوتر"));
        signalSteps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSignalSteps();
            }
        });
        signalCard.addView(signalSteps);
        column.addView(signalCard);

        status = new TextView(this);
        status.setTextSize(12);
        status.setTextColor(Ui.theme.inkSoft);
        status.setPadding(0, Ui.dp(this, 16), 0, Ui.dp(this, 12));
        column.addView(status);

        View rule = new View(this);
        rule.setBackgroundColor(Ui.theme.hairline);
        column.addView(rule, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, Ui.dp(this, 0.6f))));

        TextView footer = new TextView(this);
        footer.setText(Lang.t("الصور بتفضل على تليفونك. لما تبعتهم لتليجرام بنفسك بيوصلوا تيليجرام، ")
                + Lang.t("وغير كده مفيش سيرفر ومفيش حساب."));
        footer.setTextSize(11);
        footer.setTextColor(Ui.theme.inkSoft);
        footer.setPadding(0, Ui.dp(this, 12), 0, 0);
        column.addView(footer);

        // fixed bottom action
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.VERTICAL);
        bar.setPadding(pad, Ui.dp(this, 10), pad, Ui.dp(this, 14));
        bar.setBackgroundColor(Ui.theme.scrim);
        bottomAction = primaryButton(Lang.t("أضف صور"), Ui.theme.accent, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextStep();
            }
        });
        bar.addView(bottomAction, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 56)));
        shell.addView(bar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // clear of the status bar, the navigation bar and any cutout
        Inset.pad(shell, 0, 0, 0, 0);
        return root;
    }

    private View buildHeader() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);

        ImageView mark = new ImageView(this);
        mark.setImageResource(R.drawable.logo_mark);
        mark.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams markParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 46), Ui.dp(this, 46));
        markParams.setMarginEnd(Ui.dp(this, 10));
        row.addView(mark, markParams);

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        row.addView(titles, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView title = new TextView(this);
        title.setText(Lang.t("بالتة"));
        title.setTextSize(38);
        title.setTypeface(Ui.display());
        title.setTextColor(Ui.theme.ink);
        titles.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText(Lang.t("ستوديو ستيكرز — واتساب · تليجرام · سيجنال"));
        subtitle.setTextSize(12);
        subtitle.setTextColor(Ui.theme.inkSoft);
        subtitle.setPadding(0, Ui.dp(this, 1), 0, Ui.dp(this, 6));
        titles.addView(subtitle);

        TextView clearButton = new TextView(this);
        clearButton.setText(Lang.t("مسح"));
        clearButton.setTextSize(12);
        clearButton.setTypeface(Ui.label());
        clearButton.setTextColor(Ui.theme.inkSoft);
        clearButton.setGravity(Gravity.CENTER);
        clearButton.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline,
                Ui.dp(this, 18), Math.max(1, Ui.dp(this, 1))));
        clearButton.setPadding(Ui.dp(this, 14), 0, Ui.dp(this, 14), 0);
        clearButton.setClickable(true);
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearAll();
            }
        });
        LinearLayout.LayoutParams clearParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 40));
        clearParams.setMarginEnd(Ui.dp(this, 8));
        row.addView(clearButton, clearParams);

        TextView gear = new TextView(this);
        gear.setText("⚙");
        gear.setTextSize(20);
        gear.setTextColor(Ui.theme.ink);
        gear.setGravity(Gravity.CENTER);
        gear.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 18),
                Math.max(1, Ui.dp(this, 1))));
        gear.setClickable(true);
        gear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveFields();
                startActivityForResult(new Intent(MainActivity.this, SettingsActivity.class),
                        REQ_SETTINGS);
            }
        });
        LinearLayout.LayoutParams gearParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 40), Ui.dp(this, 40));
        row.addView(gear, gearParams);
        return row;
    }

    private View sectionHeader(String number, String title) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, Ui.dp(this, 24), 0, Ui.dp(this, 10));

        TextView badge = new TextView(this);
        badge.setText(number);
        badge.setTextSize(13);
        badge.setTypeface(Ui.label());
        badge.setTextColor(Ui.theme.onAccent);
        badge.setGravity(Gravity.CENTER);
        badge.setBackground(Ui.matte(Ui.theme.accent, Ui.dp(this, 13)));
        LinearLayout.LayoutParams badgeParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 26), Ui.dp(this, 26));
        badgeParams.setMarginEnd(Ui.dp(this, 10));
        row.addView(badge, badgeParams);

        TextView label = new TextView(this);
        label.setText(title);
        label.setTextSize(20);
        label.setTypeface(Ui.display());
        label.setTextColor(Ui.theme.ink);
        row.addView(label);
        return row;
    }

    private LinearLayout shareCard(String name, String line, String action,
                           View.OnClickListener listener, final int which) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 16)));
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 12));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.bottomMargin = Ui.dp(this, 10);
        card.setLayoutParams(cardParams);

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText(name);
        title.setTextSize(16);
        title.setTypeface(Ui.label());
        title.setTextColor(Ui.theme.ink);
        head.addView(title, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView state = new TextView(this);
        state.setTextSize(11);
        state.setTextColor(Ui.theme.muted);
        head.addView(state);
        card.addView(head);

        TextView subtitle = new TextView(this);
        subtitle.setText(line);
        subtitle.setTextSize(12);
        subtitle.setTextColor(Ui.theme.inkSoft);
        subtitle.setPadding(0, Ui.dp(this, 3), 0, Ui.dp(this, 10));
        card.addView(subtitle);

        TextView button = primaryButton(action, which == 3 ? Ui.theme.muted : Ui.theme.accent,
                listener);
        button.setTextSize(15);
        card.addView(button, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 48)));

        if (which == 1) {
            whatsappState = state;
        } else if (which == 2) {
            telegramState = state;
        } else {
            signalState = state;
        }
        return card;
    }

    private TextView fieldLabel(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(12);
        view.setTypeface(Ui.label());
        view.setTextColor(Ui.theme.inkSoft);
        view.setLetterSpacing(0.06f);
        view.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 6));
        return view;
    }

    private EditText input(String hint) {
        EditText view = new EditText(this);
        view.setHint(hint);
        view.setTextSize(16);
        view.setTypeface(Ui.body());
        view.setTextColor(Ui.theme.ink);
        view.setHintTextColor(Ui.theme.muted);
        view.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 12)));
        view.setPadding(Ui.dp(this, 14), Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 12));
        view.setSingleLine(true);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = Ui.dp(this, 6);
        view.setLayoutParams(params);
        return view;
    }

    private View buildGrid() {
        grid = new GridLayout(this);
        grid.setColumnCount(3);
        return grid;
    }

    private TextView primaryButton(String text, int color, View.OnClickListener listener) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(16);
        view.setTypeface(Ui.label());
        view.setTextColor(Ui.theme.onAccent);
        view.setGravity(Gravity.CENTER);
        view.setBackground(Ui.matte(color, Ui.dp(this, 16)));
        view.setClickable(true);
        view.setFocusable(true);
        view.setOnClickListener(listener);
        return view;
    }

    private TextView linkText(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(12);
        view.setTypeface(Ui.label());
        view.setTextColor(Ui.theme.accent2);
        view.setPadding(0, Ui.dp(this, 10), 0, 0);
        view.setClickable(true);
        return view;
    }

    private LinearLayout.LayoutParams blockWrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private LinearLayout.LayoutParams topGap(int dp) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 56));
        params.topMargin = Ui.dp(this, dp);
        return params;
    }

    // ---------------------------------------------------------------- render

    private void renderAll() {
        renderGrid();
        renderCount();
        renderStates();
        updateBottomAction();
    }

    private void renderGrid() {
        if (grid == null) {
            return;
        }
        grid.removeAllViews();
        int gap = Ui.dp(this, 8);
        int width = getResources().getDisplayMetrics().widthPixels - Ui.dp(this, 40);
        int cell = (width - gap * 2) / 3;

        for (int i = 0; i < pack.stickers.size(); i++) {
            final int index = i;
            FrameLayout holder = new FrameLayout(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = cell;
            params.height = cell;
            params.setMargins(0, 0, gap, gap);
            holder.setLayoutParams(params);

            ImageView image = new ImageView(this);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            image.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 12)));
            File file = PackStore.file(this, pack.stickers.get(i));
            if (file.exists()) {
                image.setImageBitmap(BitmapFactory.decodeFile(file.getAbsolutePath()));
            }
            holder.addView(image, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            holder.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openCrop(index);
                }
            });

            // the emoji sits on the picture as a badge; tapping it opens the emoji sheet
            TextView emojiBadge = new TextView(this);
            emojiBadge.setText(i < pack.emojis.size() ? pack.emojis.get(i) : "");
            emojiBadge.setTextSize(12);
            emojiBadge.setGravity(Gravity.CENTER);
            emojiBadge.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 11)));
            emojiBadge.setClickable(true);
            FrameLayout.LayoutParams emojiParams = new FrameLayout.LayoutParams(
                    Ui.dp(this, 22), Ui.dp(this, 22));
            emojiParams.gravity = Gravity.BOTTOM | Gravity.START;
            emojiParams.bottomMargin = Ui.dp(this, 4);
            emojiParams.setMarginStart(Ui.dp(this, 4));
            emojiBadge.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showEmojiDialog(index);
                }
            });
            holder.addView(emojiBadge, emojiParams);

            TextView badge = new TextView(this);
            badge.setText("\u2715");
            badge.setTextSize(11);
            badge.setTextColor(Ui.theme.onAccent);
            badge.setGravity(Gravity.CENTER);
            badge.setBackground(Ui.matte(Ui.theme.ink, Ui.dp(this, 11)));
            badge.setClickable(true);
            FrameLayout.LayoutParams badgeParams = new FrameLayout.LayoutParams(
                    Ui.dp(this, 22), Ui.dp(this, 22));
            badgeParams.gravity = Gravity.TOP | Gravity.END;
            badgeParams.topMargin = Ui.dp(this, 4);
            badgeParams.setMarginEnd(Ui.dp(this, 4));
            badge.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    confirmRemove(index);
                }
            });
            holder.addView(badge, badgeParams);
            grid.addView(holder);
        }

        TextView add = new TextView(this);
        add.setText("+");
        add.setTextSize(28);
        add.setTextColor(Ui.theme.ink);
        add.setGravity(Gravity.CENTER);
        add.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 12),
                Math.max(1, Ui.dp(this, 1))));
        GridLayout.LayoutParams addParams = new GridLayout.LayoutParams();
        addParams.width = cell;
        addParams.height = cell;
        addParams.setMargins(0, 0, gap, gap);
        add.setLayoutParams(addParams);
        add.setClickable(true);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickImages();
            }
        });
        grid.addView(add);
    }

    private void renderCount() {
        if (count == null) {
            return;
        }
        count.setText(pack.stickers.size() + Lang.t(" من ") + PackStore.MAX_STICKERS
                + Lang.t(" · دوس على الصورة تغيّر إيموجيها، ودوس على \u2715 تشيلها"));
    }

    private void renderStates() {
        if (whatsappState != null && whatsappState.getText().length() == 0) {
            whatsappState.setText(pack.stickers.size() >= PackStore.MIN_STICKERS
                    ? Lang.t("جاهز") : Lang.t("محتاج ٣ صور"));
        }
        if (telegramState != null && telegramState.getText().length() == 0) {
            telegramState.setText(pack.stickers.isEmpty() ? Lang.t("محتاج صور") : Lang.t("جاهز"));
        }
        if (signalState != null && signalState.getText().length() == 0) {
            signalState.setText(pack.stickers.isEmpty() ? Lang.t("محتاج صور") : Lang.t("جاهز للتصدير"));
        }
    }

    private void updateBottomAction() {
        if (bottomAction == null) {
            return;
        }
        if (pack.stickers.isEmpty()) {
            bottomAction.setText(Lang.t("أضف صور"));
        } else if (!PackCheck.problems(this).isEmpty()) {
            bottomAction.setText(Lang.t("كمّل الحزمة"));
        } else {
            bottomAction.setText(Lang.t("أضِف على واتساب"));
        }
    }

    private void setStatus(String text) {
        if (status != null) {
            status.setText(text);
        }
    }

    private void nextStep() {
        if (pack.stickers.isEmpty()) {
            pickImages();
            return;
        }
        if (!PackCheck.problems(this).isEmpty()) {
            createPack();
            return;
        }
        addToWhatsApp();
    }

    /** Wipes the pack from the main screen, with a tick to stop it asking every time. */
    private void clearAll() {
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("مفيش حاجة تتمسح."));
            return;
        }
        if (Prefs.skipClearConfirm(this)) {
            PackStore.clear(this);
            pack = PackStore.load(this);
            renderAll();
            setStatus(Lang.t("اتمسح كله. ابدأ من جديد."));
            return;
        }
        final boolean[] dontAsk = new boolean[]{false};
        Dialogs.build(this)
                .title(Lang.t("أمسح كل الصور؟"))
                .body(Lang.t("هتمسح ") + pack.stickers.size() + Lang.t(" ملصق من الحزمة. الاسم زي ما هو."))
                .content(dontAskRow(dontAsk))
                .negative(Lang.t("لا"), null)
                .positive(Lang.t("امسح"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (dontAsk[0]) {
                            Prefs.setSkipClearConfirm(MainActivity.this, true);
                        }
                        PackStore.clear(MainActivity.this);
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        setStatus(Lang.t("اتمسح كله. ابدأ من جديد."));
                    }
                })
                .show();
    }

    /** A matte row with a box that ticks, in place of the system checkbox. */
    private View dontAskRow(final boolean[] state) {
        final LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 14)));
        int pad = Ui.dp(this, 12);
        row.setPadding(pad, pad, pad, pad);

        final TextView box = new TextView(this);
        box.setTextSize(14);
        box.setTypeface(Ui.label());
        box.setTextColor(Ui.theme.accent);
        box.setGravity(Gravity.CENTER);
        int side = Ui.dp(this, 24);
        box.setBackground(Ui.matteOutline(0x00000000, Ui.theme.outline, Ui.dp(this, 7),
                Math.max(1, Ui.dp(this, 1))));
        row.addView(box, new LinearLayout.LayoutParams(side, side));

        TextView label = new TextView(this);
        label.setText(Lang.t("متسألنيش تاني"));
        label.setTextSize(14);
        label.setTypeface(Ui.body());
        label.setTextColor(Ui.theme.ink);
        LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        labelParams.setMarginStart(Ui.dp(this, 10));
        row.addView(label, labelParams);

        row.setClickable(true);
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                state[0] = !state[0];
                box.setText(state[0] ? "\u2713" : "");
            }
        });
        return row;
    }

    private void confirmRemove(final int index) {
        Dialogs.build(this)
                .body(Lang.t("أشيل الصورة دي من الحزمة؟"))
                .negative(Lang.t("سيبها"), null)
                .positive(Lang.t("شيلها"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        PackStore.remove(MainActivity.this, index);
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        setStatus(Lang.t("اتشالت. الحزمة اتحدّثت."));
                    }
                })
                .show();
    }

    // ---------------------------------------------------------------- actions

    private void saveFields() {
        if (titleInput == null || authorInput == null) {
            return;
        }
        String title = titleInput.getText().toString().trim();
        String author = authorInput.getText().toString().trim();
        if (!title.equals(pack.title) || !author.equals(pack.author)) {
            pack.title = title;
            pack.author = author;
            pack.save(this);
        }
    }

    private void pickImages() {
        saveFields();
        if (pack.stickers.size() >= PackStore.MAX_STICKERS) {
            setStatus(Lang.t("خلصت الـ٣٠ صورة. شيل واحدة قبل ما تضيف."));
            return;
        }
        try {
            startActivityForResult(new Intent(this, GalleryActivity.class), REQ_GALLERY);
        } catch (Exception ex) {
            setStatus(Lang.t("مش قادر أفتح الاستوديو."));
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_CROP) {
            pack = PackStore.load(this);
            renderAll();
            if (resultCode == RESULT_OK) {
                setStatus(Lang.t("الصورة اتظبطت."));
            }
            return;
        }
        if (requestCode == REQ_SETTINGS) {
            pack = PackStore.load(this);
            renderAll();
            return;
        }
        if (requestCode == REQ_WHATSAPP) {
            String reason = data == null ? null : data.getStringExtra("validation_error");
            if (resultCode == RESULT_OK) {
                if (whatsappState != null) {
                    whatsappState.setText(Lang.t("تمت الإضافة"));
                }
                setStatus(Lang.t("اتضافت على واتساب. افتح واتساب واختارها من الستيكرز."));
            } else if (reason != null && !reason.trim().isEmpty()) {
                if (whatsappState != null) {
                    whatsappState.setText(Lang.t("واتساب رفض"));
                }
                String extra = PackCheck.problems(this);
                Dialogs.build(this)
                        .title(Lang.t("واتساب رفض الحزمة"))
                        .body(reason + (extra.isEmpty()
                                ? "" : Lang.t("\n\nالفحص من جوه التطبيق:\n") + extra)
                                + "\n\n" + PackCheck.summary(this))
                        .positive(Lang.t("تمام"), null)
                        .show();
                setStatus(Lang.t("واتساب رفض الحزمة."));
            } else {
                // He closed WhatsApp's own sheet. Nothing failed, so nothing to report.
                if (whatsappState != null) {
                    whatsappState.setText(Lang.t("اتلغت"));
                }
                setStatus(Lang.t("الإضافة اتلغت، والحزمة زي ما هي."));
            }
            return;
        }
        if (requestCode == REQ_GALLERY) {
            if (resultCode != RESULT_OK || data == null) {
                return;
            }
            if (data.getBooleanExtra("video", false)) {
                Uri video = data.getParcelableExtra("uri");
                if (video != null) {
                    encodeVideo(video);
                }
                return;
            }
            ArrayList<Uri> picked = data.getParcelableArrayListExtra("uris");
            if (picked == null || picked.isEmpty()) {
                return;
            }
            generate(picked);
            return;
        }
        if (requestCode != REQ_PICK || data == null) {
            return;
        }
        final ArrayList<Uri> uris = new ArrayList<Uri>();
        if (data.getClipData() != null) {
            for (int i = 0; i < data.getClipData().getItemCount(); i++) {
                uris.add(data.getClipData().getItemAt(i).getUri());
            }
        } else if (data.getData() != null) {
            uris.add(data.getData());
        }
        if (uris.isEmpty()) {
            return;
        }
        generate(uris);
    }

    private void generate(final ArrayList<Uri> uris) {
        if (busy) {
            return;
        }
        busy = true;
        setStatus(Lang.t("بجهز الصور…"));
        progress.setVisibility(View.VISIBLE);
        progress.setText(Lang.t("تم إنشاء ٠ من ") + uris.size() + Lang.t(" ملصق"));
        new Thread(new Runnable() {
            @Override
            public void run() {
                int added = 0;
                int duplicates = 0;
                for (int i = 0; i < uris.size(); i++) {
                    Uri one = uris.get(i);
                    String mediaId = "";
                    try {
                        String authority = one.getAuthority();
                        if (authority != null && authority.startsWith("media")) {
                            mediaId = String.valueOf(android.content.ContentUris.parseId(one));
                        }
                    } catch (Exception ignored) {
                        mediaId = "";
                    }
                    int result = PackStore.addImage(MainActivity.this, one, mediaId);
                    if (result == PackStore.ADDED) {
                        added++;
                    } else if (result == PackStore.DUPLICATE) {
                        duplicates++;
                    }
                    final int done = i + 1;
                    final int made = added;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            progress.setText(Lang.t("تم إنشاء ") + made + Lang.t(" من ") + uris.size() + Lang.t(" ملصق"));
                        }
                    });
                }
                final int total = added;
                final int skipped = duplicates;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        busy = false;
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        progress.setVisibility(View.GONE);
                        if (total == 0 && skipped > 0) {
                            setStatus(Lang.t("الصور دي موجودة في الحزمة أصلاً، مش هتتكرر."));
                        } else if (total == 0) {
                            setStatus(Lang.t("مقدرتش أضيف الصور. جرب صور تانية."));
                        } else if (skipped > 0) {
                            setStatus(Lang.t("اتضاف ") + total + Lang.t("، واتخطى ") + skipped + Lang.t(" مكرر."));
                        } else {
                            setStatus(Lang.t("اتضاف ") + total + Lang.t(" ملصق."));
                        }
                    }
                });
            }
        }).start();
    }

    private void encodeVideo(final Uri video) {
        if (busy) {
            return;
        }
        busy = true;
        setStatus(Lang.t("بجهّز الفيديو… (ممكن ياخد كام ثانية)"));
        progress.setVisibility(View.VISIBLE);
        progress.setText(Lang.t("بسحب الفريمات وأعمل WebP متحرك"));
        final String mediaId = mediaIdOf(video);
        new Thread(new Runnable() {
            @Override
            public void run() {
                final int result = PackStore.addVideo(MainActivity.this, video, mediaId);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        busy = false;
                        progress.setVisibility(View.GONE);
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        if (result == PackStore.ADDED) {
                            setStatus(Lang.t("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس."));
                        } else if (result == PackStore.ANIMATED_CONFLICT) {
                            offerAnimatedRestart();
                        } else if (result == PackStore.DUPLICATE) {
                            setStatus(Lang.t("الفيديو ده موجود في الحزمة أصلاً."));
                        } else {
                            showVideoProblem();
                            setStatus(Lang.t("مقدرتش أطلع الستيكر من الفيديو ده."));
                        }
                    }
                });
            }
        }).start();
    }

    private void showVideoProblem() {
        int code = PackStore.lastVideoCode;
        long bytes = PackStore.lastVideoBytes;
        if (code == VideoSticker.NO_LIB) {
            Dialogs.note(this, Lang.t("مشكلة في النسخة"),
                    Lang.t("مكتبة ترميز الفيديو مش موجودة في النسخة اللي على تليفونك، فمفيش فيديو ")
                            + Lang.t("هيتحول. دي غلطة في البناء مش في الفيديو، وهتتظبط في النسخة الجاية."));
        } else if (code == VideoSticker.NO_DECODE) {
            Dialogs.note(this, Lang.t("مقدرتش أقرأ الفيديو"),
                    Lang.t("التطبيق مش قادر يفتح الفيديو ده. جرّب فيديو من معرض التليفون نفسه، ")
                            + Lang.t("مش من تطبيق تاني."));
        } else if (code == VideoSticker.TOO_BIG) {
            Dialogs.note(this, Lang.t("الفيديو تقيل على واتساب"),
                    Lang.t("أصغر نسخة طلعت ") + Math.max(1, bytes / 1024)
                            + Lang.t(" كيلو، وواتساب بيسيب ٥٠٠ كيلو للستيكر المتحرك. ")
                            + Lang.t("جرّب فيديو أقصر أو حركة أهدى."));
        } else {
            Dialogs.note(this, Lang.t("الفيديو مش نافع"),
                    Lang.t("حصلت مشكلة وأنا بحوّل الفيديو. جرّب فيديو تاني، ولو حصل تاني ابعتلي الفيديو نفسه."));
        }
    }

    private void offerAnimatedRestart() {
        Dialogs.build(this)
                .title(Lang.t("الحزمة فيها صور ثابتة"))
                .body(Lang.t("واتساب بيطلب الحزمة تكون كلها متحركة أو كلها ثابتة. ")
                        + Lang.t("تحب أمسح الصور الثابتة وأبدأ حزمة متحركة؟"))
                .negative(Lang.t("لا"), null)
                .positive(Lang.t("امسح وابدأ"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        PackStore.clear(MainActivity.this);
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        setStatus(Lang.t("الحزمة اتفضت. أضف فيديوهات."));
                    }
                })
                .show();
    }

    private String mediaIdOf(Uri uri) {
        try {
            String authority = uri.getAuthority();
            if (authority != null && authority.startsWith("media")) {
                return String.valueOf(android.content.ContentUris.parseId(uri));
            }
        } catch (Exception ignored) {
            return "";
        }
        return "";
    }

    private void createPack() {
        saveFields();
        pack = PackStore.load(this);
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("محتاج صور الأول."));
            return;
        }
        String problems = PackCheck.problems(this);
        if (problems.isEmpty()) {
            setStatus(Lang.t("الحزمة جاهزة: ") + PackCheck.summary(this));
            renderStates();
            updateBottomAction();
            return;
        }
        Dialogs.build(this)
                .title(Lang.t("الحزمة فيها حاجة ناقصة"))
                .body(problems)
                .positive(Lang.t("تمام"), null)
                .show();
        setStatus(Lang.t("ظبط الحاجات اللي فوق وبعدين جرّب تاني."));
    }

    private void addToWhatsApp() {
        saveFields();
        pack = PackStore.load(this);
        if (pack.stickers.size() < PackStore.MIN_STICKERS) {
            setStatus(Lang.t("محتاج ٣ صور على الأقل قبل الإرسال."));
            return;
        }
        String problems = PackCheck.problems(this);
        if (!problems.isEmpty()) {
            Dialogs.build(this)
                .title(Lang.t("الحزمة فيها حاجة ناقصة"))
                .body(problems)
                .positive(Lang.t("تمام"), null)
                .show();
            return;
        }
        boolean consumer = Export.installed(this, Export.WA_CONSUMER);
        boolean business = Export.installed(this, Export.WA_BUSINESS);
        if (!consumer && !business) {
            setStatus(Lang.t("مفيش واتساب على الجهاز."));
            return;
        }
        Intent intent = Export.whatsapp(pack);
        intent.setPackage(consumer ? Export.WA_CONSUMER : Export.WA_BUSINESS);
        try {
            startActivityForResult(intent, REQ_WHATSAPP);
            setStatus(Lang.t("واتساب بيسأل: تحب تضيف الحزمة؟ · ") + PackCheck.summary(this));
        } catch (Exception ex) {
            setStatus(Lang.t("واتساب رفض الفتح. جرّب تاني بعد تحديث واتساب."));
        }
    }

    private void sendToTelegram() {
        saveFields();
        pack = PackStore.load(this);
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("محتاج صور الأول."));
            return;
        }
        if (pack.animated) {
            setStatus(Lang.t("الحزمة المتحركة على واتساب بس. تيليجرام عايز فيديو WebM مش WebP متحرك."));
            return;
        }
        if (!Export.installed(this, Export.TELEGRAM)) {
            setStatus(Lang.t("مفيش تليجرام على الجهاز."));
            return;
        }
        try {
            startActivity(Export.telegram(this, pack));
            if (telegramState != null) {
                telegramState.setText(Lang.t("تم الفتح"));
            }
            setStatus(Lang.t("تليجرام المفروض يفتح شاشة عمل الحزمة. لو مجاش حاجة، استخدم الطريقة اليدوية."));
        } catch (Exception ex) {
            if (telegramState != null) {
                telegramState.setText(Lang.t("تعذّر الفتح"));
            }
            setStatus(Lang.t("تليجرام مقبلش الطلب ده."));
            showTelegramManual();
        }
    }

    private void showTelegramManual() {
        saveFields();
        pack = PackStore.load(this);
        Dialogs.build(this)
                .title(Lang.t("تيليجرام — الطريقة اليدوية"))
                .body(Lang.t("دي طريقة مضمونة لأنها جوه تيليجرام نفسه:\n\n")
                        + Lang.t("١) اضغط \"") + Lang.t("افتح @Stickers") + "\".\n"
                        + Lang.t("٢) ابعت /newpack واكتب اسم الحزمة.\n")
                        + Lang.t("٣) ارجع هنا واضغط \"") + Lang.t("شارك الصور")
                        + Lang.t("، واختار تيليجرام ← @Stickers، وابعت الصور كلها.\n")
                        + Lang.t("٤) في الآخر ابعت /publish واختار إيموجي، والحزمة تبقى بتاعتك."))
                .neutral(Lang.t("افتح @Stickers"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            startActivity(Export.stickersBot());
                        } catch (Exception ex) {
                            setStatus(Lang.t("مش لاقي تيليجرام يفتح الرابط."));
                        }
                    }
                })
                .negative(Lang.t("إغلاق"), null)
                .positive(Lang.t("شارك الصور"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        shareFiles();
                    }
                })
                .show();
    }

    private void shareFiles() {
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("مفيش صور تتبعت."));
            return;
        }
        try {
            startActivity(Intent.createChooser(Export.shareFiles(this, pack), Lang.t("ابعت الصور لـ")));
            setStatus(Lang.t("اختار تيليجرام، وبعدها @Stickers."));
        } catch (Exception ex) {
            setStatus(Lang.t("مفيش تطبيق يقدر يستقبل الصور."));
        }
    }

    /** The framing lives on the picture itself, so any sticker can be adjusted from the grid. */
    private void openCrop(int index) {
        if (index < 0 || index >= pack.sources.size() || pack.sources.get(index) == null
                || pack.sources.get(index).isEmpty()) {
            showEmojiDialog(index);
            return;
        }
        Intent intent = new Intent(this, CropActivity.class);
        intent.putExtra("index", index);
        startActivityForResult(intent, REQ_CROP);
    }

    private void showEmojiDialog(final int index) {
        if (index < 0 || index >= pack.stickers.size()) {
            return;
        }
        final Dialog[] holder = new Dialog[1];
        final Theme solid = Theme.current(this).solid();
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);

        TextView hint = new TextView(this);
        hint.setText(Lang.t("الإيموجي بيستخدم في البحث جوه واتساب. اختار واحد:"));
        hint.setTextSize(13);
        hint.setTypeface(Ui.body());
        hint.setTextColor(solid.inkSoft);
        hint.setPadding(0, 0, 0, Ui.dp(this, 12));
        column.addView(hint);

        String current = index < pack.emojis.size() ? pack.emojis.get(index) : "";
        GridLayout emojiGrid = new GridLayout(this);
        emojiGrid.setColumnCount(6);
        int cell = Ui.dp(this, 46);
        for (final String emoji : PackStore.EMOJI_PALETTE) {
            TextView cellView = new TextView(this);
            cellView.setText(emoji);
            cellView.setTextSize(22);
            cellView.setGravity(Gravity.CENTER);
            boolean picked = emoji.equals(current);
            cellView.setBackground(picked
                    ? Ui.matteOutline(solid.field, solid.accent, cell / 2,
                    Math.max(2, Ui.dp(this, 1.5f)))
                    : Ui.matte(solid.field, cell / 2));
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = cell;
            params.height = cell;
            params.setMargins(Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3), Ui.dp(this, 3));
            cellView.setLayoutParams(params);
            cellView.setClickable(true);
            cellView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PackStore.setEmoji(MainActivity.this, index, emoji);
                    pack = PackStore.load(MainActivity.this);
                    renderAll();
                    if (holder[0] != null) {
                        holder[0].dismiss();
                    }
                    setStatus(Lang.t("الإيموجي اتغير."));
                }
            });
            emojiGrid.addView(cellView);
        }
        column.addView(emojiGrid);

        Dialogs.Builder builder = Dialogs.build(this)
                .sheet()
                .title(Lang.t("صورة ") + (index + 1))
                .content(column)
                .scroll();
        builder.positive(Lang.t("تمام"), null);
        holder[0] = builder.show();
    }

    private void exportSignal() {
        saveFields();
        pack = PackStore.load(this);
        if (pack.stickers.isEmpty()) {
            setStatus(Lang.t("محتاج صور الأول."));
            return;
        }
        if (pack.animated) {
            setStatus(Lang.t("سيجنال عايز ستيكر متحرك بصيغة APNG، ودي مش مدعومة لسه. اعمله من الصور."));
            return;
        }
        if (signalState != null) {
            signalState.setText(Lang.t("بيجهّز…"));
        }
        setStatus(Lang.t("بجهّز حزمة سيجنال…"));
        new Thread(new Runnable() {
            @Override
            public void run() {
                File zip = null;
                String error = null;
                try {
                    zip = SignalExport.build(MainActivity.this);
                } catch (Exception ex) {
                    error = ex.getMessage();
                }
                final File built = zip;
                final String failure = error;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (built == null) {
                            if (signalState != null) {
                                signalState.setText(Lang.t("تعذّر"));
                            }
                            setStatus(failure == null ? Lang.t("مقدرتش أجهز الملف.")
                                    : Lang.t("مقدرتش أجهز الملف: ") + failure);
                            return;
                        }
                        if (signalState != null) {
                            signalState.setText(Lang.t("تم التجهيز"));
                        }
                        setStatus(Lang.t("الملف جاهز: ") + (built.length() / 1024) + Lang.t(" كيلو."));
                        showSignalReady(built);
                    }
                });
            }
        }).start();
    }

    private void showSignalReady(final File zip) {
        Dialogs.build(this)
                .title(Lang.t("حزمة سيجنال جاهزة"))
                .body(Lang.t("الملف فيه:\n")
                        + Lang.t("· كل ملصق لوحده ٥١٢×٥١٢ وأقل من ٣٠٠ كيلو\n")
                        + Lang.t("· صورة غلاف\n")
                        + Lang.t("· ملف الإيموجي اللي اخترته لكل ملصق\n")
                        + Lang.t("· ملف STEPS.txt فيه الخطوات والاسم والصاحب\n\n")
                        + Lang.t("ابعت الملف للكمبيوتر (درايف أو واتساب لنفسك)، وبعدين: ")
                        + Lang.t("سيجنال ديسكتوب ← File ← Create/Upload Sticker Pack ← اسحب ملفات ")
                        + Lang.t("مجلد stickers ← اختار الإيموجي ← اكتب الاسم ← Upload.\n\n")
                        + Lang.t("بعد الرفع هتلاقي لينك، افتحه على تليفونك والحزمة تتثبت."))
                .negative(Lang.t("إغلاق"), null)
                .positive(Lang.t("شارك الملف"), new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        shareExport(zip);
                    }
                })
                .show();
    }

    private void shareExport(File zip) {
        try {
            Uri uri = ShareProvider.uriFor(zip.getName());
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("application/zip");
            intent.putExtra(Intent.EXTRA_STREAM, uri);
            intent.putExtra(Intent.EXTRA_SUBJECT, Lang.t("حزمة سيجنال — بالتة"));
            ClipData clip = ClipData.newRawUri("export", uri);
            intent.setClipData(clip);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(intent, Lang.t("ابعت الملف لـ")));
            setStatus(Lang.t("اختار درايف أو واتساب لنفسك."));
        } catch (Exception ex) {
            setStatus(Lang.t("مفيش تطبيق يقدر يبعت الملف."));
        }
    }

    private void showSignalSteps() {
        Dialogs.build(this)
                .title(Lang.t("سيجنال — ليه كمبيوتر؟"))
                .body(Lang.t("سيجنال نفسه بيقول: الحزمة بتتعمل من Signal Sticker Pack Creator ")
                        + Lang.t("اللي بيفتحه سيجنال ديسكتوب، ولازم الديسكتوب يكون مربوط بتليفونك الأول. ")
                        + Lang.t("مفيش رفع من أندرويد، والطرق اللي بتعمل ده بتدخل بحسابك ورقمك، وده مش ")
                        + Lang.t("حاجة أعملها في حسابك.\n\n")
                        + Lang.t("فالتطبيق بيعمل اللي ينفع من التليفون: بيجهّز الحزمة كاملة على مقاس ")
                        + Lang.t("سيجنال (٥١٢×٥١٢، كل ملف أقل من ٣٠٠ كيلو، غلاف، وإيموجي لكل ملصق). ")
                        + Lang.t("الباقي جلسة واحدة على كمبيوتر: ربط الديسكتوب بكود QR من تليفونك، ")
                        + Lang.t("File ← Create/Upload Sticker Pack، اسحب الملفات، اختار الإيموجي، ")
                        + Lang.t("اكتب الاسم، Upload. وبعدها الحزمة على تليفونك ومش محتاج الكمبيوتر تاني.\n\n")
                        + Lang.t("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح."))
                .positive(Lang.t("تمام"), null)
                .show();
    }

    private void showSignalNote() {
        Dialogs.build(this)
                .title(Lang.t("سيجنال"))
                .body(Lang.t("سيجنال مش زي التانيين: الحزمة بتتعمل على سيرفراتهم، فلازم التطبيق ")
                        + Lang.t("يرتبط بسيجنال اللي عندك زي سيجنال ديسكتوب — سكان QR مرة واحدة من شاشة ")
                        + Lang.t("تانية، وبعدها تفصل الربط.\n\nده مش في النسخة دي لسه. واتساب وتيليجرام شغالين ")
                        + Lang.t("من غير أي ربط."))
                .positive(Lang.t("تمام"), null)
                .show();
    }
}
