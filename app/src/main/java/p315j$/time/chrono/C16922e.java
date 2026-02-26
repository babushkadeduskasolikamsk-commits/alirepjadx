package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.LocalDate;
import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* renamed from: j$.time.chrono.e */
/* loaded from: classes2.dex */
public final class C16922e implements ChronoLocalDateTime, InterfaceC17004l, InterfaceC17005m, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* renamed from: a */
    public final transient ChronoLocalDate f49435a;

    /* renamed from: b */
    public final transient LocalTime f49436b;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final /* synthetic */ Object mo55984D(TemporalQuery temporalQuery) {
        return AbstractC16906a.m55966w(this, temporalQuery);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p315j$.time.chrono.ChronoLocalDateTime
    public final /* synthetic */ int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        return AbstractC16906a.m55952i(this, chronoLocalDateTime);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return compareTo((ChronoLocalDateTime) chronoLocalDateTime);
    }

    /* renamed from: M */
    public static C16922e m56107M(InterfaceC16927j interfaceC16927j, InterfaceC17004l interfaceC17004l) {
        C16922e c16922e = (C16922e) interfaceC17004l;
        if (interfaceC16927j.equals(c16922e.f49435a.mo56020a())) {
            return c16922e;
        }
        throw new ClassCastException("Chronology mismatch, required: " + interfaceC16927j.getId() + ", actual: " + c16922e.f49435a.mo56020a().getId());
    }

    public C16922e(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(chronoLocalDate, "date");
        Objects.requireNonNull(localTime, "time");
        this.f49435a = chronoLocalDate;
        this.f49436b = localTime;
    }

    /* renamed from: P */
    public final C16922e m56110P(InterfaceC17004l interfaceC17004l, LocalTime localTime) {
        ChronoLocalDate chronoLocalDate = this.f49435a;
        return (chronoLocalDate == interfaceC17004l && this.f49436b == localTime) ? this : new C16922e(AbstractC16920c.m56106M(chronoLocalDate.mo56020a(), interfaceC17004l), localTime);
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: a */
    public final InterfaceC16927j mo56040a() {
        return this.f49435a.mo56020a();
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: e */
    public final ChronoLocalDate mo56041e() {
        return this.f49435a;
    }

    public final int hashCode() {
        return this.f49435a.hashCode() ^ this.f49436b.hashCode();
    }

    public final String toString() {
        return this.f49435a.toString() + "T" + this.f49436b.toString();
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return m56107M(this.f49435a.mo56020a(), AbstractC17008p.m56235b(this, j11, enumC16993a));
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    public final LocalTime toLocalTime() {
        return this.f49436b;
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
            if (!((ChronoField) temporalField).m56223M()) {
                return this.f49435a.mo55987j(temporalField);
            }
            LocalTime localTime = this.f49436b;
            localTime.getClass();
            return AbstractC17008p.m56237d(localTime, temporalField);
        }
        return temporalField.mo56225i(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).m56223M() ? this.f49436b.mo55986h(temporalField) : this.f49435a.mo55986h(temporalField);
        }
        return mo55987j(temporalField).m56241a(temporalField, mo55983B(temporalField));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).m56223M() ? this.f49436b.mo55983B(temporalField) : this.f49435a.mo55983B(temporalField);
        }
        return temporalField.mo56228w(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return m56110P(localDate, this.f49436b);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final C16922e mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            if (((ChronoField) temporalField).m56223M()) {
                return m56110P(this.f49435a, this.f49436b.mo55996b(temporalField, j11));
            }
            return m56110P(this.f49435a.mo55996b(temporalField, j11), this.f49436b);
        }
        return m56107M(this.f49435a.mo56020a(), temporalField.mo56221B(this, j11));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C16922e mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return m56107M(this.f49435a.mo56020a(), interfaceC17009q.mo56229h(this, j11));
        }
        switch (AbstractC16921d.f49434a[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return m56109O(this.f49435a, 0L, 0L, 0L, j11);
            case 2:
                C16922e c16922eM56110P = m56110P(this.f49435a.mo55997c(j11 / 86400000000L, (InterfaceC17009q) EnumC16993a.DAYS), this.f49436b);
                return c16922eM56110P.m56109O(c16922eM56110P.f49435a, 0L, 0L, 0L, (j11 % 86400000000L) * 1000);
            case 3:
                C16922e c16922eM56110P2 = m56110P(this.f49435a.mo55997c(j11 / 86400000, (InterfaceC17009q) EnumC16993a.DAYS), this.f49436b);
                return c16922eM56110P2.m56109O(c16922eM56110P2.f49435a, 0L, 0L, 0L, (j11 % 86400000) * 1000000);
            case 4:
                return m56109O(this.f49435a, 0L, 0L, j11, 0L);
            case 5:
                return m56109O(this.f49435a, 0L, j11, 0L, 0L);
            case 6:
                return m56109O(this.f49435a, j11, 0L, 0L, 0L);
            case 7:
                C16922e c16922eM56110P3 = m56110P(this.f49435a.mo55997c(j11 / 256, (InterfaceC17009q) EnumC16993a.DAYS), this.f49436b);
                return c16922eM56110P3.m56109O(c16922eM56110P3.f49435a, (j11 % 256) * 12, 0L, 0L, 0L);
            default:
                return m56110P(this.f49435a.mo55997c(j11, interfaceC17009q), this.f49436b);
        }
    }

    /* renamed from: O */
    public final C16922e m56109O(ChronoLocalDate chronoLocalDate, long j11, long j12, long j13, long j14) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return m56110P(chronoLocalDate, this.f49436b);
        }
        long j15 = j11 / 24;
        long j16 = ((j11 % 24) * 3600000000000L) + ((j12 % 1440) * 60000000000L) + ((j13 % 86400) * 1000000000) + (j14 % 86400000000000L);
        long jM56053V = this.f49436b.m56053V();
        long j17 = j16 + jM56053V;
        long jM55938U = AbstractC16906a.m55938U(j17, 86400000000000L) + j15 + (j12 / 1440) + (j13 / 86400) + (j14 / 86400000000000L);
        long jM55937T = AbstractC16906a.m55937T(j17, 86400000000000L);
        return m56110P(chronoLocalDate.mo55997c(jM55938U, (InterfaceC17009q) EnumC16993a.DAYS), jM55937T == jM56053V ? this.f49436b : LocalTime.ofNanoOfDay(jM55937T));
    }

    @Override // p315j$.time.chrono.ChronoLocalDateTime
    /* renamed from: x */
    public final ChronoZonedDateTime mo56042x(ZoneId zoneId) {
        return C16926i.m56112M(zoneId, null, this);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.EPOCH_DAY, mo56041e().toEpochDay()).mo55996b(ChronoField.NANO_OF_DAY, toLocalTime().m56053V());
    }

    private Object writeReplace() {
        return new C16912B((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && AbstractC16906a.m55952i(this, (ChronoLocalDateTime) obj) == 0;
    }
}
