package i50;

import java.util.Set;

/* renamed from: i50.c */
/* loaded from: classes5.dex */
public final class C15319c extends AbstractC15321e {

    /* renamed from: a */
    public final Set f45327a;

    public C15319c(Set set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f45327a = set;
    }

    @Override // i50.AbstractC15321e
    /* renamed from: b */
    public Set mo53304b() {
        return this.f45327a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15321e) {
            return this.f45327a.equals(((AbstractC15321e) obj).mo53304b());
        }
        return false;
    }

    public int hashCode() {
        return this.f45327a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f45327a + "}";
    }
}
