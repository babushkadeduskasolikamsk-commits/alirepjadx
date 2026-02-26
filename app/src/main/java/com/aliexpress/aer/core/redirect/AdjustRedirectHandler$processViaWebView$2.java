package com.aliexpress.aer.core.redirect;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaWebView$2", m58029f = "RedirectHandler.kt", m58030i = {}, m58031l = {130}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AdjustRedirectHandler$processViaWebView$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super String>, Object> {
    final /* synthetic */ String $url;
    Object L$0;
    int label;

    /* renamed from: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processViaWebView$2$a */
    public static final class C5230a extends WebViewClient {

        /* renamed from: a */
        public final /* synthetic */ Continuation f18132a;

        /* renamed from: b */
        public final /* synthetic */ WebView f18133b;

        public C5230a(Continuation continuation, WebView webView) {
            this.f18132a = continuation;
            this.f18133b = webView;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Continuation continuation = this.f18132a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(request.getUrl().toString()));
            this.f18133b.destroy();
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustRedirectHandler$processViaWebView$2(String str, Continuation<? super AdjustRedirectHandler$processViaWebView$2> continuation) {
        super(2, continuation);
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdjustRedirectHandler$processViaWebView$2(this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$url;
        this.L$0 = str;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        WebView webView = new WebView(AbstractC8160a.m30717b());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new C5230a(safeContinuation, webView));
        webView.loadUrl(str);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super String> continuation) {
        return ((AdjustRedirectHandler$processViaWebView$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
