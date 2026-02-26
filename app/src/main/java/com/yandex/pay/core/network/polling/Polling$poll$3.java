package com.yandex.pay.core.network.polling;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.polling.Polling", m58029f = "Polling.kt", m58030i = {0, 0, 1, 1, 1}, m58031l = {25, 26, C16177c9.f47433J}, m58032m = "poll", m58033n = {"this", "retryCounter", "this", IWaStat.KEY_VERIFY_RESULT, "retryCounter"}, m58034s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes4.dex */
public final class Polling$poll$3 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Polling this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Polling$poll$3(Polling polling, Continuation<? super Polling$poll$3> continuation) {
        super(continuation);
        this.this$0 = polling;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m48641c(0, this);
    }
}
