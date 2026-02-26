package p315j$.time.chrono;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.chrono.h */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16925h {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49443a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49443a = iArr;
        try {
            iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49443a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
