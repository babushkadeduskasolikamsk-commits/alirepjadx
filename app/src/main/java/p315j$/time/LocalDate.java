package p315j$.time;

import com.alibaba.wireless.security.SecExceptionCode;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.chrono.InterfaceC16928k;
import p315j$.time.chrono.IsoEra;
import p315j$.time.format.DateTimeFormatter;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDate implements InterfaceC17004l, InterfaceC17005m, ChronoLocalDate, Serializable {
    private static final long serialVersionUID = 2942565459149668126L;

    /* renamed from: a */
    public final int f49392a;

    /* renamed from: b */
    public final short f49393b;

    /* renamed from: c */
    public final short f49394c;
    public static final LocalDate MIN = m56006of(-999999999, 1, 1);
    public static final LocalDate MAX = m56006of(999999999, 12, 31);

    static {
        m56006of(1970, 1, 1);
    }

    public static LocalDate now() {
        return m56002U(Clock.m55980b());
    }

    /* renamed from: U */
    public static LocalDate m56002U(C16908a c16908a) {
        Objects.requireNonNull(c16908a, "clock");
        Instant instant = c16908a.instant();
        ZoneId zoneId = c16908a.f49417a;
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return m56003V(AbstractC16906a.m55938U(instant.getEpochSecond() + zoneId.getRules().m56259d(instant).getTotalSeconds(), 86400));
    }

    /* renamed from: of */
    public static LocalDate m56006of(int i11, int i12, int i13) {
        ChronoField.YEAR.m56222D(i11);
        ChronoField.MONTH_OF_YEAR.m56222D(i12);
        ChronoField.DAY_OF_MONTH.m56222D(i13);
        return m56000N(i11, i12, i13);
    }

    /* renamed from: W */
    public static LocalDate m56004W(int i11, int i12) {
        long j11 = i11;
        ChronoField.YEAR.m56222D(j11);
        ChronoField.DAY_OF_YEAR.m56222D(i12);
        boolean zMo56083K = C16934q.f49465c.mo56083K(j11);
        if (i12 == 366 && !zMo56083K) {
            throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i11 + "' is not a leap year");
        }
        EnumC16981i enumC16981iM56202P = EnumC16981i.m56202P(((i12 - 1) / 31) + 1);
        if (i12 > (enumC16981iM56202P.m56204N(zMo56083K) + enumC16981iM56202P.m56203M(zMo56083K)) - 1) {
            enumC16981iM56202P = EnumC16981i.f49596a[((((int) 1) + 12) + enumC16981iM56202P.ordinal()) % 12];
        }
        return new LocalDate(i11, enumC16981iM56202P.getValue(), (i12 - enumC16981iM56202P.m56203M(zMo56083K)) + 1);
    }

    /* renamed from: V */
    public static LocalDate m56003V(long j11) {
        long j12;
        ChronoField.EPOCH_DAY.m56222D(j11);
        long j13 = 719468 + j11;
        if (j13 < 0) {
            long j14 = ((j11 + 719469) / 146097) - 1;
            j12 = j14 * 400;
            j13 += (-j14) * 146097;
        } else {
            j12 = 0;
        }
        long j15 = ((j13 * 400) + 591) / 146097;
        long j16 = j13 - ((j15 / 400) + (((j15 / 4) + (j15 * 365)) - (j15 / 100)));
        if (j16 < 0) {
            j15--;
            j16 = j13 - ((j15 / 400) + (((j15 / 4) + (365 * j15)) - (j15 / 100)));
        }
        int i11 = (int) j16;
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = ((i12 + 2) % 12) + 1;
        int i14 = (i11 - (((i12 * SecExceptionCode.SEC_ERROR_STA_KEY_NOT_EXISTED) + 5) / 10)) + 1;
        long j17 = j15 + j12 + (i12 / 10);
        ChronoField chronoField = ChronoField.YEAR;
        return new LocalDate(chronoField.f49626b.m56241a(chronoField, j17), i13, i14);
    }

    /* renamed from: O */
    public static LocalDate m56001O(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.mo55984D(AbstractC17008p.f49650f);
        if (localDate != null) {
            return localDate;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    public static LocalDate parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static LocalDate parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.parse(charSequence, new C16944d(0));
    }

    /* renamed from: N */
    public static LocalDate m56000N(int i11, int i12, int i13) {
        int i14 = 28;
        if (i13 > 28) {
            if (i12 != 2) {
                i14 = (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) ? 30 : 31;
            } else if (C16934q.f49465c.mo56083K(i11)) {
                i14 = 29;
            }
            if (i13 > i14) {
                if (i13 == 29) {
                    throw new DateTimeException("Invalid date 'February 29' as '" + i11 + "' is not a leap year");
                }
                throw new DateTimeException("Invalid date '" + EnumC16981i.m56202P(i12).name() + " " + i13 + "'");
            }
        }
        return new LocalDate(i11, i12, i13);
    }

    /* renamed from: c0 */
    public static LocalDate m56005c0(int i11, int i12, int i13) {
        if (i12 == 2) {
            i13 = Math.min(i13, C16934q.f49465c.mo56083K((long) i11) ? 29 : 28);
        } else if (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) {
            i13 = Math.min(i13, 30);
        }
        return new LocalDate(i11, i12, i13);
    }

    public LocalDate(int i11, int i12, int i13) {
        this.f49392a = i11;
        this.f49393b = (short) i12;
        this.f49394c = (short) i13;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return AbstractC16906a.m55962s(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56225i(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (!chronoField.isDateBased()) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        int i11 = AbstractC16945e.f49483a[chronoField.ordinal()];
        if (i11 == 1) {
            return C17011s.m56239f(1L, m56015S());
        }
        if (i11 == 2) {
            return C17011s.m56239f(1L, mo56010J());
        }
        if (i11 != 3) {
            return i11 != 4 ? chronoField.f49626b : getYear() <= 0 ? C17011s.m56239f(1L, 1000000000L) : C17011s.m56239f(1L, 999999999L);
        }
        return C17011s.m56239f(1L, (EnumC16981i.m56202P(this.f49393b) != EnumC16981i.FEBRUARY || mo56026o()) ? 5L : 4L);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return m56012P(temporalField);
        }
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField == ChronoField.EPOCH_DAY) {
                return toEpochDay();
            }
            if (temporalField != ChronoField.PROLEPTIC_MONTH) {
                return m56012P(temporalField);
            }
            return ((this.f49392a * 12) + this.f49393b) - 1;
        }
        return temporalField.mo56228w(this);
    }

    /* renamed from: P */
    public final int m56012P(TemporalField temporalField) {
        switch (AbstractC16945e.f49483a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.f49394c;
            case 2:
                return m56013Q();
            case 3:
                return ((this.f49394c - 1) / 7) + 1;
            case 4:
                int i11 = this.f49392a;
                return i11 >= 1 ? i11 : 1 - i11;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                return ((this.f49394c - 1) % 7) + 1;
            case 7:
                return ((m56013Q() - 1) % 7) + 1;
            case 8:
                throw new C17010r("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((m56013Q() - 1) / 7) + 1;
            case 10:
                return this.f49393b;
            case 11:
                throw new C17010r("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f49392a;
            case 13:
                return this.f49392a >= 1 ? 1 : 0;
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC16927j mo56020a() {
        return C16934q.f49465c;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC16928k mo56008E() {
        return getYear() >= 1 ? IsoEra.f49429CE : IsoEra.BCE;
    }

    public int getYear() {
        return this.f49392a;
    }

    public int getMonthValue() {
        return this.f49393b;
    }

    /* renamed from: Q */
    public final int m56013Q() {
        return (EnumC16981i.m56202P(this.f49393b).m56203M(mo56026o()) + this.f49394c) - 1;
    }

    public int getDayOfMonth() {
        return this.f49394c;
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.m55982M(((int) AbstractC16906a.m55937T(toEpochDay() + 3, 7)) + 1);
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: o */
    public final boolean mo56026o() {
        return C16934q.f49465c.mo56083K(this.f49392a);
    }

    /* renamed from: S */
    public final int m56015S() {
        short s11 = this.f49393b;
        return s11 != 2 ? (s11 == 4 || s11 == 6 || s11 == 9 || s11 == 11) ? 30 : 31 : mo56026o() ? 29 : 28;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public final int mo56010J() {
        return mo56026o() ? 366 : 365;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: d0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate mo56028v(InterfaceC17005m interfaceC17005m) {
        if (interfaceC17005m instanceof LocalDate) {
            return (LocalDate) interfaceC17005m;
        }
        return (LocalDate) interfaceC17005m.mo55988m(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final LocalDate mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalDate) temporalField.mo56221B(this, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.m56222D(j11);
        switch (AbstractC16945e.f49483a[chronoField.ordinal()]) {
            case 1:
                int i11 = (int) j11;
                if (this.f49394c != i11) {
                    return m56006of(this.f49392a, this.f49393b, i11);
                }
                return this;
            case 2:
                int i12 = (int) j11;
                if (m56013Q() != i12) {
                    return m56004W(this.f49392a, i12);
                }
                return this;
            case 3:
                return m56021a0(j11 - mo55983B(ChronoField.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.f49392a < 1) {
                    j11 = 1 - j11;
                }
                return m56025f0((int) j11);
            case 5:
                return m56018Y(j11 - getDayOfWeek().getValue());
            case 6:
                return m56018Y(j11 - mo55983B(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return m56018Y(j11 - mo55983B(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return m56003V(j11);
            case 9:
                return m56021a0(j11 - mo55983B(ChronoField.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i13 = (int) j11;
                if (this.f49393b != i13) {
                    ChronoField.MONTH_OF_YEAR.m56222D(i13);
                    return m56005c0(this.f49392a, i13, this.f49394c);
                }
                return this;
            case 11:
                return m56019Z(j11 - (((this.f49392a * 12) + this.f49393b) - 1));
            case 12:
                return m56025f0((int) j11);
            case 13:
                if (mo55983B(ChronoField.ERA) != j11) {
                    return m56025f0(1 - this.f49392a);
                }
                return this;
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    /* renamed from: f0 */
    public final LocalDate m56025f0(int i11) {
        if (this.f49392a == i11) {
            return this;
        }
        ChronoField.YEAR.m56222D(i11);
        return m56005c0(i11, this.f49393b, this.f49394c);
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: G */
    public final ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o) {
        if (interfaceC17007o != null) {
            C16986n c16986n = (C16986n) interfaceC17007o;
            return m56019Z((c16986n.f49607a * 12) + c16986n.f49608b).m56018Y(c16986n.f49609c);
        }
        Objects.requireNonNull(interfaceC17007o, "amountToAdd");
        return (LocalDate) ((C16986n) interfaceC17007o).mo55991h(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public final LocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (LocalDate) interfaceC17009q.mo56229h(this, j11);
        }
        switch (AbstractC16945e.f49484b[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return m56018Y(j11);
            case 2:
                return m56021a0(j11);
            case 3:
                return m56019Z(j11);
            case 4:
                return m56022b0(j11);
            case 5:
                return m56022b0(AbstractC16906a.m55939V(j11, 10));
            case 6:
                return m56022b0(AbstractC16906a.m55939V(j11, 100));
            case 7:
                return m56022b0(AbstractC16906a.m55939V(j11, 1000));
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return mo55996b(chronoField, AbstractC16906a.m55933P(mo55983B(chronoField), j11));
            default:
                throw new C17010r("Unsupported unit: " + interfaceC17009q);
        }
    }

    /* renamed from: b0 */
    public final LocalDate m56022b0(long j11) {
        if (j11 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return m56005c0(chronoField.f49626b.m56241a(chronoField, this.f49392a + j11), this.f49393b, this.f49394c);
    }

    /* renamed from: Z */
    public final LocalDate m56019Z(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (this.f49392a * 12) + (this.f49393b - 1) + j11;
        ChronoField chronoField = ChronoField.YEAR;
        long j13 = 12;
        return m56005c0(chronoField.f49626b.m56241a(chronoField, AbstractC16906a.m55938U(j12, j13)), ((int) AbstractC16906a.m55937T(j12, j13)) + 1, this.f49394c);
    }

    /* renamed from: a0 */
    public final LocalDate m56021a0(long j11) {
        return m56018Y(AbstractC16906a.m55939V(j11, 7));
    }

    /* renamed from: Y */
    public final LocalDate m56018Y(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = this.f49394c + j11;
        if (j12 > 0) {
            if (j12 <= 28) {
                return new LocalDate(this.f49392a, this.f49393b, (int) j12);
            }
            if (j12 <= 59) {
                long jM56015S = m56015S();
                if (j12 <= jM56015S) {
                    return new LocalDate(this.f49392a, this.f49393b, (int) j12);
                }
                short s11 = this.f49393b;
                if (s11 < 12) {
                    return new LocalDate(this.f49392a, s11 + 1, (int) (j12 - jM56015S));
                }
                ChronoField.YEAR.m56222D(this.f49392a + 1);
                return new LocalDate(this.f49392a + 1, 1, (int) (j12 - jM56015S));
            }
        }
        return m56003V(AbstractC16906a.m55933P(toEpochDay(), j11));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: T, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, interfaceC17009q).mo55997c(1L, interfaceC17009q) : mo55997c(-j11, interfaceC17009q);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        return temporalQuery == AbstractC17008p.f49650f ? this : AbstractC16906a.m55965v(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return AbstractC16906a.m55944a(this, interfaceC17004l);
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: C */
    public final ChronoLocalDateTime mo56007C(LocalTime localTime) {
        return LocalDateTime.m56032of(this, localTime);
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        long j11 = this.f49392a;
        long j12 = this.f49393b;
        long j13 = 365 * j11;
        long j14 = (((367 * j12) - 362) / 12) + (j11 >= 0 ? ((j11 + 399) / 400) + (((3 + j11) / 4) - ((99 + j11) / 100)) + j13 : j13 - ((j11 / (-400)) + ((j11 / (-4)) - (j11 / (-100))))) + (this.f49394c - 1);
        if (j12 > 2) {
            j14 = !mo56026o() ? j14 - 2 : j14 - 1;
        }
        return j14 - 719528;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return m56011M((LocalDate) chronoLocalDate);
        }
        return AbstractC16906a.m55951h(this, chronoLocalDate);
    }

    /* renamed from: M */
    public final int m56011M(LocalDate localDate) {
        int i11 = this.f49392a - localDate.f49392a;
        if (i11 != 0) {
            return i11;
        }
        int i12 = this.f49393b - localDate.f49393b;
        return i12 == 0 ? this.f49394c - localDate.f49394c : i12;
    }

    public boolean isAfter(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? m56011M((LocalDate) chronoLocalDate) > 0 : toEpochDay() > chronoLocalDate.toEpochDay();
    }

    /* renamed from: R */
    public final boolean m56014R(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? m56011M((LocalDate) chronoLocalDate) < 0 : toEpochDay() < chronoLocalDate.toEpochDay();
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && m56011M((LocalDate) obj) == 0;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i11 = this.f49392a;
        return (((i11 << 11) + (this.f49393b << 6)) + this.f49394c) ^ (i11 & (-2048));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public String toString() {
        int i11 = this.f49392a;
        short s11 = this.f49393b;
        short s12 = this.f49394c;
        int iAbs = Math.abs(i11);
        StringBuilder sb2 = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i11 > 9999) {
                sb2.append('+');
            }
            sb2.append(i11);
        } else if (i11 < 0) {
            sb2.append(i11 - 10000);
            sb2.deleteCharAt(1);
        } else {
            sb2.append(i11 + 10000);
            sb2.deleteCharAt(0);
        }
        sb2.append(s11 < 10 ? "-0" : "-");
        sb2.append((int) s11);
        sb2.append(s12 < 10 ? "-0" : "-");
        sb2.append((int) s12);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
