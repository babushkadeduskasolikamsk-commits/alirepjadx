package com.aliexpress.aer.home.fusion.column;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.LazyListLayoutManager;
import com.fusion.engine.render.Rendering;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8842e;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8843f;
import fj.AbstractC14504b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import l90.C18898b;
import uy.AbstractC22301e;
import uy.C22302f;

/* renamed from: com.aliexpress.aer.home.fusion.column.d */
/* loaded from: classes.dex */
public final class C5511d extends ViewRendering {

    /* renamed from: d */
    public static final C5511d f18915d = new C5511d();

    /* renamed from: X */
    public static final Unit m22291X(View view, AbstractC8853p abstractC8853p) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abstractC8853p, "<unused var>");
        f18915d.m22300V(view);
        return Unit.INSTANCE;
    }

    /* renamed from: Y */
    public static final Unit m22292Y(View view, AbstractC8853p abstractC8853p) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abstractC8853p, "<unused var>");
        f18915d.m22300V(view);
        return Unit.INSTANCE;
    }

    /* renamed from: a0 */
    public static final void m22293a0(C18898b c18898b) {
        C22302f c22302fM33300a = c18898b.m60753F().m33300a();
        if (c22302fM33300a != null) {
            c22302fM33300a.m71179b();
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo22294A(C5508a0 view, C18898b node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo22294A(view, node);
        m22299U(view.getScrollView$module_aer_home_fusion_release(), node);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public C5508a0 mo22295B(FusionView fusionView, C18898b node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C5508a0(context, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: U */
    public final void m22299U(HomeVerticalScrollView homeVerticalScrollView, C18898b c18898b) {
        if (c18898b.m60751D() != null) {
            homeVerticalScrollView.setOnScrollChangeListener(new C5530w(c18898b));
        }
        if (c18898b.m60752E() != null) {
            homeVerticalScrollView.setOnScrollChangeListener(new C5531x(c18898b));
        }
    }

    /* renamed from: V */
    public final void m22300V(View view) {
        ViewGroup viewGroupM51049a;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || (viewGroupM51049a = AbstractC14504b.m51049a(viewGroup)) == null) {
            return;
        }
        RecyclerView recyclerView = viewGroupM51049a instanceof RecyclerView ? (RecyclerView) viewGroupM51049a : null;
        Object layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LazyListLayoutManager lazyListLayoutManager = layoutManager instanceof LazyListLayoutManager ? (LazyListLayoutManager) layoutManager : null;
        viewGroupM51049a.setOverScrollMode(2);
        if (recyclerView != null && (lazyListLayoutManager != null || recyclerView.getLayoutManager() == null)) {
            Context context = ((ViewGroup) view).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setLayoutManager(new LazyListLayoutManager(recyclerView, context, 1, false, true));
        }
        if (viewGroupM51049a.getLayoutParams() == null) {
            viewGroupM51049a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        }
    }

    /* renamed from: W */
    public final void m22301W(C5508a0 c5508a0, C18898b c18898b, FusionView fusionView) {
        if (c18898b.mo33277B().m33293d()) {
            List<AbstractC8842e.b> list = (List) c18898b.mo33277B().m33290a().getValue();
            int iM22276w0 = c5508a0.getScrollView$module_aer_home_fusion_release().m22276w0();
            if (list.isEmpty()) {
                if (iM22276w0 > 0) {
                    c5508a0.getScrollView$module_aer_home_fusion_release().m22265k1();
                    return;
                }
                return;
            }
            if (iM22276w0 == 0) {
                for (AbstractC8842e.b bVar : list) {
                    FusionView fusionView2 = fusionView;
                    View viewM32770a = Rendering.f26812a.m32770a(null, fusionView2, c18898b.m33360h(), bVar.m33297c(), bVar.m33296b(), new Function2() { // from class: com.aliexpress.aer.home.fusion.column.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C5511d.m22291X((View) obj, (AbstractC8853p) obj2);
                        }
                    });
                    if (viewM32770a != null) {
                        c5508a0.getScrollView$module_aer_home_fusion_release().m22272r0(viewM32770a);
                    }
                    fusionView = fusionView2;
                }
                return;
            }
            List list2 = list;
            if (list2.size() == iM22276w0) {
                return;
            }
            if (list2.size() < iM22276w0) {
                IntRange intRangeUntil = RangesKt.until(list2.size(), iM22276w0);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(c5508a0.getScrollView$module_aer_home_fusion_release().m22260O0(((IntIterator) it).nextInt()));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c5508a0.getScrollView$module_aer_home_fusion_release().m22266l1((View) it2.next());
                }
            }
            int iM22276w02 = c5508a0.getScrollView$module_aer_home_fusion_release().m22276w0();
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AbstractC8842e.b bVar2 = (AbstractC8842e.b) obj;
                View viewM22260O0 = i11 < iM22276w02 ? c5508a0.getScrollView$module_aer_home_fusion_release().m22260O0(i11) : null;
                View viewM32770a2 = Rendering.f26812a.m32770a(viewM22260O0, fusionView, c18898b.m33360h(), bVar2.m33297c(), bVar2.m33296b(), new Function2() { // from class: com.aliexpress.aer.home.fusion.column.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return C5511d.m22292Y((View) obj2, (AbstractC8853p) obj3);
                    }
                });
                if (viewM32770a2 != null && viewM32770a2 != viewM22260O0) {
                    c5508a0.getScrollView$module_aer_home_fusion_release().m22272r0(viewM32770a2);
                    if (viewM22260O0 != null) {
                        arrayList2.add(Integer.valueOf(i11));
                    }
                }
                i11 = i12;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(c5508a0.getScrollView$module_aer_home_fusion_release().m22260O0(((Number) it3.next()).intValue()));
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                c5508a0.getScrollView$module_aer_home_fusion_release().m22266l1((View) it4.next());
            }
        }
    }

    /* renamed from: Z */
    public final void m22302Z(C5508a0 c5508a0, final C18898b c18898b) {
        C8843f.a aVarM60753F = c18898b.m60753F();
        InterfaceC8816f interfaceC8816fM33302c = aVarM60753F.m33302c();
        if (interfaceC8816fM33302c.mo33159c()) {
            c5508a0.m22287D(((Boolean) interfaceC8816fM33302c.getValue()).booleanValue());
        }
        InterfaceC8816f interfaceC8816fM33301b = aVarM60753F.m33301b();
        if (interfaceC8816fM33301b.mo33159c()) {
            c5508a0.setPullToRefreshEnabled(((Boolean) interfaceC8816fM33301b.getValue()).booleanValue());
        }
        c5508a0.setOnRefreshListener(new SwipeRefreshLayout.InterfaceC2817j() { // from class: com.aliexpress.aer.home.fusion.column.a
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC2817j
            /* renamed from: a */
            public final void mo13249a() {
                C5511d.m22293a0(c18898b);
            }
        });
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void mo32580V(C5508a0 view, C18898b node, FusionView fusionView) {
        AbstractC22301e abstractC22301e;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        if (node.m60754G().mo33159c() && (abstractC22301e = (AbstractC22301e) node.m60754G().getValue()) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.getScrollView$module_aer_home_fusion_release().setTabsStickyOffset(AbstractC8661e.m32805g(abstractC22301e, context));
        }
        m22301W(view, node, fusionView);
        m22302Z(view, node);
    }
}
