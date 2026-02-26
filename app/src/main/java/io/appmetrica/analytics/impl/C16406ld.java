package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;

/* renamed from: io.appmetrica.analytics.impl.ld */
/* loaded from: classes6.dex */
public final class C16406ld implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ C16431md f48095a;

    /* renamed from: b */
    public final /* synthetic */ NativeCrash f48096b;

    public C16406ld(C16431md c16431md, NativeCrash nativeCrash) {
        this.f48095a = c16431md;
        this.f48096b = nativeCrash;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        this.f48095a.f48158b.invoke(this.f48096b.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
    }
}
