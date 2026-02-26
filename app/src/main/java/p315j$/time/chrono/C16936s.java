package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.time.InstantKt;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.C16944d;
import p315j$.time.Clock;
import p315j$.time.DateTimeException;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.ZoneId;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.util.Objects;

/* renamed from: j$.time.chrono.s */
/* loaded from: classes2.dex */
public final class C16936s extends AbstractC16918a implements Serializable {

    /* renamed from: c */
    public static final C16936s f49467c = new C16936s();
    private static final long serialVersionUID = 459996390165777884L;

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final String getId() {
        return "Japanese";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: k */
    public final String mo56086k() {
        return "japanese";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: F */
    public final ChronoLocalDate mo56080F(int i11, int i12, int i13) {
        return new C16938u(LocalDate.m56006of(i11, i12, i13));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: l */
    public final ChronoLocalDate mo56087l(int i11, int i12) {
        return new C16938u(LocalDate.m56004W(i11, i12));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: g */
    public final ChronoLocalDate mo56084g(long j11) {
        return new C16938u(LocalDate.m56003V(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: i */
    public final ChronoLocalDate mo56085i() {
        return new C16938u(LocalDate.m56001O(LocalDate.m56002U(Clock.m55980b())));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: y */
    public final ChronoLocalDate mo56092y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C16938u) {
            return (C16938u) temporalAccessor;
        }
        return new C16938u(LocalDate.m56001O(temporalAccessor));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: r */
    public final List mo56089r() {
        C16939v[] c16939vArr = C16939v.f49474e;
        return AbstractC16906a.m55934Q((C16939v[]) Arrays.copyOf(c16939vArr, c16939vArr.length));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: K */
    public final boolean mo56083K(long j11) {
        return C16934q.f49465c.mo56083K(j11);
    }

    private C16936s() {
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: t */
    public final int mo56091t(InterfaceC16928k interfaceC16928k, int i11) {
        if (!(interfaceC16928k instanceof C16939v)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        C16939v c16939v = (C16939v) interfaceC16928k;
        int year = (c16939v.f49476b.getYear() + i11) - 1;
        if (i11 != 1 && (year < -999999999 || year > 999999999 || year < c16939v.f49476b.getYear() || interfaceC16928k != C16939v.m56132g(LocalDate.m56006of(year, 1, 1)))) {
            throw new DateTimeException("Invalid yearOfEra value");
        }
        return year;
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: s */
    public final InterfaceC16928k mo56090s(int i11) {
        return C16939v.m56133l(i11);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: p */
    public final C17011s mo56088p(ChronoField chronoField) {
        switch (AbstractC16935r.f49466a[chronoField.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new C17010r("Unsupported field: " + chronoField);
            case 5:
                C16939v[] c16939vArr = C16939v.f49474e;
                int year = c16939vArr[c16939vArr.length - 1].f49476b.getYear();
                int year2 = InstantKt.NANOS_PER_SECOND - c16939vArr[c16939vArr.length - 1].f49476b.getYear();
                int year3 = c16939vArr[0].f49476b.getYear();
                int i11 = 1;
                while (true) {
                    C16939v[] c16939vArr2 = C16939v.f49474e;
                    if (i11 >= c16939vArr2.length) {
                        return C17011s.m56240g(1L, year2, 999999999 - year);
                    }
                    C16939v c16939v = c16939vArr2[i11];
                    year2 = Math.min(year2, (c16939v.f49476b.getYear() - year3) + 1);
                    year3 = c16939v.f49476b.getYear();
                    i11++;
                }
            case 6:
                C16939v c16939v2 = C16939v.f49473d;
                long j11 = ChronoField.DAY_OF_YEAR.f49626b.f49654c;
                long jMin = j11;
                for (C16939v c16939v3 : C16939v.f49474e) {
                    long jMin2 = Math.min(jMin, (c16939v3.f49476b.mo56010J() - c16939v3.f49476b.m56013Q()) + 1);
                    jMin = c16939v3.m56134k() != null ? Math.min(jMin2, c16939v3.m56134k().f49476b.m56013Q() - 1) : jMin2;
                }
                return C17011s.m56240g(1L, jMin, ChronoField.DAY_OF_YEAR.f49626b.f49655d);
            case 7:
                return C17011s.m56239f(C16938u.f49469d.getYear(), 999999999L);
            case 8:
                long j12 = C16939v.f49473d.f49475a;
                C16939v[] c16939vArr3 = C16939v.f49474e;
                return C17011s.m56239f(j12, c16939vArr3[c16939vArr3.length - 1].f49475a);
            default:
                return chronoField.f49626b;
        }
    }

    @Override // p315j$.time.chrono.AbstractC16918a, p315j$.time.chrono.InterfaceC16927j
    /* renamed from: H */
    public final ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle) {
        return (C16938u) super.mo56081H(map, resolverStyle);
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: D */
    public final ChronoLocalDate mo56103D(Map map, ResolverStyle resolverStyle) {
        C16938u c16938uM56129R;
        ChronoField chronoField = ChronoField.ERA;
        Long l11 = (Long) map.get(chronoField);
        C16939v c16939vM56133l = l11 != null ? C16939v.m56133l(mo56088p(chronoField).m56241a(chronoField, l11.longValue())) : null;
        ChronoField chronoField2 = ChronoField.YEAR_OF_ERA;
        Long l12 = (Long) map.get(chronoField2);
        int iM56241a = l12 != null ? mo56088p(chronoField2).m56241a(chronoField2, l12.longValue()) : 0;
        if (c16939vM56133l == null && l12 != null && !map.containsKey(ChronoField.YEAR) && resolverStyle != ResolverStyle.STRICT) {
            C16939v[] c16939vArr = C16939v.f49474e;
            c16939vM56133l = ((C16939v[]) Arrays.copyOf(c16939vArr, c16939vArr.length))[((C16939v[]) Arrays.copyOf(c16939vArr, c16939vArr.length)).length - 1];
        }
        if (l12 != null && c16939vM56133l != null) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map.containsKey(chronoField3)) {
                ChronoField chronoField4 = ChronoField.DAY_OF_MONTH;
                if (map.containsKey(chronoField4)) {
                    map.remove(chronoField);
                    map.remove(chronoField2);
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return new C16938u(LocalDate.m56006of((c16939vM56133l.f49476b.getYear() + iM56241a) - 1, 1, 1)).m56128Q(AbstractC16906a.m55940W(((Long) map.remove(chronoField3)).longValue(), 1L), EnumC16993a.MONTHS).m56128Q(AbstractC16906a.m55940W(((Long) map.remove(chronoField4)).longValue(), 1L), EnumC16993a.DAYS);
                    }
                    int iM56241a2 = mo56088p(chronoField3).m56241a(chronoField3, ((Long) map.remove(chronoField3)).longValue());
                    int iM56241a3 = mo56088p(chronoField4).m56241a(chronoField4, ((Long) map.remove(chronoField4)).longValue());
                    if (resolverStyle != ResolverStyle.SMART) {
                        LocalDate localDate = C16938u.f49469d;
                        Objects.requireNonNull(c16939vM56133l, "era");
                        LocalDate localDateM56006of = LocalDate.m56006of((c16939vM56133l.f49476b.getYear() + iM56241a) - 1, iM56241a2, iM56241a3);
                        if (localDateM56006of.m56014R(c16939vM56133l.f49476b) || c16939vM56133l != C16939v.m56132g(localDateM56006of)) {
                            throw new DateTimeException("year, month, and day not valid for Era");
                        }
                        return new C16938u(c16939vM56133l, iM56241a, localDateM56006of);
                    }
                    if (iM56241a < 1) {
                        throw new DateTimeException("Invalid YearOfEra: " + iM56241a);
                    }
                    int year = (c16939vM56133l.f49476b.getYear() + iM56241a) - 1;
                    try {
                        c16938uM56129R = new C16938u(LocalDate.m56006of(year, iM56241a2, iM56241a3));
                    } catch (DateTimeException unused) {
                        c16938uM56129R = new C16938u(LocalDate.m56006of(year, iM56241a2, 1)).m56129R(new C16944d(4));
                    }
                    if (c16938uM56129R.f49471b == c16939vM56133l || AbstractC17008p.m56234a(c16938uM56129R, ChronoField.YEAR_OF_ERA) <= 1 || iM56241a <= 1) {
                        return c16938uM56129R;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + c16939vM56133l + " " + iM56241a);
                }
            }
            ChronoField chronoField5 = ChronoField.DAY_OF_YEAR;
            if (map.containsKey(chronoField5)) {
                map.remove(chronoField);
                map.remove(chronoField2);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    return new C16938u(LocalDate.m56004W((c16939vM56133l.f49476b.getYear() + iM56241a) - 1, 1)).m56128Q(AbstractC16906a.m55940W(((Long) map.remove(chronoField5)).longValue(), 1L), EnumC16993a.DAYS);
                }
                int iM56241a4 = mo56088p(chronoField5).m56241a(chronoField5, ((Long) map.remove(chronoField5)).longValue());
                LocalDate localDate2 = C16938u.f49469d;
                Objects.requireNonNull(c16939vM56133l, "era");
                LocalDate localDateM56004W = iM56241a == 1 ? LocalDate.m56004W(c16939vM56133l.f49476b.getYear(), (c16939vM56133l.f49476b.m56013Q() + iM56241a4) - 1) : LocalDate.m56004W((c16939vM56133l.f49476b.getYear() + iM56241a) - 1, iM56241a4);
                if (localDateM56004W.m56014R(c16939vM56133l.f49476b) || c16939vM56133l != C16939v.m56132g(localDateM56004W)) {
                    throw new DateTimeException("Invalid parameters");
                }
                return new C16938u(c16939vM56133l, iM56241a, localDateM56004W);
            }
        }
        return null;
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: I */
    public final ChronoZonedDateTime mo56082I(Instant instant, ZoneId zoneId) {
        return C16926i.m56113N(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Object writeReplace() {
        return new C16912B((byte) 1, this);
    }
}
