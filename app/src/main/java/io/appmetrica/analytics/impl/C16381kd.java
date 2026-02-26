package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;

/* renamed from: io.appmetrica.analytics.impl.kd */
/* loaded from: classes6.dex */
public final class C16381kd implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ C16431md f48046a;

    /* renamed from: b */
    public final /* synthetic */ NativeCrash f48047b;

    public C16381kd(C16431md c16431md, NativeCrash nativeCrash) {
        this.f48046a = c16431md;
        this.f48047b = nativeCrash;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        this.f48046a.f48158b.invoke(this.f48047b.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
    }
}
