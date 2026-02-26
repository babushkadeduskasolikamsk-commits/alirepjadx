package com.aliexpress.aer.core.mixer.p074ab.data.net;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl", m58029f = "GetMixerABsRepositoryImpl.kt", m58030i = {}, m58031l = {62}, m58032m = "getMixerAbsOld", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class GetMixerABsRepositoryImpl$getMixerAbsOld$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetMixerABsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMixerABsRepositoryImpl$getMixerAbsOld$1(GetMixerABsRepositoryImpl getMixerABsRepositoryImpl, Continuation<? super GetMixerABsRepositoryImpl$getMixerAbsOld$1> continuation) {
        super(continuation);
        this.this$0 = getMixerABsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20458e(null, this);
    }
}
