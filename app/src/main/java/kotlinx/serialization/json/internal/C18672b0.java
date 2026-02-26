package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import sa0.AbstractC21501o;
import sa0.InterfaceC21492f;

/* renamed from: kotlinx.serialization.json.internal.b0 */
/* loaded from: classes3.dex */
public final class C18672b0 {

    /* renamed from: a */
    public Object[] f54190a = new Object[8];

    /* renamed from: b */
    public int[] f54191b;

    /* renamed from: c */
    public int f54192c;

    /* renamed from: kotlinx.serialization.json.internal.b0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f54193a = new a();
    }

    public C18672b0() {
        int[] iArr = new int[8];
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = -1;
        }
        this.f54191b = iArr;
        this.f54192c = -1;
    }

    /* renamed from: a */
    public final String m60047a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i11 = this.f54192c + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = this.f54190a[i12];
            if (obj instanceof InterfaceC21492f) {
                InterfaceC21492f interfaceC21492f = (InterfaceC21492f) obj;
                if (!Intrinsics.areEqual(interfaceC21492f.getKind(), AbstractC21501o.b.f63758a)) {
                    int i13 = this.f54191b[i12];
                    if (i13 >= 0) {
                        sb2.append(".");
                        sb2.append(interfaceC21492f.mo68983e(i13));
                    }
                } else if (this.f54191b[i12] != -1) {
                    sb2.append("[");
                    sb2.append(this.f54191b[i12]);
                    sb2.append("]");
                }
            } else if (obj != a.f54193a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: b */
    public final void m60048b() {
        int i11 = this.f54192c;
        int[] iArr = this.f54191b;
        if (iArr[i11] == -2) {
            iArr[i11] = -1;
            this.f54192c = i11 - 1;
        }
        int i12 = this.f54192c;
        if (i12 != -1) {
            this.f54192c = i12 - 1;
        }
    }

    /* renamed from: c */
    public final void m60049c(InterfaceC21492f sd2) {
        Intrinsics.checkNotNullParameter(sd2, "sd");
        int i11 = this.f54192c + 1;
        this.f54192c = i11;
        if (i11 == this.f54190a.length) {
            m60051e();
        }
        this.f54190a[i11] = sd2;
    }

    /* renamed from: d */
    public final void m60050d() {
        int[] iArr = this.f54191b;
        int i11 = this.f54192c;
        if (iArr[i11] == -2) {
            this.f54190a[i11] = a.f54193a;
        }
    }

    /* renamed from: e */
    public final void m60051e() {
        int i11 = this.f54192c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f54190a, i11);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.f54190a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f54191b, i11);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.f54191b = iArrCopyOf;
    }

    /* renamed from: f */
    public final void m60052f(Object obj) {
        int[] iArr = this.f54191b;
        int i11 = this.f54192c;
        if (iArr[i11] != -2) {
            int i12 = i11 + 1;
            this.f54192c = i12;
            if (i12 == this.f54190a.length) {
                m60051e();
            }
        }
        Object[] objArr = this.f54190a;
        int i13 = this.f54192c;
        objArr[i13] = obj;
        this.f54191b[i13] = -2;
    }

    /* renamed from: g */
    public final void m60053g(int i11) {
        this.f54191b[this.f54192c] = i11;
    }

    public String toString() {
        return m60047a();
    }
}
