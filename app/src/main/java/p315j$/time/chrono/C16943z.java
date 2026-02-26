package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.AbstractC16909b;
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
import p315j$.util.Objects;

/* renamed from: j$.time.chrono.z */
/* loaded from: classes2.dex */
public final class C16943z extends AbstractC16920c {
    private static final long serialVersionUID = 1300372329181994526L;

    /* renamed from: a */
    public final transient LocalDate f49481a;

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: C */
    public final ChronoLocalDateTime mo56007C(LocalTime localTime) {
        return new C16922e(this, localTime);
    }

    public C16943z(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.f49481a = localDate;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC16927j mo56020a() {
        return C16941x.f49479c;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        C16941x.f49479c.getClass();
        return this.f49481a.hashCode() ^ (-1990173233);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC16928k mo56008E() {
        return m56135Q() >= 1 ? EnumC16911A.ROC : EnumC16911A.BEFORE_ROC;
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
        int i11 = AbstractC16942y.f49480a[chronoField.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return this.f49481a.mo55987j(temporalField);
        }
        if (i11 != 4) {
            return C16941x.f49479c.mo56088p(chronoField);
        }
        C17011s c17011s = ChronoField.YEAR.f49626b;
        return C17011s.m56239f(1L, m56135Q() <= 0 ? (-c17011s.f49652a) + 1912 : c17011s.f49655d - 1911);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            int i11 = AbstractC16942y.f49480a[((ChronoField) temporalField).ordinal()];
            if (i11 == 4) {
                int iM56135Q = m56135Q();
                if (iM56135Q < 1) {
                    iM56135Q = 1 - iM56135Q;
                }
                return iM56135Q;
            }
            if (i11 == 5) {
                return ((m56135Q() * 12) + this.f49481a.getMonthValue()) - 1;
            }
            if (i11 == 6) {
                return m56135Q();
            }
            if (i11 != 7) {
                return this.f49481a.mo55983B(temporalField);
            }
            return m56135Q() < 1 ? 0 : 1;
        }
        return temporalField.mo56228w(this);
    }

    /* renamed from: Q */
    public final int m56135Q() {
        return this.f49481a.getYear() - 1911;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p315j$.time.chrono.C16943z mo55996b(p315j$.time.temporal.TemporalField r8, long r9) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p315j$.time.temporal.ChronoField
            if (r0 == 0) goto La4
            r0 = r8
            j$.time.temporal.ChronoField r0 = (p315j$.time.temporal.ChronoField) r0
            long r1 = r7.mo55983B(r0)
            int r3 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r3 != 0) goto L10
            return r7
        L10:
            int[] r1 = p315j$.time.chrono.AbstractC16942y.f49480a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            r3 = 7
            r4 = 6
            r5 = 4
            if (r2 == r5) goto L4e
            r6 = 5
            if (r2 == r6) goto L25
            if (r2 == r4) goto L4e
            if (r2 == r3) goto L4e
            goto L64
        L25:
            j$.time.chrono.x r8 = p315j$.time.chrono.C16941x.f49479c
            j$.time.temporal.s r8 = r8.mo56088p(r0)
            r8.m56242b(r0, r9)
            int r8 = r7.m56135Q()
            long r0 = (long) r8
            r2 = 12
            long r0 = r0 * r2
            j$.time.LocalDate r8 = r7.f49481a
            int r8 = r8.getMonthValue()
            long r2 = (long) r8
            long r0 = r0 + r2
            r2 = 1
            long r0 = r0 - r2
            long r9 = r9 - r0
            j$.time.LocalDate r8 = r7.f49481a
            j$.time.LocalDate r8 = r8.m56019Z(r9)
            j$.time.chrono.z r8 = r7.m56136R(r8)
            return r8
        L4e:
            j$.time.chrono.x r2 = p315j$.time.chrono.C16941x.f49479c
            j$.time.temporal.s r2 = r2.mo56088p(r0)
            int r2 = r2.m56241a(r0, r9)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r5) goto L8d
            if (r0 == r4) goto L80
            if (r0 == r3) goto L6f
        L64:
            j$.time.LocalDate r0 = r7.f49481a
            j$.time.LocalDate r8 = r0.mo55996b(r8, r9)
            j$.time.chrono.z r8 = r7.m56136R(r8)
            return r8
        L6f:
            j$.time.LocalDate r8 = r7.f49481a
            int r9 = r7.m56135Q()
            int r9 = 1912 - r9
            j$.time.LocalDate r8 = r8.m56025f0(r9)
            j$.time.chrono.z r8 = r7.m56136R(r8)
            return r8
        L80:
            j$.time.LocalDate r8 = r7.f49481a
            int r2 = r2 + 1911
            j$.time.LocalDate r8 = r8.m56025f0(r2)
            j$.time.chrono.z r8 = r7.m56136R(r8)
            return r8
        L8d:
            j$.time.LocalDate r8 = r7.f49481a
            int r9 = r7.m56135Q()
            r10 = 1
            if (r9 < r10) goto L99
            int r2 = r2 + 1911
            goto L9b
        L99:
            int r2 = 1912 - r2
        L9b:
            j$.time.LocalDate r8 = r8.m56025f0(r2)
            j$.time.chrono.z r8 = r7.m56136R(r8)
            return r8
        La4:
            j$.time.chrono.ChronoLocalDate r8 = super.mo55996b(r8, r9)
            j$.time.chrono.z r8 = (p315j$.time.chrono.C16943z) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.chrono.C16943z.mo55996b(j$.time.temporal.TemporalField, long):j$.time.chrono.z");
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16943z) super.mo56028v(localDate);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: v */
    public final ChronoLocalDate mo56028v(InterfaceC17005m interfaceC17005m) {
        return (C16943z) super.mo56028v(interfaceC17005m);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: G */
    public final ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o) {
        return (C16943z) super.mo56009G(interfaceC17007o);
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: P */
    public final ChronoLocalDate mo56095P(long j11) {
        return m56136R(this.f49481a.m56022b0(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: O */
    public final ChronoLocalDate mo56094O(long j11) {
        return m56136R(this.f49481a.m56019Z(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: N */
    public final ChronoLocalDate mo56093N(long j11) {
        return m56136R(this.f49481a.m56018Y(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final ChronoLocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16943z) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final InterfaceC17004l mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16943z) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: q */
    public final ChronoLocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16943z) super.mo55999w(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return (C16943z) super.mo55999w(j11, enumC16993a);
    }

    /* renamed from: R */
    public final C16943z m56136R(LocalDate localDate) {
        return localDate.equals(this.f49481a) ? this : new C16943z(localDate);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f49481a.toEpochDay();
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16943z) {
            return this.f49481a.equals(((C16943z) obj).f49481a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C16912B((byte) 7, this);
    }
}
