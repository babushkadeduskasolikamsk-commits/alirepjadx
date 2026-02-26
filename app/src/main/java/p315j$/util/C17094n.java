package p315j$.util;

/* renamed from: j$.util.n */
/* loaded from: classes2.dex */
public final class C17094n {

    /* renamed from: c */
    public static final C17094n f49883c = new C17094n();

    /* renamed from: a */
    public final boolean f49884a;

    /* renamed from: b */
    public final long f49885b;

    public C17094n() {
        this.f49884a = false;
        this.f49885b = 0L;
    }

    public C17094n(long j11) {
        this.f49884a = true;
        this.f49885b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17094n)) {
            return false;
        }
        C17094n c17094n = (C17094n) obj;
        boolean z11 = c17094n.f49884a;
        boolean z12 = this.f49884a;
        return (z12 && z11) ? this.f49885b == c17094n.f49885b : z12 == z11;
    }

    public final int hashCode() {
        if (!this.f49884a) {
            return 0;
        }
        long j11 = this.f49885b;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public final String toString() {
        if (this.f49884a) {
            return "OptionalLong[" + this.f49885b + "]";
        }
        return "OptionalLong.empty";
    }
}
