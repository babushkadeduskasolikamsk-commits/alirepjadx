package com.alibaba.aliexpress.painter.image.scale;

import android.widget.ImageView;

/* loaded from: classes4.dex */
public enum PainterScaleType {
    NONE(-1),
    MATRIX(0),
    FIT_XY(1),
    FIT_START(2),
    FIT_CENTER(3),
    FIT_END(4),
    CENTER(5),
    CENTER_CROP(6),
    CENTER_INSIDE(7),
    TOP_CROP(8);

    final int nativeInt;

    /* renamed from: com.alibaba.aliexpress.painter.image.scale.PainterScaleType$a */
    public static /* synthetic */ class C4094a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13963a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f13963a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13963a[ImageView.ScaleType.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13963a[ImageView.ScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13963a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13963a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13963a[ImageView.ScaleType.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13963a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13963a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    PainterScaleType(int i11) {
        this.nativeInt = i11;
    }

    public static PainterScaleType covert(ImageView.ScaleType scaleType) {
        PainterScaleType painterScaleType = NONE;
        switch (C4094a.f13963a[scaleType.ordinal()]) {
            case 2:
                return FIT_XY;
            case 3:
                return FIT_START;
            case 4:
                return FIT_CENTER;
            case 5:
                return FIT_END;
            case 6:
                return CENTER;
            case 7:
                return CENTER_CROP;
            case 8:
                return CENTER_INSIDE;
            default:
                return painterScaleType;
        }
    }

    public static ImageView.ScaleType covertScaleType(PainterScaleType painterScaleType) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        switch (painterScaleType.ordinal()) {
            case 2:
                return ImageView.ScaleType.FIT_XY;
            case 3:
                return ImageView.ScaleType.FIT_START;
            case 4:
                return ImageView.ScaleType.FIT_CENTER;
            case 5:
                return ImageView.ScaleType.FIT_END;
            case 6:
                return ImageView.ScaleType.CENTER;
            case 7:
                return ImageView.ScaleType.CENTER_CROP;
            case 8:
                return ImageView.ScaleType.CENTER_INSIDE;
            default:
                return scaleType;
        }
    }
}
