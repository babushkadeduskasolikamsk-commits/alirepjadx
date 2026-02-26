package p315j$.time.chrono;

import java.util.Locale;
import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.C16944d;
import p315j$.time.DateTimeException;
import p315j$.time.DayOfWeek;
import p315j$.time.LocalDateTime;
import p315j$.time.LocalTime;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.C17006n;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.chrono.a */
/* loaded from: classes2.dex */
public abstract class AbstractC16918a implements InterfaceC16927j {

    /* renamed from: a */
    public static final ConcurrentHashMap f49431a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final ConcurrentHashMap f49432b = new ConcurrentHashMap();

    /* renamed from: i */
    public abstract /* synthetic */ ChronoLocalDate mo56085i();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((InterfaceC16927j) obj).getId());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    /* renamed from: j */
    public static InterfaceC16927j m56100j(InterfaceC16927j interfaceC16927j, String str) {
        String strMo56086k;
        InterfaceC16927j interfaceC16927j2 = (InterfaceC16927j) f49431a.putIfAbsent(str, interfaceC16927j);
        if (interfaceC16927j2 == null && (strMo56086k = interfaceC16927j.mo56086k()) != null) {
            f49432b.putIfAbsent(strMo56086k, interfaceC16927j);
        }
        return interfaceC16927j2;
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: H */
    public ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            return mo56084g(((Long) map.remove(chronoField)).longValue());
        }
        mo56104w(map, resolverStyle);
        ChronoLocalDate chronoLocalDateMo56103D = mo56103D(map, resolverStyle);
        if (chronoLocalDateMo56103D != null) {
            return chronoLocalDateMo56103D;
        }
        ChronoField chronoField2 = ChronoField.YEAR;
        if (!map.containsKey(chronoField2)) {
            return null;
        }
        ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
        if (map.containsKey(chronoField3)) {
            if (map.containsKey(ChronoField.DAY_OF_MONTH)) {
                return mo56102B(map, resolverStyle);
            }
            ChronoField chronoField4 = ChronoField.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(chronoField4)) {
                ChronoField chronoField5 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(chronoField5)) {
                    int iM56241a = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        long jM55940W = AbstractC16906a.m55940W(((Long) map.remove(chronoField3)).longValue(), 1L);
                        return mo56080F(iM56241a, 1, 1).mo55997c(jM55940W, (InterfaceC17009q) EnumC16993a.MONTHS).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(chronoField4)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.WEEKS).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(chronoField5)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.DAYS);
                    }
                    int iM56241a2 = mo56088p(chronoField3).m56241a(chronoField3, ((Long) map.remove(chronoField3)).longValue());
                    int iM56241a3 = mo56088p(chronoField4).m56241a(chronoField4, ((Long) map.remove(chronoField4)).longValue());
                    ChronoLocalDate chronoLocalDateMo55997c = mo56080F(iM56241a, iM56241a2, 1).mo55997c((mo56088p(chronoField5).m56241a(chronoField5, ((Long) map.remove(chronoField5)).longValue()) - 1) + ((iM56241a3 - 1) * 7), (InterfaceC17009q) EnumC16993a.DAYS);
                    if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateMo55997c.mo55986h(chronoField3) == iM56241a2) {
                        return chronoLocalDateMo55997c;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
                ChronoField chronoField6 = ChronoField.DAY_OF_WEEK;
                if (map.containsKey(chronoField6)) {
                    int iM56241a4 = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return m56101m(mo56080F(iM56241a4, 1, 1), AbstractC16906a.m55940W(((Long) map.remove(chronoField3)).longValue(), 1L), AbstractC16906a.m55940W(((Long) map.remove(chronoField4)).longValue(), 1L), AbstractC16906a.m55940W(((Long) map.remove(chronoField6)).longValue(), 1L));
                    }
                    int iM56241a5 = mo56088p(chronoField3).m56241a(chronoField3, ((Long) map.remove(chronoField3)).longValue());
                    ChronoLocalDate chronoLocalDateMo56028v = mo56080F(iM56241a4, iM56241a5, 1).mo55997c((mo56088p(chronoField4).m56241a(chronoField4, ((Long) map.remove(chronoField4)).longValue()) - 1) * 7, (InterfaceC17009q) EnumC16993a.DAYS).mo56028v(new C17006n(DayOfWeek.m55982M(mo56088p(chronoField6).m56241a(chronoField6, ((Long) map.remove(chronoField6)).longValue())).getValue(), 0));
                    if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateMo56028v.mo55986h(chronoField3) == iM56241a5) {
                        return chronoLocalDateMo56028v;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        ChronoField chronoField7 = ChronoField.DAY_OF_YEAR;
        if (map.containsKey(chronoField7)) {
            int iM56241a6 = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
            if (resolverStyle != ResolverStyle.LENIENT) {
                return mo56087l(iM56241a6, mo56088p(chronoField7).m56241a(chronoField7, ((Long) map.remove(chronoField7)).longValue()));
            }
            return mo56087l(iM56241a6, 1).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(chronoField7)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.DAYS);
        }
        ChronoField chronoField8 = ChronoField.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(chronoField8)) {
            return null;
        }
        ChronoField chronoField9 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(chronoField9)) {
            int iM56241a7 = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
            if (resolverStyle == ResolverStyle.LENIENT) {
                return mo56087l(iM56241a7, 1).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(chronoField8)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.WEEKS).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(chronoField9)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.DAYS);
            }
            int iM56241a8 = mo56088p(chronoField8).m56241a(chronoField8, ((Long) map.remove(chronoField8)).longValue());
            ChronoLocalDate chronoLocalDateMo55997c2 = mo56087l(iM56241a7, 1).mo55997c((mo56088p(chronoField9).m56241a(chronoField9, ((Long) map.remove(chronoField9)).longValue()) - 1) + ((iM56241a8 - 1) * 7), (InterfaceC17009q) EnumC16993a.DAYS);
            if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateMo55997c2.mo55986h(chronoField2) == iM56241a7) {
                return chronoLocalDateMo55997c2;
            }
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        ChronoField chronoField10 = ChronoField.DAY_OF_WEEK;
        if (!map.containsKey(chronoField10)) {
            return null;
        }
        int iM56241a9 = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
        if (resolverStyle == ResolverStyle.LENIENT) {
            return m56101m(mo56087l(iM56241a9, 1), 0L, AbstractC16906a.m55940W(((Long) map.remove(chronoField8)).longValue(), 1L), AbstractC16906a.m55940W(((Long) map.remove(chronoField10)).longValue(), 1L));
        }
        ChronoLocalDate chronoLocalDateMo56028v2 = mo56087l(iM56241a9, 1).mo55997c((mo56088p(chronoField8).m56241a(chronoField8, ((Long) map.remove(chronoField8)).longValue()) - 1) * 7, (InterfaceC17009q) EnumC16993a.DAYS).mo56028v(new C17006n(DayOfWeek.m55982M(mo56088p(chronoField10).m56241a(chronoField10, ((Long) map.remove(chronoField10)).longValue())).getValue(), 0));
        if (resolverStyle != ResolverStyle.STRICT || chronoLocalDateMo56028v2.mo55986h(chronoField2) == iM56241a9) {
            return chronoLocalDateMo56028v2;
        }
        throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: z */
    public ChronoLocalDateTime mo56105z(LocalDateTime localDateTime) {
        try {
            return mo56092y(localDateTime).mo56007C(LocalTime.m56044N(localDateTime));
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e11);
        }
    }

    /* renamed from: w */
    public void mo56104w(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long l11 = (Long) map.remove(chronoField);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.m56222D(l11.longValue());
            }
            ChronoLocalDate chronoLocalDateMo55996b = mo56085i().mo55996b((TemporalField) ChronoField.DAY_OF_MONTH, 1L).mo55996b((TemporalField) chronoField, l11.longValue());
            m56099h(map, ChronoField.MONTH_OF_YEAR, chronoLocalDateMo55996b.mo55986h(r0));
            m56099h(map, ChronoField.YEAR, chronoLocalDateMo55996b.mo55986h(r0));
        }
    }

    /* renamed from: D */
    public ChronoLocalDate mo56103D(Map map, ResolverStyle resolverStyle) {
        int iM55932O;
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long l11 = (Long) map.remove(chronoField);
        if (l11 != null) {
            Long l12 = (Long) map.remove(ChronoField.ERA);
            if (resolverStyle != ResolverStyle.LENIENT) {
                iM55932O = mo56088p(chronoField).m56241a(chronoField, l11.longValue());
            } else {
                iM55932O = AbstractC16906a.m55932O(l11.longValue());
            }
            if (l12 != null) {
                m56099h(map, ChronoField.YEAR, mo56091t(mo56090s(mo56088p(r2).m56241a(r2, l12.longValue())), iM55932O));
                return null;
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            if (map.containsKey(chronoField2)) {
                m56099h(map, chronoField2, mo56091t(mo56087l(mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.get(chronoField2)).longValue()), 1).mo56008E(), iM55932O));
                return null;
            }
            if (resolverStyle == ResolverStyle.STRICT) {
                map.put(chronoField, l11);
                return null;
            }
            if (mo56089r().isEmpty()) {
                m56099h(map, chronoField2, iM55932O);
                return null;
            }
            m56099h(map, chronoField2, mo56091t((InterfaceC16928k) r9.get(r9.size() - 1), iM55932O));
            return null;
        }
        ChronoField chronoField3 = ChronoField.ERA;
        if (!map.containsKey(chronoField3)) {
            return null;
        }
        mo56088p(chronoField3).m56242b(chronoField3, ((Long) map.get(chronoField3)).longValue());
        return null;
    }

    /* renamed from: B */
    public ChronoLocalDate mo56102B(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.YEAR;
        int iM56241a = mo56088p(chronoField).m56241a(chronoField, ((Long) map.remove(chronoField)).longValue());
        if (resolverStyle == ResolverStyle.LENIENT) {
            long jM55940W = AbstractC16906a.m55940W(((Long) map.remove(ChronoField.MONTH_OF_YEAR)).longValue(), 1L);
            return mo56080F(iM56241a, 1, 1).mo55997c(jM55940W, (InterfaceC17009q) EnumC16993a.MONTHS).mo55997c(AbstractC16906a.m55940W(((Long) map.remove(ChronoField.DAY_OF_MONTH)).longValue(), 1L), (InterfaceC17009q) EnumC16993a.DAYS);
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iM56241a2 = mo56088p(chronoField2).m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iM56241a3 = mo56088p(chronoField3).m56241a(chronoField3, ((Long) map.remove(chronoField3)).longValue());
        if (resolverStyle != ResolverStyle.SMART) {
            return mo56080F(iM56241a, iM56241a2, iM56241a3);
        }
        try {
            return mo56080F(iM56241a, iM56241a2, iM56241a3);
        } catch (DateTimeException unused) {
            return mo56080F(iM56241a, iM56241a2, 1).mo56028v(new C16944d(4));
        }
    }

    /* renamed from: m */
    public static ChronoLocalDate m56101m(ChronoLocalDate chronoLocalDate, long j11, long j12, long j13) {
        long j14;
        ChronoLocalDate chronoLocalDateMo55997c = chronoLocalDate.mo55997c(j11, (InterfaceC17009q) EnumC16993a.MONTHS);
        EnumC16993a enumC16993a = EnumC16993a.WEEKS;
        ChronoLocalDate chronoLocalDateMo55997c2 = chronoLocalDateMo55997c.mo55997c(j12, (InterfaceC17009q) enumC16993a);
        if (j13 > 7) {
            long j15 = j13 - 1;
            chronoLocalDateMo55997c2 = chronoLocalDateMo55997c2.mo55997c(j15 / 7, (InterfaceC17009q) enumC16993a);
            j14 = j15 % 7;
        } else {
            if (j13 < 1) {
                chronoLocalDateMo55997c2 = chronoLocalDateMo55997c2.mo55997c(AbstractC16906a.m55940W(j13, 7L) / 7, (InterfaceC17009q) enumC16993a);
                j14 = (j13 + 6) % 7;
            }
            return chronoLocalDateMo55997c2.mo56028v(new C17006n(DayOfWeek.m55982M((int) j13).getValue(), 0));
        }
        j13 = j14 + 1;
        return chronoLocalDateMo55997c2.mo56028v(new C17006n(DayOfWeek.m55982M((int) j13).getValue(), 0));
    }

    /* renamed from: h */
    public static void m56099h(Map map, ChronoField chronoField, long j11) {
        Long l11 = (Long) map.get(chronoField);
        if (l11 != null && l11.longValue() != j11) {
            throw new DateTimeException("Conflict found: " + chronoField + " " + l11 + " differs from " + chronoField + " " + j11);
        }
        map.put(chronoField, Long.valueOf(j11));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC16918a) && getId().compareTo(((AbstractC16918a) obj).getId()) == 0;
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final String toString() {
        return getId();
    }
}
