package com.yandex.pay.core.network.api.trust;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.network.api.trust.TrustApiImpl", m58029f = "TrustApiImpl.kt", m58030i = {}, m58031l = {85}, m58032m = "checkCardBinding-n11Pydg", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class TrustApiImpl$checkCardBinding$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13527a this$0;

    public TrustApiImpl$checkCardBinding$1(AbstractC13527a abstractC13527a, Continuation<? super TrustApiImpl$checkCardBinding$1> continuation) {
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
