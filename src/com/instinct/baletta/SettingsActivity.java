package com.instinct.balatta;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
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

/** Real settings: what it looks like, and the technical knobs, kept apart. */
public class SettingsActivity extends Activity {

    private LinearLayout column;
    private ScrollView scroll;
    private int keepScroll = -1;
    private String themeSignature;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Ui.apply(this);
        Lang.apply(this);
        getWindow().getDecorView().setLayoutDirection(Lang.rtl(this)
                ? android.view.View.LAYOUT_DIRECTION_RTL
                : android.view.View.LAYOUT_DIRECTION_LTR);
        themeSignature = Theme.signature(this);
        setTheme(Ui.theme.dark
                ? android.R.style.Theme_Material_NoActionBar
                : android.R.style.Theme_Material_Light_NoActionBar);
        systemBars();
        if (savedInstanceState != null) {
            keepScroll = savedInstanceState.getInt("scrollY", -1);
        }
        setContentView(build());
        if (keepScroll > 0 && scroll != null) {
            final int y = keepScroll;
            scroll.post(new Runnable() {
                @Override
                public void run() {
                    scroll.scrollTo(0, y);
                }
            });
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (scroll != null) {
            outState.putInt("scrollY", scroll.getScrollY());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!Theme.signature(this).equals(themeSignature)) {
            recreate();
            return;
        }
        Ui.apply(this);
        rebuildRows();
    }

    /** Rebuilds the rows in place, staying where he was instead of jumping back to the top. */
    private void rebuildRows() {
        if (column == null) {
            return;
        }
        final int keep = scroll == null ? 0 : scroll.getScrollY();
        column.removeAllViews();
        fill(column);
        if (scroll != null && keep > 0) {
            scroll.post(new Runnable() {
                @Override
                public void run() {
                    scroll.scrollTo(0, keep);
                }
            });
        }
    }

    private void systemBars() {
        Inset.systemBars(this, Ui.theme.dark);
    }

    private View build() {
        FrameLayout root = new FrameLayout(this);
        root.setLayoutDirection(Lang.rtl(this)
                ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);

        Backdrop.attach(this, root);

        scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 20);
        column.setPadding(pad, Ui.dp(this, 26), pad, Ui.dp(this, 30));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Inset.pad(scroll, 0, 0, 0, 0);

