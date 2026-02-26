package com.fusion.nodes.standard;

import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.m */
/* loaded from: classes.dex */
public final class C8850m extends AbstractC8842e {

    /* renamed from: g */
    public final AbstractC8853p.f f27557g;

    /* renamed from: h */
    public final AbstractC8853p.a f27558h;

    /* renamed from: i */
    public final AbstractC8853p.e f27559i;

    /* renamed from: j */
    public final AbstractC8842e.a f27560j;

    /* renamed from: k */
    public final String f27561k;

    public C8850m(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, AbstractC8842e.a children) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(children, "children");
        this.f27557g = viewAttributes;
        this.f27558h = layoutAttributes;
        this.f27559i = tapAttributes;
        this.f27560j = children;
        this.f27561k = "Row";
    }

    @Override // com.fusion.nodes.standard.AbstractC8842e
    /* renamed from: B */
    public AbstractC8842e.a mo33277B() {
        return this.f27560j;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27561k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8850m)) {
            return false;
        }
        C8850m c8850m = (C8850m) obj;
        return Intrinsics.areEqual(this.f27557g, c8850m.f27557g) && Intrinsics.areEqual(this.f27558h, c8850m.f27558h) && Intrinsics.areEqual(this.f27559i, c8850m.f27559i) && Intrinsics.areEqual(this.f27560j, c8850m.f27560j);
    }

    public int hashCode() {
        return (((((this.f27557g.hashCode() * 31) + this.f27558h.hashCode()) * 31) + this.f27559i.hashCode()) * 31) + this.f27560j.hashCode();
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27558h;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27559i;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27557g;
    }

    public String toString() {
        return "RowNode(viewAttributes=" + this.f27557g + ", layoutAttributes=" + this.f27558h + ", tapAttributes=" + this.f27559i + ", children=" + this.f27560j + ")";
    }
}
