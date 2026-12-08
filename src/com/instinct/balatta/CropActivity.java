package com.instinct.balatta;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;

/** Framing one sticker: move it, zoom it, done. */
public class CropActivity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private CropView cropView;
    private Bitmap source;
    private int index;
    private float zoom = 1f;
    private float cx = 0.5f;
    private float cy = 0.5f;
    private TextView status;
    private boolean saving;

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
        index = getIntent().getIntExtra("index", 0);

        PackStore pack = PackStore.load(this);
        if (index < 0 || index >= pack.stickers.size()) {
            finish();
            return;
        }
        String sourceName = index < pack.sources.size() ? pack.sources.get(index) : "";
        File sourceFile = sourceName == null || sourceName.isEmpty()
                ? null : PackStore.file(this, sourceName);
        if (sourceFile == null || !sourceFile.exists()) {
            sourceFile = PackStore.file(this, pack.stickers.get(index));
        }
        source = BitmapFactory.decodeFile(sourceFile.getAbsolutePath());
        if (source == null) {
            finish();
            return;
        }
        if (index < pack.zooms.size()) {
            zoom = pack.zooms.get(index);
            cx = pack.cxs.get(index);
            cy = pack.cys.get(index);
        }
        setContentView(build());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (source != null) {
            source.recycle();
            source = null;
        }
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
        title.setText(Lang.t("تأطير الصورة"));
        title.setTextSize(28);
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
        hint.setText(Lang.t("اسحب الصورة عشان تحدد الجزء اللي هيبقى ستيكر، وقرّب بإصبعين."));
        hint.setTextSize(12);
        hint.setTextColor(Ui.theme.inkSoft);
        hint.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 14));
        column.addView(hint);

        cropView = new CropView(this);
        cropView.setSource(source);
        cropView.setFraming(zoom, cx, cy);
        column.addView(cropView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        status = new TextView(this);
        status.setTextSize(12);
        status.setTextColor(Ui.theme.inkSoft);
        status.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 14));
        status.setText(Lang.t("المربع ده هو اللي هيتبعت. الأصل محفوظ على تليفونك."));
        column.addView(status);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);

        TextView reset = new TextView(this);
        reset.setText(Lang.t("زي الأصل"));
        reset.setTextSize(15);
        reset.setTypeface(Ui.label());
        reset.setTextColor(Ui.theme.ink);
        reset.setGravity(Gravity.CENTER);
        reset.setBackground(Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 14),
                Math.max(1, Ui.dp(this, 1))));
        reset.setClickable(true);
        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cropView.setFraming(1f, 0.5f, 0.5f);
            }
        });
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(0, Ui.dp(this, 52));
        resetParams.weight = 0.4f;
        resetParams.setMarginEnd(Ui.dp(this, 10));
        actions.addView(reset, resetParams);

        TextView done = new TextView(this);
        done.setText(Lang.t("تم"));
        done.setTextSize(16);
        done.setTypeface(Ui.label());
        done.setTextColor(Ui.theme.onAccent);
        done.setGravity(Gravity.CENTER);
        done.setBackground(Ui.matte(Ui.theme.accent, Ui.dp(this, 14)));
        done.setClickable(true);
        done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                save();
            }
        });
        LinearLayout.LayoutParams doneParams = new LinearLayout.LayoutParams(0, Ui.dp(this, 52));
        doneParams.weight = 0.6f;
        actions.addView(done, doneParams);
        column.addView(actions);
        return root;
    }

    private void save() {
        if (saving || cropView == null) {
            return;
        }
        saving = true;
        final float z = cropView.zoomValue();
        final float x = cropView.centerX();
        final float y = cropView.centerY();
        if (status != null) {
            status.setText(Lang.t("بيحفظ…"));
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                final boolean ok = PackStore.reframe(CropActivity.this, index, z, x, y);
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        saving = false;
                        if (ok) {
                            setResult(RESULT_OK);
                            finish();
                        } else if (status != null) {
                            status.setText(Lang.t("مقدرتش أحفظ. جرّب تاني."));
                        }
                    }
                });
            }
        }).start();
    }
}
