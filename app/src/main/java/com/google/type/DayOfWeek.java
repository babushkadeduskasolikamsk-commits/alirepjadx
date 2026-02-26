package com.google.type;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DayOfWeek implements AbstractC12579v.a {
    DAY_OF_WEEK_UNSPECIFIED(0),
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7),
    UNRECOGNIZED(-1);

    public static final int DAY_OF_WEEK_UNSPECIFIED_VALUE = 0;
    public static final int FRIDAY_VALUE = 5;
    public static final int MONDAY_VALUE = 1;
    public static final int SATURDAY_VALUE = 6;
    public static final int SUNDAY_VALUE = 7;
    public static final int THURSDAY_VALUE = 4;
    public static final int TUESDAY_VALUE = 2;
    public static final int WEDNESDAY_VALUE = 3;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.type.DayOfWeek.a
    };
    private final int value;

    /* renamed from: com.google.type.DayOfWeek$b */
    public static final class C12594b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37742a = new C12594b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return DayOfWeek.forNumber(i11) != null;
        }
    }

    DayOfWeek(int i11) {
        this.value = i11;
    }

    public static DayOfWeek forNumber(int i11) {
        switch (i11) {
            case 0:
                return DAY_OF_WEEK_UNSPECIFIED;
            case 1:
                return MONDAY;
            case 2:
                return TUESDAY;
            case 3:
                return WEDNESDAY;
            case 4:
                return THURSDAY;
            case 5:
                return FRIDAY;
            case 6:
                return SATURDAY;
            case 7:
                return SUNDAY;
            default:
                return null;
        }
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12594b.f37742a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static DayOfWeek valueOf(int i11) {
        return forNumber(i11);
    }
}
