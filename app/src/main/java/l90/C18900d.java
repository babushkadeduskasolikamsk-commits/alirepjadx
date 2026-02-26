package l90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l90.d */
/* loaded from: classes4.dex */
public final class C18900d extends AbstractC8842e {

    /* renamed from: g */
    public final AbstractC8853p.f f55183g;

    /* renamed from: h */
    public final AbstractC8853p.a f55184h;

    /* renamed from: i */
    public final AbstractC8853p.e f55185i;

    /* renamed from: j */
    public final AbstractC8842e.a f55186j;

    /* renamed from: k */
    public final InterfaceC8816f f55187k;

    /* renamed from: l */
    public final InterfaceC8816f f55188l;

    /* renamed from: m */
    public final InterfaceC8816f f55189m;

    /* renamed from: n */
    public final String f55190n;

    public C18900d(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, AbstractC8842e.a children, InterfaceC8816f scrollableChildId, InterfaceC8816f stickyChildId, InterfaceC8816f stickyChildTargetId) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(scrollableChildId, "scrollableChildId");
        Intrinsics.checkNotNullParameter(stickyChildId, "stickyChildId");
        Intrinsics.checkNotNullParameter(stickyChildTargetId, "stickyChildTargetId");
        this.f55183g = viewAttributes;
        this.f55184h = layoutAttributes;
        this.f55185i = tapAttributes;
        this.f55186j = children;
        this.f55187k = scrollableChildId;
        this.f55188l = stickyChildId;
        this.f55189m = stickyChildTargetId;
        this.f55190n = "HomepageColumn";
    }

    @Override // com.fusion.nodes.standard.AbstractC8842e
    /* renamed from: B */
    public AbstractC8842e.a mo33277B() {
        return this.f55186j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55190n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18900d)) {
            return false;
        }
        C18900d c18900d = (C18900d) obj;
        return Intrinsics.areEqual(this.f55183g, c18900d.f55183g) && Intrinsics.areEqual(this.f55184h, c18900d.f55184h) && Intrinsics.areEqual(this.f55185i, c18900d.f55185i) && Intrinsics.areEqual(this.f55186j, c18900d.f55186j) && Intrinsics.areEqual(this.f55187k, c18900d.f55187k) && Intrinsics.areEqual(this.f55188l, c18900d.f55188l) && Intrinsics.areEqual(this.f55189m, c18900d.f55189m);
    }

    public int hashCode() {
        return (((((((((((this.f55183g.hashCode() * 31) + this.f55184h.hashCode()) * 31) + this.f55185i.hashCode()) * 31) + this.f55186j.hashCode()) * 31) + this.f55187k.hashCode()) * 31) + this.f55188l.hashCode()) * 31) + this.f55189m.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55184h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55185i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55183g;
    }

    public String toString() {
        return "HomepageColumnNode(viewAttributes=" + this.f55183g + ", layoutAttributes=" + this.f55184h + ", tapAttributes=" + this.f55185i + ", children=" + this.f55186j + ", scrollableChildId=" + this.f55187k + ", stickyChildId=" + this.f55188l + ", stickyChildTargetId=" + this.f55189m + ")";
    }
}
