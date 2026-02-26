package ru.aliexpress.mixer.experimental.components.fusion;

import com.fusion.FusionContext;
import com.fusion.engine.C8636d;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.InterfaceC8639g;
import com.fusion.network.AbstractC8807c;
import com.fusion.network.InterfaceC8806b;
import ie0.C15383b;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.AbstractC18431j;
import ne0.AbstractC19432a;
import ne0.AbstractC19433b;
import ne0.C19443l;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.experimental.InterfaceC20927e;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* loaded from: classes3.dex */
public abstract class FusionMixerViewModel extends NewMixerViewModel implements InterfaceC8639g {

    /* renamed from: H */
    public final FusionEngine f62010H;

    /* renamed from: I */
    public final Map f62011I;

    /* renamed from: ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel$a */
    public static final class C20909a implements InterfaceC20927e {
        public C20909a() {
        }

        @Override // ru.aliexpress.mixer.experimental.InterfaceC20927e
        /* renamed from: a */
        public void mo20570a(FusionContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC19432a.m62331c(context, new C20913c(FusionMixerViewModel.this));
            AbstractC19433b.m62334c(context, new InlineMixerControllerImpl(FusionMixerViewModel.this, context));
            InterfaceC8806b interfaceC8806bMo20557e1 = FusionMixerViewModel.this.mo20557e1();
            if (interfaceC8806bMo20557e1 != null) {
                AbstractC8807c.m33108a(context, interfaceC8806bMo20557e1);
            }
        }
    }

    public /* synthetic */ FusionMixerViewModel(FusionEngine fusionEngine, C15383b c15383b, InterfaceC20917a interfaceC20917a, C20900a c20900a, MetaTemplateFetcher metaTemplateFetcher, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fusionEngine, (i11 & 2) != 0 ? NewMixerViewModel.f62088F.m67122a() : c15383b, interfaceC20917a, (i11 & 8) != 0 ? new C20900a() : c20900a, (i11 & 16) != 0 ? null : metaTemplateFetcher);
    }

    @Override // yd0.AbstractC23200a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        C8636d.f26790a.m32739c(this);
    }

    /* renamed from: e1 */
    public abstract InterfaceC8806b mo20557e1();

    /* renamed from: f1 */
    public abstract void mo20558f1(String str);

    /* renamed from: g1 */
    public final String m66978g1(C20912b handler, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f62011I.put(string, handler);
        m67121z0().m74052h(handler, z11, z12);
        return string;
    }

    /* renamed from: h1 */
    public final void m66979h1(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C20912b c20912b = (C20912b) this.f62011I.remove(token);
        if (c20912b != null) {
            m67121z0().m74053j(c20912b);
        }
    }

    @Override // com.fusion.engine.InterfaceC8639g
    /* renamed from: z */
    public boolean mo32558z(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC18431j.m59116d(m73522R(), null, null, new FusionMixerViewModel$onLocalMoleculesUpdated$1(this, null), 3, null);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FusionMixerViewModel(FusionEngine fusionEngine, C15383b widgetsPreRenderersRegistry, InterfaceC20917a dataSource, C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        Intrinsics.checkNotNullParameter(fusionEngine, "fusionEngine");
        Intrinsics.checkNotNullParameter(widgetsPreRenderersRegistry, "widgetsPreRenderersRegistry");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        Object objMo32411b = fusionEngine.mo32411b(Reflection.getOrCreateKotlinClass(C19443l.class));
        if (objMo32411b != null) {
            super(dataSource, (C19443l) objMo32411b, widgetsPreRenderersRegistry, requestInterceptor, metaTemplateFetcher);
            this.f62010H = fusionEngine;
            this.f62011I = new LinkedHashMap();
            C8636d.f26790a.m32737a(this);
            m67115s0(C20909a.class, new C20909a());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type ru.aliexpress.mixer.fusion.extensions.SharedStatesHolder");
    }
}
