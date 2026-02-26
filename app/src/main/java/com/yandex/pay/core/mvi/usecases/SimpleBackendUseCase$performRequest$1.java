package com.yandex.pay.core.mvi.usecases;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase", m58029f = "SimpleBackendUseCase.kt", m58030i = {}, m58031l = {11}, m58032m = "performRequest-gIAlu-s$suspendImpl", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SimpleBackendUseCase$performRequest$1<TResponse, TResult> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SimpleBackendUseCase this$0;

    public SimpleBackendUseCase$performRequest$1(SimpleBackendUseCase simpleBackendUseCase, Continuation<? super SimpleBackendUseCase$performRequest$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM48012e = SimpleBackendUseCase.m48012e(null, null, this);
        return objM48012e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM48012e : Result.m74316boximpl(objM48012e);
    }
}
