package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel", m58029f = "AerInAppBrowserViewModel.kt", m58030i = {0}, m58031l = {641, 644, 646}, m58032m = "onSaveBlobEventHandler", m58033n = {"mimeType"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class AerInAppBrowserViewModel$onSaveBlobEventHandler$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AerInAppBrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserViewModel$onSaveBlobEventHandler$1(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation<? super AerInAppBrowserViewModel$onSaveBlobEventHandler$1> continuation) {
        super(continuation);
        this.this$0 = aerInAppBrowserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28859r1(null, null, null, this);
    }
}
