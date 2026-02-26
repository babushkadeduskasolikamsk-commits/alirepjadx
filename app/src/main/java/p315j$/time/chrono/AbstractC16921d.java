package p315j$.time.chrono;

import p315j$.time.temporal.EnumC16993a;

/* renamed from: j$.time.chrono.d */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16921d {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49434a;

    static {
        int[] iArr = new int[EnumC16993a.values().length];
        f49434a = iArr;
        try {
            iArr[EnumC16993a.NANOS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49434a[EnumC16993a.MICROS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49434a[EnumC16993a.MILLIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49434a[EnumC16993a.SECONDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f49434a[EnumC16993a.MINUTES.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f49434a[EnumC16993a.HOURS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f49434a[EnumC16993a.HALF_DAYS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
