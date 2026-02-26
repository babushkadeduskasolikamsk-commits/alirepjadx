package com.aliexpress.aer.delivery.address.presentation.view;

import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class MapDeliveryAddressFragment$initStateRenderer$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public MapDeliveryAddressFragment$initStateRenderer$6(Object obj) {
        super(0, obj, MapDeliveryAddressViewModel.class, "onShowErrorState", "onShowErrorState()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MapDeliveryAddressViewModel) this.receiver).m21981N0();
    }
}
