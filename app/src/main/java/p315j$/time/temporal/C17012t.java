package p315j$.time.temporal;

import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.format.C16949C;
import p315j$.time.format.ResolverStyle;

/* renamed from: j$.time.temporal.t */
/* loaded from: classes2.dex */
public final class C17012t implements TemporalField {

    /* renamed from: f */
    public static final C17011s f49656f = C17011s.m56239f(1, 7);

    /* renamed from: g */
    public static final C17011s f49657g = C17011s.m56240g(0, 4, 6);

    /* renamed from: h */
    public static final C17011s f49658h = C17011s.m56240g(0, 52, 54);

    /* renamed from: i */
    public static final C17011s f49659i = C17011s.m56240g(1, 52, 53);

    /* renamed from: a */
    public final String f49660a;

    /* renamed from: b */
    public final C17013u f49661b;

    /* renamed from: c */
    public final InterfaceC17009q f49662c;

    /* renamed from: d */
    public final InterfaceC17009q f49663d;

    /* renamed from: e */
    public final C17011s f49664e;

    @Override // p315j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    /* renamed from: e */
    public final ChronoLocalDate m56250e(InterfaceC16927j interfaceC16927j, int i11, int i12, int i13) {
        ChronoLocalDate chronoLocalDateMo56080F = interfaceC16927j.mo56080F(i11, 1, 1);
        int iM56253k = m56253k(1, m56247b(chronoLocalDateMo56080F));
        int i14 = i13 - 1;
        return chronoLocalDateMo56080F.mo55997c(((Math.min(i12, m56246a(iM56253k, chronoLocalDateMo56080F.mo56010J() + this.f49661b.f49668b) - 1) - 1) * 7) + i14 + (-iM56253k), (InterfaceC17009q) EnumC16993a.DAYS);
    }

    public C17012t(String str, C17013u c17013u, InterfaceC17009q interfaceC17009q, InterfaceC17009q interfaceC17009q2, C17011s c17011s) {
        this.f49660a = str;
        this.f49661b = c17013u;
        this.f49662c = interfaceC17009q;
        this.f49663d = interfaceC17009q2;
        this.f49664e = c17011s;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: w */
    public final long mo56228w(TemporalAccessor temporalAccessor) {
        int iM56248c;
        EnumC16993a enumC16993a = EnumC16993a.WEEKS;
        InterfaceC17009q interfaceC17009q = this.f49663d;
        if (interfaceC17009q == enumC16993a) {
            iM56248c = m56247b(temporalAccessor);
        } else if (interfaceC17009q != EnumC16993a.MONTHS) {
            if (interfaceC17009q != EnumC16993a.YEARS) {
                if (interfaceC17009q == C17013u.f49666h) {
                    iM56248c = m56249d(temporalAccessor);
                } else if (interfaceC17009q == EnumC16993a.FOREVER) {
                    iM56248c = m56248c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + interfaceC17009q + ", this: " + this);
                }
            } else {
                int iM56247b = m56247b(temporalAccessor);
                int iMo55986h = temporalAccessor.mo55986h(ChronoField.DAY_OF_YEAR);
                iM56248c = m56246a(m56253k(iMo55986h, iM56247b), iMo55986h);
            }
        } else {
            int iM56247b2 = m56247b(temporalAccessor);
            int iMo55986h2 = temporalAccessor.mo55986h(ChronoField.DAY_OF_MONTH);
            iM56248c = m56246a(m56253k(iMo55986h2, iM56247b2), iMo55986h2);
        }
        return iM56248c;
    }

    /* renamed from: b */
    public final int m56247b(TemporalAccessor temporalAccessor) {
        return AbstractC17008p.m56238e(temporalAccessor.mo55986h(ChronoField.DAY_OF_WEEK) - this.f49661b.f49667a.getValue()) + 1;
    }

    /* renamed from: c */
    public final int m56248c(TemporalAccessor temporalAccessor) {
        int iM56247b = m56247b(temporalAccessor);
        int iMo55986h = temporalAccessor.mo55986h(ChronoField.YEAR);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iMo55986h2 = temporalAccessor.mo55986h(chronoField);
        int iM56253k = m56253k(iMo55986h2, iM56247b);
        int iM56246a = m56246a(iM56253k, iMo55986h2);
        return iM56246a == 0 ? iMo55986h - 1 : iM56246a >= m56246a(iM56253k, ((int) temporalAccessor.mo55987j(chronoField).f49655d) + this.f49661b.f49668b) ? iMo55986h + 1 : iMo55986h;
    }

