package od0;

import androidx.paging.AbstractC2394o;

/* renamed from: od0.b */
/* loaded from: classes6.dex */
public final class C19637b {

    /* renamed from: a */
    public boolean f57595a;

    public C19637b(boolean z11) {
        this.f57595a = z11;
    }

    /* renamed from: a */
    public final boolean m62721a() {
        return this.f57595a;
    }

    /* renamed from: b */
    public final void m62722b(boolean z11) {
        this.f57595a = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19637b) && this.f57595a == ((C19637b) obj).f57595a;
    }

    public int hashCode() {
        return AbstractC2394o.m11299a(this.f57595a);
    }

    public String toString() {
        return "TabOptions(shouldSelectTab=" + this.f57595a + ")";
    }
}
