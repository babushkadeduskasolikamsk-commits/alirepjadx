package okhttp3.tls.internal.der;

/* renamed from: okhttp3.tls.internal.der.o */
/* loaded from: classes6.dex */
public final class C19765o {

    /* renamed from: a */
    public final long f58295a;

    /* renamed from: b */
    public final long f58296b;

    public C19765o(long j11, long j12) {
        this.f58295a = j11;
        this.f58296b = j12;
    }

    /* renamed from: a */
    public final long m63542a() {
        return this.f58296b;
    }

    /* renamed from: b */
    public final long m63543b() {
        return this.f58295a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19765o)) {
            return false;
        }
        C19765o c19765o = (C19765o) obj;
        return this.f58295a == c19765o.f58295a && this.f58296b == c19765o.f58296b;
    }

    public int hashCode() {
        return (((int) this.f58295a) * 31) + ((int) this.f58296b);
    }

    public String toString() {
        return "Validity(notBefore=" + this.f58295a + ", notAfter=" + this.f58296b + ")";
    }
}
