package com.fusion.nodes.standard;

import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.a */
/* loaded from: classes.dex */
public final class C8838a extends AbstractC8842e {

    /* renamed from: g */
    public final AbstractC8853p.f f27450g;

    /* renamed from: h */
    public final AbstractC8853p.a f27451h;

    /* renamed from: i */
    public final AbstractC8853p.e f27452i;

    /* renamed from: j */
    public final AbstractC8842e.a f27453j;

    /* renamed from: k */
    public final String f27454k;

    public C8838a(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, AbstractC8842e.a children) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(children, "children");
        this.f27450g = viewAttributes;
        this.f27451h = layoutAttributes;
        this.f27452i = tapAttributes;
        this.f27453j = children;
        this.f27454k = "Box";
    }

    @Override // com.fusion.nodes.standard.AbstractC8842e
    /* renamed from: B */
    public AbstractC8842e.a mo33277B() {
        return this.f27453j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27454k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8838a)) {
            return false;
        }
        C8838a c8838a = (C8838a) obj;
        return Intrinsics.areEqual(this.f27450g, c8838a.f27450g) && Intrinsics.areEqual(this.f27451h, c8838a.f27451h) && Intrinsics.areEqual(this.f27452i, c8838a.f27452i) && Intrinsics.areEqual(this.f27453j, c8838a.f27453j);
    }

    public int hashCode() {
        return (((((this.f27450g.hashCode() * 31) + this.f27451h.hashCode()) * 31) + this.f27452i.hashCode()) * 31) + this.f27453j.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27451h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27452i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27450g;
    }

    public String toString() {
        return "BoxNode(viewAttributes=" + this.f27450g + ", layoutAttributes=" + this.f27451h + ", tapAttributes=" + this.f27452i + ", children=" + this.f27453j + ")";
    }
}
