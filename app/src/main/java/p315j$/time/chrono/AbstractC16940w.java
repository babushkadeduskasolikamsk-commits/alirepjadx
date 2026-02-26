package p315j$.time.chrono;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.chrono.w */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16940w {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49478a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49478a = iArr;
        try {
            iArr[ChronoField.PROLEPTIC_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49478a[ChronoField.YEAR_OF_ERA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49478a[ChronoField.YEAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
