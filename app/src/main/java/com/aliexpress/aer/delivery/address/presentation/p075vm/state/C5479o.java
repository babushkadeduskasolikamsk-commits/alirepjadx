package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5390j;
import com.aliexpress.aer.delivery.address.presentation.p075vm.C5444b;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p746xi.InterfaceC23008c;
import p782yi.InterfaceC23227d;
import p817zi.InterfaceC23419b;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.o */
/* loaded from: classes4.dex */
public final class C5479o {

    /* renamed from: a */
    public final InterfaceC23008c f18790a;

    /* renamed from: b */
    public final InterfaceC23227d f18791b;

    /* renamed from: c */
    public final InterfaceC23419b f18792c;

    /* renamed from: d */
    public final InterfaceC5477m f18793d;

    /* renamed from: e */
    public final InterfaceC5477m f18794e;

    /* renamed from: f */
    public final InterfaceC5390j f18795f;

    /* renamed from: g */
    public final C5388h f18796g;

    /* renamed from: h */
    public final MapDeliveryAddressAnalytics f18797h;

    /* renamed from: i */
    public final C5444b f18798i;

    public C5479o(InterfaceC23008c addressStateSupplier, InterfaceC23227d mapStateSupplier, InterfaceC23419b screenState, InterfaceC5477m savingRequestStateSupplier, InterfaceC5477m updatingRequestStateSupplier, InterfaceC5390j serviceAreaManager, C5388h jvCountryManager, MapDeliveryAddressAnalytics analytics, C5444b localAnalytics) {
        Intrinsics.checkNotNullParameter(addressStateSupplier, "addressStateSupplier");
        Intrinsics.checkNotNullParameter(mapStateSupplier, "mapStateSupplier");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(savingRequestStateSupplier, "savingRequestStateSupplier");
        Intrinsics.checkNotNullParameter(updatingRequestStateSupplier, "updatingRequestStateSupplier");
        Intrinsics.checkNotNullParameter(serviceAreaManager, "serviceAreaManager");
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(localAnalytics, "localAnalytics");
        this.f18790a = addressStateSupplier;
        this.f18791b = mapStateSupplier;
        this.f18792c = screenState;
        this.f18793d = savingRequestStateSupplier;
        this.f18794e = updatingRequestStateSupplier;
        this.f18795f = serviceAreaManager;
        this.f18796g = jvCountryManager;
        this.f18797h = analytics;
        this.f18798i = localAnalytics;
    }

    /* renamed from: a */
    public final UiStateManager m22094a(InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        return new UiStateManager(this.f18790a, this.f18791b, this.f18792c, this.f18793d, this.f18794e, this.f18795f, this.f18796g, this.f18797h, this.f18798i, coroutineScope);
    }
}
