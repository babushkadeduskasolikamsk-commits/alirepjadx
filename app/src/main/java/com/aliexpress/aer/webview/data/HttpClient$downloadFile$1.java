package com.aliexpress.aer.webview.data;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.data.HttpClient", m58029f = "HttpClient.kt", m58030i = {0, 1, 2}, m58031l = {104, 106, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED}, m58032m = "downloadFile", m58033n = {"file", "file", "file"}, m58034s = {"L$0", "L$0", "L$0"})
/* loaded from: classes4.dex */
public final class HttpClient$downloadFile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClient$downloadFile$1(HttpClient httpClient, Continuation<? super HttpClient$downloadFile$1> continuation) {
        super(continuation);
        this.this$0 = httpClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28480h(null, null, this);
    }
}
