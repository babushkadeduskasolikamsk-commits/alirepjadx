package com.aliexpress.aer.delivery.address.presentation.p075vm;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel$tryToSaveAddress$1", m58029f = "MapDeliveryAddressViewModel.kt", m58030i = {}, m58031l = {535, 537}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MapDeliveryAddressViewModel$tryToSaveAddress$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Address $address;
    final /* synthetic */ String $currentCountryCode;
    int label;
    final /* synthetic */ MapDeliveryAddressViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapDeliveryAddressViewModel$tryToSaveAddress$1(MapDeliveryAddressViewModel mapDeliveryAddressViewModel, String str, Address address, Continuation<? super MapDeliveryAddressViewModel$tryToSaveAddress$1> continuation) {
        super(2, continuation);
        this.this$0 = mapDeliveryAddressViewModel;
        this.$currentCountryCode = str;
        this.$address = address;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapDeliveryAddressViewModel$tryToSaveAddress$1(this.this$0, this.$currentCountryCode, this.$address, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r5 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r5 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4e
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L38
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.user.data.f r5 = com.aliexpress.aer.login.user.data.C7039f.f22165a
            boolean r5 = r5.mo26839a()
            if (r5 == 0) goto L3f
            com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel r5 = r4.this$0
            java.lang.String r1 = r4.$currentCountryCode
            com.aliexpress.aer.delivery.address.domain.model.Address r2 = r4.$address
            r4.label = r3
            java.lang.Object r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21967g0(r5, r1, r2, r4)
            if (r5 != r0) goto L38
            goto L4d
        L38:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L54
        L3f:
            com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel r5 = r4.this$0
            java.lang.String r1 = r4.$currentCountryCode
            com.aliexpress.aer.delivery.address.domain.model.Address r3 = r4.$address
            r4.label = r2
            java.lang.Object r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21968h0(r5, r1, r3, r4)
            if (r5 != r0) goto L4e
        L4d:
            return r0
        L4e:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
        L54:
            if (r5 == 0) goto L5f
            com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel r0 = r4.this$0
            com.aliexpress.aer.delivery.address.presentation.vm.d r0 = com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21958Z(r0)
            r0.m22034a()
        L5f:
            com.aliexpress.aer.delivery.address.presentation.vm.MapDeliveryAddressViewModel r0 = r4.this$0
            com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel.m21969i0(r0, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressViewModel$tryToSaveAddress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MapDeliveryAddressViewModel$tryToSaveAddress$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
