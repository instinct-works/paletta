package com.instinct.balatta;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/** Every emoji on the phone as a grid, holding as many choices per sticker as he makes. */
final class EmojiGrid extends BaseAdapter {

    private final Context c;
    private final Theme t;
    private final LinkedHashSet<String> chosen = new LinkedHashSet<String>();

    EmojiGrid(Context c, Theme t, List<String> start) {
        this.c = c;
        this.t = t;
        if (start != null) {
            for (String s : start) {
                if (s != null && !s.trim().isEmpty()) {
                    chosen.add(s);
                }
            }
        }
    }

    @Override
    public int getCount() {
        return EmojiData.ALL.length;
    }

    @Override
    public Object getItem(int position) {
        return EmojiData.ALL[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    /** Adds or removes one emoji, keeping the order he picked them in. */
    void toggle(int position) {
        if (position < 0 || position >= EmojiData.ALL.length) {
            return;
        }
        String emoji = EmojiData.ALL[position];
        if (!chosen.remove(emoji)) {
            chosen.add(emoji);
        }
        notifyDataSetChanged();
    }

    List<String> chosen() {
        return new ArrayList<String>(chosen);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView cell = convertView instanceof TextView ? (TextView) convertView : newCell();
        String emoji = EmojiData.ALL[position];
        cell.setText(emoji);
        boolean picked = chosen.contains(emoji);
        cell.setBackground(picked
                ? Ui.matteOutline(t.field, t.accent, Ui.dp(c, 12), Math.max(2, Ui.dp(c, 1.5f)))
                : Ui.matte(t.field, Ui.dp(c, 12)));
        return cell;
    }

    private TextView newCell() {
        TextView cell = new TextView(c);
        cell.setTextSize(24);
        cell.setGravity(Gravity.CENTER);
        cell.setPadding(0, Ui.dp(c, 6), 0, Ui.dp(c, 6));
        Ui.emojiFace(c, cell);
        return cell;
    }
}
