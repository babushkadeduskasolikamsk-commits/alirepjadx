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

/* renamed from: j$.time.s */
/* loaded from: classes2.dex */
public final class C16991s implements InterfaceC17004l, InterfaceC17005m, Comparable, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f49618c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    /* renamed from: a */
    public final int f49619a;

    /* renamed from: b */
    public final int f49620b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C16991s c16991s = (C16991s) obj;
        int i11 = this.f49619a - c16991s.f49619a;
        return i11 == 0 ? this.f49620b - c16991s.f49620b : i11;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m56165l(ChronoField.YEAR, 4, 10, EnumC16950D.EXCEEDS_PAD);
        dateTimeFormatterBuilder.m56157d('-');
        dateTimeFormatterBuilder.m56164k(ChronoField.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.toFormatter();
    }

    public C16991s(int i11, int i12) {
        this.f49619a = i11;
        this.f49620b = i12;
    }

    /* renamed from: Q */
    public final C16991s m56218Q(int i11, int i12) {
        return (this.f49619a == i11 && this.f49620b == i12) ? this : new C16991s(i11, i12);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.YEAR || temporalField == ChronoField.MONTH_OF_YEAR || temporalField == ChronoField.PROLEPTIC_MONTH || temporalField == ChronoField.YEAR_OF_ERA || temporalField == ChronoField.ERA : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField == ChronoField.YEAR_OF_ERA) {
            return C17011s.m56239f(1L, this.f49619a <= 0 ? 1000000000L : 999999999L);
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
        int i11;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        int i12 = AbstractC16990r.f49616a[((ChronoField) temporalField).ordinal()];
        if (i12 == 1) {
            i11 = this.f49620b;
        } else {
            if (i12 == 2) {
                return m56214M();
            }
            if (i12 == 3) {
                int i13 = this.f49619a;
                if (i13 < 1) {
                    i13 = 1 - i13;
                }
                return i13;
            }
            if (i12 != 4) {
                if (i12 == 5) {
                    return this.f49619a < 1 ? 0 : 1;
                }
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
            }
            i11 = this.f49619a;
        }
        return i11;
    }

    /* renamed from: M */
    public final long m56214M() {
        return ((this.f49619a * 12) + this.f49620b) - 1;
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C16991s mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (C16991s) temporalField.mo56221B(this, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.m56222D(j11);
        int i11 = AbstractC16990r.f49616a[chronoField.ordinal()];
        if (i11 == 1) {
            int i12 = (int) j11;
            ChronoField.MONTH_OF_YEAR.m56222D(i12);
            return m56218Q(this.f49619a, i12);
        }
        if (i11 == 2) {
            return m56216O(j11 - m56214M());
        }
        if (i11 == 3) {
            if (this.f49619a < 1) {
                j11 = 1 - j11;
            }
            int i13 = (int) j11;
            ChronoField.YEAR.m56222D(i13);
            return m56218Q(i13, this.f49620b);
        }
        if (i11 == 4) {
            int i14 = (int) j11;
            ChronoField.YEAR.m56222D(i14);
            return m56218Q(i14, this.f49620b);
        }
        if (i11 != 5) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        if (mo55983B(ChronoField.ERA) == j11) {
            return this;
        }
        int i15 = 1 - this.f49619a;
        ChronoField.YEAR.m56222D(i15);
        return m56218Q(i15, this.f49620b);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final C16991s mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        if (!(interfaceC17009q instanceof EnumC16993a)) {
            return (C16991s) interfaceC17009q.mo56229h(this, j11);
        }
        switch (AbstractC16990r.f49617b[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return m56216O(j11);
            case 2:
                return m56217P(j11);
            case 3:
                return m56217P(AbstractC16906a.m55939V(j11, 10));
            case 4:
                return m56217P(AbstractC16906a.m55939V(j11, 100));
            case 5:
                return m56217P(AbstractC16906a.m55939V(j11, 1000));
            case 6:
                ChronoField chronoField = ChronoField.ERA;
                return mo55996b(chronoField, AbstractC16906a.m55933P(mo55983B(chronoField), j11));
            default:
                throw new C17010r("Unsupported unit: " + interfaceC17009q);
        }
    }

    /* renamed from: P */
    public final C16991s m56217P(long j11) {
        if (j11 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return m56218Q(chronoField.f49626b.m56241a(chronoField, this.f49619a + j11), this.f49620b);
    }

    /* renamed from: O */
    public final C16991s m56216O(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (this.f49619a * 12) + (this.f49620b - 1) + j11;
        ChronoField chronoField = ChronoField.YEAR;
        long j13 = 12;
        return m56218Q(chronoField.f49626b.m56241a(chronoField, AbstractC16906a.m55938U(j12, j13)), ((int) AbstractC16906a.m55937T(j12, j13)) + 1);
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
            return EnumC16993a.MONTHS;
        }
        return AbstractC17008p.m56236c(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        if (!AbstractC16906a.m55931N(interfaceC17004l).equals(C16934q.f49465c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        return interfaceC17004l.mo55996b(ChronoField.PROLEPTIC_MONTH, m56214M());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16991s) {
            C16991s c16991s = (C16991s) obj;
            if (this.f49619a == c16991s.f49619a && this.f49620b == c16991s.f49620b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f49619a ^ (this.f49620b << 27);
    }

    public final String toString() {
        int iAbs = Math.abs(this.f49619a);
        StringBuilder sb2 = new StringBuilder(9);
        if (iAbs < 1000) {
            int i11 = this.f49619a;
            if (i11 < 0) {
                sb2.append(i11 - 10000);
                sb2.deleteCharAt(1);
            } else {
                sb2.append(i11 + 10000);
                sb2.deleteCharAt(0);
            }
        } else {
            sb2.append(this.f49619a);
        }
        sb2.append(this.f49620b < 10 ? "-0" : "-");
        sb2.append(this.f49620b);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16991s) AbstractC16906a.m55944a(localDate, this);
    }
}
