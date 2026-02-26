package com.yandex.pay.core.network.api.pay;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl", m58029f = "YPayApiImpl.kt", m58030i = {0, 0, 0}, m58031l = {242, 181}, m58032m = "syncCardWithAttempts-0E7RQCE", m58033n = {"this", "request", "attemptsLeft"}, m58034s = {"L$0", "L$1", "I$0"})
/* loaded from: classes4.dex */
final class YPayApiImpl$syncCardWithAttempts$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13524a this$0;

    public YPayApiImpl$syncCardWithAttempts$1(AbstractC13524a abstractC13524a, Continuation<? super YPayApiImpl$syncCardWithAttempts$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM48034e = AbstractC13524a.m48034e(null, null, 0, this);
        return objM48034e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM48034e : Result.m74316boximpl(objM48034e);
    }
}
