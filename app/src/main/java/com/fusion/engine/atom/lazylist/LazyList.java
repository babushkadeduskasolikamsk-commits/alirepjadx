package com.fusion.engine.atom.lazylist;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.AbstractC2616w;
import androidx.recyclerview.widget.RecyclerView;
import ax.InterfaceC3104a;
import com.fusion.FusionContext;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8845h;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.LazyListNode;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19432a;
import org.jetbrains.annotations.NotNull;
import p044bx.C3459a;
import p310iw.C16874b;
import p310iw.InterfaceC16873a;
import uy.AbstractC22301e;

/* loaded from: classes.dex */
public abstract class LazyList extends ViewRendering implements InterfaceC3104a {

    /* renamed from: com.fusion.engine.atom.lazylist.LazyList$a */
    /* loaded from: classes4.dex */
    public static final class ViewOnAttachStateChangeListenerC8604a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f26700a;

        /* renamed from: b */
        public final /* synthetic */ LazyList f26701b;

        /* renamed from: c */
        public final /* synthetic */ View f26702c;

        /* renamed from: d */
        public final /* synthetic */ LazyListNode f26703d;

        public ViewOnAttachStateChangeListenerC8604a(View view, LazyList lazyList, View view2, LazyListNode lazyListNode) {
            this.f26700a = view;
            this.f26701b = lazyList;
            this.f26702c = view2;
            this.f26703d = lazyListNode;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f26700a.removeOnAttachStateChangeListener(this);
            String scrollEventKey = this.f26701b.m32629V(this.f26702c).getScrollEventKey();
            if (scrollEventKey != null) {
                this.f26701b.m32629V(this.f26702c).setScrollSubscriptionKey(AbstractC19432a.m62330b(this.f26703d.m33360h()).mo32861a(scrollEventKey, true, false, new LazyList$subscribeToScroll$1$1$1(this.f26701b, this.f26702c)));
                View view2 = this.f26702c;
                if (ViewCompat.m7254c0(view2)) {
                    view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8605b(view2, this.f26701b, this.f26702c, this.f26703d));
                    return;
                }
                this.f26701b.m32639h0(this.f26702c, this.f26703d);
                View view3 = this.f26702c;
                if (ViewCompat.m7254c0(view3)) {
                    this.f26701b.m32638g0(this.f26702c, this.f26703d);
                } else {
                    view3.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8606c(view3, this.f26701b, this.f26702c, this.f26703d));
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyList$b */
    /* loaded from: classes4.dex */
    public static final class ViewOnAttachStateChangeListenerC8605b implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f26704a;

        /* renamed from: b */
        public final /* synthetic */ LazyList f26705b;

        /* renamed from: c */
        public final /* synthetic */ View f26706c;

        /* renamed from: d */
        public final /* synthetic */ LazyListNode f26707d;

        public ViewOnAttachStateChangeListenerC8605b(View view, LazyList lazyList, View view2, LazyListNode lazyListNode) {
            this.f26704a = view;
            this.f26705b = lazyList;
            this.f26706c = view2;
            this.f26707d = lazyListNode;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f26704a.removeOnAttachStateChangeListener(this);
            this.f26705b.m32639h0(this.f26706c, this.f26707d);
            View view2 = this.f26706c;
            if (ViewCompat.m7254c0(view2)) {
                this.f26705b.m32638g0(this.f26706c, this.f26707d);
            } else {
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8606c(view2, this.f26705b, this.f26706c, this.f26707d));
            }
        }
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyList$c */
    /* loaded from: classes4.dex */
    public static final class ViewOnAttachStateChangeListenerC8606c implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f26708a;

        /* renamed from: b */
        public final /* synthetic */ LazyList f26709b;

        /* renamed from: c */
        public final /* synthetic */ View f26710c;

        /* renamed from: d */
        public final /* synthetic */ LazyListNode f26711d;

