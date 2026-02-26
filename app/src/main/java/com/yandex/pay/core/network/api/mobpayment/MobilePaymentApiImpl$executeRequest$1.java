package com.yandex.pay.core.network.api.mobpayment;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.mobpayment.MobilePaymentApiImpl", m58029f = "MobilePaymentApiImpl.kt", m58030i = {0, 0, 0}, m58031l = {77}, m58032m = "executeRequest-0E7RQCE", m58033n = {"this", "request", "timeMark$iv"}, m58034s = {"L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
final class MobilePaymentApiImpl$executeRequest$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13503a this$0;

    public MobilePaymentApiImpl$executeRequest$1(AbstractC13503a abstractC13503a, Continuation<? super MobilePaymentApiImpl$executeRequest$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM48027a = AbstractC13503a.m48027a(null, null, null, this);
        return objM48027a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM48027a : Result.m74316boximpl(objM48027a);
    }
}
