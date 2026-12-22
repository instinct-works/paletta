package com.instinct.balatta;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * Every dialog in the app, drawn in the app's own paper and paint instead of the
 * phone's stock sheet: matte card, serif title, and buttons that look like the ones
 * on the screen behind them. Follows the light/dark and Material You setting.
 */
final class Dialogs {

    private Dialogs() {
    }

    static Builder build(Context c) {
        return new Builder(c);
    }

    /** A plain message with one button. */
    static void note(Context c, String title, String body) {
        build(c).title(title).body(body).positive(Lang.t("تمام"), null).show();
    }

    interface Picker {
        void onPick(int index);
    }

    /** A list of choices as matte rows, one of them marked as the current value. */
    static void choose(Context c, String title, String[] labels, int checked, final Picker picker) {
        final Theme t = Theme.current(c).solid();
        final Dialog[] holder = new Dialog[1];
        LinearLayout column = new LinearLayout(c);
        column.setOrientation(LinearLayout.VERTICAL);
        for (int i = 0; i < labels.length; i++) {
            final int which = i;
            TextView row = new TextView(c);
            row.setText(labels[i]);
            row.setTextSize(15);
            row.setTypeface(Ui.label());
            row.setTextColor(t.ink);
            row.setPadding(Ui.dp(c, 16), Ui.dp(c, 14), Ui.dp(c, 16), Ui.dp(c, 14));
            row.setBackground(i == checked
                    ? Ui.matteOutline(t.field, t.accent, Ui.dp(c, 16),
                    Math.max(2, Ui.dp(c, 1.5f)))
                    : Ui.matte(t.field, Ui.dp(c, 16)));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.bottomMargin = Ui.dp(c, 8);
            row.setLayoutParams(lp);
            row.setClickable(true);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (holder[0] != null) {
                        holder[0].dismiss();
                    }
                    if (picker != null) {
                        picker.onPick(which);
                    }
                }
            });
            column.addView(row);
        }
        holder[0] = build(c)
                .title(title)
                .content(column)
                .scroll()
                .negative(Lang.t("إلغاء"), null)
                .show();
    }

    static final class Builder {

        private final Context c;
        private final Theme t;
        private String title;
        private String body;
        private View content;
        private boolean scroll;
        private boolean sheet;
        private String positiveText;
        private String negativeText;
        private String neutralText;
        private View.OnClickListener positiveClick;
        private View.OnClickListener negativeClick;
        private View.OnClickListener neutralClick;

        Builder(Context c) {
            this.c = c;
            // a dialog has nothing behind it, so its panel has to be readable on its own
            this.t = Theme.current(c).solid();
        }

        Builder title(String value) {
            title = value;
            return this;
        }

        Builder body(String value) {
            body = value;
            return this;
        }

        Builder content(View value) {
            content = value;
            return this;
        }

        Builder scroll() {
            scroll = true;
            return this;
        }

        /** Comes up from the bottom edge instead of the middle. */
        Builder sheet() {
            sheet = true;
            return this;
        }

        Builder positive(String text, View.OnClickListener listener) {
            positiveText = text;
            positiveClick = listener;
            return this;
        }

        Builder negative(String text, View.OnClickListener listener) {
            negativeText = text;
            negativeClick = listener;
            return this;
        }

        Builder neutral(String text, View.OnClickListener listener) {
            neutralText = text;
            neutralClick = listener;
            return this;
        }

        Dialog show() {
            final Dialog dialog = new Dialog(c);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            int pad = Ui.dp(c, 20);

            LinearLayout root = new LinearLayout(c);
            root.setOrientation(LinearLayout.VERTICAL);
            GradientDrawable background = new GradientDrawable();
            // a dialog is its own window: it gets the app's panel, not the translucent card
            // colour laid over the page, which came out a muddy maroon he could not place
            background.setColor(t.dark ? 0xFF3A0A0C : 0xFFFBF5EA);
            background.setStroke(Math.max(1, Ui.dp(c, 1)), t.dark ? 0x33FFF5E1 : 0x334A2318);
            int radius = Ui.dp(c, 24);
            if (sheet) {
                background.setCornerRadii(new float[]{radius, radius, radius, radius, 0, 0, 0, 0});
            } else {
                background.setCornerRadii(new float[]{radius, radius, radius, radius,
                        radius, radius, radius, radius});
            }
            root.setBackground(background);
            root.setPadding(pad, pad, pad, Ui.dp(c, 12));

            if (title != null && !title.isEmpty()) {
                TextView view = new TextView(c);
                view.setText(title);
                view.setTypeface(Ui.display());
                view.setTextSize(22);
                view.setTextColor(t.ink);
                view.setPadding(0, 0, 0, Ui.dp(c, 8));
                root.addView(view);
            }
            if (body != null && !body.isEmpty()) {
                TextView view = new TextView(c);
                view.setText(body);
                view.setTypeface(Ui.body());
                view.setTextSize(17);
                view.setLineSpacing(Ui.dp(c, 6), 1f);
                view.setTextColor(t.inkSoft);
                root.addView(view);
            }
            if (content != null) {
                if (scroll) {
                    ScrollView holder = new ScrollView(c);
                    holder.setVerticalScrollBarEnabled(false);
                    holder.addView(content, new ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
                    params.topMargin = Ui.dp(c, 12);
                    root.addView(holder, params);
                } else {
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    params.topMargin = Ui.dp(c, 12);
                    root.addView(content, params);
                }
            }

            LinearLayout buttons = new LinearLayout(c);
            buttons.setOrientation(LinearLayout.HORIZONTAL);
            buttons.setGravity(Gravity.CENTER_VERTICAL);
            addButton(buttons, neutralText, neutralClick, dialog, false);
            addButton(buttons, negativeText, negativeClick, dialog, false);
            addButton(buttons, positiveText, positiveClick, dialog, true);
            if (buttons.getChildCount() > 0) {
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                params.topMargin = Ui.dp(c, 18);
                root.addView(buttons, params);
            }

            dialog.setContentView(root);
            dialog.setCanceledOnTouchOutside(true);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.62f;
                window.setAttributes(attributes);
                window.setGravity(sheet ? Gravity.BOTTOM : Gravity.CENTER);
                DisplayMetrics metrics = c.getResources().getDisplayMetrics();
                int width = sheet ? ViewGroup.LayoutParams.MATCH_PARENT
                        : Math.round(metrics.widthPixels * 0.92f);
                window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
            }
            dialog.show();
            // some phones drop the dim when the window is transparent, so set it again now
            Window shown = dialog.getWindow();
            if (shown != null) {
                WindowManager.LayoutParams params = shown.getAttributes();
                params.dimAmount = 0.62f;
                shown.setAttributes(params);
            }
            return dialog;
        }

        private void addButton(LinearLayout row, String text, final View.OnClickListener click,
                               final Dialog dialog, boolean primary) {
            if (text == null || text.isEmpty()) {
                return;
            }
            TextView view = new TextView(c);
            view.setText(text);
            view.setTypeface(Ui.label());
            view.setTextSize(16);
            view.setGravity(Gravity.CENTER);
            view.setPadding(Ui.dp(c, 18), Ui.dp(c, 12), Ui.dp(c, 18), Ui.dp(c, 12));
            if (primary) {
                view.setTextColor(t.onAccent);
                view.setBackground(Ui.matte(t.accent, Ui.dp(c, 18)));
            } else {
                view.setTextColor(t.ink);
                view.setBackground(Ui.matteOutline(0x00000000, t.outline, Ui.dp(c, 18),
                        Math.max(1, Ui.dp(c, 1))));
            }
            view.setClickable(true);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMarginStart(Ui.dp(c, 8));
            view.setLayoutParams(params);
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    if (click != null) {
                        click.onClick(v);
                    }
                }
            });
            row.addView(view);
        }
    }
}
