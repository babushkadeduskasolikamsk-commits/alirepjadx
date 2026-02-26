package com.aliexpress.aer.webview.domain.usecase;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p248go.InterfaceC14937b;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.f */
/* loaded from: classes4.dex */
public final class C7549f {

    /* renamed from: a */
    public final InterfaceC14937b f23418a;

    public C7549f(InterfaceC14937b geolocationService) {
        Intrinsics.checkNotNullParameter(geolocationService, "geolocationService");
        this.f23418a = geolocationService;
    }

    /* renamed from: a */
    public final Object m28598a(Continuation continuation) {
        return this.f23418a.mo52295a(continuation);
    }
}
