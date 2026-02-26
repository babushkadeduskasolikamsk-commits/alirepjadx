package p347jy;

import com.fusion.core.runtime.rendering.C8560a;
import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import my.AbstractC19258a;
import p345jw.InterfaceC17553c;

/* renamed from: jy.a */
/* loaded from: classes.dex */
public final class C17566a extends AbstractC19258a implements InterfaceC17553c {

    /* renamed from: d */
    public final FusionAtomRenderingProvider f50724d;

    public C17566a(FusionAtomRenderingProvider appRenderingProvider) {
        Intrinsics.checkNotNullParameter(appRenderingProvider, "appRenderingProvider");
        this.f50724d = appRenderingProvider;
    }

    @Override // p345jw.InterfaceC17553c
    /* renamed from: d */
    public FusionAtomRenderingProvider mo686d() {
        return new C8560a(mo688f(), new FusionAtomRenderingProvider[]{new C17567b(), this.f50724d}, (DefaultConstructorMarker) null);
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

    public C17566a() {
        this(FusionAtomRenderingProvider.f26558c.m32460a());
    }
}
