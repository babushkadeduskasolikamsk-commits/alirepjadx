package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.fusion.engine.atom.lazylist.l */
/* loaded from: classes.dex */
public final class C8622l extends SwipeRefreshLayout implements InterfaceC8616f {

    /* renamed from: R */
    public final AbstractC8615e f26748R;

    /* renamed from: S */
    public boolean f26749S;

    /* renamed from: V */
    public final int f26750V;

    /* renamed from: W */
    public float f26751W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8622l(Context context, AbstractC8615e abstractC8615e, final Function0 onRefresh) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        this.f26748R = abstractC8615e;
        addView(abstractC8615e);
        if (abstractC8615e != null) {
            abstractC8615e.setNestedScrollingEnabled(false);
        }
        m32683D();
        setOnRefreshListener(new SwipeRefreshLayout.InterfaceC2817j() { // from class: com.fusion.engine.atom.lazylist.k
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC2817j
            /* renamed from: a */
            public final void mo13249a() {
                C8622l.m32682C(onRefresh);
            }
        });
        this.f26750V = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: C */
    public static final void m32682C(Function0 tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* renamed from: D */
    public final void m32683D() {
        AbstractC8615e abstractC8615e = this.f26748R;
        RecyclerView.LayoutManager layoutManager = abstractC8615e != null ? abstractC8615e.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        linearLayoutManager.setSmoothScrollbarEnabled(false);
    }

    /* renamed from: E */
    public final void m32684E(boolean z11) {
        if (m13236l() != z11) {
            setRefreshing(z11);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    /* renamed from: d */
    public boolean mo13230d() {
        if (this.f26749S) {
            return super.mo13230d();
        }
        return true;
    }

    @Nullable
    public final AbstractC8615e getRecyclerView() {
        return this.f26748R;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.f26751W = event.getX();
        } else if (action == 2 && Math.abs(event.getX() - this.f26751W) > this.f26750V) {
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // android.view.View
    public void setBackground(@Nullable Drawable drawable) {
        AbstractC8615e abstractC8615e = this.f26748R;
        if (abstractC8615e == null) {
            return;
        }
        abstractC8615e.setBackground(drawable);
    }

    @Override // android.view.View
    public void setClipToOutline(boolean z11) {
        super.setClipToOutline(z11);
        AbstractC8615e abstractC8615e = this.f26748R;
        if (abstractC8615e == null) {
            return;
        }
        abstractC8615e.setClipToOutline(z11);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.View
    public void setEnabled(boolean z11) {
        AbstractC8615e abstractC8615e = this.f26748R;
        if (abstractC8615e == null) {
            return;
        }
        abstractC8615e.setEnabled(z11);
    }

    @Override // android.view.View
    public void setLayoutParams(@Nullable ViewGroup.LayoutParams layoutParams) {
        AbstractC8615e abstractC8615e;
        super.setLayoutParams(layoutParams);
        if (layoutParams == null || (abstractC8615e = this.f26748R) == null) {
            return;
        }
        abstractC8615e.setLayoutParams(new ViewGroup.LayoutParams(layoutParams.width, layoutParams.height));
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        AbstractC8615e abstractC8615e = this.f26748R;
        if (abstractC8615e != null) {
            abstractC8615e.setPadding(i11, i12, i13, i14);
        }
    }

    public final void setPullToRefreshEnabled(boolean z11) {
        this.f26749S = z11;
    }
}
