package com.fusion.engine.render;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.fusion.AbstractC8777i;
import com.fusion.FusionContext;
import com.fusion.engine.C8634b;
import com.fusion.engine.FusionView;
import com.fusion.engine.utils.AbstractC8671o;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;

/* loaded from: classes.dex */
public abstract class Rendering {

    /* renamed from: a */
    public static final C8649a f26812a = new C8649a(null);

    /* renamed from: com.fusion.engine.render.Rendering$a */
    public static final class C8649a {
        public /* synthetic */ C8649a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final View m32770a(View view, FusionView fusionView, FusionContext fusionContext, FusionScope fusionScope, ViewNodeFactory nodeFactory, Function2 onViewUpdate) {
            Intrinsics.checkNotNullParameter(fusionView, "fusionView");
            Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
            Intrinsics.checkNotNullParameter(nodeFactory, "nodeFactory");
            Intrinsics.checkNotNullParameter(onViewUpdate, "onViewUpdate");
            Rendering renderingM32735b = C8634b.f26787a.m32735b(nodeFactory);
            if (renderingM32735b != null) {
                return renderingM32735b.m32766n(view, fusionView, fusionContext, FusionScope.f27302j.m33143g(fusionScope, nodeFactory), nodeFactory, onViewUpdate);
            }
            return null;
        }

        public C8649a() {
        }
    }

    /* renamed from: com.fusion.engine.render.Rendering$b */
    public static final class ViewOnAttachStateChangeListenerC8650b implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC8853p f26813a;

        public ViewOnAttachStateChangeListenerC8650b(AbstractC8853p abstractC8853p) {
            this.f26813a = abstractC8853p;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f26813a.mo33226v();
        }
    }

    /* renamed from: h */
    public final void m32761h(View view, AbstractC8853p abstractC8853p, FusionView fusionView, Function2 function2) {
        mo32769q(view, abstractC8853p, fusionView);
        function2.invoke(view, abstractC8853p);
        abstractC8853p.m33356c();
    }

    /* renamed from: i */
    public void mo32640i(final View view, final AbstractC8853p node, final FusionView fusionView, final Function2 onViewUpdate) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(onViewUpdate, "onViewUpdate");
        node.m33355b(new Function0<Unit>() { // from class: com.fusion.engine.render.Rendering$configureNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                this.this$0.m32761h(view, node, fusionView, onViewUpdate);
                InterfaceC8816f interfaceC8816fM33398k = node.mo33039q().m33398k();
                Rendering rendering = this.this$0;
                View view2 = view;
                if (interfaceC8816fM33398k.mo33159c() && Intrinsics.areEqual((Boolean) interfaceC8816fM33398k.getValue(), Boolean.FALSE)) {
                    rendering.m32765m(view2);
                }
            }
        });
    }

    /* renamed from: j */
    public void m32762j(final AbstractC8853p node, final FusionView fusionView) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        node.m33355b(new Function0<Unit>() { // from class: com.fusion.engine.render.Rendering$configureUnusedNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                InterfaceC8816f interfaceC8816fM33398k = node.mo33039q().m33398k();
                FusionView fusionView2 = fusionView;
                if (interfaceC8816fM33398k.mo33159c() && Intrinsics.areEqual((Boolean) interfaceC8816fM33398k.getValue(), Boolean.TRUE)) {
                    fusionView2.m32570k();
                }
            }
        });
    }

    /* renamed from: k */
    public final int m32763k(AbstractC8853p abstractC8853p) {
        return abstractC8853p.m33362k().m33381b().m33173c();
    }

    /* renamed from: l */
    public abstract View mo32764l(FusionView fusionView, AbstractC8853p abstractC8853p);

    /* renamed from: m */
    public final void m32765m(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    /* renamed from: n */
    public final View m32766n(View view, FusionView fusionView, FusionContext fusionContext, FusionScope fusionScope, ViewNodeFactory viewNodeFactory, Function2 function2) {
        AbstractC8853p abstractC8853pM32788b = view != null ? AbstractC8653a.m32788b(view) : null;
        if (!AbstractC14982b.m52392a(abstractC8853pM32788b)) {
            abstractC8853pM32788b = null;
        }
        if (abstractC8853pM32788b == null || abstractC8853pM32788b.m33362k().m33382c() != viewNodeFactory) {
            abstractC8853pM32788b = null;
        }
        if (abstractC8853pM32788b != null) {
            InterfaceC8816f interfaceC8816fM33398k = abstractC8853pM32788b.mo33039q().m33398k();
            if (interfaceC8816fM33398k.mo33159c() && Intrinsics.areEqual((Boolean) interfaceC8816fM33398k.getValue(), Boolean.FALSE)) {
                return null;
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type TView of com.fusion.engine.render.Rendering");
            m32767o(view, abstractC8853pM32788b, fusionContext, fusionScope);
            if (!fusionContext.m32396B()) {
                return null;
            }
            m32761h(view, abstractC8853pM32788b, fusionView, function2);
            return view;
        }
        AbstractC8853p abstractC8853pM33470t = viewNodeFactory.m33470t(fusionContext, fusionScope);
        Intrinsics.checkNotNull(abstractC8853pM33470t, "null cannot be cast to non-null type TNode of com.fusion.engine.render.Rendering");
        View viewMo32764l = mo32764l(fusionView, abstractC8853pM33470t);
        if (viewMo32764l == null) {
            m32762j(abstractC8853pM33470t, fusionView);
            return viewMo32764l;
        }
        viewMo32764l.setTag(AbstractC8777i.f27123a, abstractC8853pM33470t);
        m32768p(viewMo32764l, fusionView, viewNodeFactory);
        m32761h(viewMo32764l, abstractC8853pM33470t, fusionView, function2);
        viewMo32764l.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8650b(abstractC8853pM33470t));
        mo32640i(viewMo32764l, abstractC8853pM33470t, fusionView, function2);
        return viewMo32764l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final void m32767o(View view, AbstractC8853p abstractC8853p, FusionContext fusionContext, FusionScope fusionScope) {
        int iM32763k = m32763k(abstractC8853p);
        abstractC8853p.m33353A(fusionContext, fusionScope);
        if (m32763k(abstractC8853p) != iM32763k) {
            InterfaceC8654b interfaceC8654b = view instanceof InterfaceC8654b ? (InterfaceC8654b) view : null;
            if (interfaceC8654b != null) {
                interfaceC8654b.reset();
            }
        }
    }

    /* renamed from: p */
    public final void m32768p(View view, FusionView fusionView, ViewNodeFactory viewNodeFactory) {
        if (viewNodeFactory.m65740g() != null) {
            return;
        }
        boolean isTestIdsGenerationEnabled = fusionView.getIsTestIdsGenerationEnabled();
        AbstractC8853p abstractC8853pM32787a = AbstractC8653a.m32787a(view);
        String strM33358f = abstractC8853pM32787a != null ? abstractC8853pM32787a.m33358f() : null;
        if (strM33358f == null || !isTestIdsGenerationEnabled) {
            return;
        }
        AbstractC8671o.m32820b(view, strM33358f);
    }

    /* renamed from: q */
    public abstract void mo32769q(View view, AbstractC8853p abstractC8853p, FusionView fusionView);
}
