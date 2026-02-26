package fusion.p228ds.atom.paging;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import fusion.p228ds.atom.paging.indicator.PagerIndicator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.atom.paging.e */
/* loaded from: classes3.dex */
public final class C14616e implements InterfaceC14613b {

    /* renamed from: a */
    public PagerIndicator f43180a;

    /* renamed from: b */
    public RecyclerView f43181b;

    /* renamed from: c */
    public LinearLayoutManager f43182c;

    /* renamed from: d */
    public RecyclerView.Adapter f43183d;

    /* renamed from: e */
    public RecyclerView.AbstractC2575q f43184e;

    /* renamed from: f */
    public RecyclerView.AbstractC2567i f43185f;

    /* renamed from: g */
    public int f43186g;

    /* renamed from: h */
    public int f43187h;

    /* renamed from: fusion.ds.atom.paging.e$a */
    public static final class a extends RecyclerView.AbstractC2567i {

        /* renamed from: a */
        public final /* synthetic */ PagerIndicator f43188a;

        /* renamed from: b */
        public final /* synthetic */ C14616e f43189b;

        public a(PagerIndicator pagerIndicator, C14616e c14616e) {
            this.f43188a = pagerIndicator;
            this.f43189b = c14616e;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public void mo11972a() {
            PagerIndicator pagerIndicator = this.f43188a;
            RecyclerView.Adapter adapter = this.f43189b.f43183d;
            pagerIndicator.setCount(adapter != null ? adapter.mo11122g() : 0);
            this.f43189b.m51390p();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: b */
        public void mo11973b(int i11, int i12) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: c */
        public void mo11974c(int i11, int i12, Object obj) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: e */
        public void mo11975e(int i11, int i12, int i13) {
            mo11972a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: f */
        public void mo11976f(int i11, int i12) {
            mo11972a();
        }
    }

    /* renamed from: fusion.ds.atom.paging.e$b */
    public static final class b extends RecyclerView.AbstractC2575q {

        /* renamed from: b */
        public final /* synthetic */ PagerIndicator f43191b;

        public b(PagerIndicator pagerIndicator) {
            this.f43191b = pagerIndicator;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: a */
        public void mo11995a(RecyclerView recyclerView, int i11) {
            int iM51382h;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (i11 != 0 || (iM51382h = C14616e.this.m51382h()) == -1) {
                return;
            }
            RecyclerView.Adapter adapter = C14616e.this.f43183d;
            int iMo11122g = adapter != null ? adapter.mo11122g() : 0;
            this.f43191b.setCount(iMo11122g);
            if (iM51382h < iMo11122g) {
                this.f43191b.setPagePosition(iM51382h);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            C14616e.this.m51390p();
        }
    }

    @Override // fusion.p228ds.atom.paging.InterfaceC14613b
    /* renamed from: b */
    public void mo51359b() {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        RecyclerView.AbstractC2567i abstractC2567i = this.f43185f;
        if (abstractC2567i != null && (adapter = this.f43183d) != null) {
            adapter.mo11880I(abstractC2567i);
        }
        RecyclerView.AbstractC2575q abstractC2575q = this.f43184e;
        if (abstractC2575q != null && (recyclerView = this.f43181b) != null) {
            recyclerView.m11838k1(abstractC2575q);
        }
        this.f43181b = null;
        this.f43183d = null;
        this.f43186g = 0;
        this.f43187h = 0;
    }

    @Override // fusion.p228ds.atom.paging.InterfaceC14613b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo51358a(PagerIndicator indicator, RecyclerView pager) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(pager, "pager");
        if (!(pager.getLayoutManager() instanceof LinearLayoutManager)) {
            throw new IllegalStateException("Only LinearLayoutManager is supported");
        }
        if (pager.getAdapter() == null) {
            throw new IllegalStateException("RecyclerView has not Adapter attached");
        }
        RecyclerView.LayoutManager layoutManager = pager.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.f43182c = (LinearLayoutManager) layoutManager;
        this.f43183d = pager.getAdapter();
        this.f43181b = pager;
        this.f43180a = indicator;
        a aVar = new a(indicator, this);
        this.f43185f = aVar;
        RecyclerView.Adapter adapter = this.f43183d;
        if (adapter != null) {
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.AdapterDataObserver");
            adapter.mo11878F(aVar);
        }
        RecyclerView.Adapter adapter2 = this.f43183d;
        indicator.setCount(adapter2 != null ? adapter2.mo11122g() : 0);
        m51390p();
        b bVar = new b(indicator);
        this.f43184e = bVar;
        RecyclerView recyclerView = this.f43181b;
        if (recyclerView != null) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.OnScrollListener");
            recyclerView.m11849q(bVar);
        }
    }

    /* renamed from: g */
    public final float m51381g(View view, int i11, boolean z11, boolean z12) {
        float fM51386l;
        int measuredHeight;
        if (z11 || z12) {
            return 0.0f;
        }
        if (i11 == 0) {
            fM51386l = m51387m() - view.getX();
            measuredHeight = view.getMeasuredWidth();
        } else {
            if (i11 != 1) {
                return -1.0f;
            }
            fM51386l = m51386l() - view.getY();
            measuredHeight = view.getMeasuredHeight();
        }
        return fM51386l / measuredHeight;
    }

    /* renamed from: h */
    public final int m51382h() {
        RecyclerView recyclerView = this.f43181b;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            LinearLayoutManager linearLayoutManager = this.f43182c;
            if (linearLayoutManager != null) {
                int orientation = linearLayoutManager.getOrientation();
                for (int i11 = 0; i11 < childCount; i11++) {
                    RecyclerView recyclerView2 = this.f43181b;
                    View childAt = recyclerView2 != null ? recyclerView2.getChildAt(i11) : null;
                    if (childAt == null) {
                        return -1;
                    }
                    float x11 = childAt.getX();
                    int measuredWidth = childAt.getMeasuredWidth();
                    float fM51387m = m51387m();
                    float fM51388n = m51388n();
                    if (orientation == 1) {
                        x11 = childAt.getY();
                        measuredWidth = childAt.getMeasuredHeight();
                        fM51387m = m51389o();
                        fM51388n = m51386l();
                    }
                    if (x11 >= fM51387m && x11 + measuredWidth <= fM51388n) {
                        RecyclerView recyclerView3 = this.f43181b;
                        RecyclerView.AbstractC2584z abstractC2584zM11812Z = recyclerView3 != null ? recyclerView3.m11812Z(childAt) : null;
                        if (abstractC2584zM11812Z != null && abstractC2584zM11812Z.m12111k() != -1) {
                            return abstractC2584zM11812Z.m12111k();
                        }
                    }
                }
            }
        }
        return -1;
    }

    /* renamed from: i */
    public final View m51383i() {
        LinearLayoutManager linearLayoutManager = this.f43182c;
        if (linearLayoutManager != null) {
            int childCount = linearLayoutManager.getChildCount();
            LinearLayoutManager linearLayoutManager2 = this.f43182c;
            if (linearLayoutManager2 != null) {
                int orientation = linearLayoutManager2.getOrientation();
                int i11 = Integer.MAX_VALUE;
                View view = null;
                for (int i12 = 0; i12 < childCount; i12++) {
                    LinearLayoutManager linearLayoutManager3 = this.f43182c;
                    View childAt = linearLayoutManager3 != null ? linearLayoutManager3.getChildAt(i12) : null;
                    if (childAt == null) {
                        return null;
                    }
                    int x11 = (int) (orientation == 0 ? childAt.getX() : childAt.getY());
                    int measuredWidth = childAt.getMeasuredWidth() + x11;
                    if (measuredWidth < i11 && measuredWidth >= m51387m()) {
                        view = childAt;
                        i11 = x11;
                    }
                }
                return view;
            }
        }
        return null;
    }

    /* renamed from: j */
    public final float m51384j() {
        int measuredHeight;
        int i11 = this.f43187h;
        if (i11 != 0) {
            return i11;
        }
        RecyclerView recyclerView = this.f43181b;
        if (recyclerView == null) {
            return 0.0f;
        }
        int childCount = recyclerView.getChildCount();
        int i12 = 0;
        while (true) {
            if (i12 >= childCount) {
                measuredHeight = this.f43187h;
                break;
            }
            RecyclerView recyclerView2 = this.f43181b;
            View childAt = recyclerView2 != null ? recyclerView2.getChildAt(i12) : null;
            if (childAt != null && childAt.getMeasuredHeight() != 0) {
                measuredHeight = childAt.getMeasuredHeight();
                this.f43187h = measuredHeight;
                break;
            }
            i12++;
        }
        return measuredHeight;
    }

    /* renamed from: k */
    public final float m51385k() {
        int measuredWidth;
        int i11 = this.f43186g;
        if (i11 != 0) {
            return i11;
        }
        RecyclerView recyclerView = this.f43181b;
        if (recyclerView == null) {
            return 0.0f;
        }
        int childCount = recyclerView.getChildCount();
        int i12 = 0;
        while (true) {
            if (i12 >= childCount) {
                measuredWidth = this.f43186g;
                break;
            }
            RecyclerView recyclerView2 = this.f43181b;
            View childAt = recyclerView2 != null ? recyclerView2.getChildAt(i12) : null;
            if (childAt != null && childAt.getMeasuredWidth() != 0) {
                measuredWidth = childAt.getMeasuredWidth();
                this.f43186g = measuredWidth;
                break;
            }
            i12++;
        }
        return measuredWidth;
    }

    /* renamed from: l */
    public final float m51386l() {
        if (this.f43181b != null) {
            return ((r0.getMeasuredHeight() - m51384j()) / 2) + m51384j();
        }
        return 0.0f;
    }

    /* renamed from: m */
    public final float m51387m() {
        if (this.f43181b != null) {
            return (r0.getMeasuredWidth() - m51385k()) / 2;
        }
        return 0.0f;
    }

    /* renamed from: n */
    public final float m51388n() {
        if (this.f43181b != null) {
            return ((r0.getMeasuredWidth() - m51385k()) / 2) + m51385k();
        }
        return 0.0f;
    }

    /* renamed from: o */
    public final float m51389o() {
        if (this.f43181b != null) {
            return (r0.getMeasuredHeight() - m51384j()) / 2;
        }
        return 0.0f;
    }

    /* renamed from: p */
    public final void m51390p() {
        PagerIndicator pagerIndicator;
        View viewM51383i = m51383i();
        if (viewM51383i == null) {
            return;
        }
        RecyclerView recyclerView = this.f43181b;
        int iM11840l0 = recyclerView != null ? recyclerView.m11840l0(viewM51383i) : -1;
        if (iM11840l0 == -1) {
            return;
        }
        RecyclerView.Adapter adapter = this.f43183d;
        int iMo11122g = adapter != null ? adapter.mo11122g() : 0;
        LinearLayoutManager linearLayoutManager = this.f43182c;
        boolean z11 = linearLayoutManager != null && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
        LinearLayoutManager linearLayoutManager2 = this.f43182c;
        boolean z12 = linearLayoutManager2 != null && linearLayoutManager2.findLastCompletelyVisibleItemPosition() == iMo11122g + (-1);
        LinearLayoutManager linearLayoutManager3 = this.f43182c;
        float fM51381g = m51381g(viewM51383i, linearLayoutManager3 != null ? linearLayoutManager3.getOrientation() : 0, z11, z12);
        double d11 = fM51381g;
        if (0.0d > d11 || d11 > 1.0d || iM11840l0 >= iMo11122g || (pagerIndicator = this.f43180a) == null) {
            return;
        }
        pagerIndicator.mo51396d(iM11840l0, fM51381g);
    }
}
