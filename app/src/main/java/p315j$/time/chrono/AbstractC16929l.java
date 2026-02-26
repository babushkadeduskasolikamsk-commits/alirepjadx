package p315j$.time.chrono;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.chrono.l */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16929l {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49447a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49447a = iArr;
        try {
            iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49447a[ChronoField.DAY_OF_YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49447a[ChronoField.ALIGNED_WEEK_OF_MONTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49447a[ChronoField.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f49447a[ChronoField.YEAR_OF_ERA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f49447a[ChronoField.ERA.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
