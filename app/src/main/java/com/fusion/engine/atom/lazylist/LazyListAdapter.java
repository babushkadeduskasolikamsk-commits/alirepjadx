package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fusion.C8775g;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8553a;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.Rendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8671o;
import com.fusion.engine.utils.C8670n;
import com.fusion.engine.utils.C8673q;
import com.fusion.engine.utils.InterfaceC8669m;
import com.fusion.engine.utils.TestIdsGenerationUtilsKt;
import com.fusion.functions.C8682a;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.C8847j;
import com.fusion.nodes.standard.LazyListNode;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import ea0.C14208h;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18805o;
import org.jetbrains.annotations.NotNull;
import uy.AbstractC22301e;
import uy.C22303g;

/* loaded from: classes.dex */
public class LazyListAdapter extends RecyclerView.Adapter implements InterfaceC18805o.a, View.OnAttachStateChangeListener {

    /* renamed from: k */
    public static final C8608a f26717k = new C8608a(null);

    /* renamed from: d */
    public final RecyclerView f26718d;

    /* renamed from: e */
    public final FusionView f26719e;

    /* renamed from: f */
    public final C14208h f26720f;

    /* renamed from: g */
    public final InterfaceC8669m f26721g;

    /* renamed from: h */
    public Boolean f26722h;

    /* renamed from: i */
    public C8846i f26723i;

    /* renamed from: j */
    public InterfaceC8553a f26724j;

    public class CellWrapperLayout extends FrameLayout {

        /* renamed from: a */
        public Integer f26725a;

        /* renamed from: b */
        public View f26726b;

        /* renamed from: c */
        public C8847j f26727c;

        /* renamed from: d */
        public boolean f26728d;

        /* renamed from: e */
        public final /* synthetic */ LazyListAdapter f26729e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CellWrapperLayout(LazyListAdapter lazyListAdapter, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f26729e = lazyListAdapter;
            setClipToPadding(false);
            setClipChildren(false);
            RecyclerView.LayoutManager layoutManager = lazyListAdapter.f26718d.getLayoutManager();
            setLayoutParams(layoutManager != null ? layoutManager.generateDefaultLayoutParams() : null);
        }

        /* renamed from: k */
        public static /* synthetic */ void m32658k(CellWrapperLayout cellWrapperLayout, View view, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2, InterfaceC8816f interfaceC8816f3, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayoutParams");
            }
            if ((i11 & 8) != 0) {
                interfaceC8816f3 = null;
            }
            cellWrapperLayout.m32666j(view, interfaceC8816f, interfaceC8816f2, interfaceC8816f3);
        }

