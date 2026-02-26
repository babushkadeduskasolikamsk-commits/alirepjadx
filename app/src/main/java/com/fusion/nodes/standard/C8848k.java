package com.fusion.nodes.standard;

import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;

/* renamed from: com.fusion.nodes.standard.k */
/* loaded from: classes.dex */
public final class C8848k extends LazyListNode {

    /* renamed from: j */
    public final AbstractC8853p.f f27537j;

    /* renamed from: k */
    public final AbstractC8853p.a f27538k;

    /* renamed from: l */
    public final AbstractC8853p.e f27539l;

    /* renamed from: m */
    public final InterfaceC8816f f27540m;

    /* renamed from: n */
    public final InterfaceC8816f f27541n;

    /* renamed from: o */
    public final InterfaceC8816f f27542o;

    /* renamed from: p */
    public final InterfaceC8816f f27543p;

    /* renamed from: q */
    public final InterfaceC8816f f27544q;

    /* renamed from: r */
    public final InterfaceC8816f f27545r;

    /* renamed from: s */
    public final InterfaceC8816f f27546s;

    /* renamed from: t */
    public final C22302f f27547t;

    /* renamed from: u */
    public final C22302f f27548u;

    /* renamed from: v */
    public final String f27549v;

    public C8848k(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f items, InterfaceC8816f spacing, InterfaceC8816f initScrollPosition, InterfaceC8816f isScrollEnabled, InterfaceC8816f isScrollIndicatorVisible, InterfaceC8816f isItemMarginEnabled, InterfaceC8816f scrollToVisibleSubscribeKey, C22302f c22302f, C22302f c22302f2) {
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
        this.f27537j = viewAttributes;
        this.f27538k = layoutAttributes;
        this.f27539l = tapAttributes;
        this.f27540m = items;
        this.f27541n = spacing;
        this.f27542o = initScrollPosition;
        this.f27543p = isScrollEnabled;
        this.f27544q = isScrollIndicatorVisible;
        this.f27545r = isItemMarginEnabled;
        this.f27546s = scrollToVisibleSubscribeKey;
        this.f27547t = c22302f;
        this.f27548u = c22302f2;
        this.f27549v = "LazyRow";
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: G */
    public InterfaceC8816f mo33215G() {
        return this.f27542o;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: H */
    public InterfaceC8816f mo33216H() {
        return this.f27540m;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: I */
    public C22302f mo33217I() {
        return this.f27547t;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: J */
    public C22302f mo33218J() {
        return this.f27548u;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: K */
    public InterfaceC8816f mo33219K() {
        return this.f27546s;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: L */
    public InterfaceC8816f mo33220L() {
        return this.f27541n;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: N */
    public InterfaceC8816f mo33222N() {
        return this.f27545r;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: O */
    public InterfaceC8816f mo33223O() {
        return this.f27543p;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: P */
    public InterfaceC8816f mo33224P() {
        return this.f27544q;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27549v;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8848k)) {
            return false;
        }
        C8848k c8848k = (C8848k) obj;
        return Intrinsics.areEqual(this.f27537j, c8848k.f27537j) && Intrinsics.areEqual(this.f27538k, c8848k.f27538k) && Intrinsics.areEqual(this.f27539l, c8848k.f27539l) && Intrinsics.areEqual(this.f27540m, c8848k.f27540m) && Intrinsics.areEqual(this.f27541n, c8848k.f27541n) && Intrinsics.areEqual(this.f27542o, c8848k.f27542o) && Intrinsics.areEqual(this.f27543p, c8848k.f27543p) && Intrinsics.areEqual(this.f27544q, c8848k.f27544q) && Intrinsics.areEqual(this.f27545r, c8848k.f27545r) && Intrinsics.areEqual(this.f27546s, c8848k.f27546s) && Intrinsics.areEqual(this.f27547t, c8848k.f27547t) && Intrinsics.areEqual(this.f27548u, c8848k.f27548u);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f27537j.hashCode() * 31) + this.f27538k.hashCode()) * 31) + this.f27539l.hashCode()) * 31) + this.f27540m.hashCode()) * 31) + this.f27541n.hashCode()) * 31) + this.f27542o.hashCode()) * 31) + this.f27543p.hashCode()) * 31) + this.f27544q.hashCode()) * 31) + this.f27545r.hashCode()) * 31) + this.f27546s.hashCode()) * 31;
        C22302f c22302f = this.f27547t;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f27548u;
        return iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27538k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27539l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27537j;
    }

    public String toString() {
        return "LazyRowNode(viewAttributes=" + this.f27537j + ", layoutAttributes=" + this.f27538k + ", tapAttributes=" + this.f27539l + ", items=" + this.f27540m + ", spacing=" + this.f27541n + ", initScrollPosition=" + this.f27542o + ", isScrollEnabled=" + this.f27543p + ", isScrollIndicatorVisible=" + this.f27544q + ", isItemMarginEnabled=" + this.f27545r + ", scrollToVisibleSubscribeKey=" + this.f27546s + ", onFirstVisibleItemChanged=" + this.f27547t + ", onLastVisibleItemChanged=" + this.f27548u + ")";
    }
}
