package com.yandex.pay.core.mvi.usecases;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.usecases.BackendUseCase", m58029f = "BackendUseCase.kt", m58030i = {0}, m58031l = {10}, m58032m = "run-gIAlu-s$suspendImpl", m58033n = {"$this"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class BackendUseCase$run$1<TParams, TRequest, TResponse, TResult> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackendUseCase this$0;

    public BackendUseCase$run$1(BackendUseCase backendUseCase, Continuation<? super BackendUseCase$run$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BackendUseCase.m48011d(null, null, this);
    }
}
