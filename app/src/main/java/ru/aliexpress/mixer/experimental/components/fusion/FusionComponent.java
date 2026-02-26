package ru.aliexpress.mixer.experimental.components.fusion;

import android.view.ViewGroup;
import ce0.AbstractC3674b;
import com.fusion.FusionContext;
import com.fusion.engine.AbstractC8640h;
import com.fusion.engine.C8596a;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import fe0.InterfaceC14474a;
import he0.C15111b;
import ie0.InterfaceC15382a;
import je0.AbstractC17495a;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import py.C20302a;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.MixerView;
import ru.aliexpress.mixer.experimental.data.models.AsyncType;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* loaded from: classes3.dex */
public abstract class FusionComponent {

    /* renamed from: a */
    public final FusionEngine f62007a;

    /* renamed from: b */
    public final InterfaceC15382a f62008b;

    public final class PreRender implements InterfaceC15382a {
        public PreRender() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // ie0.InterfaceC15382a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object mo53425a(he0.C15111b r7, ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r8, kotlin.coroutines.Continuation r9) {
            /*
                r6 = this;
                boolean r0 = r9 instanceof ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender$makeFactory$1
                if (r0 == 0) goto L13
                r0 = r9
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender$makeFactory$1 r0 = (ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender$makeFactory$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender$makeFactory$1 r0 = new ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender$makeFactory$1
                r0.<init>(r6, r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                java.lang.String r3 = "null cannot be cast to non-null type ru.aliexpress.mixer.experimental.data.models.BaseWidget"
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 != r4) goto L38
                java.lang.Object r7 = r0.L$2
                r8 = r7
                ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r8 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel) r8
                java.lang.Object r7 = r0.L$1
                he0.b r7 = (he0.C15111b) r7
                java.lang.Object r0 = r0.L$0
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent$PreRender r0 = (ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.PreRender) r0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L73
            L38:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L40:
                kotlin.ResultKt.throwOnFailure(r9)
                android.os.Looper r9 = android.os.Looper.myLooper()
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
                if (r9 == 0) goto L89
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent r9 = ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.this
                kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r3)
                r9.mo20794b(r7)
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent r9 = ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.this
                java.lang.String r2 = r7.m52814i()
                java.lang.String r5 = r8.m67088F0()
                r0.L$0 = r6
                r0.L$1 = r7
                r0.L$2 = r8
                r0.label = r4
                java.lang.Object r9 = r9.m66969h(r2, r5, r0)
                if (r9 != r1) goto L72
                return r1
            L72:
                r0 = r6
            L73:
                py.a r9 = (py.C20302a) r9
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent r1 = ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.this
                kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r3)
                r1.mo20796q(r9, r7)
                ke0.c r1 = new ke0.c
                ru.aliexpress.mixer.experimental.components.fusion.FusionComponent r0 = ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.this
                com.fusion.engine.FusionEngine r0 = ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.m66962a(r0)
                r1.<init>(r0, r8, r7, r9)
                return r1
            L89:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r8 = "Failed requirement."
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.components.fusion.FusionComponent.PreRender.mo53425a(he0.b, ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // ie0.InterfaceC15382a
        /* renamed from: b */
        public Object mo53426b(String str, Continuation continuation) {
            return FusionComponent.m66963i(FusionComponent.this, str, null, continuation, 2, null);
        }
    }

    public FusionComponent(FusionEngine fusionEngine) {
        Intrinsics.checkNotNullParameter(fusionEngine, "fusionEngine");
        this.f62007a = fusionEngine;
        this.f62008b = new PreRender();
    }

    /* renamed from: i */
    public static /* synthetic */ Object m66963i(FusionComponent fusionComponent, String str, String str2, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchMolecule");
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return fusionComponent.m66969h(str, str2, continuation);
    }

    /* renamed from: b */
    public void mo20794b(InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
        m66964c(m66977s(widgetInfo));
    }

    /* renamed from: c */
    public void m66964c(C15111b widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    /* renamed from: d */
    public final void m66965d(C20914d view, MixerView mixerView, FusionContext fusionContext, InterfaceC14474a widget, InterfaceC20933k instanceKey) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(instanceKey, "instanceKey");
        AbstractC3674b.m15894b(view, instanceKey);
        m66973n(view, widget);
        m66974o(view, mixerView, widget);
        m66975p(view, mixerView, m66977s(widget));
        view.m32568i(fusionContext);
        mo20795k(view, widget);
        m66971l(view, mixerView, widget);
        m66972m(view, mixerView, m66977s(widget));
    }

    /* renamed from: e */
    public final void m66966e(C20914d view, MixerView mixerView, NewMixerViewModel viewModel, InterfaceC14474a widget) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(widget, "widget");
        InterfaceC20933k.b bVar = new InterfaceC20933k.b(widget.mo50957b());
        FusionContext fusionContextM57194a = AbstractC17495a.m57194a(viewModel, bVar);
        if (fusionContextM57194a == null) {
            return;
        }
        AbstractC3674b.m15894b(view, bVar);
        m66973n(view, widget);
        m66974o(view, mixerView, widget);
        m66975p(view, mixerView, m66977s(widget));
        view.m32568i(fusionContextM57194a);
        mo20795k(view, widget);
        m66971l(view, mixerView, widget);
        m66972m(view, mixerView, m66977s(widget));
    }

    /* renamed from: f */
    public C20914d m66967f(ViewGroup parent, MixerView mixerView) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        return m66968g(parent, mixerView, C15111b.f44717m.m52820a());
    }

    /* renamed from: g */
    public C20914d m66968g(ViewGroup parent, MixerView mixerView, C15111b widget) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widget, "widget");
        C20914d c20914d = new C20914d(mixerView);
        c20914d.setAutoMeasureEnabled(mixerView.getIsAutoMeasureEnabled());
        c20914d.setTestIdsGenerationEnabled(C8596a.m32573a());
        this.f62007a.m32554v(c20914d);
        return c20914d;
    }

    /* renamed from: h */
    public final Object m66969h(String str, String str2, Continuation continuation) {
        return this.f62007a.m32556x(str, str2 != null ? AbstractC8640h.m32743a(MapsKt.mapOf(TuplesKt.m57998to("mixer-identifier", str2))) : null, continuation);
    }

    /* renamed from: j */
    public final InterfaceC15382a m66970j() {
        return this.f62008b;
    }

    /* renamed from: k */
    public abstract void mo20795k(FusionView fusionView, InterfaceC14474a interfaceC14474a);

    /* renamed from: l */
    public void m66971l(C20914d view, MixerView mixerView, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
    }

    /* renamed from: m */
    public void m66972m(C20914d view, MixerView mixerView, C15111b widget) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    /* renamed from: n */
    public void m66973n(FusionView view, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
    }

    /* renamed from: o */
    public void m66974o(C20914d view, MixerView mixerView, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
    }

    /* renamed from: p */
    public void m66975p(C20914d view, MixerView mixerView, C15111b widget) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    /* renamed from: q */
    public void mo20796q(C20302a molecule, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
        m66976r(molecule, m66977s(widgetInfo));
    }

    /* renamed from: r */
    public void m66976r(C20302a molecule, C15111b widget) {
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    /* renamed from: s */
    public final C15111b m66977s(InterfaceC14474a interfaceC14474a) {
        return new C15111b(interfaceC14474a.mo50957b(), interfaceC14474a.getName(), "", AsyncType.Disabled, null, "", null, null, null, false, false, null, 4032, null);
    }
}
