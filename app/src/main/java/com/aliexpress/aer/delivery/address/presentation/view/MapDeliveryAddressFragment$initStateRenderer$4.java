package com.aliexpress.aer.delivery.address.presentation.view;

import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class MapDeliveryAddressFragment$initStateRenderer$4 extends FunctionReferenceImpl implements Function1<MapDeliveryAddressAnalytics.AddressField, Unit> {
    public MapDeliveryAddressFragment$initStateRenderer$4(Object obj) {
        super(1, obj, MapDeliveryAddressViewModel.class, "onShowFieldError", "onShowFieldError(Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressAnalytics$AddressField;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MapDeliveryAddressAnalytics.AddressField addressField) {
        invoke2(addressField);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MapDeliveryAddressAnalytics.AddressField p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((MapDeliveryAddressViewModel) this.receiver).m21982O0(p02);
    }
}
