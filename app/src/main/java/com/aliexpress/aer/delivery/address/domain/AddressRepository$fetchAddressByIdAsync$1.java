package com.aliexpress.aer.delivery.address.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.domain.AddressRepository$fetchAddressByIdAsync$1", m58029f = "AddressRepository.kt", m58030i = {}, m58031l = {144, 145, 148}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class AddressRepository$fetchAddressByIdAsync$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $id;
    int label;
    final /* synthetic */ AddressRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressRepository$fetchAddressByIdAsync$1(AddressRepository addressRepository, long j11, Continuation<? super AddressRepository$fetchAddressByIdAsync$1> continuation) {
        super(2, continuation);
        this.$id = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddressRepository$fetchAddressByIdAsync$1(null, this.$id, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (com.aliexpress.aer.delivery.address.domain.AddressRepository.m21781f(null, (com.aliexpress.aer.delivery.address.data.model.ResultData) r9, r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r1.emit(r3, r8) != r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r9)
            goto L60
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L22
            goto L60
        L22:
            r9 = move-exception
            goto L45
        L24:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L22
            goto L3a
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.delivery.address.domain.g r9 = com.aliexpress.aer.delivery.address.domain.AddressRepository.m21776a(r5)     // Catch: java.lang.Exception -> L22
            long r6 = r8.$id     // Catch: java.lang.Exception -> L22
            r8.label = r4     // Catch: java.lang.Exception -> L22
            java.lang.Object r9 = r9.mo21742a(r6, r8)     // Catch: java.lang.Exception -> L22
            if (r9 != r0) goto L3a
            goto L5f
        L3a:
            com.aliexpress.aer.delivery.address.data.model.ResultData r9 = (com.aliexpress.aer.delivery.address.data.model.ResultData) r9     // Catch: java.lang.Exception -> L22
            r8.label = r3     // Catch: java.lang.Exception -> L22
            java.lang.Object r9 = com.aliexpress.aer.delivery.address.domain.AddressRepository.m21781f(r5, r9, r8)     // Catch: java.lang.Exception -> L22
            if (r9 != r0) goto L60
            goto L5f
        L45:
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.delivery.address.domain.AddressRepository.m21780e(r5)
            com.aliexpress.aer.delivery.address.domain.AddressRepository$State r3 = com.aliexpress.aer.delivery.address.domain.AddressRepository.State.ERROR
            r1.setValue(r3)
            kotlinx.coroutines.flow.v0 r1 = com.aliexpress.aer.delivery.address.domain.AddressRepository.m21779d(r5)
            com.aliexpress.aer.delivery.address.domain.AddressRepository$c r3 = new com.aliexpress.aer.delivery.address.domain.AddressRepository$c
            r3.<init>(r9)
            r8.label = r2
            java.lang.Object r9 = r1.emit(r3, r8)
            if (r9 != r0) goto L60
        L5f:
            return r0
        L60:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.domain.AddressRepository$fetchAddressByIdAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AddressRepository$fetchAddressByIdAsync$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
