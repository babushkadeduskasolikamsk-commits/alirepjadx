package com.yandex.pay.domain.usecases;

import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/flow/e;", "Ln80/a;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2", m58029f = "PollPaymentUrlMetaInfoUseCase.kt", m58030i = {0}, m58031l = {23, 24}, m58032m = "invokeSuspend", m58033n = {"$this$flow"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class PollPaymentUrlMetaInfoUseCase$run$2 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $params;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PollPaymentUrlMetaInfoUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollPaymentUrlMetaInfoUseCase$run$2(PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase, String str, Continuation<? super PollPaymentUrlMetaInfoUseCase$run$2> continuation) {
        super(2, continuation);
        this.this$0 = pollPaymentUrlMetaInfoUseCase;
        this.$params = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$nextStep(PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase, PaymentUrlMetaInfoResponseDto paymentUrlMetaInfoResponseDto, Continuation continuation) {
        return pollPaymentUrlMetaInfoUseCase.m48879h(paymentUrlMetaInfoResponseDto);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PollPaymentUrlMetaInfoUseCase$run$2 pollPaymentUrlMetaInfoUseCase$run$2 = new PollPaymentUrlMetaInfoUseCase$run$2(this.this$0, this.$params, continuation);
        pollPaymentUrlMetaInfoUseCase$run$2.L$0 = obj;
        return pollPaymentUrlMetaInfoUseCase$run$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r1.emit(r5, r12) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8a
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            java.lang.Object r1 = r12.L$0
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r13 = r13.getValue()
            goto L55
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r1 = r13
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2$result$1 r13 = new com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2$result$1
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase r5 = r12.this$0
            java.lang.String r6 = r12.$params
            r13.<init>(r5, r6, r4)
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2$result$2 r5 = new com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2$result$2
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase r6 = r12.this$0
            r5.<init>(r6)
            com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$a r6 = com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase.m48874d()
            com.yandex.pay.core.network.polling.a r6 = r6.m48881a()
            r12.L$0 = r1
            r12.label = r3
            java.lang.Object r13 = com.yandex.pay.core.network.polling.PollingKt.m48644a(r13, r5, r6, r12)
            if (r13 != r0) goto L55
            goto L89
        L55:
            boolean r3 = kotlin.Result.m74323isFailureimpl(r13)
            if (r3 == 0) goto L5c
            r13 = r4
        L5c:
            com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto r13 = (com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto) r13
            if (r13 == 0) goto L7e
            n80.a r5 = new n80.a
            java.lang.String r6 = r13.getOrderToken()
            java.lang.String r7 = r13.getMerchantId()
            java.lang.String r8 = r13.getLongUrl()
            java.lang.String r9 = r13.getReturnUrl()
            com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus r10 = r13.getOrderStatus()
            com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus r11 = r13.getLastTransactionStatus()
            r5.<init>(r6, r7, r8, r9, r10, r11)
            goto L7f
        L7e:
            r5 = r4
        L7f:
            r12.L$0 = r4
            r12.label = r2
            java.lang.Object r13 = r1.emit(r5, r12)
            if (r13 != r0) goto L8a
        L89:
            return r0
        L8a:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((PollPaymentUrlMetaInfoUseCase$run$2) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
