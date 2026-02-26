package com.fusion.nodes.standard;

import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.b */
/* loaded from: classes.dex */
public final class C8839b extends AbstractC8842e {

    /* renamed from: g */
    public final AbstractC8853p.f f27455g;

    /* renamed from: h */
    public final AbstractC8853p.a f27456h;

    /* renamed from: i */
    public final AbstractC8853p.e f27457i;

    /* renamed from: j */
    public final AbstractC8842e.a f27458j;

    /* renamed from: k */
    public final String f27459k;

    public C8839b(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, AbstractC8842e.a children) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(children, "children");
        this.f27455g = viewAttributes;
        this.f27456h = layoutAttributes;
        this.f27457i = tapAttributes;
        this.f27458j = children;
        this.f27459k = "Column";
    }

    @Override // com.fusion.nodes.standard.AbstractC8842e
    /* renamed from: B */
    public AbstractC8842e.a mo33277B() {
        return this.f27458j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27459k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8839b)) {
            return false;
        }
        C8839b c8839b = (C8839b) obj;
        return Intrinsics.areEqual(this.f27455g, c8839b.f27455g) && Intrinsics.areEqual(this.f27456h, c8839b.f27456h) && Intrinsics.areEqual(this.f27457i, c8839b.f27457i) && Intrinsics.areEqual(this.f27458j, c8839b.f27458j);
    }

    public int hashCode() {
        return (((((this.f27455g.hashCode() * 31) + this.f27456h.hashCode()) * 31) + this.f27457i.hashCode()) * 31) + this.f27458j.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27456h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27457i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27455g;
    }

    public String toString() {
        return "ColumnNode(viewAttributes=" + this.f27455g + ", layoutAttributes=" + this.f27456h + ", tapAttributes=" + this.f27457i + ", children=" + this.f27458j + ")";
    }
}