        /* renamed from: c */
        public final void m32659c(int i11, C8847j item) {
            long jUptimeMillis;
            Intrinsics.checkNotNullParameter(item, "item");
            this.f26727c = item;
            this.f26725a = Integer.valueOf(i11);
            if (isAttachedToWindow()) {
                if (this.f26729e.f26720f != null) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                    C14208h.m50247e(this.f26729e.f26720f, "CellWrapperLayout.bind(START): pos=" + i11 + ", item[key=" + item.m33344j() + ", factory=" + item.m33343i().getClass().getSimpleName() + "]", null, null, 6, null);
                } else {
                    jUptimeMillis = 0;
                }
                LazyListAdapter lazyListAdapter = this.f26729e;
                C8775g c8775gM32936b = C8775g.f27107e.m32936b(true);
                try {
                    View viewM32770a = Rendering.f26812a.m32770a(this.f26726b, lazyListAdapter.f26719e, item.m33342h(), item.m33345k(), item.m33343i(), new Function2<View, AbstractC8853p, Unit>() { // from class: com.fusion.engine.atom.lazylist.LazyListAdapter$CellWrapperLayout$bind$1$renderedView$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(View view, AbstractC8853p abstractC8853p) {
                            invoke2(view, abstractC8853p);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull View view, @NotNull AbstractC8853p node) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(node, "node");
                            this.this$0.mo32665i(view, node);
                        }
                    });
                    if (viewM32770a == null) {
                        viewM32770a = new Space(getContext());
                        viewM32770a.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
                    }
                    if (this.f26726b != viewM32770a) {
                        this.f26726b = viewM32770a;
                        removeAllViews();
                        addView(viewM32770a);
                    }
                    Unit unit = Unit.INSTANCE;
                    c8775gM32936b.m32932f();
                    c8775gM32936b.m32930a();
                    m32667l(this, i11);
                    m32661e();
                    if (this.f26729e.f26720f != null) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        C14208h.m50247e(this.f26729e.f26720f, "CellWrapperLayout.bind(END)[took=" + jUptimeMillis2 + "ms]: pos=" + i11 + ", item[key=" + item.m33344j() + ", factory=" + item.m33343i().getClass().getSimpleName() + "]", null, null, 6, null);
                    }
                } catch (Throwable th2) {
                    c8775gM32936b.m32930a();
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public final void m32660d(int i11) {
            this.f26727c = null;
            this.f26725a = Integer.valueOf(i11);
            this.f26726b = null;
            removeAllViews();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = 0;
            }
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.height = 0;
        }

        /* renamed from: e */
        public final void m32661e() {
            View view = this.f26726b;
            if (view == null) {
                return;
            }
            boolean z11 = view.getVisibility() == 0;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            int i11 = -2;
            if (layoutParams2 != null) {
                layoutParams2.width = (z11 && layoutParams != null && layoutParams.width == -1) ? -1 : -2;
            }
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            if (layoutParams3 == null) {
                return;
            }
            if (z11 && layoutParams != null && layoutParams.height == -1) {
                i11 = -1;
            }
            layoutParams3.height = i11;
        }

        /* renamed from: f */
        public final boolean m32662f() {
            View view = this.f26726b;
            return view != null && view.getVisibility() == 0;
        }

        /* renamed from: g */
        public final void m32663g(boolean z11) {
            if (this.f26728d == z11) {
                return;
            }
            this.f26728d = z11;
            C8847j c8847j = this.f26727c;
            if (c8847j != null) {
                if (z11) {
                    c8847j.m33346l();
                } else {
                    if (z11) {
                        return;
                    }
                    c8847j.m33347m();
                }
            }
        }

        /* renamed from: h */
        public final void m32664h() {
            C8847j c8847j = this.f26727c;
            if (c8847j == null) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = this.f26729e.f26718d.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int decoratedTop = linearLayoutManager.getOrientation() == 1 ? linearLayoutManager.getDecoratedTop(this) : linearLayoutManager.getDecoratedLeft(this);
            C8673q c8673q = C8673q.f26830a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c8847j.m33348n(decoratedTop / c8673q.m32822a(context));
        }

        /* renamed from: i */
        public void mo32665i(View childView, AbstractC8853p childNode) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            Intrinsics.checkNotNullParameter(childNode, "childNode");
            AbstractC8853p.a aVarMo33037j = childNode.mo33037j();
            m32666j(childView, aVarMo33037j.m33379e(), aVarMo33037j.m33376b(), Intrinsics.areEqual(this.f26729e.m32650Q(), Boolean.TRUE) ? aVarMo33037j.m33377c() : null);
        }

        /* renamed from: j */
        public final void m32666j(View childView, InterfaceC8816f width, InterfaceC8816f height, InterfaceC8816f interfaceC8816f) {
            boolean z11;
            Intrinsics.checkNotNullParameter(childView, "childView");
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
            Context context = childView.getContext();
            ViewGroup.LayoutParams layoutParams = childView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            boolean z12 = true;
            if (marginLayoutParams == null) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                z11 = true;
            } else {
                z11 = false;
            }
            Intrinsics.checkNotNull(context);
            boolean z13 = m32668m(marginLayoutParams, interfaceC8816f, context) || z11;
            AbstractC22301e abstractC22301e = (AbstractC22301e) width.getValue();
            int iM32805g = abstractC22301e != null ? AbstractC8661e.m32805g(abstractC22301e, context) : -2;
            if (iM32805g != marginLayoutParams.width) {
                marginLayoutParams.width = iM32805g;
                z13 = true;
            }
            AbstractC22301e abstractC22301e2 = (AbstractC22301e) height.getValue();
            int iM32805g2 = abstractC22301e2 != null ? AbstractC8661e.m32805g(abstractC22301e2, context) : -2;
            if (iM32805g2 != marginLayoutParams.height) {
                marginLayoutParams.height = iM32805g2;
            } else {
                z12 = z13;
            }
            if (z12) {
                childView.setLayoutParams(marginLayoutParams);
            }
        }

        /* renamed from: l */
        public final void m32667l(View view, int i11) {
            List listListOf;
            if (this.f26729e.f26719e.getIsTestIdsGenerationEnabled()) {
                String strMo32818b = this.f26729e.f26721g.mo32818b();
                if (strMo32818b == null || strMo32818b.length() == 0) {
                    AbstractC8671o.m32820b(view, i11 + "-" + this.f26729e.f26721g.mo32817a());
                    listListOf = CollectionsKt.listOf(Integer.valueOf(i11));
                } else {
                    listListOf = TestIdsGenerationUtilsKt.m32789a(strMo32818b);
                    listListOf.add(Integer.valueOf(i11));
                }
                if (view instanceof ViewGroup) {
                    TestIdsGenerationUtilsKt.m32791c((ViewGroup) view, listListOf);
                }
            }
        }

        /* renamed from: m */
        public final boolean m32668m(ViewGroup.MarginLayoutParams marginLayoutParams, InterfaceC8816f interfaceC8816f, Context context) {
            boolean z11;
            AbstractC22301e.b bVarM71184c;
            AbstractC22301e.b bVarM71183b;
            AbstractC22301e.b bVarM71182a;
            AbstractC22301e.b bVarM71185d;
            int iM32804f = 0;
            if (interfaceC8816f == null) {
                return false;
            }
            C22303g c22303g = (C22303g) interfaceC8816f.getValue();
            int iM32804f2 = (c22303g == null || (bVarM71185d = c22303g.m71185d()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71185d, context);
            if (iM32804f2 != marginLayoutParams.topMargin) {
                marginLayoutParams.topMargin = iM32804f2;
                z11 = true;
            } else {
                z11 = false;
            }
            C22303g c22303g2 = (C22303g) interfaceC8816f.getValue();
            int iM32804f3 = (c22303g2 == null || (bVarM71182a = c22303g2.m71182a()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71182a, context);
            if (iM32804f3 != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iM32804f3;
                z11 = true;
            }
            C22303g c22303g3 = (C22303g) interfaceC8816f.getValue();
            int iM32804f4 = (c22303g3 == null || (bVarM71183b = c22303g3.m71183b()) == null) ? 0 : AbstractC8661e.m32804f(bVarM71183b, context);
            if (iM32804f4 != marginLayoutParams.leftMargin) {
                marginLayoutParams.leftMargin = iM32804f4;
                z11 = true;
            }
            C22303g c22303g4 = (C22303g) interfaceC8816f.getValue();
            if (c22303g4 != null && (bVarM71184c = c22303g4.m71184c()) != null) {
                iM32804f = AbstractC8661e.m32804f(bVarM71184c, context);
            }
            if (iM32804f == marginLayoutParams.rightMargin) {
                return z11;
            }
            marginLayoutParams.rightMargin = iM32804f;
            return true;
        }

        @Override // android.view.View
        public void offsetLeftAndRight(int i11) {
            super.offsetLeftAndRight(i11);
            m32664h();
        }

        @Override // android.view.View
        public void offsetTopAndBottom(int i11) {
            super.offsetTopAndBottom(i11);
            m32664h();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            Integer num = this.f26725a;
            if (num != null) {
                int iIntValue = num.intValue();
                C8847j c8847j = this.f26727c;
                if (c8847j == null) {
                    return;
                }
                m32659c(iIntValue, c8847j);
            }
        }

        @Override // android.view.View, android.view.ViewParent
        public void requestLayout() {
            ViewNodeFactory viewNodeFactoryM33343i;
            m32661e();
            super.requestLayout();
            if (!isAttachedToWindow() || this.f26726b == null || this.f26729e.f26718d.m11766E0()) {
                return;
            }
            C14208h c14208h = this.f26729e.f26720f;
            if (c14208h != null) {
                Integer num = this.f26725a;
                C8847j c8847j = this.f26727c;
                String simpleName = null;
                Object objM33344j = c8847j != null ? c8847j.m33344j() : null;
                C8847j c8847j2 = this.f26727c;
                if (c8847j2 != null && (viewNodeFactoryM33343i = c8847j2.m33343i()) != null) {
                    simpleName = viewNodeFactoryM33343i.getClass().getSimpleName();
                }
                C14208h.m50247e(c14208h, "CellWrapperLayout requests animation for: pos=" + num + ", item[key=" + objM33344j + ", factory=" + simpleName + "]", null, null, 6, null);
            }
            RecyclerView.LayoutManager layoutManager = this.f26729e.f26718d.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.requestSimpleAnimationsInNextLayout();
            }
        }
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyListAdapter$a */
    public static final class C8608a {
        public /* synthetic */ C8608a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C8608a() {
        }
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyListAdapter$b */
    public static final class C8609b extends RecyclerView.AbstractC2584z {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8609b(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    public LazyListAdapter(RecyclerView recyclerView, FusionView fusionView, C14208h c14208h, InterfaceC8669m idsHolder, Boolean bool) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(idsHolder, "idsHolder");
        this.f26718d = recyclerView;
        this.f26719e = fusionView;
        this.f26720f = c14208h;
        this.f26721g = idsHolder;
        this.f26722h = bool;
        this.f26723i = new C8846i(CollectionsKt.emptyList(), 0, 2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: A */
    public void mo11667A(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.mo11667A(recyclerView);
        recyclerView.removeOnAttachStateChangeListener(this);
    }

    /* renamed from: N */
    public final void m32647N(List additions, C8846i list, FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(additions, "additions");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        for (C8682a c8682a : this.f26723i.m33328i(additions, fusionContext)) {
            m11894t(c8682a.m32879b(), c8682a.m32878a());
        }
        this.f26723i = list;
    }

    /* renamed from: O */
    public CellWrapperLayout mo32648O(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CellWrapperLayout(this, context);
    }

    /* renamed from: P */
    public final C8846i m32649P() {
        return this.f26723i;
    }

    /* renamed from: Q */
    public final Boolean m32650Q() {
        return this.f26722h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo11318x(C8609b holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.f9228a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.fusion.engine.atom.lazylist.LazyListAdapter.CellWrapperLayout");
        CellWrapperLayout cellWrapperLayout = (CellWrapperLayout) view;
        C8847j c8847jM33332p = this.f26723i.m33332p(i11);
        if (c8847jM33332p == null) {
            cellWrapperLayout.m32660d(i11);
            return;
        }
        C14208h c14208h = this.f26720f;
        if (c14208h != null) {
            C14208h.m50247e(c14208h, "onBindViewHolder: pos=" + i11 + ", type=" + holder.m12113m() + ", item[key=" + c8847jM33332p.m33344j() + ", factory=" + c8847jM33332p.m33343i().getClass().getSimpleName() + "]", null, null, 6, null);
        }
        cellWrapperLayout.m32659c(i11, c8847jM33332p);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public C8609b mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C14208h c14208h = this.f26720f;
        if (c14208h != null) {
            C14208h.m50247e(c14208h, "onCreateViewHolder: type=" + i11, null, null, 6, null);
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C8609b(mo32648O(context));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public void mo11669C(C8609b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.f9228a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.fusion.engine.atom.lazylist.LazyListAdapter.CellWrapperLayout");
        ((CellWrapperLayout) view).m32663g(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo11670D(C8609b holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.f9228a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.fusion.engine.atom.lazylist.LazyListAdapter.CellWrapperLayout");
        ((CellWrapperLayout) view).m32663g(false);
    }

    /* renamed from: V */
    public final void m32654V(Boolean bool) {
        this.f26722h = bool;
    }

    /* renamed from: W */
    public final boolean m32655W(C8846i list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C8846i c8846i = this.f26723i;
        if (c8846i == list) {
            return false;
        }
        boolean zM33331o = c8846i.m33331o(list);
        InterfaceC8553a interfaceC8553a = this.f26724j;
        boolean z11 = interfaceC8553a != null;
        if (interfaceC8553a != null) {
            interfaceC8553a.mo32444a();
        }
        this.f26724j = null;
        this.f26723i = list;
        if (this.f26718d.isAttachedToWindow()) {
            this.f26724j = list.m33325b(this);
        }
        if (zM33331o && z11) {
            return false;
        }
        m11887m();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: g */
    public int mo11122g() {
        return this.f26723i.m33330l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public int mo11317i(int i11) {
        ViewNodeFactory viewNodeFactoryM33327f = this.f26723i.m33327f(i11);
        if (viewNodeFactoryM33327f == null) {
            return -1;
        }
        return viewNodeFactoryM33327f.m65739f();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v11) {
        Intrinsics.checkNotNullParameter(v11, "v");
        if (this.f26724j == null) {
            this.f26724j = this.f26723i.m33325b(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v11) {
        Intrinsics.checkNotNullParameter(v11, "v");
        InterfaceC8553a interfaceC8553a = this.f26724j;
        if (interfaceC8553a != null) {
            interfaceC8553a.mo32444a();
        }
        this.f26724j = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w */
    public void mo11675w(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.mo11675w(recyclerView);
        recyclerView.addOnAttachStateChangeListener(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LazyListAdapter(RecyclerView recyclerView, FusionView fusionView, FusionContext fusionContext, View lazyListView, LazyListNode lazyListNode) {
        this(recyclerView, fusionView, (C14208h) null, new C8670n(lazyListView), (Boolean) lazyListNode.mo33222N().getValue());
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        Intrinsics.checkNotNullParameter(lazyListView, "lazyListView");
        Intrinsics.checkNotNullParameter(lazyListNode, "lazyListNode");
    }
}
