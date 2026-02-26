package com.fusion.engine.atom.lazylist;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.utils.AbstractC8661e;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16875c;
import uy.AbstractC22301e;

/* renamed from: com.fusion.engine.atom.lazylist.d */
/* loaded from: classes.dex */
public final class C8614d implements InterfaceC16875c {

    /* renamed from: a */
    public final WeakReference f26737a;

    public C8614d(WeakReference recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.f26737a = recyclerView;
    }

    @Override // p310iw.InterfaceC16875c
    /* renamed from: a */
    public void mo32673a(int i11) {
        RecyclerView recyclerView = (RecyclerView) this.f26737a.get();
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPosition(i11);
        }
    }

    @Override // p310iw.InterfaceC16875c
    /* renamed from: b */
    public void mo32674b(int i11, AbstractC22301e.b offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        RecyclerView recyclerView = (RecyclerView) this.f26737a.get();
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LazyListLayoutManager lazyListLayoutManager = layoutManager instanceof LazyListLayoutManager ? (LazyListLayoutManager) layoutManager : null;
            if (lazyListLayoutManager != null) {
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                lazyListLayoutManager.scrollToPositionWithOffset(i11, -AbstractC8661e.m32804f(offset, context));
            }
        }
    }

    @Override // p310iw.InterfaceC16875c
    /* renamed from: c */
    public void mo32675c(int i11) {
        RecyclerView recyclerView = (RecyclerView) this.f26737a.get();
        if (recyclerView != null) {
            recyclerView.m11758B1(i11);
        }
    }

    @Override // p310iw.InterfaceC16875c
    /* renamed from: d */
    public void mo32676d(int i11, AbstractC22301e.b offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        RecyclerView recyclerView = (RecyclerView) this.f26737a.get();
        if (recyclerView != null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            m32677e(recyclerView, i11, AbstractC8661e.m32804f(offset, context));
        }
    }

    /* renamed from: e */
    public final void m32677e(RecyclerView recyclerView, int i11, int i12) {
        RecyclerView recyclerView2 = (RecyclerView) this.f26737a.get();
        RecyclerView.LayoutManager layoutManager = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
        LazyListLayoutManager lazyListLayoutManager = layoutManager instanceof LazyListLayoutManager ? (LazyListLayoutManager) layoutManager : null;
        if (lazyListLayoutManager != null) {
            lazyListLayoutManager.m32670T(recyclerView, i11, i12);
        }
    }

    @Override // p310iw.InterfaceC16875c
    public int getItemCount() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = (RecyclerView) this.f26737a.get();
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return 0;
        }
        return adapter.mo11122g();
    }
}
