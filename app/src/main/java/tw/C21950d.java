package tw;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.AbstractC8777i;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tw.d */
/* loaded from: classes4.dex */
public final class C21950d {

    /* renamed from: a */
    public final LazyColumnStickyLayoutManager f65342a;

    /* renamed from: b */
    public final C21948b f65343b;

    /* renamed from: c */
    public final C21947a f65344c;

    /* renamed from: d */
    public int f65345d;

    /* renamed from: e */
    public int f65346e;

    public C21950d(LazyColumnStickyLayoutManager layoutManager, C21948b headerHeightHelper, C21947a firstVisibleNonStickyPositionHolder) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(headerHeightHelper, "headerHeightHelper");
        Intrinsics.checkNotNullParameter(firstVisibleNonStickyPositionHolder, "firstVisibleNonStickyPositionHolder");
        this.f65342a = layoutManager;
        this.f65343b = headerHeightHelper;
        this.f65344c = firstVisibleNonStickyPositionHolder;
        this.f65345d = -1;
        this.f65346e = Integer.MIN_VALUE;
    }

    /* renamed from: j */
    public static /* synthetic */ void m70093j(C21950d c21950d, RecyclerView.C2577s c2577s, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = 0;
        }
        c21950d.m70102i(c2577s, i11, i12, i13);
    }

    /* renamed from: a */
    public final void m70094a() {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = lazyColumnStickyLayoutManager.getChildAt(i11);
            if (childAt == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Intrinsics.checkNotNullExpressionValue(childAt, "requireNotNull(...)");
            if (!lazyColumnStickyLayoutManager.m32693c0(childAt)) {
                return;
            }
            this.f65343b.m70086d(childAt);
        }
    }

    /* renamed from: b */
    public final int m70095b() {
        return this.f65344c.m70080a();
    }

    /* renamed from: c */
    public final int m70096c() {
        return this.f65344c.m70081b();
    }

    /* renamed from: d */
    public final int m70097d() {
        return this.f65343b.m70083a();
    }

    /* renamed from: e */
    public final int m70098e() {
        return this.f65343b.m70084b();
    }

    /* renamed from: f */
    public final void m70099f(RecyclerView.C2577s recycler, RecyclerView.C2581w c2581w) {
        C21950d c21950d;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        if (c2581w == null) {
            return;
        }
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        int iFindLastVisibleItemPosition = lazyColumnStickyLayoutManager.findLastVisibleItemPosition();
        int iM70097d = m70097d();
        int iM70098e = m70098e();
        this.f65343b.m70085c();
        lazyColumnStickyLayoutManager.detachAndScrapAttachedViews(recycler);
        lazyColumnStickyLayoutManager.m32694d0(c2581w);
        if (this.f65345d == -1) {
            c21950d = this;
            c21950d.m70101h(recycler, childCount, iFindLastVisibleItemPosition, c2581w, iM70097d, iM70098e);
        } else {
            c21950d = this;
            m70100g(recycler, childCount, iFindLastVisibleItemPosition, c2581w);
        }
        m70106n(-1);
        m70105m(Integer.MIN_VALUE);
        c21950d.f65344c.m70082c();
    }

    /* renamed from: g */
    public final void m70100g(RecyclerView.C2577s c2577s, int i11, int i12, RecyclerView.C2581w c2581w) {
        RecyclerView.C2577s c2577s2;
        C21950d c21950d;
        int height;
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        int iM12074c = c2581w.m12074c();
        int i13 = this.f65345d;
        int i14 = 0;
        if (i13 >= iM12074c || i13 < 0) {
            lazyColumnStickyLayoutManager.scrollVerticallyBy(0, c2577s, c2581w);
            return;
        }
        if (i11 == 0) {
            m70104l(c2577s, i13);
            c2577s2 = c2577s;
            m70093j(this, c2577s2, iM12074c, this.f65345d, 0, 4, null);
            c21950d = this;
        } else {
            c2577s2 = c2577s;
            c21950d = this;
            if (i13 <= i12 || c21950d.f65346e != Integer.MIN_VALUE) {
                while (lazyColumnStickyLayoutManager.m32692b0(i13)) {
                    i13++;
                }
                m70104l(c2577s2, i13);
                if (lazyColumnStickyLayoutManager.m32686V(c21950d.f65345d) != null) {
                    View viewM32686V = lazyColumnStickyLayoutManager.m32686V(c21950d.f65345d);
                    if (viewM32686V == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    height = lazyColumnStickyLayoutManager.getHeight() - lazyColumnStickyLayoutManager.m32685U(viewM32686V);
                } else {
                    height = 0;
                }
                m70102i(c2577s2, iM12074c, i13, height);
            } else {
                while (lazyColumnStickyLayoutManager.m32692b0(i13)) {
                    i13--;
                }
                m70104l(c2577s2, i13);
                m70103k(c2577s2, c21950d.f65345d);
            }
        }
        c21950d.f65344c.m70082c();
        View viewM32686V2 = lazyColumnStickyLayoutManager.m32686V(c21950d.f65345d);
        if (viewM32686V2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        boolean z11 = true;
        if (c21950d.f65345d != m70095b() && (!lazyColumnStickyLayoutManager.m32693c0(viewM32686V2) || lazyColumnStickyLayoutManager.m32686V(iM12074c - 1) != null)) {
            z11 = false;
        }
        int i15 = c21950d.f65346e;
        if (i15 != Integer.MIN_VALUE && z11) {
            i14 = -i15;
        }
        lazyColumnStickyLayoutManager.scrollVerticallyBy(i14, c2577s2, c2581w);
    }

    /* renamed from: h */
    public final void m70101h(RecyclerView.C2577s c2577s, int i11, int i12, RecyclerView.C2581w c2581w, int i13, int i14) {
        RecyclerView.C2577s c2577s2;
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        int iM12074c = c2581w.m12074c();
        if (i11 == 0) {
            c2577s2 = c2577s;
            m70093j(this, c2577s2, iM12074c, 0, 0, 6, null);
            m70094a();
        } else {
            c2577s2 = c2577s;
            if (m70095b() == -1) {
                m70104l(c2577s2, i12);
            } else if (i12 >= iM12074c) {
                int i15 = iM12074c - 1;
                m70104l(c2577s2, i15);
                m70103k(c2577s2, i15);
            } else {
                m70104l(c2577s2, m70095b());
                m70102i(c2577s2, iM12074c, m70095b(), i13 == m70097d() ? m70096c() + (m70098e() - i14) : m70096c());
            }
        }
        lazyColumnStickyLayoutManager.scrollVerticallyBy(0, c2577s2, c2581w);
    }

    /* renamed from: i */
    public final void m70102i(RecyclerView.C2577s c2577s, int i11, int i12, int i13) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        int iM32685U = i13;
        while (iM32685U < lazyColumnStickyLayoutManager.getHeight() && i12 < i11) {
            View viewM12036o = c2577s.m12036o(i12);
            Intrinsics.checkNotNullExpressionValue(viewM12036o, "getViewForPosition(...)");
            viewM12036o.setTag(AbstractC8777i.f27125c, Boolean.valueOf(lazyColumnStickyLayoutManager.m32692b0(i12)));
            lazyColumnStickyLayoutManager.addView(viewM12036o);
            lazyColumnStickyLayoutManager.measureChildWithMargins(viewM12036o, 0, 0);
            lazyColumnStickyLayoutManager.layoutDecorated(viewM12036o, 0, iM32685U, lazyColumnStickyLayoutManager.getDecoratedMeasuredWidth(viewM12036o), iM32685U + lazyColumnStickyLayoutManager.getDecoratedMeasuredHeight(viewM12036o));
            iM32685U = lazyColumnStickyLayoutManager.m32685U(viewM12036o);
            i12++;
        }
    }

    /* renamed from: k */
    public final void m70103k(RecyclerView.C2577s c2577s, int i11) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        int height = lazyColumnStickyLayoutManager.getHeight();
        int childCount = lazyColumnStickyLayoutManager.getChildCount();
        int iM32691a0 = height;
        while (-1 < i11 && iM32691a0 > 0) {
            View viewM32686V = lazyColumnStickyLayoutManager.m32686V(i11);
            if (viewM32686V == null || !lazyColumnStickyLayoutManager.m32693c0(viewM32686V)) {
                View viewM12036o = c2577s.m12036o(i11);
                Intrinsics.checkNotNullExpressionValue(viewM12036o, "getViewForPosition(...)");
                viewM12036o.setTag(AbstractC8777i.f27125c, Boolean.valueOf(lazyColumnStickyLayoutManager.m32692b0(i11)));
                lazyColumnStickyLayoutManager.addView(viewM12036o, childCount);
                lazyColumnStickyLayoutManager.measureChildWithMargins(viewM12036o, 0, 0);
                lazyColumnStickyLayoutManager.layoutDecorated(viewM12036o, 0, iM32691a0 - lazyColumnStickyLayoutManager.getDecoratedMeasuredHeight(viewM12036o), lazyColumnStickyLayoutManager.getDecoratedMeasuredWidth(viewM12036o), iM32691a0);
                iM32691a0 = lazyColumnStickyLayoutManager.m32691a0(viewM12036o);
            } else {
                iM32691a0 -= lazyColumnStickyLayoutManager.m32689Y(viewM32686V);
            }
            i11--;
        }
    }

    /* renamed from: l */
    public final void m70104l(RecyclerView.C2577s c2577s, int i11) {
        LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = this.f65342a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (lazyColumnStickyLayoutManager.m32692b0(i12)) {
                View viewM12036o = c2577s.m12036o(i12);
                Intrinsics.checkNotNullExpressionValue(viewM12036o, "getViewForPosition(...)");
                viewM12036o.setTag(AbstractC8777i.f27125c, Boolean.TRUE);
                lazyColumnStickyLayoutManager.addView(viewM12036o);
                lazyColumnStickyLayoutManager.measureChildWithMargins(viewM12036o, 0, 0);
                lazyColumnStickyLayoutManager.layoutDecorated(viewM12036o, 0, m70098e(), lazyColumnStickyLayoutManager.getDecoratedMeasuredWidth(viewM12036o), lazyColumnStickyLayoutManager.getDecoratedMeasuredHeight(viewM12036o) + m70098e());
                this.f65343b.m70086d(viewM12036o);
            }
        }
    }

    /* renamed from: m */
    public final void m70105m(int i11) {
        this.f65346e = i11;
    }

    /* renamed from: n */
    public final void m70106n(int i11) {
        this.f65345d = i11;
    }
}
