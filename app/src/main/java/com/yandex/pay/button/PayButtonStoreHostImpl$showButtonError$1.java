package com.yandex.pay.button;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.button.PayButtonStoreHostImpl", m58029f = "PayButtonStoreHostImpl.kt", m58030i = {0, 1}, m58031l = {185, 188}, m58032m = "showButtonError", m58033n = {"this", "this"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
final class PayButtonStoreHostImpl$showButtonError$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC13447b this$0;

    public PayButtonStoreHostImpl$showButtonError$1(AbstractC13447b abstractC13447b, Continuation<? super PayButtonStoreHostImpl$showButtonError$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC13447b.m47959m(null, null, this);
    }
}
