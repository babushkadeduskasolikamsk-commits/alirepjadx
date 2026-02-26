package com.aliexpress.aer.delivery.address.presentation.view;

import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5470f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class MapDeliveryAddressFragment$initStateRenderer$5 extends FunctionReferenceImpl implements Function1<InterfaceC5470f, Unit> {
    public MapDeliveryAddressFragment$initStateRenderer$5(Object obj) {
        super(1, obj, MapDeliveryAddressViewModel.class, "onShowDialog", "onShowDialog(Lcom/aliexpress/aer/delivery/address/presentation/vm/state/Dialog;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5470f interfaceC5470f) {
        invoke2(interfaceC5470f);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC5470f p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((MapDeliveryAddressViewModel) this.receiver).m21980M0(p02);
    }
}
