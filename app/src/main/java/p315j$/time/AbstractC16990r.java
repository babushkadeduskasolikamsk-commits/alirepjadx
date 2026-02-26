package p315j$.time;

import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;

/* renamed from: j$.time.r */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16990r {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49616a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f49617b;

    static {
        int[] iArr = new int[EnumC16993a.values().length];
        f49617b = iArr;
        try {
            iArr[EnumC16993a.MONTHS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49617b[EnumC16993a.YEARS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49617b[EnumC16993a.DECADES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49617b[EnumC16993a.CENTURIES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f49617b[EnumC16993a.MILLENNIA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f49617b[EnumC16993a.ERAS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr2 = new int[ChronoField.values().length];
        f49616a = iArr2;
        try {
            iArr2[ChronoField.MONTH_OF_YEAR.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f49616a[ChronoField.PROLEPTIC_MONTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f49616a[ChronoField.YEAR_OF_ERA.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f49616a[ChronoField.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f49616a[ChronoField.ERA.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
