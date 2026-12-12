package com.instinct.balatta;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * The emoji picker as its own screen: a search field, the packs as chips, and tiles big
 * enough to hit with a thumb. It opens from the emoji on a picture and hands the chosen
 * character straight back.
 */
public class EmojiPickerActivity extends Activity {

    public static final String EXTRA_EMOJI = "emoji";

    private LinearLayout grid;
    private EditText search;
    private LinearLayout packRow;
    private int pack = -1;
    private String query = "";
    private final ArrayList<String> shown = new ArrayList<String>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Ui.apply(this);
        setContentView(build());
    }

    private View build() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);
        Backdrop.attach(this, root);

        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 16);
        column.setPadding(pad, Ui.dp(this, 18), pad, Ui.dp(this, 12));

        // header: back, title, and the style note
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(0, 0, 0, Ui.dp(this, 12));

        TextView back = new TextView(this);
        back.setText("\u2039");
        back.setTextSize(26);
        back.setTypeface(Ui.display());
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
        head.addView(back, new LinearLayout.LayoutParams(Ui.dp(this, 36), Ui.dp(this, 36)));

        TextView title = new TextView(this);
        title.setText(Lang.t("اختار إيموجي"));
        title.setTextSize(22);
        title.setTypeface(Ui.display());
        title.setTextColor(Ui.theme.ink);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        titleParams.setMarginStart(Ui.dp(this, 10));
        head.addView(title, titleParams);

        TextView count = new TextView(this);
        count.setText(String.valueOf(EmojiNames.ALL.length));
        count.setTextSize(12);
        count.setTextColor(Ui.theme.inkSoft);
        head.addView(count);
        column.addView(head);

        // search
        search = new EditText(this);
        search.setHint(Lang.t("دوّر على إيموجي بالاسم"));
        search.setSingleLine(true);
        search.setTextSize(15);
        search.setTypeface(Ui.body());
        search.setTextColor(Ui.theme.ink);
        search.setHintTextColor(Ui.theme.muted);
        search.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 16)));
        search.setPadding(Ui.dp(this, 14), Ui.dp(this, 10), Ui.dp(this, 14), Ui.dp(this, 10));
        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                query = s.toString().trim().toLowerCase();
                renderGrid();
            }
        });
        column.addView(search);

        // packs
        HorizontalScrollView packScroll = new HorizontalScrollView(this);
        packScroll.setHorizontalScrollBarEnabled(false);
        packRow = new LinearLayout(this);
        packRow.setOrientation(LinearLayout.HORIZONTAL);
        packRow.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 6));
        packScroll.addView(packRow, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        column.addView(packScroll);

        ScrollView scroll = new ScrollView(this);
        grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(grid, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        column.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        Inset.pad(column, 0, 0, 0, 0);
        root.addView(column, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        buildPacks();
        renderGrid();
        return root;
    }

    private void buildPacks() {
        packRow.removeAllViews();
        addPackChip(Lang.t("الكل"), -1);
        for (int i = 0; i < EmojiNames.PACKS.length; i++) {
            addPackChip(Lang.t(EmojiNames.PACKS[i]), i);
        }
    }

    private void addPackChip(String label, final int index) {
        boolean on = index == pack;
        TextView chip = new TextView(this);
        chip.setText(label);
        chip.setTextSize(13);
        chip.setTypeface(Ui.label());
        chip.setTextColor(on ? Ui.theme.onAccent : Ui.theme.inkSoft);
        chip.setGravity(Gravity.CENTER);
        chip.setBackground(Ui.matte(on ? Ui.theme.accent : Ui.theme.field, Ui.dp(this, 14)));
        chip.setPadding(Ui.dp(this, 14), Ui.dp(this, 8), Ui.dp(this, 14), Ui.dp(this, 8));
        chip.setClickable(true);
        chip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pack = index;
                buildPacks();
                renderGrid();
            }
        });
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMarginEnd(Ui.dp(this, 8));
        packRow.addView(chip, params);
    }

    /** Everything that matches the search and the chosen pack, laid out four to a row. */
    private void renderGrid() {
        if (grid == null) {
            return;
        }
        grid.removeAllViews();
        shown.clear();
        for (String row : EmojiNames.ALL) {
            String[] parts = row.split("\u0001");
            if (parts.length < 4) {
                continue;
            }
            int cat = Integer.parseInt(parts[3]);
            if (pack >= 0 && cat != pack) {
                continue;
            }
            if (query.length() > 0) {
                boolean hit = parts[1].toLowerCase().contains(query)
                        || parts[2].toLowerCase().contains(query)
                        || parts[0].equals(query);
                if (!hit) {
                    continue;
                }
            }
            shown.add(parts[0]);
        }

        if (shown.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText(Lang.t("مفيش إيموجي بالاسم ده. جرّب كلمة تانية."));
            empty.setTextSize(14);
            empty.setTextColor(Ui.theme.inkSoft);
            empty.setPadding(Ui.dp(this, 4), Ui.dp(this, 24), Ui.dp(this, 4), 0);
            grid.addView(empty);
            return;
        }

        final int columns = 4;
        int size = Ui.dp(this, 64);
        int gap = Ui.dp(this, 8);
        LinearLayout row = null;
        for (int i = 0; i < shown.size(); i++) {
            if (i % columns == 0) {
                row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(0, 0, 0, gap);
                grid.addView(row);
            }
            final String emoji = shown.get(i);
            TextView cell = new TextView(this);
            cell.setText(emoji);
            cell.setTextSize(30);
            cell.setGravity(Gravity.CENTER);
            cell.setBackground(Ui.matte(Ui.theme.field, Ui.dp(this, 18)));
            Ui.emojiFace(this, cell);
            cell.setClickable(true);
            cell.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent out = new Intent();
                    out.putExtra(EXTRA_EMOJI, emoji);
                    setResult(RESULT_OK, out);
                    finish();
                }
            });
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(size, size);
            params.setMarginEnd(gap);
            row.addView(cell, params);
        }
    }
}
