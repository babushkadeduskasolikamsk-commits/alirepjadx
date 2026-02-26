package com.aliexpress.aer.core.mixer.p074ab.data.net;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl", m58029f = "GetMixerABsRepositoryImpl.kt", m58030i = {}, m58031l = {C16177c9.f47435L}, m58032m = "getMixerAbsNew", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class GetMixerABsRepositoryImpl$getMixerAbsNew$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetMixerABsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMixerABsRepositoryImpl$getMixerAbsNew$1(GetMixerABsRepositoryImpl getMixerABsRepositoryImpl, Continuation<? super GetMixerABsRepositoryImpl$getMixerAbsNew$1> continuation) {
        super(continuation);
        this.this$0 = getMixerABsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20457d(null, this);
    }
}
