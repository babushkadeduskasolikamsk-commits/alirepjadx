package re0;

import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ne0.C19443l;
import p345jw.InterfaceC17553c;
import se0.C21524a;

/* renamed from: re0.a */
/* loaded from: classes3.dex */
public final class C20771a extends AbstractC20772b implements InterfaceC17553c {
    @Override // p345jw.InterfaceC17553c
    /* renamed from: d */
    public FusionAtomRenderingProvider mo686d() {
        return new C21524a();
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: g */
    public void mo689g(FusionEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        engine.mo32423o(Reflection.getOrCreateKotlinClass(C19443l.class), new C19443l());
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: h */
    public void mo690h(FusionView fusionView) {
        InterfaceC17553c.a.m57343b(this, fusionView);
    }
}
