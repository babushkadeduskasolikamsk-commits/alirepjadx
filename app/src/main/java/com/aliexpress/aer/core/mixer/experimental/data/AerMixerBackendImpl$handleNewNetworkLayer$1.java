package com.aliexpress.aer.core.mixer.experimental.data;

import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl", m58029f = "AerMixerBackendImpl.kt", m58030i = {0, 0}, m58031l = {GetShortUrlCallback.OTHER_ERROR}, m58032m = "handleNewNetworkLayer", m58033n = {"request", "requestStartTime"}, m58034s = {"L$0", "J$0"})
/* loaded from: classes.dex */
public final class AerMixerBackendImpl$handleNewNetworkLayer$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AerMixerBackendImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerMixerBackendImpl$handleNewNetworkLayer$1(AerMixerBackendImpl aerMixerBackendImpl, Continuation<? super AerMixerBackendImpl$handleNewNetworkLayer$1> continuation) {
        super(continuation);
        this.this$0 = aerMixerBackendImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20519h(null, null, null, null, this);
    }
}
