package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.DurationKt;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.format.DateTimeFormatter;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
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
public final class Instant implements InterfaceC17004l, InterfaceC17005m, Comparable<Instant>, Serializable {
    private static final long serialVersionUID = -665713676816604388L;

    /* renamed from: a */
    public final long f49390a;

    /* renamed from: b */
    public final int f49391b;
    public static final Instant EPOCH = new Instant(0, 0);
    public static final Instant MIN = ofEpochSecond(-31557014167219200L, 0);
    public static final Instant MAX = ofEpochSecond(31556889864403199L, 999999999);

    public static Instant now() {
        return Clock.systemUTC().instant();
    }

    public static Instant ofEpochSecond(long j11, long j12) {
        return m55992M(AbstractC16906a.m55933P(j11, AbstractC16906a.m55938U(j12, 1000000000L)), (int) AbstractC16906a.m55937T(j12, 1000000000L));
    }

    public static Instant ofEpochMilli(long j11) {
        long j12 = 1000;
        return m55992M(AbstractC16906a.m55938U(j11, j12), ((int) AbstractC16906a.m55937T(j11, j12)) * DurationKt.NANOS_IN_MILLIS);
    }

    /* renamed from: N */
    public static Instant m55993N(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return ofEpochSecond(temporalAccessor.mo55983B(ChronoField.INSTANT_SECONDS), temporalAccessor.mo55986h(ChronoField.NANO_OF_SECOND));
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e11);
        }
    }

    /* renamed from: M */
    public static Instant m55992M(long j11, int i11) {
        if ((i11 | j11) == 0) {
            return EPOCH;
        }
        if (j11 < -31557014167219200L || j11 > 31556889864403199L) {
            throw new DateTimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j11, i11);
    }

    public Instant(long j11, int i11) {
        this.f49390a = j11;
        this.f49391b = i11;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.NANO_OF_SECOND || temporalField == ChronoField.MICRO_OF_SECOND || temporalField == ChronoField.MILLI_OF_SECOND : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return AbstractC17008p.m56237d(this, temporalField).m56241a(temporalField, temporalField.mo56228w(this));
        }
        int i11 = AbstractC16910c.f49418a[((ChronoField) temporalField).ordinal()];
        if (i11 == 1) {
            return this.f49391b;
        }
        if (i11 == 2) {
            return this.f49391b / 1000;
        }
        if (i11 == 3) {
            return this.f49391b / DurationKt.NANOS_IN_MILLIS;
        }
        if (i11 == 4) {
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            chronoField.f49626b.m56241a(chronoField, this.f49390a);
        }
        throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        int i11;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        int i12 = AbstractC16910c.f49418a[((ChronoField) temporalField).ordinal()];
        if (i12 == 1) {
            i11 = this.f49391b;
        } else if (i12 == 2) {
            i11 = this.f49391b / 1000;
        } else {
            if (i12 != 3) {
                if (i12 == 4) {
                    return this.f49390a;
                }
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
            }
            i11 = this.f49391b / DurationKt.NANOS_IN_MILLIS;
        }
        return i11;
    }

    public long getEpochSecond() {
        return this.f49390a;
    }

    public int getNano() {
        return this.f49391b;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public final InterfaceC17004l mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (Instant) temporalField.mo56221B(this, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.m56222D(j11);
        int i11 = AbstractC16910c.f49418a[chronoField.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                int i12 = ((int) j11) * 1000;
                if (i12 != this.f49391b) {
                    return m55992M(this.f49390a, i12);
                }
            } else if (i11 == 3) {
                int i13 = ((int) j11) * DurationKt.NANOS_IN_MILLIS;
                if (i13 != this.f49391b) {
                    return m55992M(this.f49390a, i13);
                }
            } else {
                if (i11 != 4) {
                    throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
                }
                if (j11 != this.f49390a) {
                    return m55992M(j11, this.f49391b);
                }
            }
        } else if (j11 != this.f49391b) {
            return m55992M(this.f49390a, (int) j11);
        }
        return this;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final Instant mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (Instant) interfaceC17009q.mo56229h(this, j11);
        }
        switch (AbstractC16910c.f49419b[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return plusNanos(j11);
            case 2:
                return m55994O(j11 / 1000000, (j11 % 1000000) * 1000);
            case 3:
                return m55994O(j11 / 1000, (j11 % 1000) * 1000000);
            case 4:
                return plusSeconds(j11);
            case 5:
                return plusSeconds(AbstractC16906a.m55939V(j11, 60));
            case 6:
                return plusSeconds(AbstractC16906a.m55939V(j11, 3600));
            case 7:
                return plusSeconds(AbstractC16906a.m55939V(j11, 43200));
            case 8:
                return plusSeconds(AbstractC16906a.m55939V(j11, 86400));
            default:
                throw new C17010r("Unsupported unit: " + interfaceC17009q);
        }
    }

    public Instant plusSeconds(long j11) {
        return m55994O(j11, 0L);
    }

    public Instant plusNanos(long j11) {
        return m55994O(0L, j11);
    }

    /* renamed from: O */
    public final Instant m55994O(long j11, long j12) {
        if ((j11 | j12) == 0) {
            return this;
        }
        return ofEpochSecond(AbstractC16906a.m55933P(AbstractC16906a.m55933P(this.f49390a, j11), j12 / 1000000000), this.f49391b + (j12 % 1000000000));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        if (temporalQuery == AbstractC17008p.f49646b || temporalQuery == AbstractC17008p.f49645a || temporalQuery == AbstractC17008p.f49649e || temporalQuery == AbstractC17008p.f49648d || temporalQuery == AbstractC17008p.f49650f || temporalQuery == AbstractC17008p.f49651g) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.INSTANT_SECONDS, this.f49390a).mo55996b(ChronoField.NANO_OF_SECOND, this.f49391b);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.m56057M(this, zoneOffset);
    }

    public long toEpochMilli() {
        long j11 = this.f49390a;
        return (j11 >= 0 || this.f49391b <= 0) ? AbstractC16906a.m55933P(AbstractC16906a.m55939V(j11, 1000), this.f49391b / DurationKt.NANOS_IN_MILLIS) : AbstractC16906a.m55933P(AbstractC16906a.m55939V(j11 + 1, 1000), (this.f49391b / DurationKt.NANOS_IN_MILLIS) - 1000);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int iCompare = Long.compare(this.f49390a, instant.f49390a);
        return iCompare != 0 ? iCompare : this.f49391b - instant.f49391b;
    }

    public boolean isAfter(Instant instant) {
        return compareTo(instant) > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f49390a == instant.f49390a && this.f49391b == instant.f49391b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j11 = this.f49390a;
        return (this.f49391b * 51) + ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return DateTimeFormatter.f49501h.m56152a(this);
    }

    private Object writeReplace() {
        return new C16987o((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (Instant) AbstractC16906a.m55944a(localDate, this);
    }
}
