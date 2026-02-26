package p315j$.time;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.j */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16982j {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49598a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49598a = iArr;
        try {
            iArr[ChronoField.DAY_OF_MONTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49598a[ChronoField.MONTH_OF_YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
