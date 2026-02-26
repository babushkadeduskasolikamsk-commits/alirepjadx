package com.aliexpress.aer.core.mixer.feature.data.net;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl", m58029f = "GetMixerFeaturesRepositoryImpl.kt", m58030i = {}, m58031l = {20}, m58032m = "getMixerFeatures", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class GetMixerFeaturesRepositoryImpl$getMixerFeatures$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetMixerFeaturesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMixerFeaturesRepositoryImpl$getMixerFeatures$1(GetMixerFeaturesRepositoryImpl getMixerFeaturesRepositoryImpl, Continuation<? super GetMixerFeaturesRepositoryImpl$getMixerFeatures$1> continuation) {
        super(continuation);
        this.this$0 = getMixerFeaturesRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20922c(null, this);
    }
}