    /* renamed from: d */
    public final int m56249d(TemporalAccessor temporalAccessor) {
        int iM56246a;
        int iM56247b = m56247b(temporalAccessor);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iMo55986h = temporalAccessor.mo55986h(chronoField);
        int iM56253k = m56253k(iMo55986h, iM56247b);
        int iM56246a2 = m56246a(iM56253k, iMo55986h);
        if (iM56246a2 == 0) {
            return m56249d(AbstractC16906a.m55931N(temporalAccessor).mo56092y(temporalAccessor).mo55999w(iMo55986h, EnumC16993a.DAYS));
        }
        return (iM56246a2 <= 50 || iM56246a2 < (iM56246a = m56246a(iM56253k, ((int) temporalAccessor.mo55987j(chronoField).f49655d) + this.f49661b.f49668b))) ? iM56246a2 : (iM56246a2 - iM56246a) + 1;
    }

    /* renamed from: k */
    public final int m56253k(int i11, int i12) {
        int iM56238e = AbstractC17008p.m56238e(i11 - i12);
        return iM56238e + 1 > this.f49661b.f49668b ? 7 - iM56238e : -iM56238e;
    }

    /* renamed from: a */
    public static int m56246a(int i11, int i12) {
        return ((i12 - 1) + (i11 + 7)) / 7;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: B */
    public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
        if (this.f49664e.m56241a(this, j11) == interfaceC17004l.mo55986h(this)) {
            return interfaceC17004l;
        }
        if (this.f49663d != EnumC16993a.FOREVER) {
            return interfaceC17004l.mo55997c(r0 - r1, this.f49662c);
        }
        C17013u c17013u = this.f49661b;
        return m56250e(AbstractC16906a.m55931N(interfaceC17004l), (int) j11, interfaceC17004l.mo55986h(c17013u.f49671e), interfaceC17004l.mo55986h(c17013u.f49669c));
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: j */
    public final TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
        ChronoLocalDate chronoLocalDateMo55997c;
        ChronoLocalDate chronoLocalDateMo55997c2;
        ChronoField chronoField;
        ChronoLocalDate chronoLocalDateMo55997c3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int iM55932O = AbstractC16906a.m55932O(jLongValue);
        EnumC16993a enumC16993a = EnumC16993a.WEEKS;
        C17011s c17011s = this.f49664e;
        C17013u c17013u = this.f49661b;
        InterfaceC17009q interfaceC17009q = this.f49663d;
        if (interfaceC17009q == enumC16993a) {
            long jM56238e = AbstractC17008p.m56238e((c17011s.m56241a(this, jLongValue) - 1) + (c17013u.f49667a.getValue() - 1)) + 1;
            map.remove(this);
            map.put(ChronoField.DAY_OF_WEEK, Long.valueOf(jM56238e));
            return null;
        }
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        if (!map.containsKey(chronoField2)) {
            return null;
        }
        int iM56238e = AbstractC17008p.m56238e(chronoField2.f49626b.m56241a(chronoField2, ((Long) map.get(chronoField2)).longValue()) - c17013u.f49667a.getValue()) + 1;
        InterfaceC16927j interfaceC16927jM55931N = AbstractC16906a.m55931N(c16949c);
        ChronoField chronoField3 = ChronoField.YEAR;
        if (!map.containsKey(chronoField3)) {
            if ((interfaceC17009q != C17013u.f49666h && interfaceC17009q != EnumC16993a.FOREVER) || !map.containsKey(c17013u.f49672f) || !map.containsKey(c17013u.f49671e)) {
                return null;
            }
            C17012t c17012t = c17013u.f49672f;
            int iM56241a = c17012t.f49664e.m56241a(c17013u.f49672f, ((Long) map.get(c17012t)).longValue());
            if (resolverStyle == ResolverStyle.LENIENT) {
                chronoLocalDateMo55997c = m56250e(interfaceC16927jM55931N, iM56241a, 1, iM56238e).mo55997c(AbstractC16906a.m55940W(((Long) map.get(c17013u.f49671e)).longValue(), 1L), (InterfaceC17009q) enumC16993a);
            } else {
                C17012t c17012t2 = c17013u.f49671e;
                ChronoLocalDate chronoLocalDateM56250e = m56250e(interfaceC16927jM55931N, iM56241a, c17012t2.f49664e.m56241a(c17013u.f49671e, ((Long) map.get(c17012t2)).longValue()), iM56238e);
                if (resolverStyle == ResolverStyle.STRICT && m56248c(chronoLocalDateM56250e) != iM56241a) {
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different week-based-year");
                }
                chronoLocalDateMo55997c = chronoLocalDateM56250e;
            }
            map.remove(this);
            map.remove(c17013u.f49672f);
            map.remove(c17013u.f49671e);
            map.remove(chronoField2);
            return chronoLocalDateMo55997c;
        }
        int iM56241a2 = chronoField3.f49626b.m56241a(chronoField3, ((Long) map.get(chronoField3)).longValue());
        EnumC16993a enumC16993a2 = EnumC16993a.MONTHS;
        if (interfaceC17009q == enumC16993a2) {
            ChronoField chronoField4 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField4)) {
                long jLongValue2 = ((Long) map.get(chronoField4)).longValue();
                long j11 = iM55932O;
                if (resolverStyle == ResolverStyle.LENIENT) {
                    ChronoLocalDate chronoLocalDateMo55997c4 = interfaceC16927jM55931N.mo56080F(iM56241a2, 1, 1).mo55997c(AbstractC16906a.m55940W(jLongValue2, 1L), (InterfaceC17009q) enumC16993a2);
                    int iM56247b = m56247b(chronoLocalDateMo55997c4);
                    int iMo55986h = chronoLocalDateMo55997c4.mo55986h(ChronoField.DAY_OF_MONTH);
                    chronoLocalDateMo55997c3 = chronoLocalDateMo55997c4.mo55997c(AbstractC16906a.m55933P(AbstractC16906a.m55939V(AbstractC16906a.m55940W(j11, m56246a(m56253k(iMo55986h, iM56247b), iMo55986h)), 7), iM56238e - m56247b(chronoLocalDateMo55997c4)), (InterfaceC17009q) EnumC16993a.DAYS);
                    chronoField = chronoField4;
                } else {
                    chronoField = chronoField4;
                    ChronoLocalDate chronoLocalDateMo56080F = interfaceC16927jM55931N.mo56080F(iM56241a2, chronoField.f49626b.m56241a(chronoField, jLongValue2), 1);
                    long jM56241a = c17011s.m56241a(this, j11);
                    int iM56247b2 = m56247b(chronoLocalDateMo56080F);
                    int iMo55986h2 = chronoLocalDateMo56080F.mo55986h(ChronoField.DAY_OF_MONTH);
                    ChronoLocalDate chronoLocalDateMo55997c5 = chronoLocalDateMo56080F.mo55997c((((int) (jM56241a - m56246a(m56253k(iMo55986h2, iM56247b2), iMo55986h2))) * 7) + (iM56238e - m56247b(chronoLocalDateMo56080F)), (InterfaceC17009q) EnumC16993a.DAYS);
                    if (resolverStyle == ResolverStyle.STRICT && chronoLocalDateMo55997c5.mo55983B(chronoField) != jLongValue2) {
                        throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                    }
                    chronoLocalDateMo55997c3 = chronoLocalDateMo55997c5;
                }
                map.remove(this);
                map.remove(chronoField3);
                map.remove(chronoField);
                map.remove(chronoField2);
                return chronoLocalDateMo55997c3;
            }
        }
        if (interfaceC17009q != EnumC16993a.YEARS) {
            return null;
        }
        long j12 = iM55932O;
        ChronoLocalDate chronoLocalDateMo56080F2 = interfaceC16927jM55931N.mo56080F(iM56241a2, 1, 1);
        if (resolverStyle == ResolverStyle.LENIENT) {
            int iM56247b3 = m56247b(chronoLocalDateMo56080F2);
            int iMo55986h3 = chronoLocalDateMo56080F2.mo55986h(ChronoField.DAY_OF_YEAR);
            chronoLocalDateMo55997c2 = chronoLocalDateMo56080F2.mo55997c(AbstractC16906a.m55933P(AbstractC16906a.m55939V(AbstractC16906a.m55940W(j12, m56246a(m56253k(iMo55986h3, iM56247b3), iMo55986h3)), 7), iM56238e - m56247b(chronoLocalDateMo56080F2)), (InterfaceC17009q) EnumC16993a.DAYS);
        } else {
            long jM56241a2 = c17011s.m56241a(this, j12);
            int iM56247b4 = m56247b(chronoLocalDateMo56080F2);
            int iMo55986h4 = chronoLocalDateMo56080F2.mo55986h(ChronoField.DAY_OF_YEAR);
            ChronoLocalDate chronoLocalDateMo55997c6 = chronoLocalDateMo56080F2.mo55997c((((int) (jM56241a2 - m56246a(m56253k(iMo55986h4, iM56247b4), iMo55986h4))) * 7) + (iM56238e - m56247b(chronoLocalDateMo56080F2)), (InterfaceC17009q) EnumC16993a.DAYS);
            if (resolverStyle == ResolverStyle.STRICT && chronoLocalDateMo55997c6.mo55983B(chronoField3) != iM56241a2) {
                throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
            }
            chronoLocalDateMo55997c2 = chronoLocalDateMo55997c6;
        }
        map.remove(this);
        map.remove(chronoField3);
        map.remove(chronoField2);
        return chronoLocalDateMo55997c2;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: m */
    public final C17011s mo56227m() {
        return this.f49664e;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: h */
    public final boolean mo56224h(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.mo55985d(ChronoField.DAY_OF_WEEK)) {
            return false;
        }
        EnumC16993a enumC16993a = EnumC16993a.WEEKS;
        InterfaceC17009q interfaceC17009q = this.f49663d;
        if (interfaceC17009q == enumC16993a) {
            return true;
        }
        if (interfaceC17009q == EnumC16993a.MONTHS) {
            return temporalAccessor.mo55985d(ChronoField.DAY_OF_MONTH);
        }
        if (interfaceC17009q == EnumC16993a.YEARS) {
            return temporalAccessor.mo55985d(ChronoField.DAY_OF_YEAR);
        }
        if (interfaceC17009q == C17013u.f49666h) {
            return temporalAccessor.mo55985d(ChronoField.DAY_OF_YEAR);
        }
        if (interfaceC17009q == EnumC16993a.FOREVER) {
            return temporalAccessor.mo55985d(ChronoField.YEAR);
        }
        return false;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: i */
    public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
        EnumC16993a enumC16993a = EnumC16993a.WEEKS;
        InterfaceC17009q interfaceC17009q = this.f49663d;
        if (interfaceC17009q == enumC16993a) {
            return this.f49664e;
        }
        if (interfaceC17009q == EnumC16993a.MONTHS) {
            return m56251f(temporalAccessor, ChronoField.DAY_OF_MONTH);
        }
        if (interfaceC17009q == EnumC16993a.YEARS) {
            return m56251f(temporalAccessor, ChronoField.DAY_OF_YEAR);
        }
        if (interfaceC17009q == C17013u.f49666h) {
            return m56252g(temporalAccessor);
        }
        if (interfaceC17009q == EnumC16993a.FOREVER) {
            return ChronoField.YEAR.f49626b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + interfaceC17009q + ", this: " + this);
    }

    /* renamed from: f */
    public final C17011s m56251f(TemporalAccessor temporalAccessor, ChronoField chronoField) {
        int iM56253k = m56253k(temporalAccessor.mo55986h(chronoField), m56247b(temporalAccessor));
        C17011s c17011sMo55987j = temporalAccessor.mo55987j(chronoField);
        return C17011s.m56239f(m56246a(iM56253k, (int) c17011sMo55987j.f49652a), m56246a(iM56253k, (int) c17011sMo55987j.f49655d));
    }

    /* renamed from: g */
    public final C17011s m56252g(TemporalAccessor temporalAccessor) {
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        if (!temporalAccessor.mo55985d(chronoField)) {
            return f49658h;
        }
        int iM56247b = m56247b(temporalAccessor);
        int iMo55986h = temporalAccessor.mo55986h(chronoField);
        int iM56253k = m56253k(iMo55986h, iM56247b);
        int iM56246a = m56246a(iM56253k, iMo55986h);
        if (iM56246a != 0) {
            if (iM56246a >= m56246a(iM56253k, this.f49661b.f49668b + ((int) temporalAccessor.mo55987j(chronoField).f49655d))) {
                return m56252g(AbstractC16906a.m55931N(temporalAccessor).mo56092y(temporalAccessor).mo55997c((r0 - iMo55986h) + 8, (InterfaceC17009q) EnumC16993a.DAYS));
            }
            return C17011s.m56239f(1L, r1 - 1);
        }
        return m56252g(AbstractC16906a.m55931N(temporalAccessor).mo56092y(temporalAccessor).mo55999w(iMo55986h + 7, EnumC16993a.DAYS));
    }

    public final String toString() {
        return this.f49660a + "[" + this.f49661b.toString() + "]";
    }
}
