package ne0;

import com.fusion.FusionContext;
import com.fusion.nodes.C8810a;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import kotlin.jvm.internal.Intrinsics;
import p592rx.C21316g;

/* renamed from: ne0.g */
/* loaded from: classes3.dex */
public final class C19438g {

    /* renamed from: a */
    public final C8810a f57051a;

    public C19438g(C8810a attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.f57051a = attrs;
    }

    /* renamed from: b */
    public static /* synthetic */ void m62345b(C19438g c19438g, FusionContext fusionContext, FusionScope fusionScope, C21316g c21316g, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fusionScope = null;
        }
        c19438g.m62346a(fusionContext, fusionScope, c21316g);
    }

    /* renamed from: a */
    public final void m62346a(FusionContext context, FusionScope fusionScope, C21316g attributeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeId, "attributeId");
        InterfaceC8820b interfaceC8820bM33146c = this.f57051a.m33146c(attributeId);
        if (interfaceC8820bM33146c == null) {
            return;
        }
        interfaceC8820bM33146c.mo33178a(context, fusionScope);
    }
}
