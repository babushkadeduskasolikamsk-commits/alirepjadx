package com.yandex.pay.core.network.api.pay;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.pay.YPayApiImpl", m58029f = "YPayApiImpl.kt", m58030i = {}, m58031l = {242}, m58032m = "resendPrepaymentTfaCode-gIAlu-s", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class YPayApiImpl$resendPrepaymentTfaCode$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13524a this$0;

    public YPayApiImpl$resendPrepaymentTfaCode$1(AbstractC13524a abstractC13524a, Continuation<? super YPayApiImpl$resendPrepaymentTfaCode$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
