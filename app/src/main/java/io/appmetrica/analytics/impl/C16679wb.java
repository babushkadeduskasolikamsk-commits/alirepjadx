package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.wb */
/* loaded from: classes6.dex */
public final class C16679wb implements InterfaceC16654vb, InterfaceC16664vl {

    /* renamed from: a */
    public final Context f48815a;

    /* renamed from: b */
    public final InterfaceC16754zb f48816b;

    /* renamed from: c */
    public final LocationClient f48817c;

    /* renamed from: d */
    public final C15555Ck f48818d;

    /* renamed from: e */
    public final C15818Nc f48819e;

    /* renamed from: f */
    public final LastKnownLocationExtractorProviderFactory f48820f;

    /* renamed from: g */
    public final LocationReceiverProviderFactory f48821g;

    public C16679wb(@NotNull Context context, @NotNull InterfaceC16754zb interfaceC16754zb, @NotNull LocationClient locationClient) {
        this.f48815a = context;
        this.f48816b = interfaceC16754zb;
        this.f48817c = locationClient;
        C15646Gb c15646Gb = new C15646Gb();
        this.f48818d = new C15555Ck(new C16523q5(c15646Gb, C16278ga.m54855h().m54868m().getAskForPermissionStrategy()));
        this.f48819e = C16278ga.m54855h().m54868m();
        AbstractC16729yb.m55580a(interfaceC16754zb, c15646Gb);
        AbstractC16729yb.m55580a(interfaceC16754zb, locationClient);
        this.f48820f = locationClient.getLastKnownExtractorProviderFactory();
        this.f48821g = locationClient.getLocationReceiverProviderFactory();
    }

    @NotNull
    /* renamed from: a */
    public final C15555Ck m55543a() {
        return this.f48818d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16654vb
    /* renamed from: b */
    public final void mo55502b(@NotNull Object obj) {
        ((C15596Eb) this.f48816b).m53776a(obj);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @NotNull
    public final LastKnownLocationExtractorProviderFactory getLastKnownExtractorProviderFactory() {
        return this.f48820f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16654vb, io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @Nullable
    public final Location getLocation() {
        return this.f48817c.getLocation();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @NotNull
    public final LocationReceiverProviderFactory getLocationReceiverProviderFactory() {
        return this.f48821g;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final PermissionExtractor getPermissionExtractor() {
        return this.f48818d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16654vb
    public final void init() {
        this.f48817c.init(this.f48815a, this.f48818d, C16278ga.f47728C.f47734d.m53643c(), this.f48819e.mo54097d());
        ModuleLocationSourcesServiceController moduleLocationSourcesServiceControllerMo54098e = this.f48819e.mo54098e();
        if (moduleLocationSourcesServiceControllerMo54098e != null) {
            moduleLocationSourcesServiceControllerMo54098e.init();
        } else {
            LocationClient locationClient = this.f48817c;
            locationClient.registerLocationSource(locationClient.getLastKnownExtractorProviderFactory().getGplLastKnownLocationExtractorProvider());
            LocationClient locationClient2 = this.f48817c;
            locationClient2.registerLocationSource(locationClient2.getLastKnownExtractorProviderFactory().getNetworkLastKnownLocationExtractorProvider());
        }
        ((C15596Eb) this.f48816b).m53774a(this.f48819e.mo54099f());
        C16278ga.f47728C.f47751u.m55399a(this);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerControllerObserver(@NotNull LocationControllerObserver locationControllerObserver) {
        AbstractC16729yb.m55580a(this.f48816b, locationControllerObserver);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerSource(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f48817c.registerLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void unregisterSource(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f48817c.unregisterLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void updateLocationFilter(@NotNull LocationFilter locationFilter) {
        this.f48817c.updateLocationFilter(locationFilter);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NotNull C16539ql c16539ql) {
        C15563D3 c15563d3 = c16539ql.f48440y;
        if (c15563d3 != null) {
            long j11 = c15563d3.f45984a;
            this.f48817c.updateCacheArguments(new CacheArguments(j11, 2 * j11));
        }
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerSource(@NotNull LocationReceiverProvider locationReceiverProvider) {
        this.f48817c.registerLocationSource(locationReceiverProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void unregisterSource(@NotNull LocationReceiverProvider locationReceiverProvider) {
        this.f48817c.unregisterLocationSource(locationReceiverProvider);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16654vb
    /* renamed from: a */
    public final void mo55500a(@NotNull Object obj) {
        ((C15596Eb) this.f48816b).m53778b(obj);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16654vb
    /* renamed from: a */
    public final void mo55501a(boolean z11) {
        ((C15596Eb) this.f48816b).m53777a(z11);
    }
}
