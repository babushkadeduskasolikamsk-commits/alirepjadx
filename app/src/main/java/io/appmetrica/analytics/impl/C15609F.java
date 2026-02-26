package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;

/* renamed from: io.appmetrica.analytics.impl.F */
/* loaded from: classes6.dex */
public final class C15609F implements Provider {

    /* renamed from: a */
    public final /* synthetic */ Context f46076a;

    /* renamed from: b */
    public final /* synthetic */ C15659H f46077b;

    public C15609F(C15659H c15659h, Context context) {
        this.f46077b = c15659h;
        this.f46076a = context;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AdTrackingInfoResult get() {
        return this.f46077b.f46164a.mo53758a(this.f46076a);
    }
}
