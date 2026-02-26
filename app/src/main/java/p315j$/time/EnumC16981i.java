package p315j$.time;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.i */
/* loaded from: classes2.dex */
public final class EnumC16981i implements TemporalAccessor, InterfaceC17005m {
    public static final EnumC16981i APRIL;
    public static final EnumC16981i AUGUST;
    public static final EnumC16981i DECEMBER;
    public static final EnumC16981i FEBRUARY;
    public static final EnumC16981i JANUARY;
    public static final EnumC16981i JULY;
    public static final EnumC16981i JUNE;
    public static final EnumC16981i MARCH;
    public static final EnumC16981i MAY;
    public static final EnumC16981i NOVEMBER;
    public static final EnumC16981i OCTOBER;
    public static final EnumC16981i SEPTEMBER;

    /* renamed from: a */
    public static final EnumC16981i[] f49596a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC16981i[] f49597b;

    public static EnumC16981i valueOf(String str) {
        return (EnumC16981i) Enum.valueOf(EnumC16981i.class, str);
    }

    public static EnumC16981i[] values() {
        return (EnumC16981i[]) f49597b.clone();
    }

    static {
        EnumC16981i enumC16981i = new EnumC16981i("JANUARY", 0);
        JANUARY = enumC16981i;
        EnumC16981i enumC16981i2 = new EnumC16981i("FEBRUARY", 1);
        FEBRUARY = enumC16981i2;
        EnumC16981i enumC16981i3 = new EnumC16981i("MARCH", 2);
        MARCH = enumC16981i3;
        EnumC16981i enumC16981i4 = new EnumC16981i("APRIL", 3);
        APRIL = enumC16981i4;
        EnumC16981i enumC16981i5 = new EnumC16981i("MAY", 4);
        MAY = enumC16981i5;
        EnumC16981i enumC16981i6 = new EnumC16981i("JUNE", 5);
        JUNE = enumC16981i6;
        EnumC16981i enumC16981i7 = new EnumC16981i("JULY", 6);
        JULY = enumC16981i7;
        EnumC16981i enumC16981i8 = new EnumC16981i("AUGUST", 7);
        AUGUST = enumC16981i8;
        EnumC16981i enumC16981i9 = new EnumC16981i("SEPTEMBER", 8);
        SEPTEMBER = enumC16981i9;
        EnumC16981i enumC16981i10 = new EnumC16981i("OCTOBER", 9);
        OCTOBER = enumC16981i10;
        EnumC16981i enumC16981i11 = new EnumC16981i("NOVEMBER", 10);
        NOVEMBER = enumC16981i11;
        EnumC16981i enumC16981i12 = new EnumC16981i("DECEMBER", 11);
        DECEMBER = enumC16981i12;
        f49597b = new EnumC16981i[]{enumC16981i, enumC16981i2, enumC16981i3, enumC16981i4, enumC16981i5, enumC16981i6, enumC16981i7, enumC16981i8, enumC16981i9, enumC16981i10, enumC16981i11, enumC16981i12};
        f49596a = values();
    }

    /* renamed from: P */
    public static EnumC16981i m56202P(int i11) {
        if (i11 < 1 || i11 > 12) {
            throw new DateTimeException("Invalid value for MonthOfYear: " + i11);
        }
        return f49596a[i11 - 1];
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.MONTH_OF_YEAR : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField == ChronoField.MONTH_OF_YEAR) {
            return temporalField.mo56227m();
        }
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField == ChronoField.MONTH_OF_YEAR) {
            return getValue();
        }
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField == ChronoField.MONTH_OF_YEAR) {
            return getValue();
        }
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return temporalField.mo56228w(this);
    }

    /* renamed from: N */
    public final int m56204N(boolean z11) {
        int i11 = AbstractC16980h.f49595a[ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) ? 30 : 31 : z11 ? 29 : 28;
    }

    /* renamed from: O */
    public final int m56205O() {
        int i11 = AbstractC16980h.f49595a[ordinal()];
        if (i11 != 1) {
            return (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) ? 30 : 31;
        }
        return 29;
    }

    /* renamed from: M */
    public final int m56203M(boolean z11) {
        switch (AbstractC16980h.f49595a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z11 ? 1 : 0) + 91;
            case 3:
                return (z11 ? 1 : 0) + ModuleDescriptor.MODULE_VERSION;
            case 4:
                return (z11 ? 1 : 0) + 244;
            case 5:
                return (z11 ? 1 : 0) + SecExceptionCode.SEC_ERROR_STA_INCORRECT_DATA_FILE_DATA;
            case 6:
                return 1;
            case 7:
                return (z11 ? 1 : 0) + 60;
            case 8:
                return (z11 ? 1 : 0) + SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH;
            case 9:
                return (z11 ? 1 : 0) + 182;
            case 10:
                return (z11 ? 1 : 0) + 213;
            case 11:
                return (z11 ? 1 : 0) + 274;
            default:
                return (z11 ? 1 : 0) + 335;
        }
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49646b) {
            return C16934q.f49465c;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.MONTHS;
        }
        return AbstractC17008p.m56236c(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        if (!AbstractC16906a.m55931N(interfaceC17004l).equals(C16934q.f49465c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        return interfaceC17004l.mo55996b(ChronoField.MONTH_OF_YEAR, getValue());
    }
}
