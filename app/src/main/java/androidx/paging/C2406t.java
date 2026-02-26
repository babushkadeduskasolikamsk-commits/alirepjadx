package androidx.paging;

import androidx.paging.AbstractC2397p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.t */
/* loaded from: classes3.dex */
public final class C2406t {

    /* renamed from: a */
    public AbstractC2397p f8597a;

    /* renamed from: b */
    public AbstractC2397p f8598b;

    /* renamed from: c */
    public AbstractC2397p f8599c;

    /* renamed from: d */
    public C2402r f8600d;

    /* renamed from: e */
    public C2402r f8601e;

    public C2406t() {
        AbstractC2397p.c.a aVar = AbstractC2397p.c.f8588d;
        this.f8597a = aVar.m11310b();
        this.f8598b = aVar.m11310b();
        this.f8599c = aVar.m11310b();
        this.f8600d = C2402r.f8591e.m11328a();
    }

    /* renamed from: c */
    public final AbstractC2397p m11331c(AbstractC2397p abstractC2397p, AbstractC2397p abstractC2397p2, AbstractC2397p abstractC2397p3, AbstractC2397p abstractC2397p4) {
        return abstractC2397p4 == null ? abstractC2397p3 : abstractC2397p instanceof AbstractC2397p.b ? (((abstractC2397p2 instanceof AbstractC2397p.c) && (abstractC2397p4 instanceof AbstractC2397p.c)) || (abstractC2397p4 instanceof AbstractC2397p.a)) ? abstractC2397p4 : abstractC2397p : abstractC2397p4;
    }

    /* renamed from: d */
    public final AbstractC2397p m11332d(LoadType type, boolean z11) {
        Intrinsics.checkNotNullParameter(type, "type");
        C2402r c2402r = z11 ? this.f8601e : this.f8600d;
        if (c2402r != null) {
            return c2402r.m11323d(type);
        }
        return null;
    }

    /* renamed from: e */
    public final void m11333e(C2349d combinedLoadStates) {
        Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
        this.f8597a = combinedLoadStates.m11183e();
        this.f8598b = combinedLoadStates.m11182d();
        this.f8599c = combinedLoadStates.m11180b();
        this.f8600d = combinedLoadStates.m11184f();
        this.f8601e = combinedLoadStates.m11181c();
    }

    /* renamed from: f */
    public final void m11334f(C2402r sourceLoadStates, C2402r c2402r) {
        Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
        this.f8600d = sourceLoadStates;
        this.f8601e = c2402r;
        m11337i();
    }

    /* renamed from: g */
    public final boolean m11335g(LoadType type, boolean z11, AbstractC2397p state) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        if (z11) {
            C2402r c2402r = this.f8601e;
            C2402r c2402rM11327h = (c2402r != null ? c2402r : C2402r.f8591e.m11328a()).m11327h(type, state);
            this.f8601e = c2402rM11327h;
            zAreEqual = Intrinsics.areEqual(c2402rM11327h, c2402r);
        } else {
            C2402r c2402r2 = this.f8600d;
            C2402r c2402rM11327h2 = c2402r2.m11327h(type, state);
            this.f8600d = c2402rM11327h2;
            zAreEqual = Intrinsics.areEqual(c2402rM11327h2, c2402r2);
        }
        boolean z12 = !zAreEqual;
        m11337i();
        return z12;
    }

    /* renamed from: h */
    public final C2349d m11336h() {
        return new C2349d(this.f8597a, this.f8598b, this.f8599c, this.f8600d, this.f8601e);
    }

    /* renamed from: i */
    public final void m11337i() {
        AbstractC2397p abstractC2397p = this.f8597a;
        AbstractC2397p abstractC2397pM11326g = this.f8600d.m11326g();
        AbstractC2397p abstractC2397pM11326g2 = this.f8600d.m11326g();
        C2402r c2402r = this.f8601e;
        this.f8597a = m11331c(abstractC2397p, abstractC2397pM11326g, abstractC2397pM11326g2, c2402r != null ? c2402r.m11326g() : null);
        AbstractC2397p abstractC2397p2 = this.f8598b;
        AbstractC2397p abstractC2397pM11326g3 = this.f8600d.m11326g();
        AbstractC2397p abstractC2397pM11325f = this.f8600d.m11325f();
        C2402r c2402r2 = this.f8601e;
        this.f8598b = m11331c(abstractC2397p2, abstractC2397pM11326g3, abstractC2397pM11325f, c2402r2 != null ? c2402r2.m11325f() : null);
        AbstractC2397p abstractC2397p3 = this.f8599c;
        AbstractC2397p abstractC2397pM11326g4 = this.f8600d.m11326g();
        AbstractC2397p abstractC2397pM11324e = this.f8600d.m11324e();
        C2402r c2402r3 = this.f8601e;
        this.f8599c = m11331c(abstractC2397p3, abstractC2397pM11326g4, abstractC2397pM11324e, c2402r3 != null ? c2402r3.m11324e() : null);
    }
}
