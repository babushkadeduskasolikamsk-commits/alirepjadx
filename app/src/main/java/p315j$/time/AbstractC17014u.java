package p315j$.time;

import p315j$.time.temporal.ChronoField;

/* renamed from: j$.time.u */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC17014u {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49673a;

    static {
        int[] iArr = new int[ChronoField.values().length];
        f49673a = iArr;
        try {
            iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49673a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
