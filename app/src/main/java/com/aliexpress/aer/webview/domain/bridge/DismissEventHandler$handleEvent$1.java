package com.aliexpress.aer.webview.domain.bridge;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.bridge.DismissEventHandler", m58029f = "DismissEventHandler.kt", m58030i = {0}, m58031l = {12}, m58032m = "handleEvent", m58033n = {"event"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class DismissEventHandler$handleEvent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DismissEventHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DismissEventHandler$handleEvent$1(DismissEventHandler dismissEventHandler, Continuation<? super DismissEventHandler$handleEvent$1> continuation) {
        super(continuation);
        this.this$0 = dismissEventHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo28497a(null, this);
    }
}
