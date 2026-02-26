package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.format.DateTimeFormatterBuilder;
import p315j$.time.format.EnumC16950D;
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

/* renamed from: j$.time.q */
/* loaded from: classes2.dex */
public final class C16989q implements InterfaceC17004l, InterfaceC17005m, Comparable, Serializable {

    /* renamed from: b */
    public static final /* synthetic */ int f49614b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* renamed from: a */
    public final int f49615a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f49615a - ((C16989q) obj).f49615a;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m56165l(ChronoField.YEAR, 4, 10, EnumC16950D.EXCEEDS_PAD);
        dateTimeFormatterBuilder.toFormatter();
    }

    /* renamed from: M */
    public static C16989q m56210M(int i11) {
        ChronoField.YEAR.m56222D(i11);
        return new C16989q(i11);
    }

    public C16989q(int i11) {
        this.f49615a = i11;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.YEAR || temporalField == ChronoField.YEAR_OF_ERA || temporalField == ChronoField.ERA : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField == ChronoField.YEAR_OF_ERA) {
            return C17011s.m56239f(1L, this.f49615a <= 0 ? 1000000000L : 999999999L);
        }
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final int mo55986h(TemporalField temporalField) {
        return mo55987j(temporalField).m56241a(temporalField, mo55983B(temporalField));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        int i11 = AbstractC16988p.f49612a[((ChronoField) temporalField).ordinal()];
        if (i11 == 1) {
            int i12 = this.f49615a;
            if (i12 < 1) {
                i12 = 1 - i12;
            }
            return i12;
        }
        if (i11 == 2) {
            return this.f49615a;
        }
        if (i11 == 3) {
            return this.f49615a < 1 ? 0 : 1;
        }
        throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final C16989q mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (C16989q) temporalField.mo56221B(this, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.m56222D(j11);
        int i11 = AbstractC16988p.f49612a[chronoField.ordinal()];
        if (i11 == 1) {
            if (this.f49615a < 1) {
                j11 = 1 - j11;
            }
            return m56210M((int) j11);
        }
        if (i11 == 2) {
            return m56210M((int) j11);
        }
        if (i11 == 3) {
            return mo55983B(ChronoField.ERA) == j11 ? this : m56210M(1 - this.f49615a);
        }
        throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C16989q mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (C16989q) interfaceC17009q.mo56229h(this, j11);
        }
        int i11 = AbstractC16988p.f49613b[((EnumC16993a) interfaceC17009q).ordinal()];
        if (i11 == 1) {
            return m56212O(j11);
        }
        if (i11 == 2) {
            return m56212O(AbstractC16906a.m55939V(j11, 10));
        }
        if (i11 == 3) {
            return m56212O(AbstractC16906a.m55939V(j11, 100));
        }
        if (i11 == 4) {
            return m56212O(AbstractC16906a.m55939V(j11, 1000));
        }
        if (i11 == 5) {
            ChronoField chronoField = ChronoField.ERA;
            return mo55996b(chronoField, AbstractC16906a.m55933P(mo55983B(chronoField), j11));
        }
        throw new C17010r("Unsupported unit: " + interfaceC17009q);
    }

    /* renamed from: O */
    public final C16989q m56212O(long j11) {
        if (j11 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return m56210M(chronoField.f49626b.m56241a(chronoField, this.f49615a + j11));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return j11 == Long.MIN_VALUE ? mo55997c(LongCompanionObject.MAX_VALUE, enumC16993a).mo55997c(1L, enumC16993a) : mo55997c(-j11, enumC16993a);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49646b) {
            return C16934q.f49465c;
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return EnumC16993a.YEARS;
        }
        return AbstractC17008p.m56236c(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        if (!AbstractC16906a.m55931N(interfaceC17004l).equals(C16934q.f49465c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        return interfaceC17004l.mo55996b(ChronoField.YEAR, this.f49615a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C16989q) && this.f49615a == ((C16989q) obj).f49615a;
    }

    public final int hashCode() {
        return this.f49615a;
    }

    public final String toString() {
        return Integer.toString(this.f49615a);
    }

    private Object writeReplace() {
        return new C16987o((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16989q) AbstractC16906a.m55944a(localDate, this);
    }
}
