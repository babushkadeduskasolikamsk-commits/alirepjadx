package com.yandex.pay.domain.usecases;

import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoResponseDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m57991d2 = {"<anonymous>", "Lcom/yandex/pay/data/network/pay/models/redirect/PaymentUrlMetaInfoResponseDto;"}, m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase$run$2$result$1", m58029f = "PollPaymentUrlMetaInfoUseCase.kt", m58030i = {}, m58031l = {23}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PollPaymentUrlMetaInfoUseCase$run$2$result$1 extends SuspendLambda implements Function1<Continuation<? super PaymentUrlMetaInfoResponseDto>, Object> {
    final /* synthetic */ String $params;
    int label;
    final /* synthetic */ PollPaymentUrlMetaInfoUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PollPaymentUrlMetaInfoUseCase$run$2$result$1(PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase, String str, Continuation<? super PollPaymentUrlMetaInfoUseCase$run$2$result$1> continuation) {
        super(1, continuation);
        this.this$0 = pollPaymentUrlMetaInfoUseCase;
        this.$params = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PollPaymentUrlMetaInfoUseCase$run$2$result$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase = this.this$0;
        String str = this.$params;
        this.label = 1;
        Object objM48878i = pollPaymentUrlMetaInfoUseCase.m48878i(str, this);
        return objM48878i == coroutine_suspended ? coroutine_suspended : objM48878i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PaymentUrlMetaInfoResponseDto> continuation) {
        return ((PollPaymentUrlMetaInfoUseCase$run$2$result$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
