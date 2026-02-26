package p342jt;

/* renamed from: jt.f */
/* loaded from: classes4.dex */
public class C17542f implements Comparable {

    /* renamed from: a */
    public int f50673a = 0;

    /* renamed from: b */
    public String f50674b;

    /* renamed from: c */
    public String f50675c;

    public C17542f(String str, String str2) {
        this.f50674b = str;
        this.f50675c = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return (!(obj instanceof C17542f) || this.f50673a <= ((C17542f) obj).f50673a) ? 0 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C17542f c17542f = (C17542f) obj;
            if (this.f50673a == c17542f.f50673a && this.f50675c.equals(c17542f.f50675c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f50673a * 31) + this.f50674b.hashCode();
    }

    public String toString() {
        return "ShareClickModel{clickCount=" + this.f50673a + ", pkgId='" + this.f50674b + "'}";
    }
}
