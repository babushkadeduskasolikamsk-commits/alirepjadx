package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.format.DateTimeFormatterBuilder;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* renamed from: j$.time.k */
/* loaded from: classes2.dex */
public final class C16983k implements TemporalAccessor, InterfaceC17005m, Comparable, Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f49599c = 0;
    private static final long serialVersionUID = -939150713474957432L;

    /* renamed from: a */
    public final int f49600a;

    /* renamed from: b */
    public final int f49601b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C16983k c16983k = (C16983k) obj;
        int i11 = this.f49600a - c16983k.f49600a;
        return i11 == 0 ? this.f49601b - c16983k.f49601b : i11;
    }

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m56158e("--");
        dateTimeFormatterBuilder.m56164k(ChronoField.MONTH_OF_YEAR, 2);
        dateTimeFormatterBuilder.m56157d('-');
        dateTimeFormatterBuilder.m56164k(ChronoField.DAY_OF_MONTH, 2);
        dateTimeFormatterBuilder.toFormatter();
    }

    public C16983k(int i11, int i12) {
        this.f49600a = i11;
        this.f49601b = i12;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? temporalField == ChronoField.MONTH_OF_YEAR || temporalField == ChronoField.DAY_OF_MONTH : temporalField != null && temporalField.mo56224h(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        if (temporalField == ChronoField.MONTH_OF_YEAR) {
            return temporalField.mo56227m();
        }
        if (temporalField != ChronoField.DAY_OF_MONTH) {
            return AbstractC17008p.m56237d(this, temporalField);
        }
        EnumC16981i enumC16981iM56202P = EnumC16981i.m56202P(this.f49600a);
        enumC16981iM56202P.getClass();
        int i11 = AbstractC16980h.f49595a[enumC16981iM56202P.ordinal()];
        return C17011s.m56240g(1L, i11 != 1 ? (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5) ? 30 : 31 : 28, EnumC16981i.m56202P(this.f49600a).m56205O());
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
        int i12 = AbstractC16982j.f49598a[((ChronoField) temporalField).ordinal()];
        if (i12 == 1) {
            i11 = this.f49601b;
        } else {
            if (i12 != 2) {
                throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
            }
            i11 = this.f49600a;
        }
        return i11;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49646b) {
            return C16934q.f49465c;
        }
        return AbstractC17008p.m56236c(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        if (!AbstractC16906a.m55931N(interfaceC17004l).equals(C16934q.f49465c)) {
            throw new DateTimeException("Adjustment only supported on ISO date-time");
        }
        InterfaceC17004l interfaceC17004lMo55996b = interfaceC17004l.mo55996b(ChronoField.MONTH_OF_YEAR, this.f49600a);
        ChronoField chronoField = ChronoField.DAY_OF_MONTH;
        return interfaceC17004lMo55996b.mo55996b(chronoField, Math.min(interfaceC17004lMo55996b.mo55987j(chronoField).f49655d, this.f49601b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16983k) {
            C16983k c16983k = (C16983k) obj;
            if (this.f49600a == c16983k.f49600a && this.f49601b == c16983k.f49601b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f49600a << 6) + this.f49601b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(10);
        sb2.append("--");
        sb2.append(this.f49600a < 10 ? "0" : "");
        sb2.append(this.f49600a);
        sb2.append(this.f49601b < 10 ? "-0" : "-");
        sb2.append(this.f49601b);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 13, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