        fill(column);
        return root;
    }

    private void fill(LinearLayout target) {
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText(Lang.t("الإعدادات"));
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
        target.addView(header);

        group(target, Lang.t("أساسي"));
        row(target, Lang.t("لغة التطبيق"), Lang.NAMES[Lang.index(this)],
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Lang.pick(SettingsActivity.this, false);
                    }
                });

        row(target, Lang.t("المظهر"), appearanceName(), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, AppearanceActivity.class));
            }
        });

        group(target, Lang.t("الملصقات"));
        row(target, Lang.t("قصّ الخلفية"), cutoutName(), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choose(Lang.t("قصّ الخلفية"),
                        new String[]{Lang.t("مطفي — الصورة زي ما هي"), Lang.t("خفيف — بيشيل الخلفية السادة"),
                                Lang.t("قوي — بيشيل خلفيات أغمق")},
                        new String[]{Prefs.CUTOUT_OFF, Prefs.CUTOUT_MEDIUM, Prefs.CUTOUT_STRONG},
                        Prefs.cutout(SettingsActivity.this), new Save() {
                            @Override
                            public void save(String value) {
                                Prefs.setCutout(SettingsActivity.this, value);
                            }
                        });
            }
        });
        note(target, Lang.t("مقاس صورة الحزمة ٩٦×٩٦ — ده المقاس اللي واتساب بيطلبه، ومش بيتغير."));
        row(target, Lang.t("جودة الملصق"), qualityName(), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choose(Lang.t("جودة الملصق"),
                        new String[]{Lang.t("أعلى جودة — تحت ١٠٠ كيلو"), Lang.t("متوازن — أصغر شوية"),
                                Lang.t("أصغر حجم — للصور الكتير")},
                        new String[]{"85", "78", "70"}, String.valueOf(Prefs.quality(SettingsActivity.this)),
                        new Save() {
                            @Override
                            public void save(String value) {
                                Prefs.setQuality(SettingsActivity.this, Integer.parseInt(value));
                            }
                        });
            }
        });
        row(target, Lang.t("إطار أبيض حوالين الملصق"), Prefs.stroke(this) ? Lang.t("شغّال") : Lang.t("مطفي"),
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Prefs.setStroke(SettingsActivity.this,
                                !Prefs.stroke(SettingsActivity.this));
                        rebuildRows();
                    }
                });
        row(target, Lang.t("إيموجي الملصق الجديد"), emojiName(), new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choose(Lang.t("إيموجي الملصق الجديد"),
                        new String[]{Lang.t("يدوي — 🙂 وبعدها تغيّره بنفسك"),
                                Lang.t("عشوائي — كل صورة بإيموجي مختلف"),
                                Lang.t("بدون — تيليجرام بس، واتساب بيطلب إيموجي")},
                        new String[]{PackStore.EMOJI_MANUAL, PackStore.EMOJI_RANDOM,
                                PackStore.EMOJI_NONE},
                        Prefs.emojiMode(SettingsActivity.this), new Save() {
                            @Override
                            public void save(String value) {
                                Prefs.setEmojiMode(SettingsActivity.this, value);
                            }
                        });
            }
        });

        group(target, Lang.t("عام"));
        row(target, Lang.t("امسح كل الصور"), "", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialogs.build(SettingsActivity.this)
                        .body(Lang.t("هتمسح كل صور الحزمة من التطبيق. متأكد؟"))
                        .negative(Lang.t("لا"), null)
                        .positive(Lang.t("امسح"), new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                PackStore.clear(SettingsActivity.this);
                            }
                        })
                        .show();
            }
        });

        note(target, Lang.t("بالتة — حزمة ستيكرز واحدة لواتساب وتيليجرام وسيجنال.") + " · " + versionName());
        note(target, Lang.t("الصور بتفضل على تليفونك. الحزمة بتتقرأ من التطبيق مباشرة، ")
                + Lang.t("ومفيش سيرفر ولا حساب."));
    }

    private String versionName() {
        try {
            String v = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            return v == null ? "" : v;
        } catch (Exception e) {
            return "";
        }
    }

    private void group(LinearLayout target, String label) {
        TextView view = new TextView(this);
        view.setText(label);
        view.setTextSize(12);
        view.setTypeface(Ui.label());
        view.setTextColor(Ui.theme.accent2);
        Ui.lift(view);
        view.setLetterSpacing(0.08f);
        view.setPadding(0, Ui.dp(this, 24), 0, Ui.dp(this, 8));
        target.addView(view);
    }

    private void note(LinearLayout target, String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(13);
        view.setTextColor(Ui.theme.inkSoft);
        Ui.lift(view);
        view.setPadding(0, Ui.dp(this, 6), 0, 0);
        target.addView(view);
    }

    private void row(LinearLayout target, String label, String value, View.OnClickListener listener) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        surface(card, 14);
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 14), Ui.dp(this, 14), Ui.dp(this, 14));
        card.setClickable(true);
        card.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.bottomMargin = Ui.dp(this, 8);
        card.setLayoutParams(params);

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(16);
        name.setTypeface(Ui.label());
        name.setTextColor(Ui.theme.ink);
        Ui.lift(name);
        card.addView(name, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView current = new TextView(this);
        current.setText(value);
        current.setTextSize(13);
        current.setTextColor(Ui.theme.inkSoft);
        Ui.lift(current);
        Ui.emojiSpans(this, current);
        card.addView(current);

        target.addView(card);
    }

    /**
     * The card surface: the same glass the home screen's cards wear, so a settings row reads
     * as clearly as card 1 does instead of melting into the painting. With the glass off the
     * theme's own solid surface is used.
     */
    private void surface(LinearLayout card, int radiusDp) {
        if (Ui.theme.dark && Prefs.glass(this)) {
            GlassCard glass = new GlassCard(this, Ui.dp(this, radiusDp));
            card.setBackground(glass);
            Ui.glassCard(card, glass);
        } else {
            card.setBackground(Ui.matte(Ui.theme.card, Ui.dp(this, radiusDp)));
        }
    }

    private interface Save {
        void save(String value);
    }

    private void choose(String title, final String[] labels, final String[] values,
                        String current, final Save save) {
        int checked = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i].equals(current)) {
                checked = i;
            }
        }
        Dialogs.choose(this, title, labels, checked, new Dialogs.Picker() {
            @Override
            public void onPick(int index) {
                save.save(values[index]);
                if (Theme.signature(SettingsActivity.this).equals(themeSignature)) {
                    rebuildRows();
                } else {
                    recreate();
                }
            }
        });
    }

    private String appearanceName() {
        return themeName() + " · " + glassName();
    }

    private String glassName() {
        if (!Prefs.glass(this)) {
            return Lang.t("من غير زجاج");
        }
        String style = Prefs.glassStyle(this);
        if (Prefs.GLASS_CLEAR.equals(style)) {
            return Lang.t("زجاج شفاف");
        }
        if (Prefs.GLASS_FROSTED.equals(style)) {
            return Lang.t("زجاج مجمّد");
        }
        if (Prefs.GLASS_TINTED.equals(style)) {
            return Lang.t("زجاج ملوّن");
        }
        if (Prefs.GLASS_SMOKY.equals(style)) {
            return Lang.t("زجاج دخاني");
        }
        return Lang.t("زجاج افتراضي");
    }

    private String themeName() {
        String mode = Prefs.theme(this);
        if (Prefs.THEME_LIGHT.equals(mode)) {
            return Lang.t("فاتح");
        }
        if (Prefs.THEME_DARK.equals(mode)) {
            return Lang.t("غامق");
        }
        return Lang.t("زي النظام");
    }

    private String cutoutName() {
        String value = Prefs.cutout(this);
        if (Prefs.CUTOUT_OFF.equals(value)) {
            return Lang.t("مطفي");
        }
        if (Prefs.CUTOUT_STRONG.equals(value)) {
            return Lang.t("قوي");
        }
        return Lang.t("خفيف");
    }

    private String qualityName() {
        int quality = Prefs.quality(this);
        if (quality >= 85) {
            return Lang.t("أعلى جودة");
        }
        if (quality >= 78) {
            return Lang.t("متوازن");
        }
        return Lang.t("أصغر حجم");
    }

    private String emojiName() {
        String mode = Prefs.emojiMode(this);
        if (PackStore.EMOJI_RANDOM.equals(mode)) {
            return Lang.t("عشوائي");
        }
        if (PackStore.EMOJI_NONE.equals(mode)) {
            return Lang.t("بدون");
        }
        return Lang.t("يدوي");
    }
}
