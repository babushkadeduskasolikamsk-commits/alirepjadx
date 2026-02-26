package com.fusion.nodes.standard;

import androidx.paging.AbstractC2394o;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;
import uy.C22302f;

/* renamed from: com.fusion.nodes.standard.f */
/* loaded from: classes.dex */
public final class C8843f extends LazyListNode {

    /* renamed from: j */
    public final AbstractC8853p.f f27483j;

    /* renamed from: k */
    public final AbstractC8853p.a f27484k;

    /* renamed from: l */
    public final AbstractC8853p.e f27485l;

    /* renamed from: m */
    public final InterfaceC8816f f27486m;

    /* renamed from: n */
    public final InterfaceC8816f f27487n;

    /* renamed from: o */
    public final InterfaceC8816f f27488o;

    /* renamed from: p */
    public final InterfaceC8816f f27489p;

    /* renamed from: q */
    public final InterfaceC8816f f27490q;

    /* renamed from: r */
    public final InterfaceC8816f f27491r;

    /* renamed from: s */
    public final InterfaceC8816f f27492s;

    /* renamed from: t */
    public final C22302f f27493t;

    /* renamed from: u */
    public final C22302f f27494u;

    /* renamed from: v */
    public final InterfaceC8816f f27495v;

    /* renamed from: w */
    public final a f27496w;

    /* renamed from: x */
    public final boolean f27497x;

    /* renamed from: y */
    public final String f27498y;

    /* renamed from: com.fusion.nodes.standard.f$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC8816f f27499a;

        /* renamed from: b */
        public final boolean f27500b;

        /* renamed from: c */
        public final C22302f f27501c;

        /* renamed from: d */
        public final InterfaceC8816f f27502d;

        public a(InterfaceC8816f isRefreshing, boolean z11, C22302f c22302f, InterfaceC8816f isEnabled) {
            Intrinsics.checkNotNullParameter(isRefreshing, "isRefreshing");
            Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
            this.f27499a = isRefreshing;
            this.f27500b = z11;
            this.f27501c = c22302f;
            this.f27502d = isEnabled;
        }

        /* renamed from: a */
        public final C22302f m33300a() {
            return this.f27501c;
        }

        /* renamed from: b */
        public final InterfaceC8816f m33301b() {
            return this.f27502d;
        }

        /* renamed from: c */
        public final InterfaceC8816f m33302c() {
            return this.f27499a;
        }

