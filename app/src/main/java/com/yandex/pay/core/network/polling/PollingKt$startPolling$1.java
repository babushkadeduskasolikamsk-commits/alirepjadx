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
@DebugMetadata(m58028c = "com.yandex.pay.core.network.polling.PollingKt", m58029f = "Polling.kt", m58030i = {}, m58031l = {11}, m58032m = "startPolling", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PollingKt$startPolling$1<T> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public PollingKt$startPolling$1(Continuation<? super PollingKt$startPolling$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM48644a = PollingKt.m48644a(null, null, null, this);
        return objM48644a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM48644a : Result.m74316boximpl(objM48644a);
    }
}
