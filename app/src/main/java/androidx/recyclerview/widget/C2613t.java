package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: classes.dex */
public class C2613t extends AbstractC2617x {

    /* renamed from: d */
    public AbstractC2612s f9538d;

    /* renamed from: e */
    public AbstractC2612s f9539e;

    /* renamed from: androidx.recyclerview.widget.t$a */
    /* loaded from: classes3.dex */
    public class a extends C2606m {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C2606m, androidx.recyclerview.widget.RecyclerView.AbstractC2580v
        /* renamed from: o */
        public void mo12063o(View view, RecyclerView.C2581w c2581w, RecyclerView.AbstractC2580v.a aVar) {
            C2613t c2613t = C2613t.this;
            int[] iArrMo12472c = c2613t.mo12472c(c2613t.f9546a.getLayoutManager(), view);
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

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: x */
        public int mo12426x(int i11) {
            return Math.min(100, super.mo12426x(i11));
        }
    }

    /* renamed from: o */
    private AbstractC2612s m12470o(RecyclerView.LayoutManager layoutManager) {
        AbstractC2612s abstractC2612s = this.f9539e;
        if (abstractC2612s == null || abstractC2612s.f9535a != layoutManager) {
            this.f9539e = AbstractC2612s.m12451a(layoutManager);
        }
        return this.f9539e;
    }

    /* renamed from: q */
    private AbstractC2612s m12471q(RecyclerView.LayoutManager layoutManager) {
        AbstractC2612s abstractC2612s = this.f9538d;
        if (abstractC2612s == null || abstractC2612s.f9535a != layoutManager) {
            this.f9538d = AbstractC2612s.m12453c(layoutManager);
        }
        return this.f9538d;
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: c */
    public int[] mo12472c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = m12474m(view, m12470o(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = m12474m(view, m12471q(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: e */
    public RecyclerView.AbstractC2580v mo12473e(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.AbstractC2580v.b) {
            return new a(this.f9546a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: h */
    public View mo12429h(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return m12475n(layoutManager, m12471q(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return m12475n(layoutManager, m12470o(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: i */
    public int mo12430i(RecyclerView.LayoutManager layoutManager, int i11, int i12) {
        AbstractC2612s abstractC2612sM12476p;
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0 || (abstractC2612sM12476p = m12476p(layoutManager)) == null) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        View view2 = null;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = layoutManager.getChildAt(i15);
            if (childAt != null) {
                int iM12474m = m12474m(childAt, abstractC2612sM12476p);
                if (iM12474m <= 0 && iM12474m > i13) {
                    view2 = childAt;
                    i13 = iM12474m;
                }
                if (iM12474m >= 0 && iM12474m < i14) {
                    view = childAt;
                    i14 = iM12474m;
                }
            }
        }
        boolean zM12477r = m12477r(layoutManager, i11, i12);
        if (zM12477r && view != null) {
            return layoutManager.getPosition(view);
        }
        if (!zM12477r && view2 != null) {
            return layoutManager.getPosition(view2);
        }
        if (zM12477r) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view) + (m12478s(layoutManager) == zM12477r ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    /* renamed from: m */
    public final int m12474m(View view, AbstractC2612s abstractC2612s) {
        return (abstractC2612s.mo12457g(view) + (abstractC2612s.mo12455e(view) / 2)) - (abstractC2612s.mo12463m() + (abstractC2612s.mo12464n() / 2));
    }

    /* renamed from: n */
    public final View m12475n(RecyclerView.LayoutManager layoutManager, AbstractC2612s abstractC2612s) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iMo12463m = abstractC2612s.mo12463m() + (abstractC2612s.mo12464n() / 2);
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = layoutManager.getChildAt(i12);
            int iAbs = Math.abs((abstractC2612s.mo12457g(childAt) + (abstractC2612s.mo12455e(childAt) / 2)) - iMo12463m);
            if (iAbs < i11) {
                view = childAt;
                i11 = iAbs;
            }
        }
        return view;
    }

    /* renamed from: p */
    public final AbstractC2612s m12476p(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return m12471q(layoutManager);
        }
        if (layoutManager.canScrollHorizontally()) {
            return m12470o(layoutManager);
        }
        return null;
    }

    /* renamed from: r */
    public final boolean m12477r(RecyclerView.LayoutManager layoutManager, int i11, int i12) {
        return layoutManager.canScrollHorizontally() ? i11 > 0 : i12 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final boolean m12478s(RecyclerView.LayoutManager layoutManager) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.AbstractC2580v.b) || (pointFComputeScrollVectorForPosition = ((RecyclerView.AbstractC2580v.b) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }
}
