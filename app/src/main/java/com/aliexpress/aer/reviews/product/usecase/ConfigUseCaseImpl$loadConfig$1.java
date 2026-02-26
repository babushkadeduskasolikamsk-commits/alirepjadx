package com.aliexpress.aer.reviews.product.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.ConfigUseCaseImpl", m58029f = "ConfigUseCaseImpl.kt", m58030i = {}, m58031l = {25}, m58032m = "loadConfig", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ConfigUseCaseImpl$loadConfig$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ConfigUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigUseCaseImpl$loadConfig$1(ConfigUseCaseImpl configUseCaseImpl, Continuation<? super ConfigUseCaseImpl$loadConfig$1> continuation) {
        super(continuation);
        this.this$0 = configUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27861a(0L, this);
    }
}
