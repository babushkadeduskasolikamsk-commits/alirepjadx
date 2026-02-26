package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.x */
/* loaded from: classes.dex */
public abstract class AbstractC2617x extends RecyclerView.AbstractC2573o {

    /* renamed from: a */
    public RecyclerView f9546a;

    /* renamed from: b */
    public Scroller f9547b;

    /* renamed from: c */
    public final RecyclerView.AbstractC2575q f9548c = new a();

    /* renamed from: androidx.recyclerview.widget.x$a */
    public class a extends RecyclerView.AbstractC2575q {

        /* renamed from: a */
        public boolean f9549a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: a */
        public void mo11995a(RecyclerView recyclerView, int i11) {
            super.mo11995a(recyclerView, i11);
            if (i11 == 0 && this.f9549a) {
                this.f9549a = false;
                AbstractC2617x.this.m12509l();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
            if (i11 == 0 && i12 == 0) {
                return;
            }
            this.f9549a = true;
        }
    }

    /* renamed from: androidx.recyclerview.widget.x$b */
    /* loaded from: classes3.dex */
    public class b extends C2606m {
        public b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C2606m, androidx.recyclerview.widget.RecyclerView.AbstractC2580v
        /* renamed from: o */
        public void mo12063o(View view, RecyclerView.C2581w c2581w, RecyclerView.AbstractC2580v.a aVar) {
            AbstractC2617x abstractC2617x = AbstractC2617x.this;
            RecyclerView recyclerView = abstractC2617x.f9546a;
            if (recyclerView == null) {
                return;
            }
            int[] iArrMo12472c = abstractC2617x.mo12472c(recyclerView.getLayoutManager(), view);
            int i11 = iArrMo12472c[0];
            int i12 = iArrMo12472c[1];
            int iM12425w = m12425w(Math.max(Math.abs(i11), Math.abs(i12)));
            if (iM12425w > 0) {
                aVar.m12070d(i11, i12, iM12425w, this.f9515j);
            }
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: v */
        public float mo12424v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2573o
    /* renamed from: a */
    public boolean mo11991a(int i11, int i12) {
        RecyclerView.LayoutManager layoutManager = this.f9546a.getLayoutManager();
        if (layoutManager == null || this.f9546a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f9546a.getMinFlingVelocity();
        return (Math.abs(i12) > minFlingVelocity || Math.abs(i11) > minFlingVelocity) && m12508k(layoutManager, i11, i12);
    }

    /* renamed from: b */
    public void mo12503b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f9546a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m12506g();
        }
        this.f9546a = recyclerView;
        if (recyclerView != null) {
            m12507j();
            this.f9547b = new Scroller(this.f9546a.getContext(), new DecelerateInterpolator());
            m12509l();
        }
    }

    /* renamed from: c */
    public abstract int[] mo12472c(RecyclerView.LayoutManager layoutManager, View view);

    /* renamed from: d */
    public int[] m12504d(int i11, int i12) {
        this.f9547b.fling(0, 0, i11, i12, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.f9547b.getFinalX(), this.f9547b.getFinalY()};
    }

    /* renamed from: e */
    public RecyclerView.AbstractC2580v mo12473e(RecyclerView.LayoutManager layoutManager) {
        return m12505f(layoutManager);
    }

    /* renamed from: f */
    public C2606m m12505f(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.AbstractC2580v.b) {
            return new b(this.f9546a.getContext());
        }
        return null;
    }

    /* renamed from: g */
    public final void m12506g() {
        this.f9546a.m11838k1(this.f9548c);
        this.f9546a.setOnFlingListener(null);
    }

    /* renamed from: h */
    public abstract View mo12429h(RecyclerView.LayoutManager layoutManager);

    /* renamed from: i */
    public abstract int mo12430i(RecyclerView.LayoutManager layoutManager, int i11, int i12);

    /* renamed from: j */
    public final void m12507j() {
        if (this.f9546a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f9546a.m11849q(this.f9548c);
        this.f9546a.setOnFlingListener(this);
    }

    /* renamed from: k */
    public final boolean m12508k(RecyclerView.LayoutManager layoutManager, int i11, int i12) {
        RecyclerView.AbstractC2580v abstractC2580vMo12473e;
        int iMo12430i;
        if (!(layoutManager instanceof RecyclerView.AbstractC2580v.b) || (abstractC2580vMo12473e = mo12473e(layoutManager)) == null || (iMo12430i = mo12430i(layoutManager, i11, i12)) == -1) {
            return false;
        }
        abstractC2580vMo12473e.m12064p(iMo12430i);
        layoutManager.startSmoothScroll(abstractC2580vMo12473e);
        return true;
    }

    /* renamed from: l */
    public void m12509l() {
        RecyclerView.LayoutManager layoutManager;
        View viewMo12429h;
        RecyclerView recyclerView = this.f9546a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo12429h = mo12429h(layoutManager)) == null) {
            return;
        }
        int[] iArrMo12472c = mo12472c(layoutManager, viewMo12429h);
        int i11 = iArrMo12472c[0];
        if (i11 == 0 && iArrMo12472c[1] == 0) {
            return;
        }
        this.f9546a.m11872x1(i11, iArrMo12472c[1]);
    }
}
