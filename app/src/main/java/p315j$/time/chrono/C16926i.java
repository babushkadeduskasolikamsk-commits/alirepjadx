package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.Duration;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.LocalDateTime;
import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.ZoneOffset;
import p315j$.time.temporal.AbstractC17008p;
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

/* renamed from: j$.time.chrono.i */
/* loaded from: classes2.dex */
public final class C16926i implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* renamed from: a */
    public final transient C16922e f49444a;

    /* renamed from: b */
    public final transient ZoneOffset f49445b;

    /* renamed from: c */
    public final transient ZoneId f49446c;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final /* synthetic */ Object mo55984D(TemporalQuery temporalQuery) {
        return AbstractC16906a.m55967x(this, temporalQuery);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: L */
    public final /* synthetic */ long mo56072L() {
        return AbstractC16906a.m55918A(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC16906a.m55957n(this, temporalField);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoZonedDateTime<?> chronoZonedDateTime) {
        return AbstractC16906a.m55953j(this, chronoZonedDateTime);
    }

    /* renamed from: M */
    public static C16926i m56112M(ZoneId zoneId, ZoneOffset zoneOffset, C16922e c16922e) {
        Objects.requireNonNull(c16922e, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new C16926i(zoneId, (ZoneOffset) zoneId, c16922e);
        }
        ZoneRules rules = zoneId.getRules();
        LocalDateTime localDateTimeM56029N = LocalDateTime.m56029N(c16922e);
        List listM56261f = rules.m56261f(localDateTimeM56029N);
        if (listM56261f.size() == 1) {
            zoneOffset = (ZoneOffset) listM56261f.get(0);
        } else if (listM56261f.size() != 0) {
            if (zoneOffset == null || !listM56261f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listM56261f.get(0);
            }
            c16922e = c16922e;
        } else {
            Object objM56260e = rules.m56260e(localDateTimeM56029N);
            C17016b c17016b = objM56260e instanceof C17016b ? (C17016b) objM56260e : null;
            c16922e = c16922e.m56109O(c16922e.f49435a, 0L, 0L, Duration.m55989i(c17016b.f49692d.getTotalSeconds() - c17016b.f49691c.getTotalSeconds(), 0).getSeconds(), 0L);
            zoneOffset = c17016b.f49692d;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new C16926i(zoneId, zoneOffset, c16922e);
    }

    /* renamed from: N */
    public static C16926i m56113N(InterfaceC16927j interfaceC16927j, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetM56259d = zoneId.getRules().m56259d(instant);
        Objects.requireNonNull(zoneOffsetM56259d, "offset");
        return new C16926i(zoneId, zoneOffsetM56259d, (C16922e) interfaceC16927j.mo56105z(LocalDateTime.m56030P(instant.getEpochSecond(), instant.getNano(), zoneOffsetM56259d)));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField != ChronoField.INSTANT_SECONDS && temporalField != ChronoField.OFFSET_SECONDS) {
                return ((C16922e) mo56077n()).mo55987j(temporalField);
            }
            return ((ChronoField) temporalField).f49626b;
        }
        return temporalField.mo56225i(this);
    }

    /* renamed from: m */
    public static C16926i m56114m(InterfaceC16927j interfaceC16927j, InterfaceC17004l interfaceC17004l) {
        C16926i c16926i = (C16926i) interfaceC17004l;
        if (interfaceC16927j.equals(c16926i.mo56074a())) {
            return c16926i;
        }
        throw new ClassCastException("Chronology mismatch, required: " + interfaceC16927j.getId() + ", actual: " + c16926i.mo56074a().getId());
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            int i11 = AbstractC16924g.f49442a[((ChronoField) temporalField).ordinal()];
            if (i11 == 1) {
                return mo56072L();
            }
            if (i11 == 2) {
                return mo56076f().getTotalSeconds();
            }
            return ((C16922e) mo56077n()).mo55983B(temporalField);
        }
        return temporalField.mo56228w(this);
    }

    public C16926i(ZoneId zoneId, ZoneOffset zoneOffset, C16922e c16922e) {
        this.f49444a = (C16922e) Objects.requireNonNull(c16922e, "dateTime");
        this.f49445b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
        this.f49446c = (ZoneId) Objects.requireNonNull(zoneId, "zone");
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: f */
    public final ZoneOffset mo56076f() {
        return this.f49445b;
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: e */
    public final ChronoLocalDate mo56075e() {
        return ((C16922e) mo56077n()).mo56041e();
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    public final LocalTime toLocalTime() {
        return ((C16922e) mo56077n()).toLocalTime();
    }

    public final int hashCode() {
        return (this.f49444a.hashCode() ^ this.f49445b.hashCode()) ^ Integer.rotateLeft(this.f49446c.hashCode(), 3);
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: n */
    public final ChronoLocalDateTime mo56077n() {
        return this.f49444a;
    }

    public final String toString() {
        String str = this.f49444a.toString() + this.f49445b.toString();
        ZoneOffset zoneOffset = this.f49445b;
        ZoneId zoneId = this.f49446c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: A */
    public final ZoneId mo56071A() {
        return this.f49446c;
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: a */
    public final InterfaceC16927j mo56074a() {
        return mo56075e().mo56020a();
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    /* renamed from: u */
    public final ChronoZonedDateTime mo56078u(ZoneId zoneId) {
        return m56112M(zoneId, this.f49445b, this.f49444a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return true;
        }
        return temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public final InterfaceC17004l mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return m56114m(mo56074a(), temporalField.mo56221B(this, j11));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i11 = AbstractC16925h.f49443a[chronoField.ordinal()];
        if (i11 == 1) {
            return mo55997c(j11 - AbstractC16906a.m55918A(this), EnumC16993a.SECONDS);
        }
        if (i11 != 2) {
            return m56112M(this.f49446c, this.f49445b, this.f49444a.mo55996b(temporalField, j11));
        }
        ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(chronoField.f49626b.m56241a(chronoField, j11));
        C16922e c16922e = this.f49444a;
        c16922e.getClass();
        return m56113N(mo56074a(), Instant.ofEpochSecond(AbstractC16906a.m55969z(c16922e, zoneOffsetOfTotalSeconds), c16922e.f49436b.getNano()), this.f49446c);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public final C16926i mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (interfaceC17009q instanceof EnumC16993a) {
            return m56114m(mo56074a(), this.f49444a.mo55997c(j11, interfaceC17009q).mo55988m(this));
        }
        return m56114m(mo56074a(), interfaceC17009q.mo56229h(this, j11));
    }

    private Object writeReplace() {
        return new C16912B((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && AbstractC16906a.m55953j(this, (ChronoZonedDateTime) obj) == 0;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return m56114m(mo56074a(), localDate.mo55988m(this));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return m56114m(mo56074a(), AbstractC17008p.m56235b(this, j11, enumC16993a));
    }

    @Override // p315j$.time.chrono.ChronoZonedDateTime
    public final Instant toInstant() {
        return Instant.ofEpochSecond(mo56072L(), toLocalTime().getNano());
    }
}
