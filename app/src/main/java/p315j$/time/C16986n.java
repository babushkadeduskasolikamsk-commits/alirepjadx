package p315j$.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.util.Objects;

/* renamed from: j$.time.n */
/* loaded from: classes2.dex */
public final class C16986n implements InterfaceC17007o, Serializable {

    /* renamed from: d */
    public static final C16986n f49606d = new C16986n(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* renamed from: a */
    public final int f49607a;

    /* renamed from: b */
    public final int f49608b;

    /* renamed from: c */
    public final int f49609c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        AbstractC16906a.m55934Q(new Object[]{EnumC16993a.YEARS, EnumC16993a.MONTHS, EnumC16993a.DAYS});
    }

    /* renamed from: a */
    public static C16986n m56208a(int i11, int i12, int i13) {
        if ((i11 | i12 | i13) == 0) {
            return f49606d;
        }
        return new C16986n(i11, i12, i13);
    }

    public C16986n(int i11, int i12, int i13) {
        this.f49607a = i11;
        this.f49608b = i12;
        this.f49609c = i13;
    }

    @Override // p315j$.time.temporal.InterfaceC17007o
    /* renamed from: h */
    public final InterfaceC17004l mo55991h(InterfaceC17004l interfaceC17004l) {
        Objects.requireNonNull(interfaceC17004l, "temporal");
        InterfaceC16927j interfaceC16927j = (InterfaceC16927j) interfaceC17004l.mo55984D(AbstractC17008p.f49646b);
        if (interfaceC16927j == null || C16934q.f49465c.equals(interfaceC16927j)) {
            int i11 = this.f49608b;
            if (i11 != 0) {
                long j11 = (this.f49607a * 12) + i11;
                if (j11 != 0) {
                    interfaceC17004l = interfaceC17004l.mo55997c(j11, EnumC16993a.MONTHS);
                }
            } else {
                int i12 = this.f49607a;
                if (i12 != 0) {
                    interfaceC17004l = interfaceC17004l.mo55997c(i12, EnumC16993a.YEARS);
                }
            }
            int i13 = this.f49609c;
            return i13 != 0 ? interfaceC17004l.mo55997c(i13, EnumC16993a.DAYS) : interfaceC17004l;
        }
        throw new DateTimeException("Chronology mismatch, expected: ISO, actual: " + interfaceC16927j.getId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16986n) {
            C16986n c16986n = (C16986n) obj;
            if (this.f49607a == c16986n.f49607a && this.f49608b == c16986n.f49608b && this.f49609c == c16986n.f49609c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f49609c, 16) + Integer.rotateLeft(this.f49608b, 8) + this.f49607a;
    }

    public final String toString() {
        if (this == f49606d) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder("P");
        int i11 = this.f49607a;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.f49608b;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.f49609c;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new C16987o((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
