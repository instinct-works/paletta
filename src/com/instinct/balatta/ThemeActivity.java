package com.instinct.balatta;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** The theme screen: light, dark, follow the phone, and the phone's own colours. */
public class ThemeActivity extends Activity {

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

    private void systemBars() {
        Window window = getWindow();
        window.setStatusBarColor(Ui.theme.bg);
        window.setNavigationBarColor(Ui.theme.bg);
        View decor = window.getDecorView();
        int flags = decor.getSystemUiVisibility();
        if (Ui.theme.dark) {
            flags &= ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        } else {
            flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        }
        decor.setSystemUiVisibility(flags);
    }

    private View build() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);

        ImageView painting = new ImageView(this);
        painting.setImageResource(R.drawable.bg_paint);
        painting.setScaleType(ImageView.ScaleType.CENTER_CROP);
        root.addView(painting, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        View scrim = new View(this);
        scrim.setBackgroundColor(Ui.theme.scrim);
        root.addView(scrim, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 20);
        column.setPadding(pad, Ui.dp(this, 26), pad, Ui.dp(this, 30));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText(Lang.t("الثيم"));
        title.setTextSize(30);
        title.setTypeface(Ui.display());
        title.setTextColor(Ui.theme.ink);
        header.addView(title, new LinearLayout.LayoutParams(0,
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
        header.addView(back, new LinearLayout.LayoutParams(Ui.dp(this, 40), Ui.dp(this, 40)));
        column.addView(header);

        TextView hint = new TextView(this);
        hint.setText(Lang.t("اختار شكل التطبيق. بيتغير على طول."));
        hint.setTextSize(12);
        hint.setTextColor(Ui.theme.inkSoft);
        hint.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 16));
        column.addView(hint);

        column.addView(option(Lang.t("فاتح — ورق وحبر"), Theme.light(), Prefs.THEME_LIGHT));
        column.addView(option(Lang.t("غامق — ليل"), Theme.dark(), Prefs.THEME_DARK));
        column.addView(option(Lang.t("زي النظام — بيمشي مع تليفونك"), Theme.current(this), Prefs.THEME_SYSTEM));

        if (Build.VERSION.SDK_INT >= 31) {
            column.addView(materialYouCard());
        } else {
            TextView note = new TextView(this);
            note.setText(Lang.t("ألوان الموبايل (Material You) محتاجة أندرويد ١٢ أو أحدث."));
            note.setTextSize(12);
            note.setTextColor(Ui.theme.inkSoft);
            note.setPadding(0, Ui.dp(this, 14), 0, 0);
            column.addView(note);
        }
        return root;
    }

    private View option(String label, final Theme preview, final String mode) {
        boolean selected = mode.equals(Prefs.theme(this));
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 16)));
        card.setPadding(Ui.dp(this, 12), Ui.dp(this, 12), Ui.dp(this, 12), Ui.dp(this, 12));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = Ui.dp(this, 12);
        card.setLayoutParams(params);
        card.setClickable(true);
        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setTheme(ThemeActivity.this, mode);
                recreate();
            }
        });

        card.addView(swatch(preview));

        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        footer.setPadding(0, Ui.dp(this, 10), 0, 0);

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(14);
        name.setTypeface(Ui.label());
        name.setTextColor(Ui.theme.ink);
        footer.addView(name, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView mark = new TextView(this);
        mark.setText(selected ? "✓" : "");
        mark.setTextSize(15);
        mark.setTextColor(Ui.theme.accent);
        footer.addView(mark);
        card.addView(footer);
        return card;
    }

    private View swatch(Theme t) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackground(Ui.matte(t.bg, Ui.dp(this, 12)));
        box.setPadding(Ui.dp(this, 14), Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 12));

        TextView word = new TextView(this);
        word.setText(Lang.t("بالتة"));
        word.setTextSize(15);
        word.setTypeface(Ui.display());
        word.setTextColor(t.ink);
        box.addView(word);

        View accentBar = new View(this);
        accentBar.setBackground(Ui.matte(t.accent, Ui.dp(this, 4)));
        LinearLayout.LayoutParams accentParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 92), Ui.dp(this, 9));
        accentParams.topMargin = Ui.dp(this, 8);
        box.addView(accentBar, accentParams);

        View softBar = new View(this);
        softBar.setBackground(Ui.matte(t.inkSoft, Ui.dp(this, 4)));
        LinearLayout.LayoutParams softParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 58), Ui.dp(this, 7));
        softParams.topMargin = Ui.dp(this, 6);
        box.addView(softBar, softParams);

        TextView chip = new TextView(this);
        chip.setText(Lang.t("أضِف"));
        chip.setTextSize(10);
        chip.setTypeface(Ui.label());
        chip.setTextColor(t.onAccent);
        chip.setGravity(Gravity.CENTER);
        chip.setBackground(Ui.matte(t.accent, Ui.dp(this, 8)));
        LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(
                Ui.dp(this, 56), Ui.dp(this, 24));
        chipParams.topMargin = Ui.dp(this, 10);
        box.addView(chip, chipParams);
        return box;
    }

    private View materialYouCard() {
        boolean on = Prefs.materialYou(this);
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, 16)));
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 14), Ui.dp(this, 14), Ui.dp(this, 14));
        card.setClickable(true);
        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Prefs.setMaterialYou(ThemeActivity.this, !Prefs.materialYou(ThemeActivity.this));
                recreate();
            }
        });

        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);

        TextView name = new TextView(this);
        name.setText(Lang.t("ألوان الموبايل (Material You)"));
        name.setTextSize(14);
        name.setTypeface(Ui.label());
        name.setTextColor(Ui.theme.ink);
        head.addView(name, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView state = new TextView(this);
        state.setText(on ? Lang.t("مفتوح") : Lang.t("مقفول"));
        state.setTextSize(12);
        state.setTextColor(on ? Ui.theme.accent : Ui.theme.muted);
        head.addView(state);
        card.addView(head);

        TextView line = new TextView(this);
        line.setText(Lang.t("بياخد ألوان خلفية تليفونك بدل الورق والحبر."));
        line.setTextSize(12);
        line.setTextColor(Ui.theme.inkSoft);
        line.setPadding(0, Ui.dp(this, 6), 0, 0);
        card.addView(line);
        return card;
    }
}
