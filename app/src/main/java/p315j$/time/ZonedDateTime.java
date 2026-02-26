package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.ChronoLocalDateTime;
import p315j$.time.chrono.ChronoZonedDateTime;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.time.zone.C17016b;
import p315j$.time.zone.ZoneRules;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class ZonedDateTime implements InterfaceC17004l, ChronoZonedDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* renamed from: a */
    public final LocalDateTime f49413a;

    /* renamed from: b */
    public final ZoneOffset f49414b;

    /* renamed from: c */
    public final ZoneId f49415c;

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: L */
    public final /* synthetic */ long mo56072L() {
        return AbstractC16906a.m55918A(this);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoZonedDateTime<?> chronoZonedDateTime) {
        return AbstractC16906a.m55953j(this, chronoZonedDateTime);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: a */
    public final InterfaceC16927j mo56074a() {
        return ((LocalDate) mo56075e()).mo56020a();
    }

    /* renamed from: M */
    public static ZonedDateTime m56069M(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        List listM56261f = rules.m56261f(localDateTime);
        if (listM56261f.size() == 1) {
            zoneOffset = (ZoneOffset) listM56261f.get(0);
        } else if (listM56261f.size() != 0) {
            if (zoneOffset == null || !listM56261f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) Objects.requireNonNull((ZoneOffset) listM56261f.get(0), "offset");
            }
        } else {
            Object objM56260e = rules.m56260e(localDateTime);
            C17016b c17016b = objM56260e instanceof C17016b ? (C17016b) objM56260e : null;
            localDateTime = localDateTime.m56036R(Duration.m55989i(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds(), 0).getSeconds());
            zoneOffset = c17016b.f49692d;
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    /* renamed from: m */
    public static ZonedDateTime m56070m(long j11, int i11, ZoneId zoneId) {
        ZoneOffset zoneOffsetM56259d = zoneId.getRules().m56259d(Instant.ofEpochSecond(j11, i11));
        return new ZonedDateTime(LocalDateTime.m56030P(j11, i11, zoneOffsetM56259d), zoneId, zoneOffsetM56259d);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    public final Instant toInstant() {
        return Instant.ofEpochSecond(mo56072L(), toLocalTime().getNano());
    }

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f49413a = localDateTime;
        this.f49414b = zoneOffset;
        this.f49415c = zoneId;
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
            if (temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.OFFSET_SECONDS) {
                return ((ChronoField) temporalField).f49626b;
            }
            return this.f49413a.mo55987j(temporalField);
        }
        return temporalField.mo56225i(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            int i11 = AbstractC17014u.f49673a[((ChronoField) temporalField).ordinal()];
            if (i11 == 1) {
                throw new C17010r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i11 == 2) {
                return this.f49414b.getTotalSeconds();
            }
            return this.f49413a.mo55986h(temporalField);
        }
        return AbstractC16906a.m55957n(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        int i11 = AbstractC17014u.f49673a[((ChronoField) temporalField).ordinal()];
        return i11 != 1 ? i11 != 2 ? this.f49413a.mo55983B(temporalField) : this.f49414b.getTotalSeconds() : AbstractC16906a.m55918A(this);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: f */
    public final ZoneOffset mo56076f() {
        return this.f49414b;
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: A */
    public final ZoneId mo56071A() {
        return this.f49415c;
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: u */
    public final ChronoZonedDateTime mo56078u(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f49415c.equals(zoneId) ? this : m56069M(this.f49413a, zoneId, this.f49414b);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: n */
    public final ChronoLocalDateTime mo56077n() {
        return this.f49413a;
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: e */
    public final ChronoLocalDate mo56075e() {
        return this.f49413a.mo56041e();
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    public final LocalTime toLocalTime() {
        return this.f49413a.toLocalTime();
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return m56069M(LocalDateTime.m56032of(localDate, this.f49413a.toLocalTime()), this.f49415c, this.f49414b);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public final InterfaceC17004l mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            int i11 = AbstractC17014u.f49673a[chronoField.ordinal()];
            if (i11 == 1) {
                return m56070m(j11, this.f49413a.getNano(), this.f49415c);
            }
            if (i11 != 2) {
                return m56069M(this.f49413a.mo55996b(temporalField, j11), this.f49415c, this.f49414b);
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(chronoField.f49626b.m56241a(chronoField, j11));
            return (zoneOffsetOfTotalSeconds.equals(this.f49414b) || !this.f49415c.getRules().m56261f(this.f49413a).contains(zoneOffsetOfTotalSeconds)) ? this : new ZonedDateTime(this.f49413a, this.f49415c, zoneOffsetOfTotalSeconds);
        }
        return (ZonedDateTime) temporalField.mo56221B(this, j11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (ZonedDateTime) interfaceC17009q.mo56229h(this, j11);
        }
        EnumC16993a enumC16993a = (EnumC16993a) interfaceC17009q;
        if (enumC16993a.compareTo(EnumC16993a.DAYS) >= 0 && enumC16993a != EnumC16993a.FOREVER) {
            return m56069M(this.f49413a.mo55997c(j11, interfaceC17009q), this.f49415c, this.f49414b);
        }
        LocalDateTime localDateTimeMo55997c = this.f49413a.mo55997c(j11, interfaceC17009q);
        ZoneOffset zoneOffset = this.f49414b;
        ZoneId zoneId = this.f49415c;
        Objects.requireNonNull(localDateTimeMo55997c, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId.getRules().m56261f(localDateTimeMo55997c).contains(zoneOffset)) {
            return new ZonedDateTime(localDateTimeMo55997c, zoneId, zoneOffset);
        }
        localDateTimeMo55997c.getClass();
        return m56070m(AbstractC16906a.m55969z(localDateTimeMo55997c, zoneOffset), localDateTimeMo55997c.getNano(), zoneId);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49650f) {
            return this.f49413a.mo56041e();
        }
        return AbstractC16906a.m55967x(this, temporalQuery);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f49413a.equals(zonedDateTime.f49413a) && this.f49414b.equals(zonedDateTime.f49414b) && this.f49415c.equals(zonedDateTime.f49415c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f49413a.hashCode() ^ this.f49414b.hashCode()) ^ Integer.rotateLeft(this.f49415c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.f49413a.toString() + this.f49414b.toString();
        ZoneOffset zoneOffset = this.f49414b;
        ZoneId zoneId = this.f49415c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    private Object writeReplace() {
        return new C16987o((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
