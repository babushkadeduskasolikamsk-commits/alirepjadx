package e50;

/* renamed from: e50.a */
/* loaded from: classes.dex */
public final class C14155a extends AbstractC14160f {

    /* renamed from: a */
    public final String f41846a;

    /* renamed from: b */
    public final String f41847b;

    public C14155a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f41846a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f41847b = str2;
    }

    @Override // e50.AbstractC14160f
    /* renamed from: b */
    public String mo50086b() {
        return this.f41846a;
    }

    @Override // e50.AbstractC14160f
    /* renamed from: c */
    public String mo50087c() {
        return this.f41847b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC14160f) {
            AbstractC14160f abstractC14160f = (AbstractC14160f) obj;
            if (this.f41846a.equals(abstractC14160f.mo50086b()) && this.f41847b.equals(abstractC14160f.mo50087c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f41846a.hashCode() ^ 1000003) * 1000003) ^ this.f41847b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f41846a + ", version=" + this.f41847b + "}";
    }
}
