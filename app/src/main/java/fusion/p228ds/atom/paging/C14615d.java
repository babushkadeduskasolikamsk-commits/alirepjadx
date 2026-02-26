package fusion.p228ds.atom.paging;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AbstractC2616w;
import androidx.recyclerview.widget.RecyclerView;
import ax.InterfaceC3104a;
import com.fusion.FusionContext;
import com.fusion.engine.FusionView;
import com.fusion.engine.atom.lazylist.C8614d;
import com.fusion.engine.atom.lazylist.LazyListAdapter;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.engine.utils.AbstractC8676t;
import com.fusion.nodes.standard.AbstractC8853p;
import com.fusion.nodes.standard.C8846i;
import com.fusion.nodes.standard.LazyListNode;
import fusion.p228ds.atom.paging.indicator.C14619b;
import fusion.p228ds.atom.paging.indicator.DotsPagerIndicator;
import fusion.p228ds.atom.paging.indicator.PagerIndicator;
import fusion.p228ds.parser.node.old.PagingRowNode;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p044bx.C3459a;
import p310iw.C16874b;
import p310iw.InterfaceC16873a;
import uy.AbstractC22301e;
import uy.C22297a;
import uy.InterfaceC22299c;

/* renamed from: fusion.ds.atom.paging.d */
/* loaded from: classes3.dex */
public final class C14615d extends ViewRendering implements InterfaceC3104a {

    /* renamed from: d */
    public static final C14615d f43171d = new C14615d();

    /* renamed from: fusion.ds.atom.paging.d$a */
    public static final class a extends LazyListAdapter {

        /* renamed from: l */
        public final PagingRowNode.C14629a f43172l;

        /* renamed from: fusion.ds.atom.paging.d$a$a, reason: collision with other inner class name */
        public final class C23718a extends LazyListAdapter.CellWrapperLayout {

