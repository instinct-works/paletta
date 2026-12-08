package com.instinct.balatta;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/** Drag to move the picture, pinch to zoom. What you see is what the sticker gets. */
public class CropView extends View {

    private Bitmap source;
    private float zoom = 1f;
    private float cx = 0.5f;
    private float cy = 0.5f;
    private float lastX;
    private float lastY;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Rect srcRect = new Rect();
    private final RectF dst = new RectF();
    private final ScaleGestureDetector scale;

    public CropView(Context context) {
        super(context);
        scale = new ScaleGestureDetector(context,
                new ScaleGestureDetector.SimpleOnScaleGestureListener() {
                    @Override
                    public boolean onScale(ScaleGestureDetector detector) {
                        zoom = clampZoom(zoom * detector.getScaleFactor());
                        invalidate();
                        return true;
                    }
                });
    }

    void setSource(Bitmap bitmap) {
        source = bitmap;
        invalidate();
    }

    void setFraming(float zoomValue, float centerX, float centerY) {
        zoom = clampZoom(zoomValue);
        cx = clamp01(centerX);
        cy = clamp01(centerY);
        invalidate();
    }

    float zoomValue() {
        return zoom;
    }

    float centerX() {
        return cx;
    }

    float centerY() {
        return cy;
    }

    private static float clampZoom(float value) {
        return Math.max(1f, Math.min(6f, value));
    }

    private static float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int width = MeasureSpec.getSize(widthSpec);
        setMeasuredDimension(width, width);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (source == null) {
            return;
        }
        float size = Math.min(getWidth(), getHeight());
        srcRect.set(PackStore.cropRect(source.getWidth(), source.getHeight(), zoom, cx, cy));
        dst.set(0, 0, size, size);
        canvas.drawBitmap(source, srcRect, dst, paint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (source == null) {
            return false;
        }
        scale.onTouchEvent(event);
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                lastX = event.getX();
                lastY = event.getY();
                break;
            case MotionEvent.ACTION_MOVE:
                if (event.getPointerCount() == 1 && !scale.isInProgress()) {
                    float size = Math.min(getWidth(), getHeight());
                    Rect window = PackStore.cropRect(source.getWidth(), source.getHeight(),
                            zoom, cx, cy);
                    float perViewPixel = (float) window.width() / Math.max(1f, size);
                    cx = clamp01(cx - (event.getX() - lastX) * perViewPixel / source.getWidth());
                    cy = clamp01(cy - (event.getY() - lastY) * perViewPixel / source.getHeight());
                    lastX = event.getX();
                    lastY = event.getY();
                    invalidate();
                }
                break;
            default:
                break;
        }
        return true;
    }
}
