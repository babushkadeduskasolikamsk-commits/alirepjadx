package com.aliexpress.aer.delivery.address.presentation.p075vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel", m58029f = "MapDeliveryAddressViewModel.kt", m58030i = {0}, m58031l = {551}, m58032m = "saveAddressForLoggedUser", m58033n = {"address"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressViewModel$saveAddressForLoggedUser$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MapDeliveryAddressViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressViewModel$saveAddressForLoggedUser$1(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, Continuation<? super MapDeliveryAddressViewModel$saveAddressForLoggedUser$1> continuation) {
        super(continuation);
        this.this$0 = mapDeliveryAddressViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21989V0(null, null, this);
    }
}
