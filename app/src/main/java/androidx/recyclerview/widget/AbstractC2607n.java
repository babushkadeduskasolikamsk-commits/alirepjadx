package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes3.dex */
public abstract class AbstractC2607n extends AbstractC2617x {

    /* renamed from: d */
    public AbstractC2612s f9522d;

    /* renamed from: e */
    public AbstractC2612s f9523e;

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: h */
    public abstract View mo12429h(RecyclerView.LayoutManager layoutManager);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: i */
    public int mo12430i(RecyclerView.LayoutManager layoutManager, int i11, int i12) {
        int itemCount;
        View viewMo12429h;
        int position;
        int i13;
        PointF pointFComputeScrollVectorForPosition;
        int iM12432n;
        int iM12432n2;
        if (!(layoutManager instanceof RecyclerView.AbstractC2580v.b) || (itemCount = layoutManager.getItemCount()) == 0 || (viewMo12429h = mo12429h(layoutManager)) == null || (position = layoutManager.getPosition(viewMo12429h)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.AbstractC2580v.b) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        if (layoutManager.canScrollHorizontally()) {
            iM12432n = m12432n(layoutManager, m12433o(layoutManager), i11, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iM12432n = -iM12432n;
            }
        } else {
            iM12432n = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iM12432n2 = m12432n(layoutManager, m12434p(layoutManager), 0, i12);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iM12432n2 = -iM12432n2;
            }
        } else {
            iM12432n2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iM12432n = iM12432n2;
        }
        if (iM12432n == 0) {
            return -1;
        }
        int i14 = position + iM12432n;
        int i15 = i14 >= 0 ? i14 : 0;
        return i15 >= itemCount ? i13 : i15;
    }

    /* renamed from: m */
    public final float m12431m(RecyclerView.LayoutManager layoutManager, AbstractC2612s abstractC2612s) {
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        View view2 = null;
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = layoutManager.getChildAt(i13);
            int position = layoutManager.getPosition(childAt);
            if (position != -1) {
                if (position < i11) {
                    view = childAt;
                    i11 = position;
                }
                if (position > i12) {
                    view2 = childAt;
                    i12 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(abstractC2612s.mo12454d(view), abstractC2612s.mo12454d(view2)) - Math.min(abstractC2612s.mo12457g(view), abstractC2612s.mo12457g(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i12 - i11) + 1);
    }

    /* renamed from: n */
    public final int m12432n(RecyclerView.LayoutManager layoutManager, AbstractC2612s abstractC2612s, int i11, int i12) {
        int[] iArrM12504d = m12504d(i11, i12);
        float fM12431m = m12431m(layoutManager, abstractC2612s);
        if (fM12431m <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrM12504d[0]) > Math.abs(iArrM12504d[1]) ? iArrM12504d[0] : iArrM12504d[1]) / fM12431m);
    }

    /* renamed from: o */
    public final AbstractC2612s m12433o(RecyclerView.LayoutManager layoutManager) {
        AbstractC2612s abstractC2612s = this.f9523e;
        if (abstractC2612s == null || abstractC2612s.f9535a != layoutManager) {
            this.f9523e = AbstractC2612s.m12451a(layoutManager);
        }
        return this.f9523e;
    }

    /* renamed from: p */
    public final AbstractC2612s m12434p(RecyclerView.LayoutManager layoutManager) {
        AbstractC2612s abstractC2612s = this.f9522d;
        if (abstractC2612s == null || abstractC2612s.f9535a != layoutManager) {
            this.f9522d = AbstractC2612s.m12453c(layoutManager);
        }
        return this.f9522d;
    }
}
