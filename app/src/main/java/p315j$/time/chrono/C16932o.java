package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.AbstractC16909b;
import p315j$.time.DateTimeException;
import p315j$.time.LocalDate;
import p315j$.time.LocalTime;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;

/* renamed from: j$.time.chrono.o */
/* loaded from: classes2.dex */
public final class C16932o extends AbstractC16920c {
    private static final long serialVersionUID = -5207853542612002020L;

    /* renamed from: a */
    public final transient C16930m f49459a;

    /* renamed from: b */
    public final transient int f49460b;

    /* renamed from: c */
    public final transient int f49461c;

    /* renamed from: d */
    public final transient int f49462d;

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: C */
    public final ChronoLocalDateTime mo56007C(LocalTime localTime) {
        return new C16922e(this, localTime);
    }

    public C16932o(C16930m c16930m, int i11, int i12, int i13) {
        c16930m.m56120P(i11, i12, i13);
        this.f49459a = c16930m;
        this.f49460b = i11;
        this.f49461c = i12;
        this.f49462d = i13;
    }

    public C16932o(C16930m c16930m, long j11) {
        int i11 = (int) j11;
        c16930m.m56117M();
        if (i11 < c16930m.f49451e || i11 >= c16930m.f49452f) {
            throw new DateTimeException("Hijrah date out of range");
        }
        int iBinarySearch = Arrays.binarySearch(c16930m.f49450d, i11);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {c16930m.m56119O(iBinarySearch), ((c16930m.f49453g + iBinarySearch) % 12) + 1, (i11 - c16930m.f49450d[iBinarySearch]) + 1};
        this.f49459a = c16930m;
        this.f49460b = iArr[0];
        this.f49461c = iArr[1];
        this.f49462d = iArr[2];
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC16927j mo56020a() {
        return this.f49459a;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC16928k mo56008E() {
        return EnumC16933p.f49463AH;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public final int mo56010J() {
        return this.f49459a.m56122S(this.f49460b, 12);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56225i(this);
        }
        if (!AbstractC16906a.m55962s(this, temporalField)) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i11 = AbstractC16931n.f49458a[chronoField.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? this.f49459a.mo56088p(chronoField) : C17011s.m56239f(1L, 5L) : C17011s.m56239f(1L, mo56010J()) : C17011s.m56239f(1L, this.f49459a.m56121Q(this.f49460b, this.f49461c));
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        switch (AbstractC16931n.f49458a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.f49462d;
            case 2:
                return m56123Q();
            case 3:
                return ((this.f49462d - 1) / 7) + 1;
            case 4:
                return ((int) AbstractC16906a.m55937T(toEpochDay() + 3, 7)) + 1;
            case 5:
                return ((this.f49462d - 1) % 7) + 1;
            case 6:
                return ((m56123Q() - 1) % 7) + 1;
            case 7:
                return toEpochDay();
            case 8:
                return ((m56123Q() - 1) / 7) + 1;
            case 9:
                return this.f49461c;
            case 10:
                return ((this.f49460b * 12) + this.f49461c) - 1;
            case 11:
                return this.f49460b;
            case 12:
                return this.f49460b;
            case 13:
                return this.f49460b <= 1 ? 0 : 1;
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final C16932o mo55996b(TemporalField temporalField, long j11) {
        if (!(temporalField instanceof ChronoField)) {
            return (C16932o) super.mo55996b(temporalField, j11);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        this.f49459a.mo56088p(chronoField).m56242b(chronoField, j11);
        int i11 = (int) j11;
        switch (AbstractC16931n.f49458a[chronoField.ordinal()]) {
            case 1:
                return m56126T(this.f49460b, this.f49461c, i11);
            case 2:
                return mo56093N(Math.min(i11, mo56010J()) - m56123Q());
            case 3:
                return mo56093N((j11 - mo55983B(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return mo56093N(j11 - (((int) AbstractC16906a.m55937T(toEpochDay() + 3, 7)) + 1));
            case 5:
                return mo56093N(j11 - mo55983B(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return mo56093N(j11 - mo55983B(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new C16932o(this.f49459a, j11);
            case 8:
                return mo56093N((j11 - mo55983B(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return m56126T(this.f49460b, i11, this.f49462d);
            case 10:
                return mo56094O(j11 - (((this.f49460b * 12) + this.f49461c) - 1));
            case 11:
                if (this.f49460b < 1) {
                    i11 = 1 - i11;
                }
                return m56126T(i11, this.f49461c, this.f49462d);
            case 12:
                return m56126T(i11, this.f49461c, this.f49462d);
            case 13:
                return m56126T(1 - this.f49460b, this.f49461c, this.f49462d);
            default:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
    }

    /* renamed from: T */
    public final C16932o m56126T(int i11, int i12, int i13) {
        int iM56121Q = this.f49459a.m56121Q(i11, i12);
        if (i13 > iM56121Q) {
            i13 = iM56121Q;
        }
        return new C16932o(this.f49459a, i11, i12, i13);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16932o) super.mo56028v(localDate);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: v */
    public final ChronoLocalDate mo56028v(InterfaceC17005m interfaceC17005m) {
        return (C16932o) super.mo56028v(interfaceC17005m);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: G */
    public final ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o) {
        return (C16932o) super.mo56009G(interfaceC17007o);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f49459a.m56120P(this.f49460b, this.f49461c, this.f49462d);
    }

    /* renamed from: Q */
    public final int m56123Q() {
        return this.f49459a.m56122S(this.f49460b, this.f49461c - 1) + this.f49462d;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: o */
    public final boolean mo56026o() {
        return this.f49459a.mo56083K(this.f49460b);
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: P */
    public final ChronoLocalDate mo56095P(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = this.f49460b + ((int) j11);
        int i11 = (int) j12;
        if (j12 == i11) {
            return m56126T(i11, this.f49461c, this.f49462d);
        }
        throw new ArithmeticException();
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final C16932o mo56094O(long j11) {
        if (j11 == 0) {
            return this;
        }
        long j12 = (this.f49460b * 12) + (this.f49461c - 1) + j11;
        C16930m c16930m = this.f49459a;
        long jM55938U = AbstractC16906a.m55938U(j12, 12L);
        if (jM55938U >= c16930m.m56119O(0) && jM55938U <= c16930m.m56119O(c16930m.f49450d.length - 1) - 1) {
            return m56126T((int) jM55938U, ((int) AbstractC16906a.m55937T(j12, 12L)) + 1, this.f49462d);
        }
        throw new DateTimeException("Invalid Hijrah year: " + jM55938U);
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C16932o mo56093N(long j11) {
        return new C16932o(this.f49459a, toEpochDay() + j11);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final ChronoLocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16932o) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final InterfaceC17004l mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16932o) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: q */
    public final ChronoLocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16932o) super.mo55999w(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return (C16932o) super.mo55999w(j11, enumC16993a);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16932o) {
            C16932o c16932o = (C16932o) obj;
            if (this.f49460b == c16932o.f49460b && this.f49461c == c16932o.f49461c && this.f49462d == c16932o.f49462d && this.f49459a.equals(c16932o.f49459a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        int i11 = this.f49460b;
        int i12 = this.f49461c;
        int i13 = this.f49462d;
        this.f49459a.getClass();
        return (((i11 << 11) + (i12 << 6)) + i13) ^ ((i11 & (-2048)) ^ 2100100019);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C16912B((byte) 6, this);
    }
}
