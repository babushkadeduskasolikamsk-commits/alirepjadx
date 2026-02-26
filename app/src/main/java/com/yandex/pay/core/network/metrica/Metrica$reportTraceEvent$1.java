package com.yandex.pay.core.network.metrica;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.metrica.Metrica", m58029f = "Metrica.kt", m58030i = {0, 0, 0, 0}, m58031l = {31}, m58032m = "reportTraceEvent", m58033n = {"this", "traceName", "success", "begTime"}, m58034s = {"L$0", "L$1", "I$0", "J$0"})
/* loaded from: classes4.dex */
public final class Metrica$reportTraceEvent$1<T> extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Metrica this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Metrica$reportTraceEvent$1(Metrica metrica, Continuation<? super Metrica$reportTraceEvent$1> continuation) {
        super(continuation);
        this.this$0 = metrica;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m48051c(null, null, this);
    }
}
