package com.instinct.balatta;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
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
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/** One screen: pick the pictures, name the pack, share it three ways. */
public class MainActivity extends Activity {

    private static final int REQ_PICK = 11;
    private static final int REQ_WHATSAPP = 12;
    private static final int REQ_SETTINGS = 13;
    private static final int REQ_CROP = 14;
    private static final int REQ_GALLERY = 15;
    private static final int REQ_EMOJI = 16;
    private int emojiTarget = 0;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private PackStore pack;
    private EditText titleInput;
    private EditText authorInput;
    private LinearLayout grid;
    private TextView confirmButton;
    private TextView confirmedChip;
    private TextView count;
    private TextView stripHint;
    private FrameLayout wordmarkSlot;
    private TextView progress;
    private TextView status;
    private TextView whatsappState;
    private TextView telegramState;
    private TextView signalState;
    private String themeSignature;
    private boolean busy;
    /** The trimmed clip saved with its sound the last time he kept it. */
    private java.io.File lastClip;

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(Ui.fit(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!Prefs.welcomeSeen(this)) {
            startActivity(new Intent(this, WelcomeActivity.class));
            finish();
            return;
        }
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

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        ShadowColumn column = new ShadowColumn(this);
        shadowColumn = column;
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 18);
        // his wordmark starts 5% down the frame, so the header sits right under the status
        // bar and the first card lands about a fifth of the way down, as his does
        column.setPadding(pad, Ui.dp(this, 6), pad, Ui.dp(this, 30));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Inset.pad(scroll, 0, 0, 0, 0);

        column.addView(buildHeader());

        // 1 — the pictures: one card, a strip of squares, and a dashed tile to add more
        LinearLayout pictures = card();
        count = countView();
        pictures.addView(cardHead("1", Lang.t("اختر صورك أو فيديوهاتك"), count));
        pictures.addView(photoStrip());
        // the strip's tiles sit on a halo that ran right into the card's bottom edge, which
        // made card 1 read as squeezed from below: the card keeps a little more room under it
        pictures.setPadding(Ui.dp(this, 15), Ui.dp(this, 16), Ui.dp(this, 15), Ui.dp(this, 21));


        progress = new TextView(this);
        progress.setTextSize(12);
        progress.setTextColor(Ui.theme.inkSoft);
        progress.setPadding(0, Ui.dp(this, 6), 0, 0);
        progress.setVisibility(View.GONE);
        pictures.addView(progress);
        column.addView(pictures);

        // 2 — one pack: the name it carries
        LinearLayout packCard = card();
        confirmedChip = confirmedChip();
        confirmedChip.setVisibility(Prefs.packConfirmed(this) ? View.VISIBLE : View.GONE);
        packCard.addView(cardHead("2", Lang.t("اعمل حزمة واحدة"), confirmedChip));
        // the two fields sit side by side so the card stays compact
        LinearLayout fields = new LinearLayout(this);
        fields.setOrientation(LinearLayout.HORIZONTAL);
        // fitted to his render: his field boxes start at 1105 and stand 103 px tall
        LinearLayout.LayoutParams fieldsParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        fieldsParams.topMargin = -Ui.dp(this, 1.3f);
        fields.setLayoutParams(fieldsParams);
        LinearLayout nameCol = new LinearLayout(this);
        nameCol.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams nameColParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        nameColParams.setMarginEnd(Ui.dp(this, 5));
        fields.addView(nameCol, nameColParams);
        nameCol.addView(fieldLabel(Lang.t("اسم الحزمة")));
        titleInput = input(Lang.t("مثال: ستيكز الشلة"));
        // his long field is set narrower than ours for the same string: his is 225 px wide where
        // the face gives us 236 at the same 33 px of height. The horizontal scale takes that back
        // without tracking, which would break the Arabic joins. No weight change here: fake bold
        // made this field read bolder than our own short field, and his two fields match each other.
        titleInput.setTextScaleX(1.032f);   // his long field is 225 px wide, this face gives 218
        titleInput.setText(pack.title);
        nameCol.addView(titleInput);

        LinearLayout authorCol = new LinearLayout(this);
        authorCol.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams authorColParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        authorColParams.setMarginStart(Ui.dp(this, 5));
        fields.addView(authorCol, authorColParams);
        authorCol.addView(fieldLabel(Lang.t("اسم المؤلف")));
        authorInput = input(Lang.t("مثال: عمر"));
        // his short field is 124 px wide where this face gives 118 at the same height: the same
        // horizontal correction the long field carries, so both boxes sit on his
        authorInput.setTextScaleX(1.052f);
        authorInput.setText(pack.author);
        authorCol.addView(authorInput);

        packCard.addView(fields);

