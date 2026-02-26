package com.yandex.pay.data.publicdata;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.data.publicdata.PublicDataInteractor", m58029f = "PublicDataInteractor.kt", m58030i = {}, m58031l = {14}, m58032m = "getAvailablePaymentMethods", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class PublicDataInteractor$getAvailablePaymentMethods$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13731a this$0;

    public PublicDataInteractor$getAvailablePaymentMethods$1(AbstractC13731a abstractC13731a, Continuation<? super PublicDataInteractor$getAvailablePaymentMethods$1> continuation) {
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
