package az;

import java.util.List;

/* renamed from: az.c */
/* loaded from: classes.dex */
public final class C3109c extends AbstractC3116j {

    /* renamed from: a */
    public final List f11303a;

    public C3109c(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f11303a = list;
    }

    @Override // az.AbstractC3116j
    /* renamed from: c */
    public List mo14496c() {
        return this.f11303a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3116j) {
            return this.f11303a.equals(((AbstractC3116j) obj).mo14496c());
        }
        return false;
    }

    public int hashCode() {
        return this.f11303a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f11303a + "}";
    }
}
