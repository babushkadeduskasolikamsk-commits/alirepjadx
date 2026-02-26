package p20;

/* renamed from: p20.j */
/* loaded from: classes5.dex */
public final class C20025j extends AbstractC20019d {

    /* renamed from: a */
    public final String f58750a;

    @Override // p20.AbstractC20019d
    /* renamed from: a */
    public final String mo64313a() {
        return this.f58750a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20019d) {
            return this.f58750a.equals(((AbstractC20019d) obj).mo64313a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f58750a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "IntegrityTokenResponse{token=" + this.f58750a + "}";
    }
}
