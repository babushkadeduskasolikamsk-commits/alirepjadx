package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.util.Objects;

/* renamed from: j$.time.chrono.f */
/* loaded from: classes2.dex */
public final class C16923f implements InterfaceC17007o, Serializable {

    /* renamed from: e */
    public static final /* synthetic */ int f49437e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a */
    public final InterfaceC16927j f49438a;

    /* renamed from: b */
    public final int f49439b;

    /* renamed from: c */
    public final int f49440c;

    /* renamed from: d */
    public final int f49441d;

    static {
        AbstractC16906a.m55934Q(new Object[]{EnumC16993a.YEARS, EnumC16993a.MONTHS, EnumC16993a.DAYS});
    }

    public C16923f(InterfaceC16927j interfaceC16927j, int i11, int i12, int i13) {
        Objects.requireNonNull(interfaceC16927j, "chrono");
        this.f49438a = interfaceC16927j;
        this.f49439b = i11;
        this.f49440c = i12;
        this.f49441d = i13;
    }

    public final String toString() {
        if (this.f49439b == 0 && this.f49440c == 0 && this.f49441d == 0) {
            return this.f49438a.toString() + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49438a.toString());
        sb2.append(" P");
        int i11 = this.f49439b;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.f49440c;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.f49441d;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    @Override // p315j$.time.temporal.InterfaceC17007o
    /* renamed from: h */
    public final InterfaceC17004l mo55991h(InterfaceC17004l interfaceC17004l) {
        Objects.requireNonNull(interfaceC17004l, "temporal");
        InterfaceC16927j interfaceC16927j = (InterfaceC16927j) interfaceC17004l.mo55984D(AbstractC17008p.f49646b);
        if (interfaceC16927j == null || this.f49438a.equals(interfaceC16927j)) {
            if (this.f49440c != 0) {
                C17011s c17011sMo56088p = this.f49438a.mo56088p(ChronoField.MONTH_OF_YEAR);
                long j11 = (c17011sMo56088p.f49652a == c17011sMo56088p.f49653b && c17011sMo56088p.f49654c == c17011sMo56088p.f49655d && c17011sMo56088p.m56244d()) ? (c17011sMo56088p.f49655d - c17011sMo56088p.f49652a) + 1 : -1L;
                if (j11 > 0) {
                    interfaceC17004l = interfaceC17004l.mo55997c((this.f49439b * j11) + this.f49440c, EnumC16993a.MONTHS);
                } else {
                    int i11 = this.f49439b;
                    if (i11 != 0) {
                        interfaceC17004l = interfaceC17004l.mo55997c(i11, EnumC16993a.YEARS);
                    }
                    interfaceC17004l = interfaceC17004l.mo55997c(this.f49440c, EnumC16993a.MONTHS);
                }
            } else {
                int i12 = this.f49439b;
                if (i12 != 0) {
                    interfaceC17004l = interfaceC17004l.mo55997c(i12, EnumC16993a.YEARS);
                }
            }
            int i13 = this.f49441d;
            return i13 != 0 ? interfaceC17004l.mo55997c(i13, EnumC16993a.DAYS) : interfaceC17004l;
        }
        throw new DateTimeException("Chronology mismatch, expected: " + this.f49438a.getId() + ", actual: " + interfaceC16927j.getId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16923f) {
            C16923f c16923f = (C16923f) obj;
            if (this.f49439b == c16923f.f49439b && this.f49440c == c16923f.f49440c && this.f49441d == c16923f.f49441d && this.f49438a.equals(c16923f.f49438a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f49441d, 16) + (Integer.rotateLeft(this.f49440c, 8) + this.f49439b)) ^ this.f49438a.hashCode();
    }

    public Object writeReplace() {
        return new C16912B((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