        public ViewOnAttachStateChangeListenerC8606c(View view, LazyList lazyList, View view2, LazyListNode lazyListNode) {
            this.f26708a = view;
            this.f26709b = lazyList;
            this.f26710c = view2;
            this.f26711d = lazyListNode;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f26708a.removeOnAttachStateChangeListener(this);
            this.f26709b.m32638g0(this.f26710c, this.f26711d);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.fusion.engine.atom.lazylist.LazyList$d */
    public static final class ViewOnAttachStateChangeListenerC8607d implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f26712a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3104a f26713b;

        /* renamed from: c */
        public final /* synthetic */ View f26714c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC8853p f26715d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC16873a f26716e;

        public ViewOnAttachStateChangeListenerC8607d(View view, InterfaceC3104a interfaceC3104a, View view2, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a) {
            this.f26712a = view;
            this.f26713b = interfaceC3104a;
            this.f26714c = view2;
            this.f26715d = abstractC8853p;
            this.f26716e = interfaceC16873a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f26712a.removeOnAttachStateChangeListener(this);
            this.f26713b.mo14462b(this.f26714c, this.f26715d, this.f26716e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    @Override // com.fusion.engine.render.Rendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo32640i(final View view, final LazyListNode node, FusionView fusionView, final Function2 onViewUpdate) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(onViewUpdate, "onViewUpdate");
        super.mo32640i(view, node, fusionView, onViewUpdate);
        node.m33212D(new Function2<List<? extends C8845h>, FusionContext, Unit>() { // from class: com.fusion.engine.atom.lazylist.LazyList$configureNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends C8845h> list, FusionContext fusionContext) {
                invoke2((List<C8845h>) list, fusionContext);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<C8845h> additions, @NotNull FusionContext fusionContext) {
                Intrinsics.checkNotNullParameter(additions, "additions");
                Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
                RecyclerView.Adapter adapter = this.this$0.m32629V(view).getAdapter();
                LazyListAdapter lazyListAdapter = adapter instanceof LazyListAdapter ? (LazyListAdapter) adapter : null;
                if (lazyListAdapter != null) {
                    lazyListAdapter.m32647N(additions, (C8846i) node.mo33216H().getValue(), fusionContext);
                }
                onViewUpdate.invoke(view, node);
            }
        });
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public C16874b mo14461a(View view, LazyListNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        C8614d c8614dM32627T = m32627T(view);
        Long l11 = (Long) node.mo33215G().getValue();
        return new C16874b(c8614dM32627T, l11 != null ? (int) l11.longValue() : 0);
    }

    /* renamed from: T */
    public final C8614d m32627T(View view) {
        return new C8614d(new WeakReference(m32629V(view)));
    }

    /* renamed from: U */
    public void m32628U(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!AbstractC8659c.m32797d(context)) {
            recyclerView.setItemAnimator(null);
            return;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        AbstractC2616w abstractC2616w = itemAnimator instanceof AbstractC2616w ? (AbstractC2616w) itemAnimator : null;
        if (abstractC2616w == null) {
            return;
        }
        abstractC2616w.m12502Q(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    public final AbstractC8615e m32629V(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        InterfaceC8616f interfaceC8616f = (InterfaceC8616f) view;
        if (interfaceC8616f instanceof C8623m) {
            return (AbstractC8615e) interfaceC8616f;
        }
        if (interfaceC8616f instanceof C8612b) {
            return (AbstractC8615e) interfaceC8616f;
        }
        if (interfaceC8616f instanceof AbstractC8615e) {
            return (AbstractC8615e) interfaceC8616f;
        }
        if (!(interfaceC8616f instanceof C8622l)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC8615e recyclerView = ((C8622l) interfaceC8616f).getRecyclerView();
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo22294A(View view, LazyListNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo22294A(view, node);
        m32637f0(view, node);
    }

    /* renamed from: X */
    public LazyListAdapter mo32612X(AbstractC8615e recyclerView, FusionView fusionView, LazyListNode node, View view) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        LazyListAdapter lazyListAdapter = adapter instanceof LazyListAdapter ? (LazyListAdapter) adapter : null;
        return lazyListAdapter == null ? new LazyListAdapter(recyclerView, fusionView, node.m33360h(), view, node) : lazyListAdapter;
    }

    /* renamed from: Y */
    public abstract InterfaceC8616f mo32613Y(FusionView fusionView, LazyListNode lazyListNode);

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final View mo22295B(FusionView fusionView, LazyListNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Object objMo32613Y = mo32613Y(fusionView, node);
        Intrinsics.checkNotNull(objMo32613Y, "null cannot be cast to non-null type TView of com.fusion.engine.atom.lazylist.LazyList");
        View view = (View) objMo32613Y;
        AbstractC8615e abstractC8615eM32629V = m32629V(view);
        if (!fusionView.getIsAutoMeasureEnabled()) {
            abstractC8615eM32629V.setHasFixedSize(true);
        }
        int i11 = 0;
        abstractC8615eM32629V.setClipToPadding(false);
        abstractC8615eM32629V.setClipChildren(true);
        m32628U(abstractC8615eM32629V);
        abstractC8615eM32629V.m11829h(new C3459a(i11, i11, 3, null));
        return view;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public C16874b mo14463c(View view, LazyListNode node, C16874b state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        state.m55870e(m32627T(view));
        return state;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public C16874b mo14464d(View view, C16874b c16874b) {
        return (C16874b) InterfaceC3104a.a.m14466b(this, view, c16874b);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void mo14462b(View view, LazyListNode node, C16874b state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        AbstractC8615e abstractC8615eM32629V = m32629V(view);
        C8620j listener$fusion_engine_release = abstractC8615eM32629V.getListener$fusion_engine_release();
        if (listener$fusion_engine_release == null) {
            C8620j c8620j = new C8620j(state);
            abstractC8615eM32629V.setListener$fusion_engine_release(c8620j);
            abstractC8615eM32629V.m11849q(c8620j);
        } else {
            listener$fusion_engine_release.m32679c(state);
        }
        state.m55869d();
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void mo32623C(View view, LazyListNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo32623C(view, node);
        view.setClipToOutline(true);
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void mo32624E(View view, LazyListNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        super.mo32624E(C8613c.f26736d.m32629V(view), node);
    }

    /* renamed from: f0 */
    public final void m32637f0(View view, LazyListNode lazyListNode) {
        if (lazyListNode.mo33217I() != null) {
            m32629V(view).m11849q(new C8618h(lazyListNode));
        }
        if (lazyListNode.mo33218J() != null) {
            m32629V(view).m11849q(new C8619i(lazyListNode));
        }
    }

    /* renamed from: g0 */
    public final void m32638g0(View view, LazyListNode lazyListNode) {
        if (!ViewCompat.m7254c0(view)) {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8604a(view, this, view, lazyListNode));
            return;
        }
        String scrollEventKey = m32629V(view).getScrollEventKey();
        if (scrollEventKey != null) {
            m32629V(view).setScrollSubscriptionKey(AbstractC19432a.m62330b(lazyListNode.m33360h()).mo32861a(scrollEventKey, true, false, new LazyList$subscribeToScroll$1$1$1(this, view)));
            if (ViewCompat.m7254c0(view)) {
                view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8605b(view, this, view, lazyListNode));
                return;
            }
            m32639h0(view, lazyListNode);
            if (ViewCompat.m7254c0(view)) {
                m32638g0(view, lazyListNode);
            } else {
                view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC8606c(view, this, view, lazyListNode));
            }
        }
    }

    /* renamed from: h0 */
    public final void m32639h0(View view, LazyListNode lazyListNode) {
        String scrollSubscriptionKey = m32629V(view).getScrollSubscriptionKey();
        if (scrollSubscriptionKey != null) {
            AbstractC19432a.m62330b(lazyListNode.m33360h()).mo32865e(scrollSubscriptionKey);
        }
    }

    /* renamed from: i0 */
    public final void m32641i0(View view, LazyListNode lazyListNode) {
        if (lazyListNode.mo33220L().mo33159c() && m32629V(view).getItemDecorationCount() != 0) {
            int iM32804f = 0;
            RecyclerView.AbstractC2570l abstractC2570lM11859t0 = m32629V(view).m11859t0(0);
            C3459a c3459a = abstractC2570lM11859t0 instanceof C3459a ? (C3459a) abstractC2570lM11859t0 : null;
            if (c3459a == null) {
                return;
            }
            AbstractC22301e.b bVar = (AbstractC22301e.b) lazyListNode.mo33220L().getValue();
            if (bVar != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iM32804f = AbstractC8661e.m32804f(bVar, context);
            }
            mo32614k0(c3459a, view, iM32804f);
        }
    }

    /* renamed from: j0 */
    public final void m32642j0(LazyListNode lazyListNode, View view) {
        String str;
        if (!lazyListNode.mo33219K().mo33159c() || (str = (String) lazyListNode.mo33219K().getValue()) == null) {
            return;
        }
        m32629V(view).setScrollEventKey(str);
        m32639h0(view, lazyListNode);
        m32638g0(view, lazyListNode);
    }

    /* renamed from: k0 */
    public abstract void mo32614k0(C3459a c3459a, View view, int i11);

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo32580V(android.view.View r8, com.fusion.nodes.standard.LazyListNode r9, com.fusion.engine.FusionView r10) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "fusionView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.m33225Q()
            super.mo32580V(r8, r9, r10)
            com.fusion.engine.atom.lazylist.e r0 = r7.m32629V(r8)
            com.fusion.engine.atom.lazylist.LazyListAdapter r10 = r7.mo32612X(r0, r10, r9, r8)
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
            if (r10 == r1) goto L26
            r0.setAdapter(r10)
        L26:
            com.fusion.nodes.attribute.f r1 = r9.mo33216H()
            boolean r2 = r1.mo33159c()
            if (r2 == 0) goto L39
            java.lang.Object r1 = r1.getValue()
            com.fusion.nodes.standard.i r1 = (com.fusion.nodes.standard.C8846i) r1
            r10.m32655W(r1)
        L39:
            com.fusion.nodes.attribute.f r1 = r9.mo33222N()
            boolean r2 = r1.mo33159c()
            if (r2 == 0) goto L4c
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r10.m32654V(r1)
        L4c:
            r7.m32642j0(r9, r8)
            boolean r10 = r9.m33374z()
            if (r10 != 0) goto L88
            iw.a r10 = r9.m33357e()
            boolean r1 = r10 instanceof p310iw.C16874b
            if (r1 == 0) goto L63
            iw.a r10 = r7.mo14463c(r8, r9, r10)
        L61:
            r6 = r10
            goto L68
        L63:
            iw.a r10 = r7.mo14461a(r8, r9)
            goto L61
        L68:
            r9.m33354a(r6)
            boolean r10 = r8.isAttachedToWindow()
            if (r10 != 0) goto L88
            boolean r10 = androidx.core.view.ViewCompat.m7254c0(r8)
            if (r10 == 0) goto L7b
            r7.mo14462b(r8, r9, r6)
            goto L88
        L7b:
            com.fusion.engine.atom.lazylist.LazyList$d r1 = new com.fusion.engine.atom.lazylist.LazyList$d
            r4 = r8
            r3 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r2.addOnAttachStateChangeListener(r1)
            goto L8a
        L88:
            r2 = r8
            r5 = r9
        L8a:
            com.fusion.nodes.attribute.f r8 = r5.mo33223O()
            boolean r9 = r8.mo33159c()
            if (r9 == 0) goto Lb0
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r9 = r0.getLayoutManager()
            boolean r10 = r9 instanceof com.fusion.engine.atom.lazylist.LazyListLayoutManager
            if (r10 == 0) goto La9
            com.fusion.engine.atom.lazylist.LazyListLayoutManager r9 = (com.fusion.engine.atom.lazylist.LazyListLayoutManager) r9
            goto Laa
        La9:
            r9 = 0
        Laa:
            if (r9 != 0) goto Lad
            goto Lb0
        Lad:
            r9.m32669S(r8)
        Lb0:
            com.fusion.nodes.attribute.f r8 = r5.mo33224P()
            boolean r9 = r8.mo33159c()
            if (r9 == 0) goto Lca
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r0.setVerticalScrollBarEnabled(r8)
            r0.setHorizontalScrollBarEnabled(r8)
        Lca:
            r7.m32641i0(r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fusion.engine.atom.lazylist.LazyList.mo22296O(android.view.View, com.fusion.nodes.standard.LazyListNode, com.fusion.engine.FusionView):void");
    }
}