        LinearLayout.LayoutParams makeParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 62));
        // his gold button top is 1232; the lifted Almarai cards sit 10 px short of it
        makeParams.topMargin = Ui.dp(this, 13.2f);
        confirmButton = primaryButton(Lang.t("أكد الحزمة"), Ui.theme.accent,
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        onConfirmTap();
                    }
                });
        packCard.addView(confirmButton, makeParams);
        underButtonShadow(confirmButton, Ui.dp(this, 15));
        applyConfirmed();
        column.addView(packCard);

        // 3 — share: one card, three rows
        LinearLayout share = card();
        share.setPadding(Ui.dp(this, 15), Ui.dp(this, 16), Ui.dp(this, 15), Ui.dp(this, 18.5f));   // render card 3 bottom padding
        share.addView(cardHead("3", Lang.t("شارك الحزمة"), null));

        share.addView(shareRow(Lang.t("واتساب"),
                Lang.t("الحزمة بتتقرأ من التطبيق على تليفونك، من غير رفع."),
                R.drawable.ic_share_whatsapp, 1, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        addToWhatsApp();
                    }
                }));
        share.addView(hairline());
        share.addView(shareRow(Lang.t("تيليجرام"),
                Lang.t("تيليجرام بيعمل الحزمة في حسابك بعد ما تأكد."),
                R.drawable.ic_share_telegram, 2, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        sendToTelegram();
                    }
                }));
        share.addView(hairline());
        share.addView(shareRow(Lang.t("سيجنال"),
                Lang.t("مفيش رفع من التليفون. التطبيق بيجهّز الحزمة للكمبيوتر."),
                R.drawable.ic_share_signal, 3, new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        exportSignal();
                    }
                }));

        // the render's share card ends with the three rows; the steps link lives in the
        // Signal row's own sentence, not as a fourth line under the card
        TextView signalSteps = null;   // kept for the settings sheet, not drawn here
        column.addView(share);

        // the column ends here: the plain outlined button, no card and no note under it
        status = new TextView(this);
        status.setTextSize(12);
        status.setTextColor(Ui.theme.inkSoft);
        status.setPadding(0, Ui.dp(this, 2), 0, Ui.dp(this, 6));
        status.setVisibility(View.GONE);
        column.addView(status);

        // the painted mascot sits at the bottom, where his thumb already is,
        // instead of up in the header where he never looks
        ImageView mascot = new ImageView(this);
        mascot.setImageResource(R.mipmap.ic_launcher);
        mascot.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams mascotParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 64), Ui.dp(this, 64));
        mascotParams.gravity = Gravity.CENTER_HORIZONTAL;
        // his render crops below card 3, and he named the icon: keep the view, do not draw it
        mascot.setVisibility(View.GONE);
        mascotParams.topMargin = Ui.dp(this, 6);
        mascotParams.bottomMargin = Ui.dp(this, 14);
        column.addView(mascot, mascotParams);


        return root;
    }

    /** A PNG kept in res/raw as base64 text, so his drawn art can ship without a binary in git. */
    private android.graphics.Bitmap rawBitmap(int resId) {
        java.io.InputStream in = null;
        try {
            in = getResources().openRawResource(resId);
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            byte[] png = android.util.Base64.decode(bos.toString("UTF-8"),
                    android.util.Base64.DEFAULT);
            return android.graphics.BitmapFactory.decodeByteArray(png, 0, png.length);
        } catch (Exception ex) {
            return null;
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    /**
     * His header is a fixed block: the painted mark, his drawn wordmark and his drawn line,
     * each at the box his own 1080 render gives it, and the two pills at the left. The block
     * is a fixed height so the cards below keep their 424 px start whatever is inside it.
     */
    private View buildHeader() {
        final FrameLayout block = new FrameLayout(this);
        block.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 186.9f)));   // 347 px: 424 - 77 (status inset 66 + column pad 11)

        ImageView mark = new ImageView(this);
        mark.setImageResource(R.drawable.ic_header_mark);
        mark.setScaleType(ImageView.ScaleType.FIT_CENTER);
        mark.setElevation(Ui.dp(this, 8));
        FrameLayout.LayoutParams markParams = new FrameLayout.LayoutParams(
                Ui.dp(this, 56), Ui.dp(this, 56), Gravity.TOP | Gravity.START);
        // measured on his render against ours: the mark sat 33 px left and 5 px high
        markParams.topMargin = Ui.dp(this, 17.2f);
        markParams.setMarginStart(Ui.dp(this, 3.8f));
        block.addView(mark, markParams);

        // his wordmark: drawn art, 130 x 71 px of his own render
        android.graphics.Bitmap markArt = rawBitmap(R.raw.wordmark);
        if (markArt != null) {
            ImageView art = new ImageView(this);
            art.setImageBitmap(markArt);
            art.setScaleType(ImageView.ScaleType.FIT_CENTER);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(
                    Ui.dp(this, 70), Ui.dp(this, 38.3f), Gravity.TOP | Gravity.START);
            p.topMargin = Ui.dp(this, 17.2f);   // his 109 px minus 77
            // measured: our wordmark sat 33 px left of his, so its start margin gives that back
            p.setMarginStart(Ui.dp(this, 75.4f));
            block.addView(art, p);
        } else {
            TextView title = new TextView(this);
            title.setText(Lang.t("بالتة"));
            title.setTextSize(33.4f);
            title.setTypeface(Ui.display()); Ui.lift(title);
            title.setTextColor(Ui.theme.ink);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP | Gravity.START);
            p.topMargin = Ui.dp(this, 17.2f);   // his 109 px minus 77
            p.setMarginStart(Ui.dp(this, 93.2f));
            block.addView(title, p);
        }

        // his line under it, drawn the same way, 261 x 43 px
        // the line under the wordmark is set in Cairo now, his chosen face, not drawn as art
        android.graphics.Bitmap subArt = null;
        if (subArt != null) {
            ImageView art = new ImageView(this);
            art.setImageBitmap(subArt);
            art.setScaleType(ImageView.ScaleType.FIT_CENTER);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(
                    Ui.dp(this, 140.6f), Ui.dp(this, 23.2f), Gravity.TOP | Gravity.START);
            p.topMargin = Ui.dp(this, 56.5f);   // his 182 px minus 77
            p.setMarginStart(Ui.dp(this, 78.1f));
            block.addView(art, p);
        } else {
            TextView subtitle = new TextView(this);
            subtitle.setText(Lang.t("من صورة... لملصق"));
            subtitle.setTextSize(15.1f);
            subtitle.setTypeface(Ui.tagline()); Ui.liftTagline(subtitle);
            subtitle.setTextColor(0xB3F1E4C3);
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP | Gravity.START);
            // measured on the plain pair: his sub-line ink sits at y 193-215, ours at 207-229,
            // so it is 14 px low and its size is right
            p.topMargin = Ui.dp(this, 49.0f);
            p.setMarginStart(Ui.dp(this, 78.1f));
            block.addView(subtitle, p);
        }

        LinearLayout pills = new LinearLayout(this);
        pills.setOrientation(LinearLayout.HORIZONTAL);
        pills.setGravity(Gravity.CENTER_VERTICAL);

        TextView clearButton = new TextView(this);
        clearButton.setText(Lang.t("مسح"));
        clearButton.setTextSize(14.5f);
        clearButton.setTypeface(Ui.body());
        clearButton.setTextColor(Ui.theme.ink);
        clearButton.setGravity(Gravity.CENTER);
        clearButton.setBackground(Ui.pill(Ui.dp(this, 20)));
        clearButton.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_brush, 0, 0, 0);
        clearButton.setCompoundDrawablePadding(Ui.dp(this, 5));
        clearButton.setPadding(Ui.dp(this, 13), 0, Ui.dp(this, 13), 0);
        clearButton.setElevation(Ui.dp(this, 9));
        if (Build.VERSION.SDK_INT >= 28) {
            setPillShadow(clearButton);
        }
        clearButton.setClickable(true);
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearAll();
            }
        });
        LinearLayout.LayoutParams clearParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 41));
        clearParams.setMarginStart(Ui.dp(this, 6));
        pills.addView(clearButton, clearParams);

        TextView gear = new TextView(this);
        gear.setText(Lang.t("الإعدادات"));
        gear.setTextSize(14.5f);
        gear.setTypeface(Ui.body());
        gear.setPadding(Ui.dp(this, 13), 0, Ui.dp(this, 13), 0);
        gear.setTextColor(Ui.theme.ink);
        gear.setGravity(Gravity.CENTER);
        gear.setBackground(Ui.pill(Ui.dp(this, 20)));
        gear.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_gear, 0, 0, 0);
        gear.setCompoundDrawablePadding(Ui.dp(this, 5));
        gear.setElevation(Ui.dp(this, 9));
        if (Build.VERSION.SDK_INT >= 28) {
            setPillShadow(gear);
        }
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
                ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 41));
        gearParams.setMarginStart(Ui.dp(this, 6));
        pills.addView(gear, gearParams);

        FrameLayout.LayoutParams pillsParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.END);
        pillsParams.topMargin = Ui.dp(this, 24.2f);   // his 122 px minus 77
        pillsParams.setMarginEnd(Ui.dp(this, 21.6f));
        block.addView(pills, pillsParams);

        return block;
    }

    // ------------------------------------------------------------------ cards

    /** His type sits on a soft shadow the way the render's glyphs do: a short dark fall
     *  below each line rather than a hard outline. 2 px down, 5 px of blur, 40% black. */
    private void setPillShadow(View v) {
        v.setOutlineSpotShadowColor(0xCC000000);
        v.setOutlineAmbientShadowColor(0x66000000);
    }

    private GlassCard cardGlass;
    private View cardView;
    private ShadowColumn shadowColumn;

    /** The card draws its button's shadow, because the platform's elevation one is invisible
     *  on the painting: his buttons sit on 0 14 30 at 36%, clipped by the card. */
    private void underButtonShadow(final View button, final int radiusPx) {
        final GlassCard glass = cardGlass;
        final View card = cardView;
        if (glass == null || card == null) {
            return;
        }
        button.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b,
                                       int ol, int ot, int or, int ob) {
                int[] bp = new int[2];
                int[] cp = new int[2];
                v.getLocationInWindow(bp);
                card.getLocationInWindow(cp);
                float x = bp[0] - cp[0];
                float y = bp[1] - cp[1];
                glass.setUnderShadow(new RectF(x, y, x + v.getWidth(), y + v.getHeight()),
                        radiusPx);
            }
        });
    }

    private void lift(TextView v) {
        v.getPaint().setShadowLayer(Ui.dp(this, 2.6f), 0f, Ui.dp(this, 1.1f), 0x66000000);
    }

    private LinearLayout card() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        if (Ui.theme.dark && Prefs.glass(this)) {
            // the render's card: the painting itself under a cream sheen (see GlassCard)
            final GlassCard glass = new GlassCard(this, Ui.dp(this, 18));
            card.setBackground(glass);
            cardGlass = glass;
            card.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public void onLayoutChange(View v, int l, int t, int r, int b,
                                           int ol, int ot, int or, int ob) {
                    int[] at = new int[2];
                    v.getLocationInWindow(at);
                    View top = getWindow().getDecorView();
                    glass.setWindow(at[0], at[1], top.getWidth(), top.getHeight());
                }
            });
        } else {
            card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 18)));
        }
        // his photo strip runs square over card 1's corners unless the card clips its
        // children to its own outline, which GlassCard now reports
        card.setClipToOutline(true);
        // the approved render has the cards sitting on a soft shadow: 0 24 48 at 44% of
        // rgba(22,2,3). Without the outline the platform drew no shadow at all, which left
        // the painting around every card lighter than his, so the elevation carries it now
        // the column paints this card's shadow itself (see ShadowColumn); the platform's
        // elevation only stays as the fallback for builds that cannot blur a render node
        if (Build.VERSION.SDK_INT < 31) {
            card.setElevation(Ui.dp(this, 16));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            card.setOutlineAmbientShadowColor(0x70220203);
            card.setOutlineSpotShadowColor(0x70220203);
        }
        // the render's padding: 30px 28px 32px at its scale, which is 16 / 15 / 17 here
        card.setPadding(Ui.dp(this, 15), Ui.dp(this, 16), Ui.dp(this, 15), Ui.dp(this, 17));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = Ui.dp(this, 105);   // the render's 195 px gap
        card.setLayoutParams(params);
        cardView = card;
        if (shadowColumn != null) {
            shadowColumn.watch(card, Ui.dp(this, 18));
        }
        return card;
    }

    /** A gold number, the card's name, and whatever sits at the far end of the row. */
    private View cardHead(String number, String title, View trailing) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, 0, 0, Ui.dp(this, 5.5f));

        TextView badge = new TextView(this);
        badge.setText(number);
        badge.setTextSize(16);
        badge.setTypeface(Ui.display()); Ui.lift(badge);
        badge.setTextColor(0xFF3B0406);
        badge.setGravity(Gravity.CENTER);
        // the render's step number: a gold gradient disc that sits raised on its own shadow
        badge.setBackground(Ui.badgeGold(Ui.dp(this, 15)));
        badge.setElevation(Ui.dp(this, 3));
        LinearLayout.LayoutParams badgeParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 30), Ui.dp(this, 30));
        badgeParams.setMarginEnd(Ui.dp(this, 9));
        row.addView(badge, badgeParams);

        TextView label = new TextView(this);
        label.setText(title);
        label.setTextSize(21.5f);
        label.setTypeface(Ui.label()); Ui.lift(label);   // his card titles, now Almarai Bold
        label.setTextColor(Ui.theme.ink);
        row.addView(label, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        if (trailing != null) {
            row.addView(trailing);
        }
        return row;
    }

    /** The gold tick chip the approved render puts beside the pack card's title. */
    private TextView confirmedChip() {
        TextView chip = new TextView(this);
        chip.setText("\u2713 " + Lang.t("متأكدة"));
        chip.setTextSize(12);
        chip.setTypeface(Ui.label()); Ui.lift(chip);
        chip.setTextColor(Ui.theme.accent);
        chip.setPadding(Ui.dp(this, 10), Ui.dp(this, 4), Ui.dp(this, 10), Ui.dp(this, 4));
        chip.setBackground(Ui.matteOutline(Ui.theme.dark ? 0x24F2A516 : 0x2EF2A516,
                Ui.theme.dark ? 0x8CF2A516 : 0x99D98F0F,
                Ui.dp(this, 11), Math.max(1, Ui.dp(this, 1))));
        return chip;
    }

    private void onConfirmTap() {
        if (Prefs.packConfirmed(this)) {
            Prefs.setPackConfirmed(this, false);
            applyConfirmed();
            setStatus(Lang.t("الحزمة اتفكت. الصور زي ما هي."));
            return;
        }
        createPack();
    }

    /** Keeps the chip and the button in step with whether the pack is confirmed. */
    private void applyConfirmed() {
        boolean done = Prefs.packConfirmed(this);
        if (confirmedChip != null) {
            confirmedChip.setVisibility(done ? View.VISIBLE : View.GONE);
        }
        if (confirmButton != null) {
            confirmButton.setText(Lang.t(done ? "فك الحزمة" : "أكد الحزمة"));
            if (done) {
                confirmButton.setTextColor(Ui.theme.ink);
                confirmButton.setBackground(Ui.undo(Ui.dp(this, 12),
                        Math.max(2, Ui.dp(this, 1.5f))));
            } else {
                confirmButton.setTextColor(Ui.theme.onAccent);
                confirmButton.setBackground(Ui.gold(Ui.dp(this, 12)));
            }
        }
    }

    private TextView countView() {
        TextView view = new TextView(this);
        view.setTextSize(10);
        view.setTypeface(Ui.label()); Ui.lift(view);
        view.setTextColor(Ui.theme.muted);
        return view;
    }

    private View photoStrip() {
        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        // the tiles' halo needs room below them and must not be clipped by the scroller
        scroll.setClipChildren(false);
        scroll.setClipToPadding(false);
        grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.HORIZONTAL);
        grid.setClipChildren(false);   // the tiles' shadow halo draws past the tile bounds
        scroll.addView(grid, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return scroll;
    }

    private View hairline() {
        View line = new View(this);
        line.setBackgroundColor(Ui.theme.hairline);
        line.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, Ui.dp(this, 1))));
        return line;
    }

    /** One sharing app: round icon, its name and one line, and a chevron at the far end. */
    private View shareRow(String name, String line, int iconRes, final int which,
                          View.OnClickListener listener) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        // his share rows are 6 px tighter than the lifted Almarai line box alone gives
        row.setPadding(Ui.dp(this, 2), Ui.dp(this, 11.0f), Ui.dp(this, 2), Ui.dp(this, 11.0f));
        row.setClickable(true);
        row.setOnClickListener(listener);

        ImageView icon = new ImageView(this);
        icon.setImageResource(iconRes);
        icon.setColorFilter(Ui.theme.ink);
        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int box = Ui.dp(this, 37);
        int inset = Ui.dp(this, 8);
        icon.setPadding(inset, inset, inset, inset);
        icon.setBackground(Ui.matteOutline(0x21FFF8E8, 0x38FFF5E1, Ui.dp(this, 11),
                Math.max(1, Ui.dp(this, 1))));
        icon.setElevation(Ui.dp(this, 2));
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(box, box);
        iconParams.setMarginEnd(Ui.dp(this, 10));
        row.addView(icon, iconParams);

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        row.addView(texts, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout nameRow = new LinearLayout(this);
        nameRow.setOrientation(LinearLayout.HORIZONTAL);
        nameRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText(name);
        title.setTextSize(17.8f);
        title.setTypeface(Ui.label()); Ui.lift(title);   // Almarai Bold, his 33 px names
        title.setIncludeFontPadding(false);
        title.setTextColor(Ui.theme.ink);
        nameRow.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // the render's share rows carry the name and its line only, no status word
        TextView state = null;
        texts.addView(nameRow);

        TextView note = new TextView(this);
        note.setText(line);
        note.setTextSize(12.9f);
        note.setTypeface(Ui.body());
        note.setIncludeFontPadding(false);
        // same rule as the fields: his 60% cream in the dark, the palette's secondary ink in
        // the light, where 60% cream on the cream card measured 1.2:1 and read as nothing
        note.setTextColor(Ui.theme.dark ? 0xAAF1E4C3 : Ui.theme.inkSoft);
        note.setPadding(0, Ui.dp(this, 2), 0, 0);
        texts.addView(note);

        TextView chevron = new TextView(this);
        chevron.setText("\u2039");
        chevron.setTextDirection(View.TEXT_DIRECTION_LTR);
        chevron.setTextSize(15);
        chevron.setTextColor(Ui.theme.accent);
        chevron.setGravity(Gravity.CENTER);
        chevron.setIncludeFontPadding(false);
        chevron.setBackground(Ui.matte(0x2EF2A516, Ui.dp(this, 13)));
        chevron.setElevation(Ui.dp(this, 2));
        LinearLayout.LayoutParams chevronParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 26), Ui.dp(this, 26));
        chevronParams.setMarginStart(Ui.dp(this, 10));
        row.addView(chevron, chevronParams);

        if (which == 1) {
            whatsappState = state;
        } else if (which == 2) {
            telegramState = state;
        } else {
            signalState = state;
        }
        return row;
    }

    private TextView fieldLabel(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(13.5f);
        // a sub-pixel cream shadow was tried here to fatten the strokes to his: it does not add
        // width, it only brightens and softens the glyphs and washes the field around them, so
        // the plain dark lift stays
        view.setTypeface(Ui.plain()); Ui.lift(view);
        view.setTextColor(Ui.theme.inkSoft);
        view.setLetterSpacing(0.02f);
        view.setPadding(Ui.dp(this, 3), Ui.dp(this, 2), Ui.dp(this, 3), 0);
        return view;
    }

    private EditText input(String hint) {
        EditText view = new EditText(this);
        view.setHint(hint);
        // his field rule is one colour for both: rgba(241,228,195,.5), so a typed value and
        // a placeholder sit at the same weight and strength in his render
        view.setTextSize(14.9f);   // Cairo Medium: 14.9 sp lands his 32-33 px of ink height
        // the placeholder is Cairo at weight 500. Cairo Regular matched his letterforms but came
        // out about 14% thin in stroke width; Almarai Regular was thinner still and its م and ع
        // bowls sat further from his. The 500 instance lands his stroke runs and keeps the face
        // he already sees in the tagline. Same face for both fields, they share this helper.
        view.setTypeface(Ui.placeholder()); Ui.lift(view);
        // his placeholder measures 0.575 of the cream over its own field, not 0.5: the brightest
        // text pixel sits at 167.8 over a 68.7 field, and 0.5 would put it at 155. That missing
        // contrast is why our placeholder read lighter than his at the same face and size.
        // one colour for the typed value and the placeholder, as his render has it, but the
        // colour has to follow the theme: 58% cream on the light theme's cream field measured
        // 1.6:1 on the emulator capture, which is why the placeholders all but vanished there.
        // Light uses the palette's own secondary ink (4.8:1 on the field, 5.7:1 on the card);
        // dark keeps his cream and goes from 58% to 66% (4.0:1 to about 4.6:1 measured).
        int fieldInk = Ui.theme.dark ? 0xAAF1E4C3 : Ui.theme.inkSoft;
        view.setTextColor(fieldInk);
        view.setHintTextColor(fieldInk);
        view.setBackground(Ui.insetField(Ui.theme.field, Ui.theme.outline,
                Ui.dp(this, 13), Math.max(1, Ui.dp(this, 1))));
        view.setPadding(Ui.dp(this, 14), Ui.dp(this, 10), Ui.dp(this, 14), Ui.dp(this, 10));
        view.setMinHeight(Ui.dp(this, 55.5f));   // his box stands 103 px tall; minHeight alone did not hold it
        view.setSingleLine(true);
        view.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 55.5f)));
        return view;
    }

    private TextView primaryButton(String text, int color, View.OnClickListener listener) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(19);
        view.setTypeface(Ui.label()); Ui.lift(view);
        view.setTextColor(Ui.theme.onAccent);
        view.setGravity(Gravity.CENTER);
        view.setBackground(color == Ui.theme.accent ? Ui.gold(Ui.dp(this, 15))
                : Ui.matte(color, Ui.dp(this, 15)));
        // his 0 14 30 at 36%: at 7 dp the platform shadow vanished against the painting,
        // so the button carries more elevation and a dark spot of its own
        view.setElevation(Ui.dp(this, 11));
        if (Build.VERSION.SDK_INT >= 28) {
            view.setOutlineSpotShadowColor(0xCC000000);
            view.setOutlineAmbientShadowColor(0x66000000);
        }
        view.setClickable(true);
        view.setFocusable(true);
        view.setOnClickListener(listener);
        return view;
    }

    private TextView linkText(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(11);
        view.setTypeface(Ui.label()); Ui.lift(view);
        view.setTextColor(Ui.theme.inkSoft);
        view.setPadding(0, Ui.dp(this, 12), 0, 0);
        view.setClickable(true);
        return view;
    }

    // ---------------------------------------------------------------- render

    private void renderAll() {
        renderGrid();
        renderCount();
        renderStates();
    }

    private void renderGrid() {
        if (grid == null) {
            return;
        }
        grid.removeAllViews();
        int gap = Ui.dp(this, 8.6f);   // his 16 px of card background between tiles
        int cell = Ui.dp(this, 106);   // the render's 196 px tile

        TextView add = new TextView(this);
        add.setText("+");
        add.setTextSize(26);
        add.setTextColor(Ui.theme.inkSoft);
        add.setGravity(Gravity.CENTER);
        add.setBackground(Ui.dashedFill(0x1AFFF8E8, 0x80F1E4C3, Ui.dp(this, 16),
                Math.max(2, Ui.dp(this, 1.1f)), Ui.dp(this, 4), Ui.dp(this, 4)));
        LinearLayout.LayoutParams addParams = new LinearLayout.LayoutParams(cell, cell);
        addParams.setMarginEnd(gap);
        add.setLayoutParams(addParams);
        add.setClickable(true);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickImages();
            }
        });

        for (int i = 0; i < pack.stickers.size(); i++) {
            final int index = i;
            final float rr = Ui.dp(this, 14);
            FrameLayout holder = new FrameLayout(this);
            // his tile shadow, measured off his render rather than picked: 41 luminance darker
            // than the card 2 px under the tile edge, still 43 at 12 px, gone by 24 to 34 px,
            // which is his stylesheet's 0 10 22 at 44% of #160203. A rounded rect in the shadow
            // colour carries that halo; the picture covers the fill and the corners coincide.
            android.graphics.drawable.ShapeDrawable shadowPlate =
                    new android.graphics.drawable.ShapeDrawable(
                            new android.graphics.drawable.shapes.RoundRectShape(
                                    new float[] {rr, rr, rr, rr, rr, rr, rr, rr}, null, null));
            shadowPlate.getPaint().setColor(0x70160203);
            // no shadow layer here: the card paints the tiles' halo itself (GlassCard.setPlates)
            // and a second, offset halo underneath filled the card's bottom padding and made
            // the strip look jammed against the edge
            holder.setBackground(shadowPlate);
            // an outline without clipping, so the platform shadow follows the tile's corner
            // while the badge still draws its own corner clear of it
            holder.setOutlineProvider(new android.view.ViewOutlineProvider() {
                @Override
                public void getOutline(android.view.View v, android.graphics.Outline o) {
                    o.setRoundRect(0, 0, v.getWidth(), v.getHeight(), Ui.dp(MainActivity.this, 14));
                }
            });
            holder.setForeground(Ui.ring(Ui.dp(this, 14), 0x33FFFFFF));
            holder.setTag("plate");   // picture tiles carry the shadow; the dashed add tile does not
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(cell, cell);
            params.setMarginEnd(gap);
            holder.setLayoutParams(params);

            ImageView image = new ImageView(this);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            image.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 14)));
            File file = PackStore.file(this, pack.stickers.get(i));
            if (file.exists()) {
                image.setImageBitmap(BitmapFactory.decodeFile(file.getAbsolutePath()));
            }
            holder.addView(image, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            // his picture carries the tile's 26 px corner; the badge rides outside the clip
            Ui.roundClip(image, Ui.dp(this, 14));
            holder.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openCrop(index);
                }
            });
            // the emoji badge is invisible until he picks one, so a long press is the way in
            holder.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    openEmojiPicker(index);
                    return true;
                }
            });

            // his emojis sit on the picture as a badge; tapping it opens the picker
            TextView emojiBadge = new TextView(this);
            StringBuilder chosenNow = new StringBuilder();
            List<String> chosenEmoji = pack.emojisFor(i);
            for (int e = 0; e < chosenEmoji.size() && e < 3; e++) {
                chosenNow.append(chosenEmoji.get(e));
            }
            emojiBadge.setText(chosenNow.toString());
            // nothing chosen yet: no empty pill sitting on the picture
            emojiBadge.setVisibility(chosenNow.length() == 0 ? View.GONE : View.VISIBLE);
            emojiBadge.setTextSize(11);
            emojiBadge.setGravity(Gravity.CENTER);
            emojiBadge.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 11)));
            emojiBadge.setPadding(Ui.dp(this, 4), 0, Ui.dp(this, 4), 0);
            emojiBadge.setClickable(true);
            Ui.emojiFace(this, emojiBadge);
            FrameLayout.LayoutParams emojiParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 22));
            emojiParams.gravity = Gravity.BOTTOM | Gravity.START;
            emojiParams.bottomMargin = Ui.dp(this, 4);
            emojiParams.setMarginStart(Ui.dp(this, 4));
            emojiBadge.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openEmojiPicker(index);
                }
            });
            holder.addView(emojiBadge, emojiParams);

            TextView badge = new TextView(this);
            // 1.28's badge, exactly as that build draws it: a cream disc, the dark X on it,
            // 22 dp, 11 dp radius, 4 dp in from the tile corner, and no shadow at all
            badge.setText("\u2715");
            badge.setTextSize(12);   // legible against the disc at tile size
            // brown, not gold: #5A080A is the maroon-brown the mark's disc carries, sampled
            // off his render, and the app's own cream ink keeps the X readable at tile size
            badge.setTextColor(0xFFF1E4C3);
            badge.setGravity(Gravity.CENTER);
            badge.setBackground(Ui.matte(0xFF5A080A, Ui.dp(this, 11)));
            badge.setElevation(Ui.dp(this, 2));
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
            // he asked for the X on every thumbnail, visible without hunting for a gesture
            holder.addView(badge, badgeParams);
            grid.addView(holder);
        }
        // the tiles' shadows are drawn by the card that owns the strip, the only thing that
        // can paint outside a tile's own bounds. The card is found by walking up from the
        // grid: cardGlass holds whichever card was built last, which sent the plates to
        // card 3 where they were clipped away (measured at 1c43c19: no shadow on the strip).
        grid.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b,
                                       int ol, int ot, int or, int ob) {
                GlassCard glass = null;
                View card = null;
                View up = grid.getParent() instanceof View ? (View) grid.getParent() : null;
                while (up != null) {
                    if (up.getBackground() instanceof GlassCard) {
                        glass = (GlassCard) up.getBackground();
                        card = up;
                        break;
                    }
                    up = up.getParent() instanceof View ? (View) up.getParent() : null;
                }
                if (glass == null || card == null) {
                    return;
                }
                java.util.List<RectF> rects = new java.util.ArrayList<>();
                int[] cp = new int[2];
                card.getLocationInWindow(cp);
                for (int k = 0; k < grid.getChildCount(); k++) {
                    View child = grid.getChildAt(k);
                    if (child == null || child.getWidth() == 0) {
                        continue;
                    }
                    // the add tile is a plain dashed box and carries no shadow at all
                    if (!"plate".equals(child.getTag())) {
                        continue;
                    }
                    int[] wp = new int[2];
                    child.getLocationInWindow(wp);
                    float x = wp[0] - cp[0];
                    float y = wp[1] - cp[1];
                    rects.add(new RectF(x, y, x + child.getWidth(), y + child.getHeight()));
                }
                glass.setPlates(rects, Ui.dp(MainActivity.this, 14));
            }
        });
        // the dashed tile closes the strip, so the newest picture sits next to it
        grid.addView(add);
    }

    private void renderCount() {
        if (count != null) {
            count.setText(pack.stickers.size() + " " + Lang.t("صور"));
        }
        if (stripHint != null) {
            stripHint.setVisibility(pack.stickers.isEmpty() ? View.GONE : View.VISIBLE);
        }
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

    private void setStatus(String text) {
        if (status != null) {
            status.setText(text);
            // his render ends at the three share rows: keep the words, do not draw them here
            status.setVisibility(View.GONE);
        }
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
        box.setTypeface(Ui.label()); Ui.lift(box);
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

    /** The picker is its own screen now: search, packs and thumb-sized tiles. */
    private void openEmojiPicker(final int index) {
        emojiTarget = index;
        startActivityForResult(new Intent(this, EmojiPickerActivity.class), REQ_EMOJI);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_EMOJI) {
            if (resultCode == RESULT_OK && data != null) {
                String emoji = data.getStringExtra(EmojiPickerActivity.EXTRA_EMOJI);
                if (emoji != null && !emoji.isEmpty()) {
                    pack = PackStore.load(this);
                    ArrayList<String> set = new ArrayList<String>(pack.emojisFor(emojiTarget));
                    set.add(emoji);
                    while (set.size() > 3) {
                        set.remove(0);
                    }
                    PackStore.setEmojis(this, emojiTarget, set);
                    pack = PackStore.load(this);
                    renderAll();
                }
            }
            return;
        }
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
                final Uri video = data.getParcelableExtra("uri");
                if (video != null) {
                    // the video used to go straight into the encoder with no say in it: the
                    // piece to keep and the sound are asked for first now
                    VideoOptions.show(this, video, new VideoOptions.Callback() {
                        @Override
                        public void onReady(long startMs, long endMs, boolean keepSound) {
                            encodeVideo(video, startMs, endMs, keepSound);
                        }
                    });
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

    private void encodeVideo(final Uri video, final long startMs, final long endMs,
                             final boolean keepSound) {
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
                final int result = PackStore.addVideo(MainActivity.this, video, mediaId,
                        startMs, endMs);
                boolean saved = false;
                if (result == PackStore.ADDED && keepSound) {
                    File clip = new File(getFilesDir(),
                            "clip_" + System.currentTimeMillis() + ".mp4");
                    saved = ClipTrim.save(MainActivity.this, video, clip, startMs, endMs);
                    if (saved) {
                        lastClip = clip;
                    }
                }
                final boolean clipSaved = saved;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        busy = false;
                        progress.setVisibility(View.GONE);
                        pack = PackStore.load(MainActivity.this);
                        renderAll();
                        if (result == PackStore.ADDED) {
                            if (clipSaved) {
                                setStatus(Lang.t("اتضاف فيديو متحرك، والصوت اتحفظ في مقطع ")
                                        + lastClip.getName() + Lang.t(" جوه مجلد التطبيق."));
                            } else {
                                setStatus(Lang.t("اتضاف فيديو متحرك. الحزمة بقت متحركة، ودي على واتساب بس."));
                            }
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
            Prefs.setPackConfirmed(this, true);
            applyConfirmed();
            setStatus(Lang.t("الحزمة جاهزة: ") + PackCheck.summary(this));
            renderStates();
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
        final Theme solid = Theme.current(this).solid();

        // the whole emoji keyboard, and he can pick as many as he likes for one sticker
        final EmojiGrid adapter = new EmojiGrid(this, solid, pack.emojisFor(index));
        GridView gridView = new GridView(this);
        gridView.setNumColumns(7);
        gridView.setVerticalScrollBarEnabled(false);
        gridView.setAdapter(adapter);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                adapter.toggle(position);
            }
        });

        int height = Math.min(Ui.dp(this, 380),
                Math.round(getResources().getDisplayMetrics().heightPixels * 0.52f));
        FrameLayout box = new FrameLayout(this);
        box.addView(gridView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, height));

        Dialogs.Builder builder = Dialogs.build(this)
                .sheet()
                .title(Lang.t("صورة ") + (index + 1))
                .content(box);
        builder.positive(Lang.t("تمام"), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PackStore.setEmojis(MainActivity.this, index, adapter.chosen());
                pack = PackStore.load(MainActivity.this);
                renderAll();
                setStatus(Lang.t("الإيموجي اتغير."));
            }
        });
        builder.show();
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
                        // one tap, then straight to where he sends the file: no extra screen
                        setStatus(Lang.t("الملف جاهز (") + (built.length() / 1024)
                                + Lang.t(" كيلو). بعته لنفسك، وبعدها على الكمبيوتر: ")
                                + Lang.t("File ← Create/Upload Sticker Pack."));
                        shareExport(built);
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
                        + Lang.t("كل التجهيز بيحصل على تليفونك من غير إنترنت. الإنترنت محتاج بس في الآخر، وقت ما ترفع الحزمة من سيجنال ديسكتوب.\n\n") + Lang.t("خد بالك: الحزمة بعد رفعها مش بتتعدل ومش بتتمسح."))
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