        /* renamed from: d */
        public final boolean m33303d() {
            return this.f27500b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f27499a, aVar.f27499a) && this.f27500b == aVar.f27500b && Intrinsics.areEqual(this.f27501c, aVar.f27501c) && Intrinsics.areEqual(this.f27502d, aVar.f27502d);
        }

        public int hashCode() {
            int iHashCode = ((this.f27499a.hashCode() * 31) + AbstractC2394o.m11299a(this.f27500b)) * 31;
            C22302f c22302f = this.f27501c;
            return ((iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31) + this.f27502d.hashCode();
        }

        public String toString() {
            return "PullToRefreshAttributes(isRefreshing=" + this.f27499a + ", isSpecified=" + this.f27500b + ", onRefresh=" + this.f27501c + ", isEnabled=" + this.f27502d + ")";
        }
    }

    public C8843f(AbstractC8853p.f viewAttributes, AbstractC8853p.a layoutAttributes, AbstractC8853p.e tapAttributes, InterfaceC8816f items, InterfaceC8816f spacing, InterfaceC8816f initScrollPosition, InterfaceC8816f isScrollEnabled, InterfaceC8816f isScrollIndicatorVisible, InterfaceC8816f isItemMarginEnabled, InterfaceC8816f scrollToVisibleSubscribeKey, C22302f c22302f, C22302f c22302f2, InterfaceC8816f estimatedItemHeight, a pullToRefreshAttributes, boolean z11) {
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
        Intrinsics.checkNotNullParameter(estimatedItemHeight, "estimatedItemHeight");
        Intrinsics.checkNotNullParameter(pullToRefreshAttributes, "pullToRefreshAttributes");
        this.f27483j = viewAttributes;
        this.f27484k = layoutAttributes;
        this.f27485l = tapAttributes;
        this.f27486m = items;
        this.f27487n = spacing;
        this.f27488o = initScrollPosition;
        this.f27489p = isScrollEnabled;
        this.f27490q = isScrollIndicatorVisible;
        this.f27491r = isItemMarginEnabled;
        this.f27492s = scrollToVisibleSubscribeKey;
        this.f27493t = c22302f;
        this.f27494u = c22302f2;
        this.f27495v = estimatedItemHeight;
        this.f27496w = pullToRefreshAttributes;
        this.f27497x = z11;
        this.f27498y = "LazyColumn";
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: G */
    public InterfaceC8816f mo33215G() {
        return this.f27488o;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: H */
    public InterfaceC8816f mo33216H() {
        return this.f27486m;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: I */
    public C22302f mo33217I() {
        return this.f27493t;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: J */
    public C22302f mo33218J() {
        return this.f27494u;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: K */
    public InterfaceC8816f mo33219K() {
        return this.f27492s;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: L */
    public InterfaceC8816f mo33220L() {
        return this.f27487n;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: N */
    public InterfaceC8816f mo33222N() {
        return this.f27491r;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: O */
    public InterfaceC8816f mo33223O() {
        return this.f27489p;
    }

    @Override // com.fusion.nodes.standard.LazyListNode
    /* renamed from: P */
    public InterfaceC8816f mo33224P() {
        return this.f27490q;
    }

    /* renamed from: R */
    public final a m33298R() {
        return this.f27496w;
    }

    /* renamed from: S */
    public final boolean m33299S() {
        return this.f27497x;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: d */
    public String mo33036d() {
        return this.f27498y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8843f)) {
            return false;
        }
        C8843f c8843f = (C8843f) obj;
        return Intrinsics.areEqual(this.f27483j, c8843f.f27483j) && Intrinsics.areEqual(this.f27484k, c8843f.f27484k) && Intrinsics.areEqual(this.f27485l, c8843f.f27485l) && Intrinsics.areEqual(this.f27486m, c8843f.f27486m) && Intrinsics.areEqual(this.f27487n, c8843f.f27487n) && Intrinsics.areEqual(this.f27488o, c8843f.f27488o) && Intrinsics.areEqual(this.f27489p, c8843f.f27489p) && Intrinsics.areEqual(this.f27490q, c8843f.f27490q) && Intrinsics.areEqual(this.f27491r, c8843f.f27491r) && Intrinsics.areEqual(this.f27492s, c8843f.f27492s) && Intrinsics.areEqual(this.f27493t, c8843f.f27493t) && Intrinsics.areEqual(this.f27494u, c8843f.f27494u) && Intrinsics.areEqual(this.f27495v, c8843f.f27495v) && Intrinsics.areEqual(this.f27496w, c8843f.f27496w) && this.f27497x == c8843f.f27497x;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.f27483j.hashCode() * 31) + this.f27484k.hashCode()) * 31) + this.f27485l.hashCode()) * 31) + this.f27486m.hashCode()) * 31) + this.f27487n.hashCode()) * 31) + this.f27488o.hashCode()) * 31) + this.f27489p.hashCode()) * 31) + this.f27490q.hashCode()) * 31) + this.f27491r.hashCode()) * 31) + this.f27492s.hashCode()) * 31;
        C22302f c22302f = this.f27493t;
        int iHashCode2 = (iHashCode + (c22302f == null ? 0 : c22302f.hashCode())) * 31;
        C22302f c22302f2 = this.f27494u;
        return ((((((iHashCode2 + (c22302f2 != null ? c22302f2.hashCode() : 0)) * 31) + this.f27495v.hashCode()) * 31) + this.f27496w.hashCode()) * 31) + AbstractC2394o.m11299a(this.f27497x);
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: j */
    public AbstractC8853p.a mo33037j() {
        return this.f27484k;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: n */
    public AbstractC8853p.e mo33038n() {
        return this.f27485l;
    }

    @Override // com.fusion.nodes.standard.AbstractC8853p
    /* renamed from: q */
    public AbstractC8853p.f mo33039q() {
        return this.f27483j;
    }

    public String toString() {
        return "LazyColumnNode(viewAttributes=" + this.f27483j + ", layoutAttributes=" + this.f27484k + ", tapAttributes=" + this.f27485l + ", items=" + this.f27486m + ", spacing=" + this.f27487n + ", initScrollPosition=" + this.f27488o + ", isScrollEnabled=" + this.f27489p + ", isScrollIndicatorVisible=" + this.f27490q + ", isItemMarginEnabled=" + this.f27491r + ", scrollToVisibleSubscribeKey=" + this.f27492s + ", onFirstVisibleItemChanged=" + this.f27493t + ", onLastVisibleItemChanged=" + this.f27494u + ", estimatedItemHeight=" + this.f27495v + ", pullToRefreshAttributes=" + this.f27496w + ", useStickyBehavior=" + this.f27497x + ")";
    }
}
