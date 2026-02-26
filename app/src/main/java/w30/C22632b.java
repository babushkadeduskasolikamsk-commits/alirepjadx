package w30;

/* renamed from: w30.b */
/* loaded from: classes5.dex */
public final class C22632b extends AbstractC22640j {

    /* renamed from: b */
    public final String f67274b;

    /* renamed from: c */
    public final String f67275c;

    /* renamed from: d */
    public final String f67276d;

    /* renamed from: e */
    public final String f67277e;

    /* renamed from: f */
    public final long f67278f;

    public C22632b(String str, String str2, String str3, String str4, long j11) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f67274b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f67275c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f67276d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f67277e = str4;
        this.f67278f = j11;
    }

    @Override // w30.AbstractC22640j
    /* renamed from: c */
    public String mo72057c() {
        return this.f67275c;
    }

    @Override // w30.AbstractC22640j
    /* renamed from: d */
    public String mo72058d() {
        return this.f67276d;
    }

    @Override // w30.AbstractC22640j
    /* renamed from: e */
    public String mo72059e() {
        return this.f67274b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC22640j) {
            AbstractC22640j abstractC22640j = (AbstractC22640j) obj;
            if (this.f67274b.equals(abstractC22640j.mo72059e()) && this.f67275c.equals(abstractC22640j.mo72057c()) && this.f67276d.equals(abstractC22640j.mo72058d()) && this.f67277e.equals(abstractC22640j.mo72061g()) && this.f67278f == abstractC22640j.mo72060f()) {
                return true;
            }
        }
        return false;
    }

    @Override // w30.AbstractC22640j
    /* renamed from: f */
    public long mo72060f() {
        return this.f67278f;
    }

    @Override // w30.AbstractC22640j
    /* renamed from: g */
    public String mo72061g() {
        return this.f67277e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f67274b.hashCode() ^ 1000003) * 1000003) ^ this.f67275c.hashCode()) * 1000003) ^ this.f67276d.hashCode()) * 1000003) ^ this.f67277e.hashCode()) * 1000003;
        long j11 = this.f67278f;
        return iHashCode ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f67274b + ", parameterKey=" + this.f67275c + ", parameterValue=" + this.f67276d + ", variantId=" + this.f67277e + ", templateVersion=" + this.f67278f + "}";
    }
}
