package com.yandex.pay.core.network.api.mobpayment;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.mobpayment.MobilePaymentApiImpl", m58029f = "MobilePaymentApiImpl.kt", m58030i = {}, m58031l = {C16177c9.f47438O}, m58032m = "verifyBinding-X0i5taA", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class MobilePaymentApiImpl$verifyBinding$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13503a this$0;

    public MobilePaymentApiImpl$verifyBinding$1(AbstractC13503a abstractC13503a, Continuation<? super MobilePaymentApiImpl$verifyBinding$1> continuation) {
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
