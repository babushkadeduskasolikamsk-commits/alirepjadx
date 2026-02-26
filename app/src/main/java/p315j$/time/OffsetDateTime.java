package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class OffsetDateTime implements InterfaceC17004l, InterfaceC17005m, Comparable<OffsetDateTime>, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f49403c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* renamed from: a */
    public final LocalDateTime f49404a;

    /* renamed from: b */
    public final ZoneOffset f49405b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iCompare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.f49405b.equals(offsetDateTime2.f49405b)) {
            iCompare = toLocalDateTime().compareTo((ChronoLocalDateTime<?>) offsetDateTime2.toLocalDateTime());
        } else {
            LocalDateTime localDateTime = this.f49404a;
            ZoneOffset zoneOffset = this.f49405b;
            localDateTime.getClass();
            long jM55969z = AbstractC16906a.m55969z(localDateTime, zoneOffset);
            LocalDateTime localDateTime2 = offsetDateTime2.f49404a;
            ZoneOffset zoneOffset2 = offsetDateTime2.f49405b;
            localDateTime2.getClass();
            iCompare = Long.compare(jM55969z, AbstractC16906a.m55969z(localDateTime2, zoneOffset2));
            if (iCompare == 0) {
                iCompare = this.f49404a.toLocalTime().getNano() - offsetDateTime2.f49404a.toLocalTime().getNano();
            }
        }
        return iCompare == 0 ? toLocalDateTime().compareTo((ChronoLocalDateTime<?>) offsetDateTime2.toLocalDateTime()) : iCompare;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.MIN;
        ZoneOffset zoneOffset = ZoneOffset.f49410g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.MAX;
        ZoneOffset zoneOffset2 = ZoneOffset.f49409f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    /* renamed from: M */
    public static OffsetDateTime m56057M(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetM56259d = zoneId.getRules().m56259d(instant);
        return new OffsetDateTime(LocalDateTime.m56030P(instant.getEpochSecond(), instant.getNano(), zoneOffsetM56259d), zoneOffsetM56259d);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        this.f49404a = (LocalDateTime) Objects.requireNonNull(localDateTime, "dateTime");
        this.f49405b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    /* renamed from: O */
    public final OffsetDateTime m56059O(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f49404a == localDateTime && this.f49405b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return true;
        }
        return temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField != ChronoField.INSTANT_SECONDS && temporalField != ChronoField.OFFSET_SECONDS) {
                return this.f49404a.mo55987j(temporalField);
            }
            return ((ChronoField) temporalField).f49626b;
        }
        return temporalField.mo56225i(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            int i11 = AbstractC16984l.f49602a[((ChronoField) temporalField).ordinal()];
            if (i11 == 1) {
                throw new C17010r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 == 2) {
                return this.f49405b.getTotalSeconds();
            }
            return this.f49404a.mo55986h(temporalField);
        }
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        int i11 = AbstractC16984l.f49602a[((ChronoField) temporalField).ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? this.f49404a.mo55983B(temporalField) : this.f49405b.getTotalSeconds();
        }
        LocalDateTime localDateTime = this.f49404a;
        ZoneOffset zoneOffset = this.f49405b;
        localDateTime.getClass();
        return AbstractC16906a.m55969z(localDateTime, zoneOffset);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f49404a;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        LocalDateTime localDateTime = this.f49404a;
        return m56059O(localDateTime.m56038T(localDate, localDateTime.f49396b), this.f49405b);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public final InterfaceC17004l mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            int i11 = AbstractC16984l.f49602a[chronoField.ordinal()];
            if (i11 == 1) {
                return m56057M(Instant.ofEpochSecond(j11, this.f49404a.getNano()), this.f49405b);
            }
            if (i11 == 2) {
                return m56059O(this.f49404a, ZoneOffset.ofTotalSeconds(chronoField.f49626b.m56241a(chronoField, j11)));
            }
            return m56059O(this.f49404a.mo55996b(temporalField, j11), this.f49405b);
        }
        return (OffsetDateTime) temporalField.mo56221B(this, j11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (interfaceC17009q instanceof EnumC16993a) {
            return m56059O(this.f49404a.mo55997c(j11, interfaceC17009q), this.f49405b);
        }
        return (OffsetDateTime) interfaceC17009q.mo56229h(this, j11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49648d || temporalQuery == AbstractC17008p.f49649e) {
            return this.f49405b;
        }
        if (temporalQuery == AbstractC17008p.f49645a) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49650f) {
            return this.f49404a.mo56041e();
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return this.f49404a.toLocalTime();
        }
        if (temporalQuery == AbstractC17008p.f49646b) {
            return C16934q.f49465c;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.EPOCH_DAY, this.f49404a.mo56041e().toEpochDay()).mo55996b(ChronoField.NANO_OF_DAY, this.f49404a.toLocalTime().m56053V()).mo55996b(ChronoField.OFFSET_SECONDS, this.f49405b.getTotalSeconds());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f49404a.equals(offsetDateTime.f49404a) && this.f49405b.equals(offsetDateTime.f49405b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f49404a.hashCode() ^ this.f49405b.hashCode();
    }

    public final String toString() {
        return this.f49404a.toString() + this.f49405b.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
