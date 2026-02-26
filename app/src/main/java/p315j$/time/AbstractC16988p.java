package p315j$.time;

import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;

/* renamed from: j$.time.p */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16988p {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49612a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f49613b;

    static {
        int[] iArr = new int[EnumC16993a.values().length];
        f49613b = iArr;
        try {
            iArr[EnumC16993a.YEARS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49613b[EnumC16993a.DECADES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49613b[EnumC16993a.CENTURIES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49613b[EnumC16993a.MILLENNIA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f49613b[EnumC16993a.ERAS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[ChronoField.values().length];
        f49612a = iArr2;
        try {
            iArr2[ChronoField.YEAR_OF_ERA.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f49612a[ChronoField.YEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f49612a[ChronoField.ERA.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
