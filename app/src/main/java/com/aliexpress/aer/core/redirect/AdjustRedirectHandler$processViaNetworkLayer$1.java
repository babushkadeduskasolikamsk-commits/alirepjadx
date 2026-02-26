package com.aliexpress.aer.core.redirect;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.AdjustRedirectHandler", m58029f = "RedirectHandler.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH}, m58032m = "processViaNetworkLayer", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AdjustRedirectHandler$processViaNetworkLayer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdjustRedirectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustRedirectHandler$processViaNetworkLayer$1(AdjustRedirectHandler adjustRedirectHandler, Continuation<? super AdjustRedirectHandler$processViaNetworkLayer$1> continuation) {
        super(continuation);
        this.this$0 = adjustRedirectHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21336d(null, this);
    }
}
