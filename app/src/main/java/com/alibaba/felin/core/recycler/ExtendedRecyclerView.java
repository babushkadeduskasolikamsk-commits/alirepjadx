package com.alibaba.felin.core.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes4.dex */
public class ExtendedRecyclerView extends RecyclerView {

    /* renamed from: Y0 */
    public final String f14976Y0;

    /* renamed from: Z0 */
    public LinearLayout f14977Z0;

    /* renamed from: a1 */
    public LinearLayout f14978a1;

    /* renamed from: b1 */
    public View f14979b1;

    /* renamed from: c1 */
    public float f14980c1;

    /* renamed from: d1 */
    public float f14981d1;

    /* renamed from: e1 */
    public float f14982e1;

    /* renamed from: f1 */
    public float f14983f1;

    /* renamed from: g1 */
    public boolean f14984g1;

    /* renamed from: com.alibaba.felin.core.recycler.ExtendedRecyclerView$a */
    public static class C4347a extends RecyclerView.AbstractC2584z {
        public C4347a(View view) {
            super(view);
        }
    }

    /* renamed from: com.alibaba.felin.core.recycler.ExtendedRecyclerView$b */
    public static class C4348b extends RecyclerView.Adapter implements Filterable {

        /* renamed from: d */
        public final RecyclerView.Adapter f14985d;

        /* renamed from: e */
        public final RecyclerView f14986e;

        /* renamed from: f */
        public LinearLayout f14987f;

        /* renamed from: g */
        public LinearLayout f14988g;

        /* renamed from: h */
        public final boolean f14989h;

