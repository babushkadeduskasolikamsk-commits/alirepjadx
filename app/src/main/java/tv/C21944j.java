package tv;

/* renamed from: tv.j */
/* loaded from: classes.dex */
public class C21944j {

    /* renamed from: a */
    public Class f65326a;

    /* renamed from: b */
    public Class f65327b;

    /* renamed from: c */
    public Class f65328c;

    public C21944j() {
    }

    /* renamed from: a */
    public void m70049a(Class cls, Class cls2, Class cls3) {
        this.f65326a = cls;
        this.f65327b = cls2;
        this.f65328c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21944j c21944j = (C21944j) obj;
        return this.f65326a.equals(c21944j.f65326a) && this.f65327b.equals(c21944j.f65327b) && AbstractC21946l.m70059e(this.f65328c, c21944j.f65328c);
    }

    public int hashCode() {
        int iHashCode = ((this.f65326a.hashCode() * 31) + this.f65327b.hashCode()) * 31;
        Class cls = this.f65328c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f65326a + ", second=" + this.f65327b + '}';
    }

    public C21944j(Class cls, Class cls2, Class cls3) {
        m70049a(cls, cls2, cls3);
    }
}
