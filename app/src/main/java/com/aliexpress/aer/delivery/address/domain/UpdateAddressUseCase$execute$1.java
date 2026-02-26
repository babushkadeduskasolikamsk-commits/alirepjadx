package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase$execute$1", m58029f = "UpdateAddressUseCase.kt", m58030i = {}, m58031l = {C16177c9.f47433J, 28, C23082f.HIGH_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class UpdateAddressUseCase$execute$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Address $address;
    final /* synthetic */ long $id;
    int label;
    final /* synthetic */ UpdateAddressUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAddressUseCase$execute$1(UpdateAddressUseCase updateAddressUseCase, long j11, Address address, Continuation<? super UpdateAddressUseCase$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = updateAddressUseCase;
        this.$id = j11;
        this.$address = address;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateAddressUseCase$execute$1(this.this$0, this.$id, this.$address, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r1.emit(r4, r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r1.emit(r3, r7) != r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L15
            goto L65
        L15:
            r8 = move-exception
            goto L8c
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            goto L65
        L24:
            r8 = move-exception
            goto L75
        L26:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            goto L4f
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r8 = r7.this$0
            com.aliexpress.aer.delivery.address.presentation.vm.state.l r8 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21795c(r8)
            kotlinx.coroutines.flow.w0 r8 = r8.mo22091a()
            com.aliexpress.aer.delivery.address.presentation.vm.state.RequestState r1 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.RequestState.IN_PROGRESS
            r8.setValue(r1)
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r8 = r7.this$0     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            com.aliexpress.aer.delivery.address.domain.k r8 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21793a(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            long r5 = r7.$id     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            com.aliexpress.aer.delivery.address.domain.model.Address r1 = r7.$address     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            r7.label = r4     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            java.lang.Object r8 = r8.mo21746a(r5, r1, r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            if (r8 != r0) goto L4f
            goto L88
        L4f:
            com.aliexpress.aer.delivery.address.domain.model.AddressUpdateStatus r8 = (com.aliexpress.aer.delivery.address.domain.model.AddressUpdateStatus) r8     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r1 = r7.this$0     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            kotlinx.coroutines.flow.v0 r1 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21794b(r1)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            com.aliexpress.aer.delivery.address.domain.model.AddressUpdateResult$Success r4 = new com.aliexpress.aer.delivery.address.domain.model.AddressUpdateResult$Success     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            r7.label = r3     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            java.lang.Object r8 = r1.emit(r4, r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L24
            if (r8 != r0) goto L65
            goto L88
        L65:
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r8 = r7.this$0
            com.aliexpress.aer.delivery.address.presentation.vm.state.l r8 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21795c(r8)
            kotlinx.coroutines.flow.w0 r8 = r8.mo22091a()
            com.aliexpress.aer.delivery.address.presentation.vm.state.RequestState r0 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.RequestState.IDLE
            r8.setValue(r0)
            goto L89
        L75:
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r1 = r7.this$0     // Catch: java.lang.Throwable -> L15
            kotlinx.coroutines.flow.v0 r1 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21794b(r1)     // Catch: java.lang.Throwable -> L15
            com.aliexpress.aer.delivery.address.domain.model.AddressUpdateResult$Fail r3 = new com.aliexpress.aer.delivery.address.domain.model.AddressUpdateResult$Fail     // Catch: java.lang.Throwable -> L15
            r3.<init>(r8)     // Catch: java.lang.Throwable -> L15
            r7.label = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r8 = r1.emit(r3, r7)     // Catch: java.lang.Throwable -> L15
            if (r8 != r0) goto L65
        L88:
            return r0
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8c:
            com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase r0 = r7.this$0
            com.aliexpress.aer.delivery.address.presentation.vm.state.l r0 = com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase.m21795c(r0)
            kotlinx.coroutines.flow.w0 r0 = r0.mo22091a()
            com.aliexpress.aer.delivery.address.presentation.vm.state.RequestState r1 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.RequestState.IDLE
            r0.setValue(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase$execute$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((UpdateAddressUseCase$execute$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
