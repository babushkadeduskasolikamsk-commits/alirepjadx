package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.o */
/* loaded from: classes6.dex */
public final class C16785o implements LocationReceiverProviderFactory {

    /* renamed from: a */
    public final C16787q f48985a;

    public C16785o(@NotNull C16787q c16787q) {
        this.f48985a = c16787q;
    }

    @NotNull
    /* renamed from: a */
    public final C16787q m55655a() {
        return this.f48985a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory
    public final LocationReceiverProvider getPassiveLocationReceiverProvider() {
        return this.f48985a;
    }
}
