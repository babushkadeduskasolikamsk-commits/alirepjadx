package com.google.type;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum CalendarPeriod implements AbstractC12579v.a {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);

    public static final int CALENDAR_PERIOD_UNSPECIFIED_VALUE = 0;
    public static final int DAY_VALUE = 1;
    public static final int FORTNIGHT_VALUE = 3;
    public static final int HALF_VALUE = 6;
    public static final int MONTH_VALUE = 4;
    public static final int QUARTER_VALUE = 5;
    public static final int WEEK_VALUE = 2;
    public static final int YEAR_VALUE = 7;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.type.CalendarPeriod.a
    };
    private final int value;

    /* renamed from: com.google.type.CalendarPeriod$b */
    public static final class C12592b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37741a = new C12592b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return CalendarPeriod.forNumber(i11) != null;
        }
    }

    CalendarPeriod(int i11) {
        this.value = i11;
    }

    public static CalendarPeriod forNumber(int i11) {
        switch (i11) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12592b.f37741a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static CalendarPeriod valueOf(int i11) {
        return forNumber(i11);
    }
}
