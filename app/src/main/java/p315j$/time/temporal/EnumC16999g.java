package p315j$.time.temporal;

import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.DayOfWeek;
import p315j$.time.LocalDate;
import p315j$.time.chrono.C16934q;
import p315j$.time.format.C16949C;
import p315j$.time.format.ResolverStyle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.time.temporal.g */
/* loaded from: classes2.dex */
public abstract class EnumC16999g implements TemporalField {
    public static final EnumC16999g DAY_OF_QUARTER;
    public static final EnumC16999g QUARTER_OF_YEAR;
    public static final EnumC16999g WEEK_BASED_YEAR;
    public static final EnumC16999g WEEK_OF_WEEK_BASED_YEAR;

    /* renamed from: a */
    public static final int[] f49630a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC16999g[] f49631b;

    @Override // p315j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    /* renamed from: j */
    public /* synthetic */ TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
        return null;
    }

    public static EnumC16999g valueOf(String str) {
        return (EnumC16999g) Enum.valueOf(EnumC16999g.class, str);
    }

    public static EnumC16999g[] values() {
        return (EnumC16999g[]) f49631b.clone();
    }

    static {
        EnumC16999g enumC16999g = new EnumC16999g() { // from class: j$.time.temporal.c
            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: m */
            public final C17011s mo56227m() {
                return C17011s.m56240g(1L, 90L, 92L);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: h */
            public final boolean mo56224h(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo55985d(ChronoField.DAY_OF_YEAR) || !temporalAccessor.mo55985d(ChronoField.MONTH_OF_YEAR) || !temporalAccessor.mo55985d(ChronoField.YEAR)) {
                    return false;
                }
                EnumC16999g enumC16999g2 = AbstractC17001i.f49634a;
                return AbstractC16906a.m55931N(temporalAccessor).equals(C16934q.f49465c);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: i */
            public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: DayOfQuarter");
                }
                long jMo55983B = temporalAccessor.mo55983B(EnumC16999g.QUARTER_OF_YEAR);
                if (jMo55983B == 1) {
                    return C16934q.f49465c.mo56083K(temporalAccessor.mo55983B(ChronoField.YEAR)) ? C17011s.m56239f(1L, 91L) : C17011s.m56239f(1L, 90L);
                }
                if (jMo55983B == 2) {
                    return C17011s.m56239f(1L, 91L);
                }
                if (jMo55983B == 3 || jMo55983B == 4) {
                    return C17011s.m56239f(1L, 92L);
                }
                return mo56227m();
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: w */
            public final long mo56228w(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.mo55986h(ChronoField.DAY_OF_YEAR) - EnumC16999g.f49630a[((temporalAccessor.mo55986h(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (C16934q.f49465c.mo56083K(temporalAccessor.mo55983B(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: B */
            public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
                long jMo56228w = mo56228w(interfaceC17004l);
                mo56227m().m56242b(this, j11);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return interfaceC17004l.mo55996b(chronoField, (j11 - jMo56228w) + interfaceC17004l.mo55983B(chronoField));
            }

            @Override // p315j$.time.temporal.EnumC16999g, p315j$.time.temporal.TemporalField
            /* renamed from: j */
            public final TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
                LocalDate localDateM56019Z;
                long jM55940W;
                ChronoField chronoField = ChronoField.YEAR;
                Long l11 = (Long) map.get(chronoField);
                TemporalField temporalField = EnumC16999g.QUARTER_OF_YEAR;
                Long l12 = (Long) map.get(temporalField);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iM56241a = chronoField.f49626b.m56241a(chronoField, l11.longValue());
                long jLongValue = ((Long) map.get(EnumC16999g.DAY_OF_QUARTER)).longValue();
                EnumC16999g enumC16999g2 = AbstractC17001i.f49634a;
                if (!AbstractC16906a.m55931N(c16949c).equals(C16934q.f49465c)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDateM56019Z = LocalDate.m56006of(iM56241a, 1, 1).m56019Z(AbstractC16906a.m55939V(AbstractC16906a.m55940W(l12.longValue(), 1L), 3));
                    jM55940W = AbstractC16906a.m55940W(jLongValue, 1L);
                } else {
                    LocalDate localDateM56006of = LocalDate.m56006of(iM56241a, ((temporalField.mo56227m().m56241a(temporalField, l12.longValue()) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (resolverStyle == ResolverStyle.STRICT) {
                            mo56225i(localDateM56006of).m56242b(this, jLongValue);
                        } else {
                            mo56227m().m56242b(this, jLongValue);
                        }
                    }
                    localDateM56019Z = localDateM56006of;
                    jM55940W = jLongValue - 1;
                }
                map.remove(this);
                map.remove(chronoField);
                map.remove(temporalField);
                return localDateM56019Z.m56018Y(jM55940W);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = enumC16999g;
        EnumC16999g enumC16999g2 = new EnumC16999g() { // from class: j$.time.temporal.d
            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: m */
            public final C17011s mo56227m() {
                return C17011s.m56239f(1L, 4L);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: h */
            public final boolean mo56224h(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo55985d(ChronoField.MONTH_OF_YEAR)) {
                    return false;
                }
                EnumC16999g enumC16999g3 = AbstractC17001i.f49634a;
                return AbstractC16906a.m55931N(temporalAccessor).equals(C16934q.f49465c);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: w */
            public final long mo56228w(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.mo55983B(ChronoField.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: i */
            public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: QuarterOfYear");
                }
                return mo56227m();
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: B */
            public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
                long jMo56228w = mo56228w(interfaceC17004l);
                mo56227m().m56242b(this, j11);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return interfaceC17004l.mo55996b(chronoField, ((j11 - jMo56228w) * 3) + interfaceC17004l.mo55983B(chronoField));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = enumC16999g2;
        EnumC16999g enumC16999g3 = new EnumC16999g() { // from class: j$.time.temporal.e
            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: m */
            public final C17011s mo56227m() {
                return C17011s.m56240g(1L, 52L, 53L);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: h */
            public final boolean mo56224h(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo55985d(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                EnumC16999g enumC16999g4 = AbstractC17001i.f49634a;
                return AbstractC16906a.m55931N(temporalAccessor).equals(C16934q.f49465c);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: i */
            public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
                if (mo56224h(temporalAccessor)) {
                    return EnumC16999g.m56233O(LocalDate.m56001O(temporalAccessor));
                }
                throw new C17010r("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: w */
            public final long mo56228w(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: WeekOfWeekBasedYear");
                }
                return EnumC16999g.m56230D(LocalDate.m56001O(temporalAccessor));
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: B */
            public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
                mo56227m().m56242b(this, j11);
                return interfaceC17004l.mo55997c(AbstractC16906a.m55940W(j11, mo56228w(interfaceC17004l)), EnumC16993a.WEEKS);
            }

            @Override // p315j$.time.temporal.EnumC16999g, p315j$.time.temporal.TemporalField
            /* renamed from: j */
            public final TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
                LocalDate localDateMo55996b;
                long j11;
                long j12;
                TemporalField temporalField = EnumC16999g.WEEK_BASED_YEAR;
                Long l11 = (Long) map.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l12 = (Long) map.get(chronoField);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iM56241a = temporalField.mo56227m().m56241a(temporalField, l11.longValue());
                long jLongValue = ((Long) map.get(EnumC16999g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                EnumC16999g enumC16999g4 = AbstractC17001i.f49634a;
                if (!AbstractC16906a.m55931N(c16949c).equals(C16934q.f49465c)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                LocalDate localDateM56006of = LocalDate.m56006of(iM56241a, 1, 4);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l12.longValue();
                    if (jLongValue2 > 7) {
                        long j13 = jLongValue2 - 1;
                        j11 = 1;
                        localDateM56006of = localDateM56006of.m56021a0(j13 / 7);
                        j12 = j13 % 7;
                    } else {
                        j11 = 1;
                        if (jLongValue2 < 1) {
                            localDateM56006of = localDateM56006of.m56021a0(AbstractC16906a.m55940W(jLongValue2, 7L) / 7);
                            j12 = (jLongValue2 + 6) % 7;
                        }
                        localDateMo55996b = localDateM56006of.m56021a0(AbstractC16906a.m55940W(jLongValue, j11)).mo55996b(chronoField, jLongValue2);
                    }
                    jLongValue2 = j12 + j11;
                    localDateMo55996b = localDateM56006of.m56021a0(AbstractC16906a.m55940W(jLongValue, j11)).mo55996b(chronoField, jLongValue2);
                } else {
                    int iM56241a2 = chronoField.f49626b.m56241a(chronoField, l12.longValue());
                    if (jLongValue < 1 || jLongValue > 52) {
                        if (resolverStyle == ResolverStyle.STRICT) {
                            EnumC16999g.m56233O(localDateM56006of).m56242b(this, jLongValue);
                        } else {
                            mo56227m().m56242b(this, jLongValue);
                        }
                    }
                    localDateMo55996b = localDateM56006of.m56021a0(jLongValue - 1).mo55996b(chronoField, iM56241a2);
                }
                map.remove(this);
                map.remove(temporalField);
                map.remove(chronoField);
                return localDateMo55996b;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = enumC16999g3;
        EnumC16999g enumC16999g4 = new EnumC16999g() { // from class: j$.time.temporal.f
            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: m */
            public final C17011s mo56227m() {
                return ChronoField.YEAR.f49626b;
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: h */
            public final boolean mo56224h(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.mo55985d(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                EnumC16999g enumC16999g5 = AbstractC17001i.f49634a;
                return AbstractC16906a.m55931N(temporalAccessor).equals(C16934q.f49465c);
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: w */
            public final long mo56228w(TemporalAccessor temporalAccessor) {
                if (mo56224h(temporalAccessor)) {
                    return EnumC16999g.m56231M(LocalDate.m56001O(temporalAccessor));
                }
                throw new C17010r("Unsupported field: WeekBasedYear");
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: i */
            public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
                if (!mo56224h(temporalAccessor)) {
                    throw new C17010r("Unsupported field: WeekBasedYear");
                }
                return mo56227m();
            }

            @Override // p315j$.time.temporal.TemporalField
            /* renamed from: B */
            public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
                if (!mo56224h(interfaceC17004l)) {
                    throw new C17010r("Unsupported field: WeekBasedYear");
                }
                int iM56241a = ChronoField.YEAR.f49626b.m56241a(EnumC16999g.WEEK_BASED_YEAR, j11);
                LocalDate localDateM56001O = LocalDate.m56001O(interfaceC17004l);
                int iMo55986h = localDateM56001O.mo55986h(ChronoField.DAY_OF_WEEK);
                int iM56230D = EnumC16999g.m56230D(localDateM56001O);
                if (iM56230D == 53 && EnumC16999g.m56232N(iM56241a) == 52) {
                    iM56230D = 52;
                }
                return interfaceC17004l.mo56028v(LocalDate.m56006of(iM56241a, 1, 4).m56018Y(((iM56230D - 1) * 7) + (iMo55986h - r6.mo55986h(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = enumC16999g4;
        f49631b = new EnumC16999g[]{enumC16999g, enumC16999g2, enumC16999g3, enumC16999g4};
        f49630a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    /* renamed from: O */
    public static C17011s m56233O(LocalDate localDate) {
        return C17011s.m56239f(1L, m56232N(m56231M(localDate)));
    }

    /* renamed from: N */
    public static int m56232N(int i11) {
        LocalDate localDateM56006of = LocalDate.m56006of(i11, 1, 1);
        if (localDateM56006of.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateM56006of.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateM56006of.mo56026o()) ? 53 : 52;
        }
        return 53;
    }

    /* renamed from: D */
    public static int m56230D(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iM56013Q = localDate.m56013Q() - 1;
        int i11 = (3 - iOrdinal) + iM56013Q;
        int i12 = i11 - ((i11 / 7) * 7);
        int i13 = i12 - 3;
        if (i13 < -3) {
            i13 = i12 + 4;
        }
        if (iM56013Q >= i13) {
            int i14 = ((iM56013Q - i13) / 7) + 1;
            if (i14 != 53 || i13 == -3 || (i13 == -2 && localDate.mo56026o())) {
                return i14;
            }
            return 1;
        }
        if (localDate.m56013Q() != 180) {
            localDate = LocalDate.m56004W(localDate.f49392a, 180);
        }
        return (int) m56233O(localDate.m56022b0(-1L)).f49655d;
    }

    /* renamed from: M */
    public static int m56231M(LocalDate localDate) {
        int year = localDate.getYear();
        int iM56013Q = localDate.m56013Q();
        if (iM56013Q <= 3) {
            return iM56013Q - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iM56013Q >= 363) {
            return ((iM56013Q - 363) - (localDate.mo56026o() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }
}
