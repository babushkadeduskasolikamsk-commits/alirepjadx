package com.yandex.pay.domain.usecases;

import com.yandex.pay.core.network.polling.PollingStep;
import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdResponseDto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CreateRedirectIdUseCase$run$2$result$2 extends AdaptedFunctionReference implements Function2<CreateRedirectIdResponseDto, Continuation<? super PollingStep>, Object>, SuspendFunction {
    public CreateRedirectIdUseCase$run$2$result$2(Object obj) {
        super(2, obj, CreateRedirectIdUseCase.class, "nextStep", "nextStep(Lcom/yandex/pay/data/network/pay/models/redirect/CreateRedirectIdResponseDto;)Lcom/yandex/pay/core/network/polling/PollingStep;", 4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CreateRedirectIdResponseDto createRedirectIdResponseDto, Continuation<? super PollingStep> continuation) {
        return CreateRedirectIdUseCase$run$2.invokeSuspend$nextStep((CreateRedirectIdUseCase) this.receiver, createRedirectIdResponseDto, continuation);
    }
}
