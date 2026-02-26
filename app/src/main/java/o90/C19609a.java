package o90;

import com.fusion.core.runtime.rendering.C8560a;
import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p345jw.InterfaceC17553c;
import p90.AbstractC20111a;

/* renamed from: o90.a */
/* loaded from: classes3.dex */
public final class C19609a extends AbstractC20111a implements InterfaceC17553c {

    /* renamed from: d */
    public final FusionAtomRenderingProvider f57536d;

    public C19609a(FusionAtomRenderingProvider appRenderingProvider) {
        Intrinsics.checkNotNullParameter(appRenderingProvider, "appRenderingProvider");
        this.f57536d = appRenderingProvider;
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: d */
    public FusionAtomRenderingProvider mo686d() {
        return new C8560a(mo688f(), new FusionAtomRenderingProvider[]{new C19610b(), this.f57536d}, (DefaultConstructorMarker) null);
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: g */
    public void mo689g(FusionEngine fusionEngine) {
        InterfaceC17553c.a.m57342a(this, fusionEngine);
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: h */
    public void mo690h(FusionView fusionView) {
        InterfaceC17553c.a.m57343b(this, fusionView);
    }
}
