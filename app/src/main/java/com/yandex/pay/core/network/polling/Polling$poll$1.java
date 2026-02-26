package com.yandex.pay.core.network.polling;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.polling.Polling", m58029f = "Polling.kt", m58030i = {}, m58031l = {21}, m58032m = "poll-IoAF18A", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class Polling$poll$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Polling this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Polling$poll$1(Polling polling, Continuation<? super Polling$poll$1> continuation) {
        super(continuation);
        this.this$0 = polling;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM48642d = this.this$0.m48642d(this);
        return objM48642d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM48642d : Result.m74316boximpl(objM48642d);
    }
}
