package so;

import android.content.Context;
import android.view.View;
import ax.InterfaceC3104a;
import com.aliexpress.android.aerYandexMap.view.YandexMapView;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.nodes.standard.AbstractC8853p;
import fusion.biz.yandexMap.runtime.InterfaceC14573a;
import fusion.biz.yandexMap.runtime.YandexMapAtomStateController;
import fusion.biz.yandexMap.runtime.YandexMapNode;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16873a;
import to.C21912c;

/* renamed from: so.a */
/* loaded from: classes.dex */
public final class C21582a extends ViewRendering implements InterfaceC3104a {

    /* renamed from: d */
    public static final C21582a f63924d = new C21582a();

    @Override // ax.InterfaceC3104a
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public YandexMapAtomStateController mo14461a(YandexMapView view, YandexMapNode node) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        return new YandexMapAtomStateController(m69225Q(view));
    }

    /* renamed from: Q */
    public final InterfaceC14573a m69225Q(YandexMapView yandexMapView) {
        return new C21912c(new WeakReference(yandexMapView));
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public YandexMapView mo22295B(FusionView fusionView, YandexMapNode node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        YandexMapView yandexMapView = new YandexMapView(context);
        if (((Boolean) node.m51199F().getValue()).booleanValue()) {
            yandexMapView.m29027c();
        }
        return yandexMapView;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public YandexMapAtomStateController mo14464d(YandexMapView view, YandexMapAtomStateController state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(state, "state");
        state.m51194j(f63924d.m69225Q(view));
        return state;
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public YandexMapAtomStateController mo14463c(YandexMapView yandexMapView, YandexMapNode yandexMapNode, YandexMapAtomStateController yandexMapAtomStateController) {
        return (YandexMapAtomStateController) InterfaceC3104a.a.m14465a(this, yandexMapView, yandexMapNode, yandexMapAtomStateController);
    }

    @Override // ax.InterfaceC3104a
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo14462b(YandexMapView yandexMapView, YandexMapNode yandexMapNode, YandexMapAtomStateController yandexMapAtomStateController) {
        InterfaceC3104a.a.m14467c(this, yandexMapView, yandexMapNode, yandexMapAtomStateController);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo32580V(com.aliexpress.android.aerYandexMap.view.YandexMapView r8, fusion.biz.yandexMap.runtime.YandexMapNode r9, com.fusion.engine.FusionView r10) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "node"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "fusionView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r9.m33374z()
            if (r0 != 0) goto L48
            iw.a r0 = r9.m33357e()
            boolean r1 = r0 instanceof fusion.biz.yandexMap.runtime.YandexMapAtomStateController
            if (r1 == 0) goto L23
            iw.a r0 = r7.mo14463c(r8, r9, r0)
        L21:
            r6 = r0
            goto L28
        L23:
            iw.a r0 = r7.mo14461a(r8, r9)
            goto L21
        L28:
            r9.m33354a(r6)
            boolean r0 = r8.isAttachedToWindow()
            if (r0 != 0) goto L48
            boolean r0 = androidx.core.view.ViewCompat.m7254c0(r8)
            if (r0 == 0) goto L3b
            r7.mo14462b(r8, r9, r6)
            goto L48
        L3b:
            so.a$a r1 = new so.a$a
            r4 = r8
            r3 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r2.addOnAttachStateChangeListener(r1)
            goto L4a
        L48:
            r2 = r8
            r5 = r9
        L4a:
            super.mo32580V(r2, r5, r10)
            r2.m29031h(r5)
            fusion.biz.yandexMap.runtime.attribute.LogoAttribute r8 = r5.m51200G()
            r2.m29032i(r8)
            com.fusion.nodes.attribute.f r8 = r5.m51198E()
            r2.m29030g(r8)
            com.fusion.nodes.attribute.f r8 = r5.m51201H()
            r2.m29035l(r8)
            com.fusion.nodes.attribute.f r8 = r5.m51203J()
            r2.m29037n(r8)
            com.fusion.nodes.attribute.f r8 = r5.m51197D()
            r2.m29029f(r8)
            com.fusion.nodes.attribute.f r8 = r5.m51202I()
            boolean r9 = r8.mo33159c()
            if (r9 == 0) goto L86
            java.lang.Object r8 = r8.getValue()
            fusion.biz.yandexMap.runtime.attribute.c r8 = (fusion.biz.yandexMap.runtime.attribute.C14585c) r8
            r2.m29036m(r8)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: so.C21582a.mo32580V(com.aliexpress.android.aerYandexMap.view.YandexMapView, fusion.biz.yandexMap.runtime.YandexMapNode, com.fusion.engine.FusionView):void");
    }

    /* renamed from: so.a$a */
    /* loaded from: classes4.dex */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ View f63925a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3104a f63926b;

        /* renamed from: c */
        public final /* synthetic */ View f63927c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC8853p f63928d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC16873a f63929e;

        public a(View view, InterfaceC3104a interfaceC3104a, View view2, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a) {
            this.f63925a = view;
            this.f63926b = interfaceC3104a;
            this.f63927c = view2;
            this.f63928d = abstractC8853p;
            this.f63929e = interfaceC16873a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f63925a.removeOnAttachStateChangeListener(this);
            this.f63926b.mo14462b(this.f63927c, this.f63928d, this.f63929e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
