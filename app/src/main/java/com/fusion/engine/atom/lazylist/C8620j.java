package com.fusion.engine.atom.lazylist;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import p310iw.C16874b;
import uy.AbstractC22301e;

/* renamed from: com.fusion.engine.atom.lazylist.j */
/* loaded from: classes.dex */
public final class C8620j extends RecyclerView.AbstractC2575q {

    /* renamed from: a */
    public C16874b f26746a;

    public C8620j(C16874b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.f26746a = state;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
    /* renamed from: b */
    public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
        float paddingLeft;
        float f11;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        if (linearLayoutManager instanceof LazyColumnStickyLayoutManager) {
            m32680d(recyclerView, (LazyColumnStickyLayoutManager) linearLayoutManager);
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0) {
            return;
        }
        this.f26746a.m55871f(iFindFirstVisibleItemPosition);
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            return;
        }
        int orientation = linearLayoutManager.getOrientation();
        if (orientation == 0) {
            paddingLeft = (-viewFindViewByPosition.getLeft()) + recyclerView.getPaddingLeft();
            f11 = Resources.getSystem().getDisplayMetrics().density;
        } else {
            if (orientation != 1) {
                return;
            }
            paddingLeft = (-viewFindViewByPosition.getTop()) + recyclerView.getPaddingTop();
            f11 = Resources.getSystem().getDisplayMetrics().density;
        }
        this.f26746a.m55872g(new AbstractC22301e.b.C23849b(paddingLeft / f11));
    }

    /* renamed from: c */
    public final void m32679c(C16874b c16874b) {
        Intrinsics.checkNotNullParameter(c16874b, "<set-?>");
        this.f26746a = c16874b;
    }

    /* renamed from: d */
    public final void m32680d(RecyclerView recyclerView, LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager) {
        float paddingLeft;
        float f11;
        int iM32688X = lazyColumnStickyLayoutManager.m32688X();
        if (iM32688X == -1) {
            iM32688X = lazyColumnStickyLayoutManager.findFirstVisibleItemPosition();
        }
        this.f26746a.m55871f(iM32688X);
        View viewFindViewByPosition = lazyColumnStickyLayoutManager.findViewByPosition(iM32688X);
        if (viewFindViewByPosition == null) {
            return;
        }
        int orientation = lazyColumnStickyLayoutManager.getOrientation();
        if (orientation == 0) {
            paddingLeft = (-viewFindViewByPosition.getLeft()) + recyclerView.getPaddingLeft();
            f11 = Resources.getSystem().getDisplayMetrics().density;
        } else {
            if (orientation != 1) {
                return;
            }
            paddingLeft = (-viewFindViewByPosition.getTop()) + recyclerView.getPaddingTop();
            f11 = Resources.getSystem().getDisplayMetrics().density;
        }
        this.f26746a.m55872g(new AbstractC22301e.b.C23849b(paddingLeft / f11));
    }
}
