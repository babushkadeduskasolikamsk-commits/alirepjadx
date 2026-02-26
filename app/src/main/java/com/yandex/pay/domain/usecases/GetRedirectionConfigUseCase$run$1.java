package com.yandex.pay.domain.usecases;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase", m58029f = "GetRedirectionConfigUseCase.kt", m58030i = {0}, m58031l = {21}, m58032m = "run", m58033n = {"this"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class GetRedirectionConfigUseCase$run$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRedirectionConfigUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRedirectionConfigUseCase$run$1(GetRedirectionConfigUseCase getRedirectionConfigUseCase, Continuation<? super GetRedirectionConfigUseCase$run$1> continuation) {
        super(continuation);
        this.this$0 = getRedirectionConfigUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo48015c(null, this);
    }
}
