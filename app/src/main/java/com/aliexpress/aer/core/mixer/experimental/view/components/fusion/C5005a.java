package com.aliexpress.aer.core.mixer.experimental.view.components.fusion;

import ag.C0211c;
import com.fusion.engine.FusionView;
import fe0.InterfaceC14474a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p268hf.C15113a;
import p268hf.InterfaceC15115c;
import py.C20302a;
import ru.aliexpress.mixer.experimental.components.fusion.FusionComponent;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.a */
/* loaded from: classes.dex */
public final class C5005a extends FusionComponent {

    /* renamed from: c */
    public static final a f17695c = new a(null);

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.components.fusion.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5005a() {
        super(C0211c.f508a.m694a());
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionComponent
    /* renamed from: b */
    public void mo20794b(InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
        super.mo20794b(widgetInfo);
        C15113a.m52826g(C15113a.f44731a, "AerFusionComponent", new InterfaceC15115c.a("preRender START " + widgetInfo.getName()), false, false, 12, null);
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionComponent
    /* renamed from: k */
    public void mo20795k(FusionView view, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
        C15113a.m52824d(view, "AerFusionComponent", new InterfaceC15115c.a("renderView"));
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionComponent
    /* renamed from: q */
    public void mo20796q(C20302a molecule, InterfaceC14474a widgetInfo) {
        Intrinsics.checkNotNullParameter(molecule, "molecule");
        Intrinsics.checkNotNullParameter(widgetInfo, "widgetInfo");
        super.mo20796q(molecule, widgetInfo);
        C15113a.m52825f(molecule, "AerFusionComponent", new InterfaceC15115c.a("fetchMolecule"));
    }
}
