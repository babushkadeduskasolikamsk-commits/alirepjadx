package com.yandex.pay.core.network.polling;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.polling.Polling", m58029f = "Polling.kt", m58030i = {0, 0}, m58031l = {36, 37}, m58032m = "retry", m58033n = {"this", "retryCounter"}, m58034s = {"L$0", "I$0"})
/* loaded from: classes4.dex */
public final class Polling$retry$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Polling this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Polling$retry$1(Polling polling, Continuation<? super Polling$retry$1> continuation) {
        super(continuation);
        this.this$0 = polling;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m48643e(0, this);
    }
}
