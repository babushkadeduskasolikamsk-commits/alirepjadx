package com.aliexpress.aer.core.mixer.p074ab.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.ab.domain.FetchMixerABsAndCacheUseCase", m58029f = "FetchMixerABsAndCacheUseCase.kt", m58030i = {0}, m58031l = {13}, m58032m = "execute", m58033n = {"$this$execute_u24lambda_u240"}, m58034s = {"L$0"})
/* loaded from: classes.dex */
public final class FetchMixerABsAndCacheUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FetchMixerABsAndCacheUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchMixerABsAndCacheUseCase$execute$1(FetchMixerABsAndCacheUseCase fetchMixerABsAndCacheUseCase, Continuation<? super FetchMixerABsAndCacheUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = fetchMixerABsAndCacheUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20467a(this);
    }
}
