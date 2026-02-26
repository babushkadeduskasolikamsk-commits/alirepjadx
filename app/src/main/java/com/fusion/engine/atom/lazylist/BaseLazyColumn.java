package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyLayoutManager;
import com.fusion.engine.utils.C8670n;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.C8843f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p044bx.C3459a;
import tw.C21949c;
import uy.C22302f;

/* loaded from: classes.dex */
public abstract class BaseLazyColumn extends LazyList {
    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: k0 */
    public void mo32614k0(C3459a decorator, View view, int i11) {
        Intrinsics.checkNotNullParameter(decorator, "decorator");
        Intrinsics.checkNotNullParameter(view, "view");
        C3459a.m15355k(decorator, m32629V(view), i11, 0, 4, null);
    }

    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public LazyListAdapter mo32612X(AbstractC8615e recyclerView, FusionView fusionView, C8843f node, View view) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        LazyListAdapter lazyListAdapter = adapter instanceof LazyListAdapter ? (LazyListAdapter) adapter : null;
        return lazyListAdapter == null ? node.m33299S() ? new C21949c(recyclerView, fusionView, node.m33360h().getLogger(), new C8670n(view), (Boolean) node.mo33222N().getValue()) : super.mo32612X(recyclerView, fusionView, node, view) : lazyListAdapter;
    }

    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public InterfaceC8616f mo32613Y(FusionView fusionView, C8843f node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return m32620q0(new C8623m(context, fusionView.getIsAutoMeasureEnabled()), fusionView, node);
    }

    /* renamed from: o0 */
    public final void m32618o0(View view, C8843f c8843f) {
        C8622l c8622l = view instanceof C8622l ? (C8622l) view : null;
        if (c8622l != null) {
            C8843f.a aVarM33298R = c8843f.m33298R();
            InterfaceC8816f interfaceC8816fM33302c = aVarM33298R.m33302c();
            if (interfaceC8816fM33302c.mo33159c()) {
                c8622l.m32684E(((Boolean) interfaceC8816fM33302c.getValue()).booleanValue());
            }
            InterfaceC8816f interfaceC8816fM33301b = aVarM33298R.m33301b();
            if (interfaceC8816fM33301b.mo33159c()) {
                c8622l.setPullToRefreshEnabled(((Boolean) interfaceC8816fM33301b.getValue()).booleanValue());
            }
        }
    }

    @Override // com.fusion.engine.atom.lazylist.LazyList
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void mo22296O(View view, C8843f node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo22296O(view, node, fusionView);
        m32618o0(view, node);
        if (node.m33299S()) {
            AbstractC8615e abstractC8615eM32629V = m32629V(view);
            RecyclerView.Adapter adapter = abstractC8615eM32629V.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.fusion.engine.atom.lazylist.sticky.LazyColumnStickyAdapter");
            C21949c c21949c = (C21949c) adapter;
            RecyclerView.LayoutManager layoutManager = abstractC8615eM32629V.getLayoutManager();
            LazyColumnStickyLayoutManager lazyColumnStickyLayoutManager = layoutManager instanceof LazyColumnStickyLayoutManager ? (LazyColumnStickyLayoutManager) layoutManager : null;
            if (lazyColumnStickyLayoutManager == null) {
                Context context = fusionView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                lazyColumnStickyLayoutManager = new LazyColumnStickyLayoutManager(abstractC8615eM32629V, context, c21949c, fusionView.getIsAutoMeasureEnabled());
            }
            if (abstractC8615eM32629V.getLayoutManager() != lazyColumnStickyLayoutManager) {
                abstractC8615eM32629V.setLayoutManager(lazyColumnStickyLayoutManager);
            }
        }
    }

    /* renamed from: q0 */
    public final InterfaceC8616f m32620q0(AbstractC8615e abstractC8615e, FusionView fusionView, final C8843f node) {
        Intrinsics.checkNotNullParameter(abstractC8615e, "<this>");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        if (!node.m33298R().m33303d()) {
            return abstractC8615e;
        }
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C8622l(context, abstractC8615e, new Function0<Unit>() { // from class: com.fusion.engine.atom.lazylist.BaseLazyColumn$wrapWithPullToRefreshIfNeeded$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C22302f c22302fM33300a = node.m33298R().m33300a();
                if (c22302fM33300a != null) {
                    c22302fM33300a.m71179b();
                }
            }
        });
    }
}
