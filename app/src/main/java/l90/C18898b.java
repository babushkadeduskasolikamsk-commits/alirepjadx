package l90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8843f;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;
import va0.AbstractC22453h;
import va0.C22471z;

/* renamed from: l90.b */
/* loaded from: classes3.dex */
public final class C18898b extends AbstractC8842e {

    /* renamed from: g */
    public final AbstractC8853p.f f55160g;

    /* renamed from: h */
    public final AbstractC8853p.a f55161h;

    /* renamed from: i */
    public final AbstractC8853p.e f55162i;

    /* renamed from: j */
    public final AbstractC8842e.a f55163j;

    /* renamed from: k */
    public final InterfaceC8816f f55164k;

    /* renamed from: l */
    public final C22302f f55165l;

    /* renamed from: m */
    public final C22302f f55166m;

    /* renamed from: n */
    public final C8843f.a f55167n;

    /* renamed from: o */
    public final String f55168o;

    public C18898b(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, AbstractC8842e.a children, InterfaceC8816f tabsStickyOffset, C22302f c22302f, C22302f c22302f2, C8843f.a pullToRefreshAttributes) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(tabsStickyOffset, "tabsStickyOffset");
        Intrinsics.checkNotNullParameter(pullToRefreshAttributes, "pullToRefreshAttributes");
        this.f55160g = viewAttributes;
        this.f55161h = layoutAttributes;
        this.f55162i = tapAttributes;
        this.f55163j = children;
        this.f55164k = tabsStickyOffset;
        this.f55165l = c22302f;
        this.f55166m = c22302f2;
        this.f55167n = pullToRefreshAttributes;
        this.f55168o = "HomeColumn";
    }

    @Override // com.fusion.nodes.standard.AbstractC8842e
    /* renamed from: B */
    public AbstractC8842e.a mo33277B() {
        return this.f55163j;
    }

    /* renamed from: C */
    public final void m60750C(int i11) {
        C22302f c22302f = this.f55165l;
        if (c22302f != null) {
            C22471z c22471z = new C22471z();
            AbstractC22453h.m71696b(c22471z, "itemIndex", Integer.valueOf(i11));
            c22302f.m71180c(c22471z.m71745a());
        }
    }

    /* renamed from: D */
    public final C22302f m60751D() {
        return this.f55165l;
    }

    /* renamed from: E */
    public final C22302f m60752E() {
        return this.f55166m;
    }

    /* renamed from: F */
    public final C8843f.a m60753F() {
        return this.f55167n;
    }

    /* renamed from: G */
    public final InterfaceC8816f m60754G() {
        return this.f55164k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55168o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18898b)) {
            return false;
        }
        C18898b c18898b = (C18898b) obj;
        return Intrinsics.areEqual(this.f55160g, c18898b.f55160g) && Intrinsics.areEqual(this.f55161h, c18898b.f55161h) && Intrinsics.areEqual(this.f55162i, c18898b.f55162i) && Intrinsics.areEqual(this.f55163j, c18898b.f55163j) && Intrinsics.areEqual(this.f55164k, c18898b.f55164k) && Intrinsics.areEqual(this.f55165l, c18898b.f55165l) && Intrinsics.areEqual(this.f55166m, c18898b.f55166m) && Intrinsics.areEqual(this.f55167n, c18898b.f55167n);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f55160g.hashCode() * 31) + this.f55161h.hashCode()) * 31) + this.f55162i.hashCode()) * 31) + this.f55163j.hashCode()) * 31) + this.f55164k.hashCode()) * 31;
        C22302f c22302f = this.f55165l;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f55166m;
        return ((iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0)) * 31) + this.f55167n.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55161h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55162i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55160g;
    }

    public String toString() {
        return "HomeColumnNode(viewAttributes=" + this.f55160g + ", layoutAttributes=" + this.f55161h + ", tapAttributes=" + this.f55162i + ", children=" + this.f55163j + ", tabsStickyOffset=" + this.f55164k + ", onFirstVisibleItemChanged=" + this.f55165l + ", onLastVisibleItemChanged=" + this.f55166m + ", pullToRefreshAttributes=" + this.f55167n + ")";
    }
}
