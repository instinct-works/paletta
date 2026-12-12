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
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setGravity(Gravity.CENTER_HORIZONTAL);
        int pad = Ui.dp(this, 26);
        column.setPadding(pad, Ui.dp(this, 48), pad, Ui.dp(this, 32));

        ImageView mark = new ImageView(this);
        mark.setImageResource(R.mipmap.ic_launcher);
        column.addView(mark, new LinearLayout.LayoutParams(Ui.dp(this, 120), Ui.dp(this, 120)));

        TextView name = new TextView(this);
        name.setText(Lang.t("بالتة"));
        name.setTextSize(38);
        name.setTypeface(Ui.display());
        name.setTextColor(Ui.theme.ink);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, Ui.dp(this, 14), 0, 0);
        column.addView(name);

        TextView tagline = new TextView(this);
        tagline.setText(Lang.t("من صورة... لملصق"));
        tagline.setTextSize(14);
        tagline.setTextColor(Ui.theme.inkSoft);
        tagline.setGravity(Gravity.CENTER);
        tagline.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 26));
        column.addView(tagline);

        TextView prompt = new TextView(this);
        prompt.setText(Lang.t("اختار لغتك"));
        prompt.setTextSize(13);
        prompt.setTypeface(Ui.label());
        prompt.setTextColor(Ui.theme.inkSoft);
        prompt.setGravity(Gravity.CENTER);
        prompt.setPadding(0, 0, 0, Ui.dp(this, 10));
        column.addView(prompt);

        chips = new LinearLayout(this);
        chips.setOrientation(LinearLayout.VERTICAL);
        column.addView(chips);
        buildChips();

        TextView start = new TextView(this);
        start.setText(Lang.t("يلا نبدأ"));
        start.setTextSize(16);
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
                finish();
            }
        });
        LinearLayout.LayoutParams startParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 54));
        startParams.topMargin = Ui.dp(this, 26);
        column.addView(start, startParams);

        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Inset.pad(scroll, 0, 0, 0, 0);
        return root;
    }

    /** Two chips to a row, each in its own script, the chosen one in gold. */
    private void buildChips() {
        if (chips == null) {
            return;
        }
        chips.removeAllViews();
        LinearLayout row = null;
        for (int i = 0; i < Lang.CODES.length; i++) {
            if (i % 2 == 0) {
                row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(0, 0, 0, Ui.dp(this, 8));
                chips.addView(row);
            }
            final String code = Lang.CODES[i];
            boolean on = code.equals(chosen);
            TextView chip = new TextView(this);
            chip.setText(Lang.NAMES[i]);
            chip.setTextSize(14);
            chip.setTypeface(Ui.label());
            chip.setGravity(Gravity.CENTER);
            chip.setTextColor(on ? Ui.theme.onAccent : Ui.theme.ink);
            chip.setBackground(Ui.matte(on ? Ui.theme.accent : Ui.theme.field, Ui.dp(this, 14)));
            chip.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 12));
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
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            params.setMarginEnd(Ui.dp(this, 4));
            params.setMarginStart(Ui.dp(this, 4));
            row.addView(chip, params);
        }
    }
}
