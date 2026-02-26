package p315j$.time.chrono;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.chrono.g */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16924g {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49442a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49442a = iArr;
        try {
            iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49442a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
