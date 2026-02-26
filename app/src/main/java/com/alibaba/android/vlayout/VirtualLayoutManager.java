package com.alibaba.android.vlayout;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p387l9.C18893b;
import p387l9.C18894c;

/* loaded from: classes4.dex */
public class VirtualLayoutManager extends ExposeLinearLayoutManagerEx implements InterfaceC4255b {

    /* renamed from: n */
    public static boolean f14451n = false;

    /* renamed from: o */
    public static AbstractC4254a f14452o = new C18893b();

    /* renamed from: a */
    public AbstractC4256c f14453a;

    /* renamed from: b */
    public RecyclerView f14454b;

    /* renamed from: c */
    public boolean f14455c;

    /* renamed from: d */
    public boolean f14456d;

    /* renamed from: e */
    public boolean f14457e;

    /* renamed from: f */
    public int f14458f;

    /* renamed from: g */
    public int f14459g;

    /* renamed from: h */
    public List f14460h;

    /* renamed from: i */
    public AbstractC4254a f14461i;

    /* renamed from: j */
    public Rect f14462j;

    /* renamed from: k */
    public boolean f14463k;

    /* renamed from: l */
    public int f14464l;

    /* renamed from: m */
    public boolean f14465m;

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$a */
    public class RunnableC4249a implements Runnable {
        public RunnableC4249a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VirtualLayoutManager.this.f14454b != null) {
                VirtualLayoutManager.this.f14454b.requestLayout();
            }
        }
    }

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$b */
    public class C4250b implements Comparator {
        public C4250b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair pair, Pair pair2) {
            if (pair == null && pair2 == null) {
                return 0;
            }
            if (pair == null) {
                return -1;
            }
            if (pair2 == null) {
                return 1;
            }
            return ((Integer) ((C4257d) pair.first).m17962d()).intValue() - ((Integer) ((C4257d) pair2.first).m17962d()).intValue();
        }
    }

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$c */
    public static class C4251c extends C4252d {
        public C4251c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$e */
    public static class C4253e {
        /* renamed from: a */
        public static /* synthetic */ ExposeLinearLayoutManagerEx.C4247c m17942a(C4253e c4253e, ExposeLinearLayoutManagerEx.C4247c c4247c) {
            throw null;
        }
    }

    /* renamed from: T */
    public final int m17934T(C4257d c4257d) {
        Pair pair;
        Pair pair2;
        int size = this.f14460h.size();
        if (size == 0) {
            return -1;
        }
        int i11 = size - 1;
        int i12 = 0;
        int i13 = -1;
        while (true) {
            pair = null;
            if (i12 > i11) {
                break;
            }
            i13 = (i12 + i11) / 2;
            pair2 = (Pair) this.f14460h.get(i13);
            C4257d c4257d2 = (C4257d) pair2.first;
            if (c4257d2 == null) {
                break;
            }
            if (c4257d2.m17961b(c4257d.m17962d()) || c4257d2.m17961b(c4257d.m17963e()) || c4257d.m17960a(c4257d2)) {
                break;
            }
            if (((Integer) c4257d2.m17962d()).intValue() > ((Integer) c4257d.m17963e()).intValue()) {
                i11 = i13 - 1;
            } else if (((Integer) c4257d2.m17963e()).intValue() < ((Integer) c4257d.m17962d()).intValue()) {
                i12 = i13 + 1;
            }
        }
        pair = pair2;
        if (pair == null) {
            return -1;
        }
        return i13;
    }

    /* renamed from: U */
    public RecyclerView.AbstractC2584z m17935U(View view) {
        RecyclerView recyclerView = this.f14454b;
        if (recyclerView != null) {
            return recyclerView.m11844n0(view);
        }
        return null;
    }

    /* renamed from: V */
    public final void m17936V(View view, int i11, int i12) {
        calculateItemDecorationsForChild(view, this.f14462j);
        Rect rect = this.f14462j;
        int iM17940Z = m17940Z(i11, rect.left, rect.right);
        Rect rect2 = this.f14462j;
        view.measure(iM17940Z, m17940Z(i12, rect2.top, rect2.bottom));
    }

    /* renamed from: W */
    public final void m17937W(View view, int i11, int i12) {
        calculateItemDecorationsForChild(view, this.f14462j);
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        int i13 = ((ViewGroup.MarginLayoutParams) c2571m).leftMargin;
        Rect rect = this.f14462j;
        int iM17940Z = m17940Z(i11, i13 + rect.left, ((ViewGroup.MarginLayoutParams) c2571m).rightMargin + rect.right);
        int i14 = ((ViewGroup.MarginLayoutParams) c2571m).topMargin;
        Rect rect2 = this.f14462j;
        view.measure(iM17940Z, m17940Z(i12, i14 + rect2.top, ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin + rect2.bottom));
    }

    /* renamed from: X */
    public final void m17938X(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11) {
        int i12 = this.f14459g - 1;
        this.f14459g = i12;
        if (i12 > 0) {
            return;
        }
        this.f14459g = 0;
        findFirstVisibleItemPosition();
        findLastVisibleItemPosition();
        throw null;
    }

    /* renamed from: Y */
    public final void m17939Y(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        int i11 = this.f14459g;
        if (i11 == 0) {
            throw null;
        }
        this.f14459g = i11 + 1;
    }

    /* renamed from: Z */
    public final int m17940Z(int i11, int i12, int i13) {
        int mode;
        return (!(i12 == 0 && i13 == 0) && ((mode = View.MeasureSpec.getMode(i11)) == Integer.MIN_VALUE || mode == 1073741824)) ? (View.MeasureSpec.getSize(i11) - i12) - i13 < 0 ? View.MeasureSpec.makeMeasureSpec(0, mode) : View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i11) - i12) - i13, mode) : i11;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ void assertNotInLayoutOrScroll(String str) {
        super.assertNotInLayoutOrScroll(str);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && !this.f14455c;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return super.canScrollVertically() && !this.f14455c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.C2571m c2571m) {
        return c2571m instanceof C4252d;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int computeAlignOffset(View view, boolean z11, boolean z12) {
        return computeAlignOffset(getPosition(view), z11, z12);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public /* bridge */ /* synthetic */ PointF computeScrollVectorForPosition(int i11) {
        return super.computeScrollVectorForPosition(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapAttachedViews(RecyclerView.C2577s c2577s) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            m17935U(getChildAt(childCount));
        }
        super.detachAndScrapAttachedViews(c2577s);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapView(View view, RecyclerView.C2577s c2577s) {
        super.detachAndScrapView(view, c2577s);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachAndScrapViewAt(int i11, RecyclerView.C2577s c2577s) {
        m17935U(getChildAt(i11));
        super.detachAndScrapViewAt(i11, c2577s);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public /* bridge */ /* synthetic */ int findFirstVisibleItemPosition() {
        return super.findFirstVisibleItemPosition();
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public /* bridge */ /* synthetic */ int findLastVisibleItemPosition() {
        return super.findLastVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i11) {
        View viewFindViewByPosition = super.findViewByPosition(i11);
        if (viewFindViewByPosition != null && getPosition(viewFindViewByPosition) == i11) {
            return viewFindViewByPosition;
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt != null && getPosition(childAt) == i11) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return new C4252d(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4252d ? new C4252d((RecyclerView.C2571m) layoutParams) : layoutParams instanceof RecyclerView.C2571m ? new C4252d((RecyclerView.C2571m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4252d((ViewGroup.MarginLayoutParams) layoutParams) : new C4252d(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int getOrientation() {
        return super.getOrientation();
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void hideView(View view) {
        super.hideView(view);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public boolean isEnableMarginOverLap() {
        return this.f14457e;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void layoutChunk(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, ExposeLinearLayoutManagerEx.C4247c c4247c, C18894c c18894c) {
        int i11 = c4247c.f14437f;
        C4253e.m17942a(null, c4247c);
        AbstractC4254a abstractC4254a = this.f14461i;
        abstractC4254a.mo17943a(c2577s, c2581w, null, c18894c, this);
        C4253e.m17942a(null, null);
        int i12 = c4247c.f14437f;
        if (i12 == i11) {
            abstractC4254a.toString();
            c18894c.f55147b = true;
            return;
        }
        int i13 = i12 - c4247c.f14438g;
        int i14 = c18894c.f55148c ? 0 : c18894c.f55146a;
        C4257d c4257d = new C4257d(Integer.valueOf(Math.min(i11, i13)), Integer.valueOf(Math.max(i11, i13)));
        int iM17934T = m17934T(c4257d);
        if (iM17934T >= 0) {
            Pair pair = (Pair) this.f14460h.get(iM17934T);
            if (pair != null && ((C4257d) pair.first).equals(c4257d) && ((Integer) pair.second).intValue() == i14) {
                return;
            } else {
                this.f14460h.remove(iM17934T);
            }
        }
        this.f14460h.add(Pair.create(c4257d, Integer.valueOf(i14)));
        Collections.sort(this.f14460h, new C4250b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChild(View view, int i11, int i12) {
        m17936V(view, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i11, int i12) {
        m17937W(view, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void moveView(int i11, int i12) {
        super.moveView(i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i11) {
        super.offsetChildrenHorizontal(i11);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i11) {
        super.offsetChildrenVertical(i11);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void onAnchorReady(RecyclerView.C2581w c2581w, ExposeLinearLayoutManagerEx.C4245a c4245a) {
        super.onAnchorReady(c2581w, c4245a);
        int i11 = c4245a.f14415a;
        throw null;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f14454b = recyclerView;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        throw null;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        return super.onFocusSearchFailed(view, i11, c2577s, c2581w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i11, int i12, int i13) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        onItemsChanged(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i11, int i12) {
        onItemsChanged(recyclerView);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        Trace.beginSection("VLM onLayoutChildren");
        if (this.f14455c && c2581w.m12073b()) {
            this.f14463k = false;
            this.f14465m = true;
        }
        m17939Y(c2577s, c2581w);
        try {
            try {
                super.onLayoutChildren(c2577s, c2581w);
                m17938X(c2577s, c2581w, Integer.MAX_VALUE);
                if ((this.f14456d || this.f14455c) && this.f14465m) {
                    this.f14463k = true;
                    View childAt = getChildAt(getChildCount() - 1);
                    if (childAt != null) {
                        this.f14464l = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) childAt.getLayoutParams())).bottomMargin + computeAlignOffset(childAt, true, false);
                        RecyclerView recyclerView = this.f14454b;
                        if (recyclerView != null && this.f14456d) {
                            Object parent = recyclerView.getParent();
                            if (parent instanceof View) {
                                this.f14464l = Math.min(this.f14464l, ((View) parent).getMeasuredHeight());
                            }
                        }
                    } else {
                        this.f14465m = false;
                    }
                    this.f14465m = false;
                    if (this.f14454b != null && getItemCount() > 0) {
                        this.f14454b.post(new RunnableC4249a());
                    }
                }
                Trace.endSection();
            } catch (Exception e11) {
                e11.printStackTrace();
                throw e11;
            }
        } catch (Throwable th2) {
            m17938X(c2577s, c2581w, Integer.MAX_VALUE);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(androidx.recyclerview.widget.RecyclerView.C2577s r9, androidx.recyclerview.widget.RecyclerView.C2581w r10, int r11, int r12) {
        /*
            r8 = this;
            boolean r0 = r8.f14455c
            if (r0 != 0) goto Lc
            boolean r0 = r8.f14456d
            if (r0 != 0) goto Lc
            super.onMeasure(r9, r10, r11, r12)
            return
        Lc:
            androidx.recyclerview.widget.RecyclerView r0 = r8.f14454b
            r1 = 134217727(0x7ffffff, float:3.8518597E-34)
            if (r0 == 0) goto L2b
            boolean r2 = r8.f14456d
            if (r2 == 0) goto L2b
            int r2 = r8.f14458f
            if (r2 <= 0) goto L1c
            goto L2e
        L1c:
            android.view.ViewParent r0 = r0.getParent()
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L2b
            android.view.View r0 = (android.view.View) r0
            int r2 = r0.getMeasuredHeight()
            goto L2e
        L2b:
            r2 = 134217727(0x7ffffff, float:3.8518597E-34)
        L2e:
            boolean r0 = r8.f14463k
            if (r0 == 0) goto L34
            int r2 = r8.f14464l
        L34:
            boolean r3 = r8.f14455c
            r4 = 1
            if (r3 == 0) goto L91
            r0 = r0 ^ r4
            r8.f14465m = r0
            int r0 = r8.getChildCount()
            r3 = 0
            if (r0 > 0) goto L5a
            int r0 = r8.getChildCount()
            int r5 = r8.getItemCount()
            if (r0 == r5) goto L4e
            goto L5a
        L4e:
            int r0 = r8.getItemCount()
            if (r0 != 0) goto L91
            r8.f14463k = r4
            r8.f14465m = r3
            r2 = 0
            goto L91
        L5a:
            int r0 = r8.getChildCount()
            int r0 = r0 - r4
            android.view.View r0 = r8.getChildAt(r0)
            int r5 = r8.f14464l
            if (r0 == 0) goto L79
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$m r5 = (androidx.recyclerview.widget.RecyclerView.C2571m) r5
            int r6 = r8.getDecoratedBottom(r0)
            int r5 = r5.bottomMargin
            int r6 = r6 + r5
            int r5 = r8.computeAlignOffset(r0, r4, r3)
            int r5 = r5 + r6
        L79:
            int r6 = r8.getChildCount()
            int r7 = r8.getItemCount()
            if (r6 != r7) goto L8c
            if (r0 == 0) goto L8a
            int r0 = r8.f14464l
            if (r5 == r0) goto L8a
            goto L8c
        L8a:
            r1 = r2
            goto L90
        L8c:
            r8.f14463k = r3
            r8.f14465m = r4
        L90:
            r2 = r1
        L91:
            int r0 = r8.getOrientation()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r4) goto La1
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            super.onMeasure(r9, r10, r11, r12)
            return
        La1:
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            super.onMeasure(r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.VirtualLayoutManager.onMeasure(androidx.recyclerview.widget.RecyclerView$s, androidx.recyclerview.widget.RecyclerView$w, int, int):void");
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i11) {
        super.onScrollStateChanged(i11);
        findFirstVisibleItemPosition();
        findLastVisibleItemPosition();
        throw null;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void recycleChildren(RecyclerView.C2577s c2577s, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        if (f14451n) {
            Math.abs(i11 - i12);
        }
        if (i12 <= i11) {
            View childAt = getChildAt(i11);
            getPosition(getChildAt(i12 + 1));
            getPosition(childAt);
            while (i11 > i12) {
                if (getPosition(getChildAt(i11)) != -1) {
                    throw null;
                }
                removeAndRecycleViewAt(i11, c2577s);
                i11--;
            }
            return;
        }
        View childAt2 = getChildAt(i12 - 1);
        getPosition(getChildAt(i11));
        getPosition(childAt2);
        for (int i13 = i11; i13 < i12; i13++) {
            if (getPosition(getChildAt(i11)) != -1) {
                throw null;
            }
            removeAndRecycleViewAt(i11, c2577s);
        }
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        return super.scrollHorizontallyBy(i11, c2577s, c2581w);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int scrollInternalBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        Trace.beginSection("VLM scroll");
        m17939Y(c2577s, c2581w);
        int i12 = 0;
        try {
            try {
                if (this.f14455c) {
                    if (getChildCount() != 0 && i11 != 0) {
                        ((ExposeLinearLayoutManagerEx) this).mLayoutState.f14434c = true;
                        ensureLayoutStateExpose();
                        int i13 = i11 > 0 ? 1 : -1;
                        int iAbs = Math.abs(i11);
                        updateLayoutStateExpose(i13, iAbs, true, c2581w);
                        ExposeLinearLayoutManagerEx.C4247c c4247c = ((ExposeLinearLayoutManagerEx) this).mLayoutState;
                        int iFill = c4247c.f14440i + fill(c2577s, c4247c, c2581w, false);
                        if (iFill < 0) {
                            m17938X(c2577s, c2581w, 0);
                            return 0;
                        }
                        if (iAbs > iFill) {
                            i11 = i13 * iFill;
                        }
                    }
                    return 0;
                }
                i11 = super.scrollInternalBy(i11, c2577s, c2581w);
                i12 = i11;
            } catch (Exception e11) {
                Log.getStackTraceString(e11);
                if (f14451n) {
                    throw e11;
                }
            }
            m17938X(c2577s, c2581w, i12);
            Trace.endSection();
            return i12;
        } finally {
            m17938X(c2577s, c2581w, 0);
        }
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        super.scrollToPosition(i11);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i11, int i12) {
        super.scrollToPositionWithOffset(i11, i12);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public /* bridge */ /* synthetic */ int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        return super.scrollVerticallyBy(i11, c2577s, c2581w);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i11) {
        this.f14453a = AbstractC4256c.m17945b(this, i11);
        super.setOrientation(i11);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public /* bridge */ /* synthetic */ void setRecycleOffset(int i11) {
        super.setRecycleOffset(i11);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setReverseLayout(boolean z11) {
        if (z11) {
            throw new UnsupportedOperationException("VirtualLayoutManager does not support reverse layout in current version.");
        }
        super.setReverseLayout(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z11) {
        if (z11) {
            throw new UnsupportedOperationException("VirtualLayoutManager does not support stack from end.");
        }
        super.setStackFromEnd(false);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public void showView(View view) {
        super.showView(view);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        super.smoothScrollToPosition(recyclerView, c2581w, i11);
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mCurrentPendingSavedState == null;
    }

    @Override // com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx
    public int computeAlignOffset(int i11, boolean z11, boolean z12) {
        if (i11 == -1) {
            return 0;
        }
        throw null;
    }

    /* renamed from: com.alibaba.android.vlayout.VirtualLayoutManager$d */
    public static class C4252d extends RecyclerView.C2571m {

        /* renamed from: e */
        public int f14468e;

        /* renamed from: f */
        public float f14469f;

        /* renamed from: g */
        public int f14470g;

        /* renamed from: h */
        public int f14471h;

        public C4252d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14468e = 0;
            this.f14469f = Float.NaN;
            this.f14470g = Integer.MIN_VALUE;
            this.f14471h = Integer.MIN_VALUE;
        }

        public C4252d(int i11, int i12) {
            super(i11, i12);
            this.f14468e = 0;
            this.f14469f = Float.NaN;
            this.f14470g = Integer.MIN_VALUE;
            this.f14471h = Integer.MIN_VALUE;
        }

        public C4252d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14468e = 0;
            this.f14469f = Float.NaN;
            this.f14470g = Integer.MIN_VALUE;
            this.f14471h = Integer.MIN_VALUE;
        }

        public C4252d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14468e = 0;
            this.f14469f = Float.NaN;
            this.f14470g = Integer.MIN_VALUE;
            this.f14471h = Integer.MIN_VALUE;
        }

        public C4252d(RecyclerView.C2571m c2571m) {
            super(c2571m);
            this.f14468e = 0;
            this.f14469f = Float.NaN;
            this.f14470g = Integer.MIN_VALUE;
            this.f14471h = Integer.MIN_VALUE;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C4251c(context, attributeSet);
    }
}
