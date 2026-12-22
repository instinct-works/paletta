package com.instinct.balatta;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * The first thing he sees: the painted mark, the name, and the language list as chips.
 * Picking a language settles it there and then, and the app opens on it.
 */
public class WelcomeActivity extends Activity {

    private LinearLayout chips;
    private String chosen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Ui.apply(this);
        chosen = Prefs.language(this);
        if (chosen == null || chosen.isEmpty()) {
            chosen = "ar";
        }
        setContentView(build());
    }

    private View build() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        Backdrop.attach(this, root);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setGravity(Gravity.CENTER_HORIZONTAL);
        int pad = Ui.dp(this, 20);
        column.setPadding(pad, Ui.dp(this, 30), pad, Ui.dp(this, 24));

        // his first screen was thin white type straight on the painting: every line now sits
        // on the app's own panel, at a weight and a size that read on a phone in daylight
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.CENTER_HORIZONTAL);
        int inner = Ui.dp(this, 18);
        panel.setPadding(inner, Ui.dp(this, 22), inner, Ui.dp(this, 22));
        panel.setBackground(Ui.theme.dark
                ? Ui.matteOutline(0xCC1C0204, 0x33FFF5E1, Ui.dp(this, 26),
                Math.max(1, Ui.dp(this, 1)))
                : Ui.matteOutline(0xF2FBF5EA, 0x334A2318, Ui.dp(this, 26),
                Math.max(1, Ui.dp(this, 1))));
        column.addView(panel, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        ImageView mark = new ImageView(this);
        mark.setImageResource(R.mipmap.ic_launcher);
        panel.addView(mark, new LinearLayout.LayoutParams(Ui.dp(this, 96), Ui.dp(this, 96)));

        TextView name = new TextView(this);
        name.setText(Lang.t("بالتة"));
        name.setTextSize(42);
        name.setTypeface(Ui.display());
        name.setTextColor(Ui.theme.ink);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, Ui.dp(this, 10), 0, 0);
        Ui.lift(name);
        panel.addView(name);

        TextView tagline = new TextView(this);
        tagline.setText(Lang.t("من صورة... لملصق"));
        tagline.setTextSize(18);
        tagline.setTypeface(Ui.body());
        tagline.setTextColor(Ui.theme.inkSoft);
        tagline.setGravity(Gravity.CENTER);
        tagline.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 20));
        Ui.lift(tagline);
        panel.addView(tagline);

        TextView prompt = new TextView(this);
        prompt.setText(Lang.t("اختار لغتك"));
        prompt.setTextSize(16);
        prompt.setTypeface(Ui.label());
        prompt.setTextColor(Ui.theme.ink);
        prompt.setGravity(Gravity.CENTER);
        prompt.setPadding(0, 0, 0, Ui.dp(this, 10));
        panel.addView(prompt);

        chips = new LinearLayout(this);
        chips.setOrientation(LinearLayout.VERTICAL);
        panel.addView(chips);
        buildChips();

        TextView start = new TextView(this);
        start.setText(Lang.t("يلا نبدأ"));
        start.setTextSize(18);
        start.setTypeface(Ui.label());
        start.setTextColor(Ui.theme.onAccent);
        start.setGravity(Gravity.CENTER);
        start.setBackground(Ui.matte(Ui.theme.accent, Ui.dp(this, 16)));
        start.setClickable(true);
        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setLanguage(WelcomeActivity.this, chosen);
                Prefs.setWelcomeSeen(WelcomeActivity.this, true);
                // the home screen finished itself when it sent him here, so finishing this one
                // closed the app and he had to open it again: it now opens the home screen
                startActivity(new Intent(WelcomeActivity.this, MainActivity.class));
                finish();
            }
        });
        LinearLayout.LayoutParams startParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 56));
        startParams.topMargin = Ui.dp(this, 20);
        panel.addView(start, startParams);

        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Inset.pad(scroll, 0, 0, 0, 0);
        return root;
    }

    /** Small pills that hug their own text and wrap across the width, as the approved
     * welcome render lays them out: the chosen one in gold, the rest in the field colour. */
    private void buildChips() {
        if (chips == null) {
            return;
        }
        chips.removeAllViews();
        int pad = Ui.dp(this, 20) + Ui.dp(this, 18);
        int maxWidth = getResources().getDisplayMetrics().widthPixels - pad * 2 - Ui.dp(this, 10);
        LinearLayout row = null;
        int used = 0;
        for (int i = 0; i < Lang.CODES.length; i++) {
            final String code = Lang.CODES[i];
            boolean on = code.equals(chosen);
            TextView chip = new TextView(this);
            chip.setText(Lang.NAMES[i]);
            chip.setTextSize(15);
            chip.setTypeface(Ui.label());
            chip.setGravity(Gravity.CENTER);
            chip.setTextColor(on ? Ui.theme.onAccent : Ui.theme.ink);
            chip.setBackground(Ui.matte(on ? Ui.theme.accent : Ui.theme.field, Ui.dp(this, 15)));
            chip.setSingleLine(true);
            chip.setPadding(Ui.dp(this, 15), Ui.dp(this, 9), Ui.dp(this, 15), Ui.dp(this, 9));
            chip.setClickable(true);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    chosen = code;
                    Lang.set(WelcomeActivity.this, code);
                    Ui.apply(WelcomeActivity.this);
                    setContentView(build());
                }
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMarginEnd(Ui.dp(this, 6));
            params.setMarginStart(Ui.dp(this, 6));
            params.bottomMargin = Ui.dp(this, 8);
            chip.setLayoutParams(params);
            // measure the words themselves: a view measured before it is laid out can come
            // back narrow, and then a two-character pill breaks in half («中文» did)
            android.text.TextPaint paint = new android.text.TextPaint();
            paint.set(chip.getPaint());
            int width = (int) Math.ceil(paint.measureText(Lang.NAMES[i]))
                    + Ui.dp(this, 30) + Ui.dp(this, 12);
            if (row == null || used + width > maxWidth) {
                row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER);
                chips.addView(row);
                used = 0;
            }
            row.addView(chip);
            used += width;
        }
    }
}