        public C4348b(LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView.Adapter adapter, RecyclerView recyclerView) {
            this.f14985d = adapter;
            this.f14986e = recyclerView;
            this.f14989h = adapter instanceof Filterable;
            this.f14987f = linearLayout;
            this.f14988g = linearLayout2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: A */
        public void mo11667A(RecyclerView recyclerView) {
            super.mo11667A(recyclerView);
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11667A(recyclerView);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: C */
        public void mo11669C(RecyclerView.AbstractC2584z abstractC2584z) {
            if (abstractC2584z instanceof C4347a) {
                super.mo11669C(abstractC2584z);
                return;
            }
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11669C(abstractC2584z);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: D */
        public void mo11670D(RecyclerView.AbstractC2584z abstractC2584z) {
            if (abstractC2584z instanceof C4347a) {
                super.mo11670D(abstractC2584z);
                return;
            }
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11670D(abstractC2584z);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: E */
        public void mo11671E(RecyclerView.AbstractC2584z abstractC2584z) {
            if (abstractC2584z instanceof C4347a) {
                super.mo11671E(abstractC2584z);
                return;
            }
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11671E(abstractC2584z);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: F */
        public void mo11878F(RecyclerView.AbstractC2567i abstractC2567i) {
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11878F(abstractC2567i);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: I */
        public void mo11880I(RecyclerView.AbstractC2567i abstractC2567i) {
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11880I(abstractC2567i);
            }
        }

        /* renamed from: J */
        public final int m18264J(int i11) {
            return i11 - (this.f14987f.getChildCount() > 0 ? 1 : 0);
        }

        /* renamed from: K */
        public int m18265K() {
            return (mo11122g() - (this.f14987f.getChildCount() > 0 ? 1 : 0)) - (this.f14988g.getChildCount() > 0 ? 1 : 0);
        }

        /* renamed from: L */
        public final boolean m18266L(int i11) {
            return i11 >= (this.f14987f.getChildCount() > 0 ? 1 : 0) + m18265K();
        }

        /* renamed from: M */
        public final boolean m18267M(int i11) {
            return i11 < (this.f14987f.getChildCount() > 0 ? 1 : 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: g */
        public int mo11122g() {
            int iMo11122g;
            int iMo11122g2;
            int i11 = this.f14987f.getChildCount() > 0 ? 1 : 0;
            int i12 = this.f14988g.getChildCount() > 0 ? 1 : 0;
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                iMo11122g = i12 + i11 + adapter.mo11122g();
                iMo11122g2 = this.f14985d.mo11122g();
            } else {
                iMo11122g = i12 + i11;
                iMo11122g2 = 0;
            }
            RecyclerView recyclerView = this.f14986e;
            if (recyclerView instanceof ExtendedRecyclerView) {
                ExtendedRecyclerView extendedRecyclerView = (ExtendedRecyclerView) recyclerView;
                boolean z11 = iMo11122g2 == 0;
                if (extendedRecyclerView.f14979b1 != null) {
                    extendedRecyclerView.f14979b1.setVisibility(z11 ? 0 : 8);
                }
                if (z11) {
                    return 0;
                }
            }
            return iMo11122g;
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            if (this.f14989h) {
                return ((Filterable) this.f14985d).getFilter();
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: h */
        public long mo11123h(int i11) {
            if (this.f14985d == null || m18267M(i11) || m18266L(i11)) {
                return -1L;
            }
            return this.f14985d.mo11123h(m18264J(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: i */
        public int mo11317i(int i11) {
            int i12;
            int i13 = this.f14987f.getChildCount() > 0 ? 1 : 0;
            RecyclerView.Adapter adapter = this.f14985d;
            return (adapter == null || i11 < i13 || (i12 = i11 - i13) >= adapter.mo11122g()) ? i11 | 32768 : this.f14985d.mo11317i(i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: w */
        public void mo11675w(RecyclerView recyclerView) {
            super.mo11675w(recyclerView);
            RecyclerView.Adapter adapter = this.f14985d;
            if (adapter != null) {
                adapter.mo11675w(recyclerView);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: x */
        public void mo11318x(RecyclerView.AbstractC2584z abstractC2584z, int i11) {
            if (!m18267M(i11) && !m18266L(i11)) {
                RecyclerView.Adapter adapter = this.f14985d;
                if (adapter != null) {
                    adapter.mo11318x(abstractC2584z, m18264J(i11));
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams = abstractC2584z.f9228a.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = this.f14986e.getLayoutManager().generateDefaultLayoutParams();
                abstractC2584z.f9228a.setLayoutParams(layoutParams);
            }
            if (layoutParams instanceof StaggeredGridLayoutManager.C2589c) {
                ((StaggeredGridLayoutManager.C2589c) layoutParams).m12207g(true);
            } else if (layoutParams instanceof RecyclerView.C2571m) {
                layoutParams.width = -1;
                layoutParams.height = -2;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: z */
        public RecyclerView.AbstractC2584z mo11319z(ViewGroup viewGroup, int i11) {
            if ((32768 & i11) == 0) {
                RecyclerView.Adapter adapter = this.f14985d;
                if (adapter != null) {
                    return adapter.mo11319z(viewGroup, i11);
                }
                return null;
            }
            int i12 = i11 & 32767;
            if (m18267M(i12)) {
                return new C4347a(this.f14987f);
            }
            if (m18266L(i12)) {
                return new C4347a(this.f14988g);
            }
            return null;
        }
    }

    public ExtendedRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14976Y0 = getClass().getSimpleName();
        this.f14984g1 = false;
        m18262K1(context);
    }

    /* renamed from: K1 */
    private void m18262K1(Context context) {
        this.f14977Z0 = new LinearLayout(context);
        this.f14978a1 = new LinearLayout(context);
        this.f14977Z0.setOrientation(1);
        this.f14978a1.setOrientation(1);
    }

    /* renamed from: L1 */
    public void m18263L1() {
        this.f14984g1 = true;
    }

    @Override // android.view.ViewGroup
    public void attachViewToParent(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        try {
            super.attachViewToParent(view, i11, layoutParams);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i11) {
        try {
            return super.focusSearch(view, i11);
        } catch (Exception unused) {
            return null;
        }
    }

    public int getFooterViewsCount() {
        return this.f14978a1.getChildCount();
    }

    public int getHeaderViewsCount() {
        return this.f14977Z0.getChildCount();
    }

    public int getRealItemCount() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        return ((C4348b) adapter).m18265K();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r7.getScrollState()
            r1 = 2
            if (r0 != r1) goto Lc
            boolean r8 = super.onInterceptTouchEvent(r8)
            return r8
        Lc:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r7.getLayoutManager()
            r2 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.canScrollVertically()
            goto L19
        L18:
            r0 = 0
        L19:
            boolean r3 = super.onInterceptTouchEvent(r8)
            int r4 = r8.getAction()
            r5 = 1
            if (r4 == 0) goto L56
            if (r4 == r5) goto L53
            if (r4 == r1) goto L2c
            r8 = 3
            if (r4 == r8) goto L53
            goto L7e
        L2c:
            float r1 = r8.getX()
            float r8 = r8.getY()
            float r4 = r7.f14980c1
            float r6 = r7.f14982e1
            float r6 = r1 - r6
            float r6 = java.lang.Math.abs(r6)
            float r4 = r4 + r6
            r7.f14980c1 = r4
            float r4 = r7.f14981d1
            float r6 = r7.f14983f1
            float r6 = r8 - r6
            float r6 = java.lang.Math.abs(r6)
            float r4 = r4 + r6
            r7.f14981d1 = r4
            r7.f14982e1 = r1
            r7.f14983f1 = r8
            goto L7e
        L53:
            r7.f14984g1 = r2
            goto L7e
        L56:
            r1 = 0
            r7.f14981d1 = r1
            r7.f14980c1 = r1
            float r1 = r8.getX()
            r7.f14982e1 = r1
            float r8 = r8.getY()
            r7.f14983f1 = r8
            android.view.ViewParent r8 = r7.getParent()
        L6b:
            boolean r1 = r8 instanceof android.view.View
            if (r1 == 0) goto L7e
            boolean r1 = r8 instanceof com.alibaba.felin.core.recycler.ExtendedRecyclerView
            if (r1 == 0) goto L79
            com.alibaba.felin.core.recycler.ExtendedRecyclerView r8 = (com.alibaba.felin.core.recycler.ExtendedRecyclerView) r8
            r8.m18263L1()
            goto L7e
        L79:
            android.view.ViewParent r8 = r8.getParent()
            goto L6b
        L7e:
            if (r0 != 0) goto L81
            goto L9c
        L81:
            if (r3 == 0) goto L9c
            boolean r8 = r7.f14984g1
            if (r8 == 0) goto L9c
            float r8 = r7.f14981d1
            float r0 = r7.f14980c1
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 > 0) goto L92
            r7.m11773G1()
        L92:
            float r8 = r7.f14981d1
            float r0 = r7.f14980c1
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 <= 0) goto L9b
            return r5
        L9b:
            return r2
        L9c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.core.recycler.ExtendedRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        try {
            super.onLayout(z11, i11, i12, i13, i14);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null || (adapter instanceof C4348b) || (this.f14977Z0.getChildCount() <= 0 && this.f14978a1.getChildCount() <= 0)) {
            super.setAdapter(adapter);
        } else {
            super.setAdapter(new C4348b(this.f14977Z0, this.f14978a1, adapter, this));
        }
    }

    public void setEmptyView(View view) {
        this.f14979b1 = view;
        view.setVisibility(getRealItemCount() == 0 ? 0 : 8);
    }

    public ExtendedRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExtendedRecyclerView(Context context) {
        this(context, null);
    }
}
