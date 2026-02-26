package com.aliexpress.aer.core.mixer.feature.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase", m58029f = "FetchMixerFeaturesAndCacheUseCase.kt", m58030i = {0}, m58031l = {13}, m58032m = "execute", m58033n = {"$this$execute_u24lambda_u240"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class FetchMixerFeaturesAndCacheUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FetchMixerFeaturesAndCacheUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchMixerFeaturesAndCacheUseCase$execute$1(FetchMixerFeaturesAndCacheUseCase fetchMixerFeaturesAndCacheUseCase, Continuation<? super FetchMixerFeaturesAndCacheUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = fetchMixerFeaturesAndCacheUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20927a(this);
    }
}
