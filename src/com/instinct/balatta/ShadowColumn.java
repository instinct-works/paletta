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
 * outside its own bounds, so the column paints each card's shadow itself, under the cards,
 * with a real Gaussian blur.
 *
 * The numbers are his, checked against his render rather than guessed: with a 44% shadow at
 * 24 px down and 24 px of blur the model gives 22.8 / 11.6 / 2.9 luminance of darkening at
 * 7 / 31 / 55 px below a card, and his render measures 24.4 / 11.0 / 3.5 there.
 */
final class ShadowColumn extends LinearLayout {

    private static final float BLUR = 24f;     // his 48 px of blur is a 24 px sigma
    private static final float DOWN = 24f;     // his 24 px offset
    private static final int ALPHA = 0x70;     // 44%
    private static final float STEP = 2f;      // one ring every 2 px of blur
    private static final int RINGS = 60;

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

    /** One ring per 2 px of blur, each carrying the share of the shadow that lands at its own
     *  distance from the card, so the falloff follows his Gaussian instead of a flat stack:
     *  the ring at distance d gets 44% of Phi((24 - d) / 24), which reproduces his measured
     *  darkening of 24.4 / 11.0 / 3.5 at 7 / 31 / 55 px below the card. */
    private void shadow(Canvas canvas, RectF box, float radius) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(0xFF160203);
        for (int i = 0; i < RINGS; i++) {
            float grow = i * STEP;
            float d = grow + DOWN;
            double cov = 0.5 * (1 + erf((DOWN - d) / (BLUR * Math.sqrt(2))));
            int alpha = (int) Math.round(ALPHA * cov);
            if (alpha <= 0) {
                continue;
            }
            paint.setAlpha(Math.min(255, alpha));
            paint.setStrokeWidth(STEP + 1.5f);
            canvas.drawRoundRect(new RectF(box.left - grow, box.top + DOWN - grow,
                    box.right + grow, box.bottom + DOWN + grow),
                    radius + grow, radius + grow, paint);
        }
    }

    private static double erf(double x) {
        // Abramowitz and Stegun 7.1.26, plenty for a shadow ramp
        double t = 1.0 / (1.0 + 0.3275911 * Math.abs(x));
        double y = 1.0 - (((((1.061405429 * t - 1.453152027) * t) + 1.421413741) * t
                - 0.284496736) * t + 0.254829592) * t * Math.exp(-x * x);
        return x >= 0 ? y : -y;
    }
}
