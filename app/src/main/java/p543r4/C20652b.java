package p543r4;

/* renamed from: r4.b */
/* loaded from: classes.dex */
public final class C20652b {

    /* renamed from: a */
    public final boolean f60811a;

    /* renamed from: b */
    public final boolean f60812b;

    /* renamed from: c */
    public final boolean f60813c;

    /* renamed from: d */
    public final boolean f60814d;

    public C20652b(boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f60811a = z11;
        this.f60812b = z12;
        this.f60813c = z13;
        this.f60814d = z14;
    }

    /* renamed from: a */
    public final boolean m66091a() {
        return this.f60811a;
    }

    /* renamed from: b */
    public final boolean m66092b() {
        return this.f60813c;
    }

    /* renamed from: c */
    public final boolean m66093c() {
        return this.f60814d;
    }

    /* renamed from: d */
    public final boolean m66094d() {
        return this.f60812b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20652b)) {
            return false;
        }
        C20652b c20652b = (C20652b) obj;
        return this.f60811a == c20652b.f60811a && this.f60812b == c20652b.f60812b && this.f60813c == c20652b.f60813c && this.f60814d == c20652b.f60814d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    public int hashCode() {
        boolean z11 = this.f60811a;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        ?? r22 = this.f60812b;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r23 = this.f60813c;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        boolean z12 = this.f60814d;
        return i15 + (z12 ? 1 : z12 ? 1 : 0);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f60811a + ", isValidated=" + this.f60812b + ", isMetered=" + this.f60813c + ", isNotRoaming=" + this.f60814d + ')';
    }
}
