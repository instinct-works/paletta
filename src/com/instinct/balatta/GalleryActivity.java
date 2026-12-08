package com.instinct.balatta;

import android.Manifest;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Size;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** The phone's own pictures, with a tick on everything already in the pack. */
public class GalleryActivity extends Activity {

    private static final int REQ_PERM = 21;
    private boolean loaded;
    private static final int MAX_ITEMS = 120;
    private static final int THUMB_PX = 180;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private GridLayout grid;
    private TextView counter;
    private TextView addButton;
    private TextView empty;

    private final List<Uri> uris = new ArrayList<Uri>();
    private final List<String> ids = new ArrayList<String>();
    private final List<ImageView> cells = new ArrayList<ImageView>();
    private final Set<Integer> selected = new HashSet<Integer>();
    private final Set<String> taken = new HashSet<String>();
    private boolean videoMode;
    private TextView photosTab;
    private TextView videosTab;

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
        PackStore pack = PackStore.load(this);
        for (String id : pack.mediaIds) {
            if (id != null && !id.isEmpty()) {
                taken.add(id);
            }
        }
        setContentView(build());
        if (hasImageAccess()) {
            load();
        } else {
            requestPermissions(permissions(), REQ_PERM);
        }
    }

    private String[] permissions() {
        if (Build.VERSION.SDK_INT >= 34) {
            return new String[]{Manifest.permission.READ_MEDIA_IMAGES,
                    "android.permission.READ_MEDIA_VISUAL_USER_SELECTED",
                    Manifest.permission.READ_MEDIA_VIDEO};
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return new String[]{Manifest.permission.READ_MEDIA_IMAGES,
                    Manifest.permission.READ_MEDIA_VIDEO};
        }
        return new String[]{Manifest.permission.READ_EXTERNAL_STORAGE};
    }

    /**
     * The gallery needs the pictures. Video is the extra tab: if the phone says no to video
     * the pictures still open. Android 14 can also grant only the photos the user picked,
     * and that counts as access too.
     */
    private boolean hasImageAccess() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES)
                    == PackageManager.PERMISSION_GRANTED) {
                return true;
            }
            return Build.VERSION.SDK_INT >= 34
                    && checkSelfPermission("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")
                    == PackageManager.PERMISSION_GRANTED;
        }
        return checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                == PackageManager.PERMISSION_GRANTED;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == REQ_PERM) {
            if (hasImageAccess()) {
                load();
            } else {
                String message = Lang.t("محتاج إذن الصور عشان أعرضها. من غير الإذن مش هقدر أقرأ الاستوديو.");
                showEmpty(message);
                Dialogs.build(this)
                        .title(Lang.t("صور تليفونك"))
                        .body(message)
                        .positive(Lang.t("افتح الإعدادات"), new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                openSettings();
                            }
                        })
                        .negative(Lang.t("جرّب تاني"), new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                requestPermissions(permissions(), REQ_PERM);
                            }
                        })
                        .show();
            }
        }
    }

    private void openSettings() {
        try {
            startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts("package", getPackageName(), null)));
        } catch (Exception ignored) {
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!loaded && hasImageAccess()) {
            load();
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

        View background = new View(this);
        background.setBackgroundColor(Ui.theme.bg);
        root.addView(background, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 20);
        column.setPadding(pad, Ui.dp(this, 26), pad, Ui.dp(this, 100));
        scroll.addView(column, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(this);
        title.setText(Lang.t("صور تليفونك"));
        title.setTextSize(26);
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

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        photosTab = tab(Lang.t("صور"), true, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!videoMode) {
                    return;
                }
                videoMode = false;
                styleTabs();
                reload();
            }
        });
        videosTab = tab(Lang.t("فيديو"), false, new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (videoMode) {
                    return;
                }
                videoMode = true;
                styleTabs();
                reload();
            }
        });
        LinearLayout.LayoutParams tabParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 40));
        tabParams.setMarginEnd(Ui.dp(this, 8));
        tabs.addView(photosTab, tabParams);
        tabs.addView(videosTab, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, Ui.dp(this, 40)));
        column.addView(tabs);

        counter = new TextView(this);
        counter.setTextSize(12);
        counter.setTextColor(Ui.theme.inkSoft);
        counter.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 12));
        counter.setText(Lang.t("دوس على الصور اللي تحبها. اللي عليه ✓ موجود في الحزمة."));
        column.addView(counter);

        empty = new TextView(this);
        empty.setTextSize(13);
        empty.setTextColor(Ui.theme.inkSoft);
        empty.setVisibility(View.GONE);
        column.addView(empty);

        grid = new GridLayout(this);
        grid.setColumnCount(3);
        column.addView(grid);

        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.VERTICAL);
        bar.setPadding(pad, Ui.dp(this, 10), pad, Ui.dp(this, 14));
        bar.setBackgroundColor(Ui.theme.bg);
        addButton = new TextView(this);
        addButton.setText(Lang.t("أضف الصور"));
        addButton.setTextSize(16);
        addButton.setTypeface(Ui.label());
        addButton.setTextColor(Ui.theme.onAccent);
        addButton.setGravity(Gravity.CENTER);
        addButton.setBackground(Ui.matte(Ui.theme.accent, Ui.dp(this, 16)));
        addButton.setClickable(true);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishWithSelection();
            }
        });
        bar.addView(addButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 56)));
        FrameLayout.LayoutParams barParams = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        barParams.gravity = Gravity.BOTTOM;
        root.addView(bar, barParams);
        return root;
    }

    private TextView tab(String text, boolean active, View.OnClickListener listener) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(14);
        view.setTypeface(Ui.label());
        view.setGravity(Gravity.CENTER);
        view.setPadding(Ui.dp(this, 18), 0, Ui.dp(this, 18), 0);
        view.setBackground(active
                ? Ui.matte(Ui.theme.accent, Ui.dp(this, 12))
                : Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 12),
                        Math.max(1, Ui.dp(this, 1))));
        view.setTextColor(active ? Ui.theme.onAccent : Ui.theme.ink);
        view.setClickable(true);
        view.setOnClickListener(listener);
        return view;
    }

    private void styleTabs() {
        if (photosTab == null || videosTab == null) {
            return;
        }
        photosTab.setBackground(!videoMode
                ? Ui.matte(Ui.theme.accent, Ui.dp(this, 12))
                : Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 12),
                        Math.max(1, Ui.dp(this, 1))));
        photosTab.setTextColor(!videoMode ? Ui.theme.onAccent : Ui.theme.ink);
        videosTab.setBackground(videoMode
                ? Ui.matte(Ui.theme.accent, Ui.dp(this, 12))
                : Ui.matteOutline(Ui.theme.card, Ui.theme.outline, Ui.dp(this, 12),
                        Math.max(1, Ui.dp(this, 1))));
        videosTab.setTextColor(videoMode ? Ui.theme.onAccent : Ui.theme.ink);
    }

    private void reload() {
        uris.clear();
        ids.clear();
        selected.clear();
        cells.clear();
        if (grid != null) {
            grid.removeAllViews();
        }
        if (empty != null) {
            empty.setVisibility(View.GONE);
        }
        updateCounter();
        load();
    }

    private void showEmpty(String text) {
        if (empty != null) {
            empty.setText(text);
            empty.setVisibility(View.VISIBLE);
        }
    }

    private void load() {
        loaded = true;
        new Thread(new Runnable() {
            @Override
            public void run() {
                final List<Uri> found = new ArrayList<Uri>();
                final List<String> foundIds = new ArrayList<String>();
                Cursor cursor = null;
                boolean videos = videoMode;
                try {
                    String[] projection = {MediaStore.MediaColumns._ID};
                    Uri collection = videos
                            ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI
                            : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    cursor = getContentResolver().query(collection, projection,
                            null, null, MediaStore.MediaColumns.DATE_ADDED + " DESC");
                    if (cursor != null) {
                        int idColumn = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns._ID);
                        while (cursor.moveToNext() && found.size() < MAX_ITEMS) {
                            long id = cursor.getLong(idColumn);
                            found.add(ContentUris.withAppendedId(collection, id));
                            foundIds.add(String.valueOf(id));
                        }
                    }
                } catch (Exception ex) {
                    // A provider that refuses the query leaves the grid empty and says so.
                } finally {
                    if (cursor != null) {
                        cursor.close();
                    }
                }
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (found.isEmpty()) {
                            showEmpty(videoMode
                                    ? Lang.t("مفيش فيديو في الاستوديو، أو مش قادر أوصله.")
                                    : Lang.t("مفيش صور في الاستوديو، أو مش قادر أوصلها."));
                            return;
                        }
                        uris.addAll(found);
                        ids.addAll(foundIds);
                        renderGrid();
                        loadThumbs();
                    }
                });
            }
        }).start();
    }

    private void renderGrid() {
        grid.removeAllViews();
        cells.clear();
        int gap = Ui.dp(this, 6);
        int width = getResources().getDisplayMetrics().widthPixels - Ui.dp(this, 40);
        int cell = (width - gap * 2) / 3;
        for (int i = 0; i < uris.size(); i++) {
            final int index = i;
            FrameLayout holder = new FrameLayout(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = cell;
            params.height = cell;
            params.setMargins(0, 0, gap, gap);
            holder.setLayoutParams(params);

            ImageView image = new ImageView(this);
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            image.setBackgroundColor(Ui.theme.field);
            holder.addView(image, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            cells.add(image);

            if (taken.contains(ids.get(i))) {
                View dim = new View(this);
                dim.setBackgroundColor(0x9917151A);
                holder.addView(dim, new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                TextView tick = new TextView(this);
                tick.setText("✓");
                tick.setTextSize(20);
                tick.setTextColor(0xFFFFFFFF);
                tick.setGravity(Gravity.CENTER);
                holder.addView(tick, new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            } else {
                holder.setClickable(true);
                holder.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (videoMode) {
                            returnVideo(index);
                        } else {
                            toggle(index, v);
                        }
                    }
                });
            }
            grid.addView(holder);
        }
    }

    private void toggle(int index, View holder) {
        if (selected.contains(index)) {
            selected.remove(index);
            holder.setForeground(null);
        } else {
            selected.add(index);
            holder.setForeground(Ui.matteOutline(0x00FFFFFF, Ui.theme.accent, Ui.dp(this, 6),
                    Ui.dp(this, 3)));
        }
        updateCounter();
    }

    private void updateCounter() {
        if (addButton == null) {
            return;
        }
        if (selected.isEmpty()) {
            addButton.setText(Lang.t("أضف الصور"));
        } else {
            addButton.setText(Lang.t("أضف ") + selected.size() + Lang.t(" صورة"));
        }
    }

    private void returnVideo(int index) {
        Intent data = new Intent();
        data.putExtra("video", true);
        data.putExtra("uri", uris.get(index));
        setResult(RESULT_OK, data);
        finish();
    }

    private void finishWithSelection() {
        if (selected.isEmpty()) {
            finish();
            return;
        }
        ArrayList<Uri> chosen = new ArrayList<Uri>();
        List<Integer> ordered = new ArrayList<Integer>(selected);
        java.util.Collections.sort(ordered);
        for (Integer index : ordered) {
            chosen.add(uris.get(index));
        }
        Intent data = new Intent();
        data.putParcelableArrayListExtra("uris", chosen);
        setResult(RESULT_OK, data);
        finish();
    }

    private void loadThumbs() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 4;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                for (int i = 0; i < uris.size(); i++) {
                    final Bitmap bitmap = thumb(uris.get(i), options);
                    if (bitmap == null) {
                        continue;
                    }
                    final int index = i;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (index < cells.size()) {
                                cells.get(index).setImageBitmap(bitmap);
                            }
                        }
                    });
                }
            }
        }).start();
    }

    private Bitmap thumb(Uri uri, BitmapFactory.Options options) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                return getContentResolver().loadThumbnail(uri,
                        new Size(THUMB_PX, THUMB_PX), null);
            }
            long id = android.content.ContentUris.parseId(uri);
            if (videoMode) {
                return MediaStore.Video.Thumbnails.getThumbnail(getContentResolver(), id,
                        MediaStore.Video.Thumbnails.MINI_KIND, options);
            }
            return MediaStore.Images.Thumbnails.getThumbnail(getContentResolver(), id,
                    MediaStore.Images.Thumbnails.MINI_KIND, options);
        } catch (Exception ex) {
            return null;
        }
    }
}
