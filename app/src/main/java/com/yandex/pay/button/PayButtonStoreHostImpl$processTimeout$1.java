package com.yandex.pay.button;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.button.PayButtonStoreHostImpl", m58029f = "PayButtonStoreHostImpl.kt", m58030i = {0, 0}, m58031l = {179, 181}, m58032m = "processTimeout", m58033n = {"this", "$this$processTimeout"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class PayButtonStoreHostImpl$processTimeout$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13447b this$0;

    public PayButtonStoreHostImpl$processTimeout$1(AbstractC13447b abstractC13447b, Continuation<? super PayButtonStoreHostImpl$processTimeout$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC13447b.m47956j(null, null, this);
    }
}
