package com.fusion;

import com.fusion.nodes.attribute.C8819i;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.n */
/* loaded from: classes.dex */
public final class C8799n {

    /* renamed from: a */
    public FusionContext f27249a;

    public C8799n(FusionContext fusionContext) {
        this.f27249a = fusionContext;
    }

    /* renamed from: a */
    public final void m33055a() {
        this.f27249a = null;
    }

    /* renamed from: b */
    public final void m33056b(C8819i callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FusionContext fusionContext = this.f27249a;
        if (fusionContext == null) {
            return;
        }
        fusionContext.mo32421m().m60479g(callback);
        fusionContext.mo32410a();
    }
}
