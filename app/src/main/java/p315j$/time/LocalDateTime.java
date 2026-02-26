package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.format.DateTimeFormatter;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class LocalDateTime implements InterfaceC17004l, InterfaceC17005m, ChronoLocalDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = 6207766400415563566L;

    /* renamed from: a */
    public final LocalDate f49395a;

    /* renamed from: b */
    public final LocalTime f49396b;
    public static final LocalDateTime MIN = m56032of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = m56032of(LocalDate.MAX, LocalTime.MAX);

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: a */
    public final InterfaceC16927j mo56040a() {
        return ((LocalDate) mo56041e()).mo56020a();
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: atZone, reason: merged with bridge method [inline-methods] */
    public ZonedDateTime mo56042x(ZoneId zoneId) {
        return ZonedDateTime.m56069M(this, zoneId, null);
    }

    /* renamed from: of */
    public static LocalDateTime m56031of(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return new LocalDateTime(LocalDate.m56006of(i11, i12, i13), LocalTime.m56046of(i14, i15, i16, i17));
    }

    /* renamed from: of */
    public static LocalDateTime m56032of(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.EPOCH_DAY, mo56041e().toEpochDay()).mo55996b(ChronoField.NANO_OF_DAY, toLocalTime().m56053V());
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return m56030P(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().m56259d(instant));
    }

    /* renamed from: P */
    public static LocalDateTime m56030P(long j11, int i11, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j12 = i11;
        ChronoField.NANO_OF_SECOND.m56222D(j12);
        return new LocalDateTime(LocalDate.m56003V(AbstractC16906a.m55938U(j11 + zoneOffset.getTotalSeconds(), 86400)), LocalTime.ofNanoOfDay((((int) AbstractC16906a.m55937T(r5, r7)) * 1000000000) + j12));
    }

    /* renamed from: N */
    public static LocalDateTime m56029N(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (!(temporalAccessor instanceof ZonedDateTime)) {
            if (temporalAccessor instanceof OffsetDateTime) {
                return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
            }
            try {
                return new LocalDateTime(LocalDate.m56001O(temporalAccessor), LocalTime.m56044N(temporalAccessor));
            } catch (DateTimeException e11) {
                throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
            }
        }
        return ((ZonedDateTime) temporalAccessor).f49413a;
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f49500g;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.parse(charSequence, new C16944d(1));
    }

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.f49395a = localDate;
        this.f49396b = localTime;
    }

    /* renamed from: T */
    public final LocalDateTime m56038T(LocalDate localDate, LocalTime localTime) {
        return (this.f49395a == localDate && this.f49396b == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField != null && temporalField.mo56224h(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        return chronoField.isDateBased() || chronoField.m56223M();
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (((ChronoField) temporalField).m56223M()) {
                LocalTime localTime = this.f49396b;
                localTime.getClass();
                return AbstractC17008p.m56237d(localTime, temporalField);
            }
            return this.f49395a.mo55987j(temporalField);
        }
        return temporalField.mo56225i(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).m56223M() ? this.f49396b.mo55986h(temporalField) : this.f49395a.mo55986h(temporalField);
        }
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).m56223M() ? this.f49396b.mo55983B(temporalField) : this.f49395a.mo55983B(temporalField);
        }
        return temporalField.mo56228w(this);
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: toLocalDate, reason: merged with bridge method [inline-methods] */
    public LocalDate mo56041e() {
        return this.f49395a;
    }

    public int getYear() {
        return this.f49395a.getYear();
    }

    public int getMonthValue() {
        return this.f49395a.getMonthValue();
    }

    public int getDayOfMonth() {
        return this.f49395a.getDayOfMonth();
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.f49396b;
    }

    public int getHour() {
        return this.f49396b.getHour();
    }

    public int getMinute() {
        return this.f49396b.getMinute();
    }

    public int getSecond() {
        return this.f49396b.getSecond();
    }

    public int getNano() {
        return this.f49396b.getNano();
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return m56038T(localDate, this.f49396b);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            if (((ChronoField) temporalField).m56223M()) {
                return m56038T(this.f49395a, this.f49396b.mo55996b(temporalField, j11));
            }
            return m56038T(this.f49395a.mo55996b(temporalField, j11), this.f49396b);
        }
        return (LocalDateTime) temporalField.mo56221B(this, j11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (LocalDateTime) interfaceC17009q.mo56229h(this, j11);
        }
        switch (AbstractC16946f.f49485a[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return m56037S(this.f49395a, 0L, 0L, 0L, j11);
            case 2:
                LocalDateTime localDateTimeM56038T = m56038T(this.f49395a.m56018Y(j11 / 86400000000L), this.f49396b);
                return localDateTimeM56038T.m56037S(localDateTimeM56038T.f49395a, 0L, 0L, 0L, (j11 % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeM56038T2 = m56038T(this.f49395a.m56018Y(j11 / 86400000), this.f49396b);
                return localDateTimeM56038T2.m56037S(localDateTimeM56038T2.f49395a, 0L, 0L, 0L, (j11 % 86400000) * 1000000);
            case 4:
                return m56036R(j11);
            case 5:
                return m56037S(this.f49395a, 0L, j11, 0L, 0L);
            case 6:
                return m56037S(this.f49395a, j11, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeM56038T3 = m56038T(this.f49395a.m56018Y(j11 / 256), this.f49396b);
                return localDateTimeM56038T3.m56037S(localDateTimeM56038T3.f49395a, (j11 % 256) * 12, 0L, 0L, 0L);
            default:
                return m56038T(this.f49395a.mo55997c(j11, interfaceC17009q), this.f49396b);
        }
    }

    /* renamed from: R */
    public final LocalDateTime m56036R(long j11) {
        return m56037S(this.f49395a, 0L, 0L, j11, 0L);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    /* renamed from: S */
    public final LocalDateTime m56037S(LocalDate localDate, long j11, long j12, long j13, long j14) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return m56038T(localDate, this.f49396b);
        }
        long j15 = 1;
        long jM56053V = this.f49396b.m56053V();
        long j16 = ((((j11 % 24) * 3600000000000L) + ((j12 % 1440) * 60000000000L) + ((j13 % 86400) * 1000000000) + (j14 % 86400000000000L)) * j15) + jM56053V;
        long jM55938U = AbstractC16906a.m55938U(j16, 86400000000000L) + (((j11 / 24) + (j12 / 1440) + (j13 / 86400) + (j14 / 86400000000000L)) * j15);
        long jM55937T = AbstractC16906a.m55937T(j16, 86400000000000L);
        return m56038T(localDate.m56018Y(jM55938U), jM55937T == jM56053V ? this.f49396b : LocalTime.ofNanoOfDay(jM55937T));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49650f) {
            return this.f49395a;
        }
        return AbstractC16906a.m55966w(this, temporalQuery);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.m56152a(this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return m56033M((LocalDateTime) chronoLocalDateTime);
        }
        return AbstractC16906a.m55952i(this, chronoLocalDateTime);
    }

    /* renamed from: M */
    public final int m56033M(LocalDateTime localDateTime) {
        int iM56011M = this.f49395a.m56011M(localDateTime.mo56041e());
        return iM56011M == 0 ? this.f49396b.compareTo(localDateTime.toLocalTime()) : iM56011M;
    }

    /* renamed from: O */
    public final boolean m56034O(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return m56033M((LocalDateTime) chronoLocalDateTime) < 0;
        }
        long epochDay = mo56041e().toEpochDay();
        long epochDay2 = chronoLocalDateTime.mo56041e().toEpochDay();
        return epochDay < epochDay2 || (epochDay == epochDay2 && toLocalTime().m56053V() < chronoLocalDateTime.toLocalTime().m56053V());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f49395a.equals(localDateTime.f49395a) && this.f49396b.equals(localDateTime.f49396b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f49395a.hashCode() ^ this.f49396b.hashCode();
    }

    public String toString() {
        return this.f49395a.toString() + "T" + this.f49396b.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
