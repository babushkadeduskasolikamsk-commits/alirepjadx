package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.location.impl.g */
/* loaded from: classes6.dex */
public final class C16777g implements LastKnownLocationExtractorProviderFactory {

    /* renamed from: a */
    public final LastKnownLocationExtractorProvider f48959a;

    /* renamed from: b */
    public final C16773c f48960b = new C16773c("location-module-gpl");

    /* renamed from: c */
    public final C16795y f48961c = new C16795y("network", new C16776f(), "location-module-network");

    /* renamed from: d */
    public final C16795y f48962d = new C16795y("gps", new C16775e(), "location-module-gps");

    public C16777g(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f48959a = lastKnownLocationExtractorProvider;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getGplLastKnownLocationExtractorProvider() {
        return this.f48960b;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getGpsLastKnownLocationExtractorProvider() {
        return this.f48962d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getNetworkLastKnownLocationExtractorProvider() {
        return this.f48961c;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getPassiveLastKnownLocationExtractorProvider() {
        return this.f48959a;
    }
}
