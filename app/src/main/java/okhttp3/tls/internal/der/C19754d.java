package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.d */
/* loaded from: classes6.dex */
public final class C19754d {

    /* renamed from: a */
    public final boolean f58248a;

    /* renamed from: b */
    public final Long f58249b;

    public C19754d(boolean z11, Long l11) {
        this.f58248a = z11;
        this.f58249b = l11;
    }

    /* renamed from: a */
    public final boolean m63461a() {
        return this.f58248a;
    }

    /* renamed from: b */
    public final Long m63462b() {
        return this.f58249b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19754d)) {
            return false;
        }
        C19754d c19754d = (C19754d) obj;
        return this.f58248a == c19754d.f58248a && Intrinsics.areEqual(this.f58249b, c19754d.f58249b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.f58248a;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Long l11 = this.f58249b;
        return i11 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "BasicConstraints(ca=" + this.f58248a + ", maxIntermediateCas=" + this.f58249b + ")";
    }
}