            /* renamed from: f */
            public final /* synthetic */ a f43173f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23718a(a aVar, Context context) {
                super(aVar, context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.f43173f = aVar;
            }

            @Override // com.fusion.engine.atom.lazylist.LazyListAdapter.CellWrapperLayout
            /* renamed from: i */
            public void mo32665i(View childView, AbstractC8853p childNode) {
                Intrinsics.checkNotNullParameter(childView, "childView");
                Intrinsics.checkNotNullParameter(childNode, "childNode");
                LazyListAdapter.CellWrapperLayout.m32658k(this, childView, this.f43173f.f43172l.m51498b(), this.f43173f.f43172l.m51497a(), null, 8, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerView view, FusionView fusionView, FusionContext fusionContext, View lazyListView, LazyListNode lazyListNode, PagingRowNode.C14629a itemViewAttributes) {
            super(view, fusionView, fusionContext, lazyListView, lazyListNode);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(fusionView, "fusionView");
            Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
            Intrinsics.checkNotNullParameter(lazyListView, "lazyListView");
            Intrinsics.checkNotNullParameter(lazyListNode, "lazyListNode");
            Intrinsics.checkNotNullParameter(itemViewAttributes, "itemViewAttributes");
            this.f43172l = itemViewAttributes;
        }

        @Override // com.fusion.engine.atom.lazylist.LazyListAdapter
        /* renamed from: Y, reason: merged with bridge method [inline-methods] */
        public C23718a mo32648O(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C23718a(this, context);
        }
    }

    /* renamed from: fusion.ds.atom.paging.d$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43174a;

        static {
            int[] iArr = new int[PagingRowNode.PagingIndicatorAttributes.Style.values().length];
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Style.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Style.DOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PagingRowNode.PagingIndicatorAttributes.Style.ROUNDED_LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f43174a = iArr;
        }
    }

    /* renamed from: fusion.ds.atom.paging.d$c */
    public static final class c implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f43175a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3104a f43176b;

        /* renamed from: c */
        public final /* synthetic */ View f43177c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC8853p f43178d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC16873a f43179e;

        public c(View view, InterfaceC3104a interfaceC3104a, View view2, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a) {
            this.f43175a = view;
            this.f43176b = interfaceC3104a;
            this.f43177c = view2;
            this.f43178d = abstractC8853p;
            this.f43179e = interfaceC16873a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f43175a.removeOnAttachStateChangeListener(this);
            this.f43176b.mo14462b(this.f43177c, this.f43178d, this.f43179e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: R */
    private final void m51360R(RecyclerView recyclerView) {
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        AbstractC2616w abstractC2616w = itemAnimator instanceof AbstractC2616w ? (AbstractC2616w) itemAnimator : null;
        if (abstractC2616w == null) {
            return;
        }
        abstractC2616w.m12502Q(false);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C16874b mo14461a(PagingRowView view, PagingRowNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        C8614d c8614dM51362Q = m51362Q(view);
        Long l11 = (Long) node.mo33215G().getValue();
        return new C16874b(c8614dM51362Q, l11 != null ? (int) l11.longValue() : 0);
    }

    /* renamed from: Q */
    public final C8614d m51362Q(PagingRowView pagingRowView) {
        return new C8614d(new WeakReference(pagingRowView.getRecyclerView()));
    }

    /* renamed from: S */
    public final PagerIndicator m51363S(Context context, PagingRowNode.PagingIndicatorAttributes.Style style, AbstractC22301e.b bVar) {
        if (style == null) {
            style = PagingRowNode.PagingIndicatorAttributes.Style.DOTS;
        }
        int i11 = b.f43174a[style.ordinal()];
        if (i11 == 1) {
            C14619b c14619b = new C14619b(context);
            c14619b.setLineSize(bVar != null ? AbstractC8661e.m32804f(bVar, context) : (int) (4 * Resources.getSystem().getDisplayMetrics().density));
            return c14619b;
        }
        if (i11 == 2) {
            return new DotsPagerIndicator(context, 0, 0, 0, 14, null);
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C14619b c14619b2 = new C14619b(context);
        c14619b2.setLineRound(Integer.MAX_VALUE);
        c14619b2.setLineSize(bVar != null ? AbstractC8661e.m32804f(bVar, context) : (int) (4 * Resources.getSystem().getDisplayMetrics().density));
        return c14619b2;
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public PagingRowView mo22295B(FusionView fusionView, PagingRowNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PagingRowView pagingRowView = new PagingRowView(context);
        f43171d.m51360R(pagingRowView.getRecyclerView());
        pagingRowView.setClipToPadding(false);
        pagingRowView.setClipChildren(true);
        return pagingRowView;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public C16874b mo14463c(PagingRowView view, PagingRowNode node, C16874b state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        state.m55870e(f43171d.m51362Q(view));
        return state;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public C16874b mo14464d(PagingRowView pagingRowView, C16874b c16874b) {
        return (C16874b) InterfaceC3104a.a.m14466b(this, pagingRowView, c16874b);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo14462b(PagingRowView view, PagingRowNode node, C16874b state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(state, "state");
        C14612a listener$ds_fusion_release = view.getListener$ds_fusion_release();
        if (listener$ds_fusion_release == null) {
            C14612a c14612a = new C14612a(state);
            view.setListener$ds_fusion_release(c14612a);
            view.getRecyclerView().m11849q(c14612a);
        } else {
            listener$ds_fusion_release.m51357c(state);
        }
        state.m55869d();
    }

    /* renamed from: X */
    public final void m51368X(View view, PagingRowNode pagingRowNode) {
        PagingRowNode.PagingIndicatorAttributes.Position positionM51492d;
        InterfaceC22299c interfaceC22299cM71148b;
        if (pagingRowNode.m51487T().mo33159c() || pagingRowNode.m51488U().mo33159c()) {
            C22297a c22297a = (C22297a) pagingRowNode.m51487T().getValue();
            PagingRowNode.PagingIndicatorAttributes pagingIndicatorAttributes = (PagingRowNode.PagingIndicatorAttributes) pagingRowNode.m51488U().getValue();
            if (pagingIndicatorAttributes == null || (positionM51492d = pagingIndicatorAttributes.m51492d()) == null) {
                positionM51492d = PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_OUTSIDE;
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableM32785w = m32785w(context, c22297a != null ? c22297a.m71148b() : null, c22297a != null ? c22297a.m71149c() : null, c22297a != null ? c22297a.m71147a() : null);
            if (positionM51492d != PagingRowNode.PagingIndicatorAttributes.Position.BOTTOM_OUTSIDE && positionM51492d != PagingRowNode.PagingIndicatorAttributes.Position.TOP_OUTSIDE) {
                Object parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                view = (View) parent;
            }
            view.setBackground(drawableM32785w);
            boolean z11 = true;
            if (c22297a == null || (interfaceC22299cM71148b = c22297a.m71148b()) == null || !interfaceC22299cM71148b.mo71155b()) {
                if ((c22297a != null ? c22297a.m71149c() : null) == null) {
                    if ((c22297a != null ? c22297a.m71147a() : null) == null) {
                        z11 = false;
                    }
                }
            }
            view.setClipToOutline(z11);
        }
    }

    /* renamed from: Y */
    public final void m51369Y(View view, Integer num, Integer num2, float f11) {
        view.setLayoutParams(new LinearLayout.LayoutParams(num2 != null ? num2.intValue() : -2, num != null ? num.intValue() : -2, f11));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m51370Z(fusion.p228ds.atom.paging.PagingRowView r10, fusion.p228ds.parser.node.old.PagingRowNode r11) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.paging.C14615d.m51370Z(fusion.ds.atom.paging.PagingRowView, fusion.ds.parser.node.old.PagingRowNode):void");
    }

    /* renamed from: a0 */
    public final void m51371a0(RecyclerView recyclerView, PagingRowNode pagingRowNode) {
        int iM32804f;
        if (pagingRowNode.mo33220L().mo33159c() && recyclerView.getItemDecorationCount() != 0) {
            RecyclerView.AbstractC2570l abstractC2570lM11859t0 = recyclerView.m11859t0(0);
            C3459a c3459a = abstractC2570lM11859t0 instanceof C3459a ? (C3459a) abstractC2570lM11859t0 : null;
            if (c3459a == null) {
                return;
            }
            AbstractC22301e.b bVar = (AbstractC22301e.b) pagingRowNode.mo33220L().getValue();
            if (bVar != null) {
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iM32804f = AbstractC8661e.m32804f(bVar, context);
            } else {
                iM32804f = 0;
            }
            C3459a.m15355k(c3459a, recyclerView, 0, iM32804f, 2, null);
        }
    }

    /* renamed from: b0 */
    public final void m51372b0(PagingRowView pagingRowView, FusionView fusionView, PagingRowNode pagingRowNode) {
        PagingRowView pagingRowView2;
        PagingRowNode pagingRowNode2;
        RecyclerView.Adapter adapter = pagingRowView.getAdapter();
        a aVar = adapter instanceof a ? (a) adapter : null;
        if (aVar == null) {
            pagingRowView2 = pagingRowView;
            pagingRowNode2 = pagingRowNode;
            aVar = new a(pagingRowView.getRecyclerView(), fusionView, pagingRowNode.m33360h(), pagingRowView2, pagingRowNode2, pagingRowNode.m51486S());
        } else {
            pagingRowView2 = pagingRowView;
            pagingRowNode2 = pagingRowNode;
        }
        if (aVar != pagingRowView2.getAdapter()) {
            pagingRowView2.setAdapter(aVar);
        }
        if (pagingRowNode2.mo33216H().mo33159c() && aVar.m32655W((C8846i) pagingRowNode2.mo33216H().getValue())) {
            pagingRowView2.getRecyclerView().m11860t1(0);
        }
    }

    /* renamed from: c0 */
    public final void m51373c0(PagingRowNode pagingRowNode, PagingRowView pagingRowView) {
        Integer numValueOf;
        if (pagingRowNode.m51486S().m51497a().mo33159c() || pagingRowNode.m51486S().m51498b().mo33159c()) {
            AbstractC22301e abstractC22301e = (AbstractC22301e) pagingRowNode.m51486S().m51497a().getValue();
            AbstractC22301e abstractC22301e2 = (AbstractC22301e) pagingRowNode.m51486S().m51498b().getValue();
            if (!Intrinsics.areEqual(abstractC22301e, AbstractC22301e.c.a.f66333b)) {
                AbstractC8676t.m32856g(pagingRowView.getRecyclerView(), abstractC22301e2, abstractC22301e);
                return;
            }
            C14614c recyclerView = pagingRowView.getRecyclerView();
            if (abstractC22301e2 != null) {
                Context context = pagingRowView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                numValueOf = Integer.valueOf(AbstractC8661e.m32805g(abstractC22301e2, context));
            } else {
                numValueOf = null;
            }
            Context context2 = pagingRowView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            m51369Y(recyclerView, numValueOf, Integer.valueOf(AbstractC8661e.m32805g(abstractC22301e, context2)), 1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo32580V(fusion.p228ds.atom.paging.PagingRowView r8, fusion.p228ds.parser.node.old.PagingRowNode r9, com.fusion.engine.FusionView r10) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "fusionView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.mo32580V(r8, r9, r10)
            boolean r0 = r9.m33374z()
            if (r0 != 0) goto L4b
            iw.a r0 = r9.m33357e()
            boolean r1 = r0 instanceof p310iw.C16874b
            if (r1 == 0) goto L26
            iw.a r0 = r7.mo14463c(r8, r9, r0)
        L24:
            r6 = r0
            goto L2b
        L26:
            iw.a r0 = r7.mo14461a(r8, r9)
            goto L24
        L2b:
            r9.m33354a(r6)
            boolean r0 = r8.isAttachedToWindow()
            if (r0 != 0) goto L4b
            boolean r0 = androidx.core.view.ViewCompat.m7254c0(r8)
            if (r0 == 0) goto L3e
            r7.mo14462b(r8, r9, r6)
            goto L4b
        L3e:
            fusion.ds.atom.paging.d$c r1 = new fusion.ds.atom.paging.d$c
            r4 = r8
            r3 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r2.addOnAttachStateChangeListener(r1)
            goto L4e
        L4b:
            r3 = r7
            r2 = r8
            r5 = r9
        L4e:
            r7.m51373c0(r5, r2)
            r7.m51372b0(r2, r10, r5)
            fusion.ds.atom.paging.c r8 = r2.getRecyclerView()
            r7.m51371a0(r8, r5)
            r7.m51370Z(r2, r5)
            fusion.ds.atom.paging.c r8 = r2.getRecyclerView()
            r7.m51368X(r8, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.paging.C14615d.mo32580V(fusion.ds.atom.paging.PagingRowView, fusion.ds.parser.node.old.PagingRowNode, com.fusion.engine.FusionView):void");
    }
}
