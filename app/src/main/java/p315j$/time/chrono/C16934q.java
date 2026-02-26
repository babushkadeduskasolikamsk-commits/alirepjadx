package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.C16908a;
import p315j$.time.C16989q;
import p315j$.time.Clock;
import p315j$.time.DateTimeException;
import p315j$.time.EnumC16981i;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.LocalDateTime;
import p315j$.time.ZoneId;
import p315j$.time.ZonedDateTime;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.util.Objects;

/* renamed from: j$.time.chrono.q */
/* loaded from: classes2.dex */
public final class C16934q extends AbstractC16918a implements Serializable {

    /* renamed from: c */
    public static final C16934q f49465c = new C16934q();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: s */
    public final InterfaceC16928k mo56090s(int i11) {
        if (i11 == 0) {
            return IsoEra.BCE;
        }
        if (i11 == 1) {
            return IsoEra.f49429CE;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final String getId() {
        return "ISO";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: k */
    public final String mo56086k() {
        return "iso8601";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: F */
    public final ChronoLocalDate mo56080F(int i11, int i12, int i13) {
        return LocalDate.m56006of(i11, i12, i13);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: l */
    public final ChronoLocalDate mo56087l(int i11, int i12) {
        return LocalDate.m56004W(i11, i12);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: g */
    public final ChronoLocalDate mo56084g(long j11) {
        return LocalDate.m56003V(j11);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: y */
    public final ChronoLocalDate mo56092y(TemporalAccessor temporalAccessor) {
        return LocalDate.m56001O(temporalAccessor);
    }

    private C16934q() {
    }

    @Override // p315j$.time.chrono.AbstractC16918a, p315j$.time.chrono.InterfaceC16927j
    /* renamed from: z */
    public final ChronoLocalDateTime mo56105z(LocalDateTime localDateTime) {
        return LocalDateTime.m56029N(localDateTime);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: I */
    public final ChronoZonedDateTime mo56082I(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ZonedDateTime.m56070m(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: i */
    public final ChronoLocalDate mo56085i() {
        C16908a c16908aM55980b = Clock.m55980b();
        Objects.requireNonNull(c16908aM55980b, "clock");
        return LocalDate.m56001O(LocalDate.m56002U(c16908aM55980b));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: K */
    public final boolean mo56083K(long j11) {
        if ((3 & j11) == 0) {
            return j11 % 100 != 0 || j11 % 400 == 0;
        }
        return false;
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: t */
    public final int mo56091t(InterfaceC16928k interfaceC16928k, int i11) {
        if (interfaceC16928k instanceof IsoEra) {
            return interfaceC16928k == IsoEra.f49429CE ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: r */
    public final List mo56089r() {
        return AbstractC16906a.m55934Q(IsoEra.values());
    }

    @Override // p315j$.time.chrono.AbstractC16918a, p315j$.time.chrono.InterfaceC16927j
    /* renamed from: H */
    public final ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle) {
        return (LocalDate) super.mo56081H(map, resolverStyle);
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: w */
    public final void mo56104w(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        Long l11 = (Long) map.remove(chronoField);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.m56222D(l11.longValue());
            }
            AbstractC16918a.m56099h(map, ChronoField.MONTH_OF_YEAR, ((int) AbstractC16906a.m55937T(l11.longValue(), r4)) + 1);
            AbstractC16918a.m56099h(map, ChronoField.YEAR, AbstractC16906a.m55938U(l11.longValue(), 12));
        }
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: D */
    public final ChronoLocalDate mo56103D(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.YEAR_OF_ERA;
        Long l11 = (Long) map.remove(chronoField);
        if (l11 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField.m56222D(l11.longValue());
            }
            Long l12 = (Long) map.remove(ChronoField.ERA);
            if (l12 != null) {
                if (l12.longValue() == 1) {
                    AbstractC16918a.m56099h(map, ChronoField.YEAR, l11.longValue());
                    return null;
                }
                if (l12.longValue() == 0) {
                    AbstractC16918a.m56099h(map, ChronoField.YEAR, AbstractC16906a.m55940W(1L, l11.longValue()));
                    return null;
                }
                throw new DateTimeException("Invalid value for era: " + l12);
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            Long l13 = (Long) map.get(chronoField2);
            if (resolverStyle != ResolverStyle.STRICT) {
                AbstractC16918a.m56099h(map, chronoField2, (l13 == null || l13.longValue() > 0) ? l11.longValue() : AbstractC16906a.m55940W(1L, l11.longValue()));
                return null;
            }
            if (l13 != null) {
                long jLongValue = l13.longValue();
                long jLongValue2 = l11.longValue();
                if (jLongValue <= 0) {
                    jLongValue2 = AbstractC16906a.m55940W(1L, jLongValue2);
                }
                AbstractC16918a.m56099h(map, chronoField2, jLongValue2);
                return null;
            }
            map.put(chronoField, l11);
            return null;
        }
        ChronoField chronoField3 = ChronoField.ERA;
        if (!map.containsKey(chronoField3)) {
            return null;
        }
        chronoField3.m56222D(((Long) map.get(chronoField3)).longValue());
        return null;
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: B */
    public final ChronoLocalDate mo56102B(Map map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.YEAR;
        int iM56241a = chronoField.f49626b.m56241a(chronoField, ((Long) map.remove(chronoField)).longValue());
        boolean z11 = true;
        if (resolverStyle == ResolverStyle.LENIENT) {
            return LocalDate.m56006of(iM56241a, 1, 1).m56019Z(AbstractC16906a.m55940W(((Long) map.remove(ChronoField.MONTH_OF_YEAR)).longValue(), 1L)).m56018Y(AbstractC16906a.m55940W(((Long) map.remove(ChronoField.DAY_OF_MONTH)).longValue(), 1L));
        }
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        int iM56241a2 = chronoField2.f49626b.m56241a(chronoField2, ((Long) map.remove(chronoField2)).longValue());
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        int iM56241a3 = chronoField3.f49626b.m56241a(chronoField3, ((Long) map.remove(chronoField3)).longValue());
        if (resolverStyle == ResolverStyle.SMART) {
            if (iM56241a2 == 4 || iM56241a2 == 6 || iM56241a2 == 9 || iM56241a2 == 11) {
                iM56241a3 = Math.min(iM56241a3, 30);
            } else if (iM56241a2 == 2) {
                EnumC16981i enumC16981i = EnumC16981i.FEBRUARY;
                long j11 = iM56241a;
                int i11 = C16989q.f49614b;
                if ((3 & j11) != 0 || (j11 % 100 == 0 && j11 % 400 != 0)) {
                    z11 = false;
                }
                iM56241a3 = Math.min(iM56241a3, enumC16981i.m56204N(z11));
            }
        }
        return LocalDate.m56006of(iM56241a, iM56241a2, iM56241a3);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: p */
    public final C17011s mo56088p(ChronoField chronoField) {
        return chronoField.f49626b;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C16912B((byte) 1, this);
    }
}
