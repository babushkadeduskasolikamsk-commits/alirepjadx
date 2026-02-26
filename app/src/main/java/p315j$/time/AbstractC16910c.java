package p315j$.time;

import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;

/* renamed from: j$.time.c */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC16910c {

    /* renamed from: a */
    public static final /* synthetic */ int[] f49418a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f49419b;

    static {
        int[] iArr = new int[EnumC16993a.values().length];
        f49419b = iArr;
        try {
            iArr[EnumC16993a.NANOS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49419b[EnumC16993a.MICROS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49419b[EnumC16993a.MILLIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49419b[EnumC16993a.SECONDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f49419b[EnumC16993a.MINUTES.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f49419b[EnumC16993a.HOURS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f49419b[EnumC16993a.HALF_DAYS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f49419b[EnumC16993a.DAYS.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr2 = new int[ChronoField.values().length];
        f49418a = iArr2;
        try {
            iArr2[ChronoField.NANO_OF_SECOND.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f49418a[ChronoField.MICRO_OF_SECOND.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f49418a[ChronoField.MILLI_OF_SECOND.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f49418a[ChronoField.INSTANT_SECONDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
