package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5474j;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p746xi.InterfaceC23006a;

/* renamed from: com.aliexpress.aer.delivery.address.domain.d */
/* loaded from: classes4.dex */
public final class C5384d {

    /* renamed from: a */
    public final InterfaceC5389i f18566a;

    /* renamed from: b */
    public final InterfaceC23006a f18567b;

    /* renamed from: c */
    public final InterfaceC5474j f18568c;

    /* renamed from: d */
    public final C5381a f18569d;

    public C5384d(InterfaceC5389i reverseGeocodingRepository, InterfaceC23006a addressStateConsumer, InterfaceC5474j resultSignalConsumer, C5381a addressModifier) {
        Intrinsics.checkNotNullParameter(reverseGeocodingRepository, "reverseGeocodingRepository");
        Intrinsics.checkNotNullParameter(addressStateConsumer, "addressStateConsumer");
        Intrinsics.checkNotNullParameter(resultSignalConsumer, "resultSignalConsumer");
        Intrinsics.checkNotNullParameter(addressModifier, "addressModifier");
        this.f18566a = reverseGeocodingRepository;
        this.f18567b = addressStateConsumer;
        this.f18568c = resultSignalConsumer;
        this.f18569d = addressModifier;
    }

    /* renamed from: a */
    public final GetAddressByLocationUseCase m21803a(InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        return new GetAddressByLocationUseCase(this.f18566a, this.f18567b, this.f18568c, this.f18569d, coroutineScope);
    }
}
