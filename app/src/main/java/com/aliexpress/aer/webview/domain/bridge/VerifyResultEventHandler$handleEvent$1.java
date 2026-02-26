package com.aliexpress.aer.webview.domain.bridge;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler", m58029f = "VerifyResultEventHandler.kt", m58030i = {0, 1}, m58031l = {17, 18}, m58032m = "handleEvent", m58033n = {"event", "event"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class VerifyResultEventHandler$handleEvent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VerifyResultEventHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyResultEventHandler$handleEvent$1(VerifyResultEventHandler verifyResultEventHandler, Continuation<? super VerifyResultEventHandler$handleEvent$1> continuation) {
        super(continuation);
        this.this$0 = verifyResultEventHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo28497a(null, this);
    }
}
