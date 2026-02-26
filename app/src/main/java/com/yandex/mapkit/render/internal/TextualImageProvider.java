package com.yandex.mapkit.render.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseArray;
import com.yandex.runtime.device.internal.DeviceInfo;
import com.yandex.runtime.image.ImageProvider;

/* loaded from: classes5.dex */
public class TextualImageProvider extends ImageProvider {
    private static final float DELTA = 1.5f;
    private static final float FONT_SCALE = 1.0f;
    private static final SparseArray<Paint> map = new SparseArray<>();
    private final Bitmap bitmap;

    /* renamed from: id */
    private final String f40106id;

    public TextualImageProvider(String str, int i11, boolean z11, int i12, int i13) {
        this.f40106id = "text:" + str + " fontSize:" + i11 + " isOutlined:" + z11;
        Paint paint = getPaint(i11);
        float fMeasureText = paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (fMeasureText + 0.5f), (int) (Math.abs(fontMetrics.bottom) + Math.abs(fontMetrics.top) + 0.5f), Bitmap.Config.ARGB_8888);
        this.bitmap = bitmapCreateBitmap;
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float fAbs = Math.abs(fontMetrics.ascent);
        synchronized (map) {
            if (z11) {
                try {
                    paint.setColor(i13);
                    float f11 = fAbs - DELTA;
                    canvas.drawText(str, -1.5f, f11, paint);
                    canvas.drawText(str, DELTA, f11, paint);
                    float f12 = fAbs + DELTA;
                    canvas.drawText(str, DELTA, f12, paint);
                    canvas.drawText(str, -1.5f, f12, paint);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            paint.setColor(i12);
            canvas.drawText(str, 0.0f, fAbs, paint);
        }
    }

    public static int baseline(int i11) {
        return Math.round(Math.abs(getPaint(i11).getFontMetrics().ascent));
    }

    private static Paint getPaint(int i11) {
        Paint paint;
        SparseArray<Paint> sparseArray = map;
        synchronized (sparseArray) {
            try {
                paint = sparseArray.get(i11);
                if (paint == null) {
                    paint = new Paint();
                    paint.setTextSize(i11 * FONT_SCALE * DeviceInfo.pixelsPerPoint());
                    paint.setTextAlign(Paint.Align.LEFT);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                    sparseArray.put(i11, paint);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return paint;
    }

    public static Size measureText(String str, int i11) {
        Paint paint = getPaint(i11);
        float fMeasureText = paint.measureText(str);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return new Size((int) (fMeasureText + 0.5f), (int) (Math.abs(fontMetrics.bottom) + Math.abs(fontMetrics.top) + 0.5f));
    }

    @Override // com.yandex.runtime.image.ImageProvider
    public String getId() {
        return this.f40106id;
    }

    @Override // com.yandex.runtime.image.ImageProvider
    public Bitmap getImage() {
        return this.bitmap;
    }
}
