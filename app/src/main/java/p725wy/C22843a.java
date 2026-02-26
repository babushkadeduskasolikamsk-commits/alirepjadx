package p725wy;

import android.view.View;
import androidx.recyclerview.widget.AbstractC2612s;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p725wy.C22844b;

/* renamed from: wy.a */
/* loaded from: classes4.dex */
public class C22843a {

    /* renamed from: a */
    public AbstractC2612s f67766a;

    /* renamed from: b */
    public AbstractC2612s f67767b;

    /* renamed from: c */
    public int f67768c;

    /* renamed from: d */
    public boolean f67769d;

    /* renamed from: e */
    public boolean f67770e;

    /* renamed from: f */
    public boolean f67771f;

    /* renamed from: g */
    public RecyclerView.AbstractC2575q f67772g = new a();

    /* renamed from: wy.a$a */
    public class a extends RecyclerView.AbstractC2575q {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: a */
        public void mo11995a(RecyclerView recyclerView, int i11) {
            super.mo11995a(recyclerView, i11);
            if (i11 == 2) {
                C22843a.this.f67771f = false;
            }
            if (i11 == 0 && C22843a.this.f67771f) {
                C22843a.m72482c(C22843a.this);
            }
        }
    }

    public C22843a(int i11, boolean z11, C22844b.a aVar) {
        if (i11 != 8388611 && i11 != 8388613 && i11 != 80 && i11 != 48) {
            throw new IllegalArgumentException("Invalid gravity value. Use START | END | BOTTOM | TOP constants");
        }
        this.f67770e = z11;
        this.f67768c = i11;
    }

    /* renamed from: c */
    public static /* synthetic */ C22844b.a m72482c(C22843a c22843a) {
        c22843a.getClass();
        return null;
    }

    /* renamed from: d */
    public void m72483d(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i11 = this.f67768c;
            if (i11 == 8388611 || i11 == 8388613) {
                this.f67769d = recyclerView.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
            }
        }
    }

    /* renamed from: e */
    public int[] m72484e(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (!layoutManager.canScrollHorizontally()) {
            iArr[0] = 0;
        } else if (this.f67768c == 8388611) {
            iArr[0] = m72486g(view, m72490k(layoutManager), false);
        } else {
            iArr[0] = m72485f(view, m72490k(layoutManager), false);
        }
        if (!layoutManager.canScrollVertically()) {
            iArr[1] = 0;
            return iArr;
        }
        if (this.f67768c == 48) {
            iArr[1] = m72486g(view, m72491l(layoutManager), false);
            return iArr;
        }
        iArr[1] = m72485f(view, m72491l(layoutManager), false);
        return iArr;
    }

    /* renamed from: f */
    public final int m72485f(View view, AbstractC2612s abstractC2612s, boolean z11) {
        return (!this.f67769d || z11) ? abstractC2612s.mo12454d(view) - abstractC2612s.mo12459i() : m72486g(view, abstractC2612s, true);
    }

    /* renamed from: g */
    public final int m72486g(View view, AbstractC2612s abstractC2612s, boolean z11) {
        return (!this.f67769d || z11) ? abstractC2612s.mo12457g(view) - abstractC2612s.mo12463m() : m72485f(view, abstractC2612s, true);
    }

    /* renamed from: h */
    public final View m72487h(RecyclerView.LayoutManager layoutManager, AbstractC2612s abstractC2612s) {
        float fMo12464n;
        int iMo12455e;
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iM11686c0 = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).m11686c0() : 1;
        if (iFindLastVisibleItemPosition == -1) {
            return null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        if (this.f67769d) {
            fMo12464n = abstractC2612s.mo12454d(viewFindViewByPosition);
            iMo12455e = abstractC2612s.mo12455e(viewFindViewByPosition);
        } else {
            fMo12464n = abstractC2612s.mo12464n() - abstractC2612s.mo12457g(viewFindViewByPosition);
            iMo12455e = abstractC2612s.mo12455e(viewFindViewByPosition);
        }
        float f11 = fMo12464n / iMo12455e;
        boolean z11 = linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
        if ((f11 > 0.5f && !z11) || (this.f67770e && z11)) {
            return viewFindViewByPosition;
        }
        if (z11) {
            return null;
        }
        return layoutManager.findViewByPosition(iFindLastVisibleItemPosition - iM11686c0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m72488i(androidx.recyclerview.widget.RecyclerView.LayoutManager r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L3d
            int r0 = r2.f67768c
            r1 = 48
            if (r0 == r1) goto L34
            r1 = 80
            if (r0 == r1) goto L2b
            r1 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 == r1) goto L22
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 == r1) goto L19
            goto L3d
        L19:
            androidx.recyclerview.widget.s r0 = r2.m72490k(r3)
            android.view.View r3 = r2.m72487h(r3, r0)
            goto L3e
        L22:
            androidx.recyclerview.widget.s r0 = r2.m72490k(r3)
            android.view.View r3 = r2.m72489j(r3, r0)
            goto L3e
        L2b:
            androidx.recyclerview.widget.s r0 = r2.m72491l(r3)
            android.view.View r3 = r2.m72487h(r3, r0)
            goto L3e
        L34:
            androidx.recyclerview.widget.s r0 = r2.m72491l(r3)
            android.view.View r3 = r2.m72489j(r3, r0)
            goto L3e
        L3d:
            r3 = 0
        L3e:
            if (r3 == 0) goto L42
            r0 = 1
            goto L43
        L42:
            r0 = 0
        L43:
            r2.f67771f = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p725wy.C22843a.m72488i(androidx.recyclerview.widget.RecyclerView$LayoutManager):android.view.View");
    }

    /* renamed from: j */
    public final View m72489j(RecyclerView.LayoutManager layoutManager, AbstractC2612s abstractC2612s) {
        float fMo12454d;
        int iMo12455e;
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iM11686c0 = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).m11686c0() : 1;
        if (iFindFirstVisibleItemPosition == -1) {
            return null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (this.f67769d) {
            fMo12454d = abstractC2612s.mo12464n() - abstractC2612s.mo12457g(viewFindViewByPosition);
            iMo12455e = abstractC2612s.mo12455e(viewFindViewByPosition);
        } else {
            fMo12454d = abstractC2612s.mo12454d(viewFindViewByPosition);
            iMo12455e = abstractC2612s.mo12455e(viewFindViewByPosition);
        }
        float f11 = fMo12454d / iMo12455e;
        boolean z11 = linearLayoutManager.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1;
        if ((f11 > 0.5f && !z11) || (this.f67770e && z11)) {
            return viewFindViewByPosition;
        }
        if (z11) {
            return null;
        }
        return layoutManager.findViewByPosition(iFindFirstVisibleItemPosition + iM11686c0);
    }

    /* renamed from: k */
    public final AbstractC2612s m72490k(RecyclerView.LayoutManager layoutManager) {
        if (this.f67767b == null) {
            this.f67767b = AbstractC2612s.m12451a(layoutManager);
        }
        return this.f67767b;
    }

    /* renamed from: l */
    public final AbstractC2612s m72491l(RecyclerView.LayoutManager layoutManager) {
        if (this.f67766a == null) {
            this.f67766a = AbstractC2612s.m12453c(layoutManager);
        }
        return this.f67766a;
    }
}
