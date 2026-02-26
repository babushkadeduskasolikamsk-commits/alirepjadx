package l90;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.LazyListNode;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;

/* renamed from: l90.c */
/* loaded from: classes3.dex */
public final class C18899c extends LazyListNode {

    /* renamed from: j */
    public final AbstractC8853p.f f55169j;

    /* renamed from: k */
    public final AbstractC8853p.a f55170k;

    /* renamed from: l */
    public final AbstractC8853p.e f55171l;

    /* renamed from: m */
    public final InterfaceC8816f f55172m;

    /* renamed from: n */
    public final InterfaceC8816f f55173n;

    /* renamed from: o */
    public final InterfaceC8816f f55174o;

    /* renamed from: p */
    public final InterfaceC8816f f55175p;

    /* renamed from: q */
    public final InterfaceC8816f f55176q;

    /* renamed from: r */
    public final InterfaceC8816f f55177r;

    /* renamed from: s */
    public final InterfaceC8816f f55178s;

    /* renamed from: t */
    public final C22302f f55179t;

    /* renamed from: u */
    public final C22302f f55180u;

    /* renamed from: v */
    public final C22302f f55181v;

    /* renamed from: w */
    public final String f55182w;

    public C18899c(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f items, InterfaceC8816f spacing, InterfaceC8816f initScrollPosition, InterfaceC8816f isScrollEnabled, InterfaceC8816f isScrollIndicatorVisible, InterfaceC8816f isItemMarginEnabled, InterfaceC8816f scrollToVisibleSubscribeKey, C22302f c22302f, C22302f c22302f2, C22302f c22302f3) {
        Intrinsics.checkNotNullParameter(viewAttributes, "viewAttributes");
        Intrinsics.checkNotNullParameter(layoutAttributes, "layoutAttributes");
        Intrinsics.checkNotNullParameter(tapAttributes, "tapAttributes");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(initScrollPosition, "initScrollPosition");
        Intrinsics.checkNotNullParameter(isScrollEnabled, "isScrollEnabled");
        Intrinsics.checkNotNullParameter(isScrollIndicatorVisible, "isScrollIndicatorVisible");
        Intrinsics.checkNotNullParameter(isItemMarginEnabled, "isItemMarginEnabled");
        Intrinsics.checkNotNullParameter(scrollToVisibleSubscribeKey, "scrollToVisibleSubscribeKey");
        this.f55169j = viewAttributes;
        this.f55170k = layoutAttributes;
        this.f55171l = tapAttributes;
        this.f55172m = items;
        this.f55173n = spacing;
        this.f55174o = initScrollPosition;
        this.f55175p = isScrollEnabled;
        this.f55176q = isScrollIndicatorVisible;
        this.f55177r = isItemMarginEnabled;
        this.f55178s = scrollToVisibleSubscribeKey;
        this.f55179t = c22302f;
        this.f55180u = c22302f2;
        this.f55181v = c22302f3;
        this.f55182w = "HomeTabs";
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: G */
    public InterfaceC8816f mo33215G() {
        return this.f55174o;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: H */
    public InterfaceC8816f mo33216H() {
        return this.f55172m;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: I */
    public C22302f mo33217I() {
        return this.f55179t;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: J */
    public C22302f mo33218J() {
        return this.f55180u;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: K */
    public InterfaceC8816f mo33219K() {
        return this.f55178s;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: L */
    public InterfaceC8816f mo33220L() {
        return this.f55173n;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: N */
    public InterfaceC8816f mo33222N() {
        return this.f55177r;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: O */
    public InterfaceC8816f mo33223O() {
        return this.f55175p;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: P */
    public InterfaceC8816f mo33224P() {
        return this.f55176q;
    }

    /* renamed from: R */
    public final C22302f m60755R() {
        return this.f55181v;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f55182w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18899c)) {
            return false;
        }
        C18899c c18899c = (C18899c) obj;
        return Intrinsics.areEqual(this.f55169j, c18899c.f55169j) && Intrinsics.areEqual(this.f55170k, c18899c.f55170k) && Intrinsics.areEqual(this.f55171l, c18899c.f55171l) && Intrinsics.areEqual(this.f55172m, c18899c.f55172m) && Intrinsics.areEqual(this.f55173n, c18899c.f55173n) && Intrinsics.areEqual(this.f55174o, c18899c.f55174o) && Intrinsics.areEqual(this.f55175p, c18899c.f55175p) && Intrinsics.areEqual(this.f55176q, c18899c.f55176q) && Intrinsics.areEqual(this.f55177r, c18899c.f55177r) && Intrinsics.areEqual(this.f55178s, c18899c.f55178s) && Intrinsics.areEqual(this.f55179t, c18899c.f55179t) && Intrinsics.areEqual(this.f55180u, c18899c.f55180u) && Intrinsics.areEqual(this.f55181v, c18899c.f55181v);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f55169j.hashCode() * 31) + this.f55170k.hashCode()) * 31) + this.f55171l.hashCode()) * 31) + this.f55172m.hashCode()) * 31) + this.f55173n.hashCode()) * 31) + this.f55174o.hashCode()) * 31) + this.f55175p.hashCode()) * 31) + this.f55176q.hashCode()) * 31) + this.f55177r.hashCode()) * 31) + this.f55178s.hashCode()) * 31;
        C22302f c22302f = this.f55179t;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f55180u;
        int iHashCode3 = (iHashCode2 + (c22302f2 == null ? 0 : c22302f2.hashCode())) * 31;
        C22302f c22302f3 = this.f55181v;
        return iHashCode3 + (c22302f3 != null ? c22302f3.hashCode() : 0);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f55170k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f55171l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f55169j;
    }

    public String toString() {
        return "HomeTabsNode(viewAttributes=" + this.f55169j + ", layoutAttributes=" + this.f55170k + ", tapAttributes=" + this.f55171l + ", items=" + this.f55172m + ", spacing=" + this.f55173n + ", initScrollPosition=" + this.f55174o + ", isScrollEnabled=" + this.f55175p + ", isScrollIndicatorVisible=" + this.f55176q + ", isItemMarginEnabled=" + this.f55177r + ", scrollToVisibleSubscribeKey=" + this.f55178s + ", onFirstVisibleItemChanged=" + this.f55179t + ", onLastVisibleItemChanged=" + this.f55180u + ", onTabChanged=" + this.f55181v + ")";
    }
}
