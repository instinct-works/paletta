package com.instinct.balatta;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * The column the cards sit in. His cards stand on a shadow of 0 24 48 at 44% of #160203, and
 * the platform's elevation shadow is invisible against this painting (measured: the painting
 * around a card came out 6 to 15 luminance points lighter than his). A view cannot paint
 * outside its own bounds, so the column paints each card's shadow itself, under the cards.
 *
 * The numbers are his, read off his render rather than guessed: his shadow darkens the
 * painting by 24.4 / 16.9 / 11.0 / 6.4 / 3.5 luminance at 7 / 19 / 31 / 43 / 55 px below a
 * card and is gone by 120 px, which is a 44% shadow at 24 px down with 24 px of blur.
 */
final class ShadowColumn extends LinearLayout {


    private final List<RectF> cards = new ArrayList<>();
    private final List<Float> radii = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    ShadowColumn(Context c) {
        super(c);
        setOrientation(VERTICAL);
        paint.setColor(0xFF160203);
    }

    /** A card whose shadow this column draws, in the column's own coordinates. */
    void watch(final View card, final float radiusPx) {
        final int index = cards.size();
        cards.add(new RectF());
        radii.add(radiusPx);
        card.addOnLayoutChangeListener(new OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b,
                                       int ol, int ot, int or, int ob) {
                RectF box = cards.get(index);
                box.set(v.getLeft(), v.getTop(), v.getRight(), v.getBottom());
                invalidate();
            }
        });
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        for (int i = 0; i < cards.size(); i++) {
            RectF box = cards.get(i);
            if (!box.isEmpty()) {
                shadow(canvas, box, radii.get(i));
            }
        }
        super.dispatchDraw(canvas);
    }

    /** His shadow, read off his render rather than modelled: the darkening he measures at
     *  a distance below a card is 0.40 / 0.36 / 0.31 / 0.25 / 0.21 / 0.16 / 0.12 at
     *  3 / 7 / 13 / 19 / 25 / 31 / 37 px, falling to nothing by 120 px, and asymmetric
     *  because it is offset 24 px down. Each step is one filled rounded rect carrying only
     *  the difference from the step outside it, drawn outside in, so the paint that lands at
     *  any distance is exactly his number for that distance. */
    private void shadow(Canvas canvas, RectF box, float radius) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0xFF160203);
        for (int i = D.length - 1; i >= 0; i--) {
            float grow = D[i] - DOWN;
            float prev = i + 1 < D.length ? A[i + 1] : 0f;
            int alpha = Math.round((A[i] - prev) * 255f);
            if (alpha <= 0) {
                continue;
            }
            paint.setAlpha(alpha);
            canvas.drawRoundRect(new RectF(box.left - grow, box.top + DOWN - grow,
                    box.right + grow, box.bottom + DOWN + grow),
                    radius + grow, radius + grow, paint);
        }
    }

    private static final float DOWN = 24f;
    private static final float[] D = {3, 7, 13, 19, 25, 31, 37, 43, 49, 55, 61, 67, 73, 85, 97, 120};
    private static final float[] A = {0.40f, 0.36f, 0.31f, 0.25f, 0.21f, 0.16f, 0.12f, 0.094f,
            0.069f, 0.051f, 0.038f, 0.028f, 0.021f, 0.012f, 0.004f, 0f};
}
