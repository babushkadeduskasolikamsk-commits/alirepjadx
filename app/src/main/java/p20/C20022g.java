package p20;

/* renamed from: p20.g */
/* loaded from: classes5.dex */
public final class C20022g extends AbstractC20018c {

    /* renamed from: a */
    public final String f58747a;

    /* renamed from: b */
    public final Long f58748b;

    public /* synthetic */ C20022g(String str, Long l11, AbstractC20021f abstractC20021f) {
        this.f58747a = str;
        this.f58748b = l11;
    }

    @Override // p20.AbstractC20018c
    /* renamed from: b */
    public final Long mo64308b() {
        return this.f58748b;
    }

    @Override // p20.AbstractC20018c
    /* renamed from: c */
    public final String mo64309c() {
        return this.f58747a;
    }

    public final boolean equals(Object obj) {
        Long l11;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20018c) {
            AbstractC20018c abstractC20018c = (AbstractC20018c) obj;
            if (this.f58747a.equals(abstractC20018c.mo64309c()) && ((l11 = this.f58748b) != null ? l11.equals(abstractC20018c.mo64308b()) : abstractC20018c.mo64308b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f58747a.hashCode() ^ 1000003;
        Long l11 = this.f58748b;
        return (iHashCode * 1000003) ^ (l11 == null ? 0 : l11.hashCode());
    }

    public final String toString() {
        return "IntegrityTokenRequest{nonce=" + this.f58747a + ", cloudProjectNumber=" + this.f58748b + "}";
    }
}
