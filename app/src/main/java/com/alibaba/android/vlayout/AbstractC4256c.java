package com.alibaba.android.vlayout;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.alibaba.android.vlayout.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4256c {

    /* renamed from: a */
    public final ExposeLinearLayoutManagerEx f14477a;

    /* renamed from: b */
    public int f14478b;

    /* renamed from: com.alibaba.android.vlayout.c$a */
    public static class a extends AbstractC4256c {
        public a(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
            super(exposeLinearLayoutManagerEx, null);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: d */
        public int mo17947d(View view) {
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).rightMargin : this.f14477a.getDecoratedRight(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: e */
        public int mo17948e(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin : this.f14477a.getDecoratedMeasuredWidth(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: f */
        public int mo17949f(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f14477a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin;
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: g */
        public int mo17950g(View view) {
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).leftMargin : this.f14477a.getDecoratedLeft(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: h */
        public int mo17951h() {
            return this.f14477a.getWidth();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: i */
        public int mo17952i() {
            return this.f14477a.getWidth() - this.f14477a.getPaddingRight();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: j */
        public int mo17953j() {
            return this.f14477a.getPaddingRight();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: k */
        public int mo17954k() {
            return this.f14477a.getPaddingLeft();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: l */
        public int mo17955l() {
            return (this.f14477a.getWidth() - this.f14477a.getPaddingLeft()) - this.f14477a.getPaddingRight();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: n */
        public void mo17957n(int i11) {
            this.f14477a.offsetChildrenHorizontal(i11);
        }
    }

    /* renamed from: com.alibaba.android.vlayout.c$b */
    public static class b extends AbstractC4256c {
        public b(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
            super(exposeLinearLayoutManagerEx, null);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: d */
        public int mo17947d(View view) {
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).bottomMargin : this.f14477a.getDecoratedBottom(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: e */
        public int mo17948e(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin : this.f14477a.getDecoratedMeasuredHeight(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: f */
        public int mo17949f(View view) {
            RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
            return this.f14477a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin;
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: g */
        public int mo17950g(View view) {
            return !this.f14477a.isEnableMarginOverLap() ? this.f14477a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) view.getLayoutParams())).topMargin : this.f14477a.getDecoratedTop(view);
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: h */
        public int mo17951h() {
            return this.f14477a.getHeight();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: i */
        public int mo17952i() {
            return this.f14477a.getHeight() - this.f14477a.getPaddingBottom();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: j */
        public int mo17953j() {
            return this.f14477a.getPaddingBottom();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: k */
        public int mo17954k() {
            return this.f14477a.getPaddingTop();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: l */
        public int mo17955l() {
            return (this.f14477a.getHeight() - this.f14477a.getPaddingTop()) - this.f14477a.getPaddingBottom();
        }

        @Override // com.alibaba.android.vlayout.AbstractC4256c
        /* renamed from: n */
        public void mo17957n(int i11) {
            this.f14477a.offsetChildrenVertical(i11);
        }
    }

    public /* synthetic */ AbstractC4256c(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, a aVar) {
        this(exposeLinearLayoutManagerEx);
    }

    /* renamed from: a */
    public static AbstractC4256c m17944a(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        return new a(exposeLinearLayoutManagerEx);
    }

    /* renamed from: b */
    public static AbstractC4256c m17945b(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, int i11) {
        if (i11 == 0) {
            return m17944a(exposeLinearLayoutManagerEx);
        }
        if (i11 == 1) {
            return m17946c(exposeLinearLayoutManagerEx);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: c */
    public static AbstractC4256c m17946c(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        return new b(exposeLinearLayoutManagerEx);
    }

    /* renamed from: d */
    public abstract int mo17947d(View view);

    /* renamed from: e */
    public abstract int mo17948e(View view);

    /* renamed from: f */
    public abstract int mo17949f(View view);

    /* renamed from: g */
    public abstract int mo17950g(View view);

    /* renamed from: h */
    public abstract int mo17951h();

    /* renamed from: i */
    public abstract int mo17952i();

    /* renamed from: j */
    public abstract int mo17953j();

    /* renamed from: k */
    public abstract int mo17954k();

    /* renamed from: l */
    public abstract int mo17955l();

    /* renamed from: m */
    public int m17956m() {
        if (Integer.MIN_VALUE == this.f14478b) {
            return 0;
        }
        return mo17955l() - this.f14478b;
    }

    /* renamed from: n */
    public abstract void mo17957n(int i11);

    /* renamed from: o */
    public void m17958o() {
        this.f14478b = mo17955l();
    }

    public AbstractC4256c(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        this.f14478b = Integer.MIN_VALUE;
        this.f14477a = exposeLinearLayoutManagerEx;
    }
}
