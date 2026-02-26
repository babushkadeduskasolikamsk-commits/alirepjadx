package androidx.core.util;

/* renamed from: androidx.core.util.e */
/* loaded from: classes3.dex */
public class C1610e {

    /* renamed from: a */
    public final Object f6275a;

    /* renamed from: b */
    public final Object f6276b;

    public C1610e(Object obj, Object obj2) {
        this.f6275a = obj;
        this.f6276b = obj2;
    }

    /* renamed from: a */
    public static C1610e m7158a(Object obj, Object obj2) {
        return new C1610e(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1610e)) {
            return false;
        }
        C1610e c1610e = (C1610e) obj;
        return AbstractC1609d.m7151a(c1610e.f6275a, this.f6275a) && AbstractC1609d.m7151a(c1610e.f6276b, this.f6276b);
    }

    public int hashCode() {
        Object obj = this.f6275a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f6276b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f6275a + " " + this.f6276b + "}";
    }
}
