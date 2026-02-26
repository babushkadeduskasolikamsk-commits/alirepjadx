package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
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

/* renamed from: j$.time.m */
/* loaded from: classes2.dex */
public final class C16985m implements InterfaceC17004l, InterfaceC17005m, Comparable, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f49603c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* renamed from: a */
    public final LocalTime f49604a;

    /* renamed from: b */
    public final ZoneOffset f49605b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C16985m c16985m = (C16985m) obj;
        if (this.f49605b.equals(c16985m.f49605b)) {
            return this.f49604a.compareTo(c16985m.f49604a);
        }
        int iCompare = Long.compare(this.f49604a.m56053V() - (this.f49605b.getTotalSeconds() * 1000000000), c16985m.f49604a.m56053V() - (c16985m.f49605b.getTotalSeconds() * 1000000000));
        return iCompare == 0 ? this.f49604a.compareTo(c16985m.f49604a) : iCompare;
    }

    static {
        LocalTime localTime = LocalTime.MIN;
        ZoneOffset zoneOffset = ZoneOffset.f49410g;
        localTime.getClass();
        new C16985m(localTime, zoneOffset);
        LocalTime localTime2 = LocalTime.MAX;
        ZoneOffset zoneOffset2 = ZoneOffset.f49409f;
        localTime2.getClass();
        new C16985m(localTime2, zoneOffset2);
    }

    public C16985m(LocalTime localTime, ZoneOffset zoneOffset) {
        this.f49604a = (LocalTime) Objects.requireNonNull(localTime, "time");
        this.f49605b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    /* renamed from: N */
    public final C16985m m56207N(LocalTime localTime, ZoneOffset zoneOffset) {
        return (this.f49604a == localTime && this.f49605b.equals(zoneOffset)) ? this : new C16985m(localTime, zoneOffset);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? ((ChronoField) temporalField).m56223M() || temporalField == ChronoField.OFFSET_SECONDS : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField != ChronoField.OFFSET_SECONDS) {
                LocalTime localTime = this.f49604a;
                localTime.getClass();
                return AbstractC17008p.m56237d(localTime, temporalField);
            }
            return ((ChronoField) temporalField).f49626b;
        }
        return temporalField.mo56225i(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            if (temporalField == ChronoField.OFFSET_SECONDS) {
                return this.f49605b.getTotalSeconds();
            }
            return this.f49604a.mo55983B(temporalField);
        }
        return temporalField.mo56228w(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public final InterfaceC17004l mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            if (temporalField == ChronoField.OFFSET_SECONDS) {
                ChronoField chronoField = (ChronoField) temporalField;
                return m56207N(this.f49604a, ZoneOffset.ofTotalSeconds(chronoField.f49626b.m56241a(chronoField, j11)));
            }
            return m56207N(this.f49604a.mo55996b(temporalField, j11), this.f49605b);
        }
        return (C16985m) temporalField.mo56221B(this, j11);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final C16985m mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (interfaceC17009q instanceof EnumC16993a) {
            return m56207N(this.f49604a.mo55997c(j11, interfaceC17009q), this.f49605b);
        }
        return (C16985m) interfaceC17009q.mo56229h(this, j11);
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
            return this.f49605b;
        }
        if (((temporalQuery == AbstractC17008p.f49645a) || (temporalQuery == AbstractC17008p.f49646b)) || temporalQuery == AbstractC17008p.f49650f) {
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return this.f49604a;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.NANOS;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.NANO_OF_DAY, this.f49604a.m56053V()).mo55996b(ChronoField.OFFSET_SECONDS, this.f49605b.getTotalSeconds());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16985m) {
            C16985m c16985m = (C16985m) obj;
            if (this.f49604a.equals(c16985m.f49604a) && this.f49605b.equals(c16985m.f49605b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f49604a.hashCode() ^ this.f49605b.hashCode();
    }

    public final String toString() {
        return this.f49604a.toString() + this.f49605b.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16985m) AbstractC16906a.m55944a(localDate, this);
    }
}
