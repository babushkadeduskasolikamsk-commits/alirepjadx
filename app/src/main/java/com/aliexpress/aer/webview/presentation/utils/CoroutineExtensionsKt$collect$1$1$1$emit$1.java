package com.aliexpress.aer.webview.presentation.utils;

import com.aliexpress.aer.webview.presentation.utils.CoroutineExtensionsKt$collect$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 176)
/* loaded from: classes4.dex */
public final class CoroutineExtensionsKt$collect$1$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoroutineExtensionsKt$collect$1.C76071.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$collect$1$1$1$emit$1(CoroutineExtensionsKt$collect$1.C76071.AnonymousClass1 anonymousClass1, Continuation<? super CoroutineExtensionsKt$collect$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
