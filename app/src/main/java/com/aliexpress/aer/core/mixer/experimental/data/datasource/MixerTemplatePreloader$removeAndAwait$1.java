package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader", m58029f = "PreloaderDataSource.kt", m58030i = {0, 0, 1}, m58031l = {60, 51}, m58032m = "removeAndAwait", m58033n = {"path", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$1", "L$0"})
/* loaded from: classes.dex */
public final class MixerTemplatePreloader$removeAndAwait$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MixerTemplatePreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerTemplatePreloader$removeAndAwait$1(MixerTemplatePreloader mixerTemplatePreloader, Continuation<? super MixerTemplatePreloader$removeAndAwait$1> continuation) {
        super(continuation);
        this.this$0 = mixerTemplatePreloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20537d(null, this);
    }
}
