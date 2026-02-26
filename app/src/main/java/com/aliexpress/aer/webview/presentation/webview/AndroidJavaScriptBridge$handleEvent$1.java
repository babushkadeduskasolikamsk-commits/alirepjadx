package com.aliexpress.aer.webview.presentation.webview;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge", m58029f = "AndroidJavaScriptBridge.kt", m58030i = {0, 1, 2}, m58031l = {AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS, 91, 94, 100}, m58032m = "handleEvent", m58033n = {"event", "event", "event"}, m58034s = {"L$0", "L$0", "L$0"})
/* loaded from: classes4.dex */
public final class AndroidJavaScriptBridge$handleEvent$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidJavaScriptBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidJavaScriptBridge$handleEvent$1(AndroidJavaScriptBridge androidJavaScriptBridge, Continuation<? super AndroidJavaScriptBridge$handleEvent$1> continuation) {
        super(continuation);
        this.this$0 = androidJavaScriptBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28933i(null, this);
    }
}
