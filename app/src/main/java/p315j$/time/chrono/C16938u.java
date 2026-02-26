package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import p315j$.time.AbstractC16909b;
import p315j$.time.C16944d;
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

/* renamed from: j$.time.chrono.u */
/* loaded from: classes2.dex */
public final class C16938u extends AbstractC16920c {

    /* renamed from: d */
    public static final LocalDate f49469d = LocalDate.m56006of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* renamed from: a */
    public final transient LocalDate f49470a;

    /* renamed from: b */
    public final transient C16939v f49471b;

    /* renamed from: c */
    public final transient int f49472c;

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: C */
    public final ChronoLocalDateTime mo56007C(LocalTime localTime) {
        return new C16922e(this, localTime);
    }

    public C16938u(LocalDate localDate) {
        if (localDate.m56014R(f49469d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        C16939v c16939vM56132g = C16939v.m56132g(localDate);
        this.f49471b = c16939vM56132g;
        this.f49472c = (localDate.getYear() - c16939vM56132g.f49476b.getYear()) + 1;
        this.f49470a = localDate;
    }

    public C16938u(C16939v c16939v, int i11, LocalDate localDate) {
        if (localDate.m56014R(f49469d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.f49471b = c16939v;
        this.f49472c = i11;
        this.f49470a = localDate;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: a */
    public final InterfaceC16927j mo56020a() {
        return C16936s.f49467c;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        C16936s.f49467c.getClass();
        return this.f49470a.hashCode() ^ (-688086063);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public final InterfaceC16928k mo56008E() {
        return this.f49471b;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public final int mo56010J() {
        int iMo56010J;
        C16939v c16939vM56134k = this.f49471b.m56134k();
        if (c16939vM56134k != null && c16939vM56134k.f49476b.getYear() == this.f49470a.getYear()) {
            iMo56010J = c16939vM56134k.f49476b.m56013Q() - 1;
        } else {
            iMo56010J = this.f49470a.mo56010J();
        }
        return this.f49472c == 1 ? iMo56010J - (this.f49471b.f49476b.m56013Q() - 1) : iMo56010J;
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate, p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || temporalField == ChronoField.ALIGNED_WEEK_OF_MONTH || temporalField == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).isDateBased();
        }
        return temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56225i(this);
        }
        if (!mo55985d(temporalField)) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i11 = AbstractC16937t.f49468a[chronoField.ordinal()];
        if (i11 == 1) {
            return C17011s.m56239f(1L, this.f49470a.m56015S());
        }
        if (i11 == 2) {
            return C17011s.m56239f(1L, mo56010J());
        }
        if (i11 != 3) {
            return C16936s.f49467c.mo56088p(chronoField);
        }
        int year = this.f49471b.f49476b.getYear();
        return this.f49471b.m56134k() != null ? C17011s.m56239f(1L, (r0.f49476b.getYear() - year) + 1) : C17011s.m56239f(1L, 999999999 - year);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.mo56228w(this);
        }
        switch (AbstractC16937t.f49468a[((ChronoField) temporalField).ordinal()]) {
            case 2:
                return this.f49472c == 1 ? (this.f49470a.m56013Q() - this.f49471b.f49476b.m56013Q()) + 1 : this.f49470a.m56013Q();
            case 3:
                return this.f49472c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
            case 8:
                return this.f49471b.f49475a;
            default:
                return this.f49470a.mo55983B(temporalField);
        }
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final C16938u mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) temporalField;
            if (mo55983B(chronoField) == j11) {
                return this;
            }
            int[] iArr = AbstractC16937t.f49468a;
            int i11 = iArr[chronoField.ordinal()];
            if (i11 == 3 || i11 == 8 || i11 == 9) {
                C16936s c16936s = C16936s.f49467c;
                int iM56241a = c16936s.mo56088p(chronoField).m56241a(chronoField, j11);
                int i12 = iArr[chronoField.ordinal()];
                if (i12 == 3) {
                    return m56130S(this.f49470a.m56025f0(c16936s.mo56091t(this.f49471b, iM56241a)));
                }
                if (i12 == 8) {
                    return m56130S(this.f49470a.m56025f0(c16936s.mo56091t(C16939v.m56133l(iM56241a), this.f49472c)));
                }
                if (i12 == 9) {
                    return m56130S(this.f49470a.m56025f0(iM56241a));
                }
            }
            return m56130S(this.f49470a.mo55996b(temporalField, j11));
        }
        return (C16938u) super.mo55996b(temporalField, j11);
    }

    /* renamed from: R */
    public final C16938u m56129R(C16944d c16944d) {
        return (C16938u) super.mo56028v(c16944d);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: i */
    public final InterfaceC17004l mo56028v(LocalDate localDate) {
        return (C16938u) super.mo56028v(localDate);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: v */
    public final ChronoLocalDate mo56028v(InterfaceC17005m interfaceC17005m) {
        return (C16938u) super.mo56028v(interfaceC17005m);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: G */
    public final ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o) {
        return (C16938u) super.mo56009G(interfaceC17007o);
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: P */
    public final ChronoLocalDate mo56095P(long j11) {
        return m56130S(this.f49470a.m56022b0(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: O */
    public final ChronoLocalDate mo56094O(long j11) {
        return m56130S(this.f49470a.m56019Z(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16920c
    /* renamed from: N */
    public final ChronoLocalDate mo56093N(long j11) {
        return m56130S(this.f49470a.m56018Y(j11));
    }

    /* renamed from: Q */
    public final C16938u m56128Q(long j11, EnumC16993a enumC16993a) {
        return (C16938u) super.mo55997c(j11, (InterfaceC17009q) enumC16993a);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final ChronoLocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16938u) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public final InterfaceC17004l mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16938u) super.mo55997c(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    /* renamed from: q */
    public final ChronoLocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q) {
        return (C16938u) super.mo55999w(j11, interfaceC17009q);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.temporal.InterfaceC17004l
    /* renamed from: w */
    public final InterfaceC17004l mo55999w(long j11, EnumC16993a enumC16993a) {
        return (C16938u) super.mo55999w(j11, enumC16993a);
    }

    /* renamed from: S */
    public final C16938u m56130S(LocalDate localDate) {
        return localDate.equals(this.f49470a) ? this : new C16938u(localDate);
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f49470a.toEpochDay();
    }

    @Override // p315j$.time.chrono.AbstractC16920c, p315j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16938u) {
            return this.f49470a.equals(((C16938u) obj).f49470a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C16912B((byte) 4, this);
    }
}
