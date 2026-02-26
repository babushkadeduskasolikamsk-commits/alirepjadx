package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$loadStartingUrl$1", m58029f = "AerInAppBrowserViewModel.kt", m58030i = {0, 0}, m58031l = {322}, m58032m = "invokeSuspend", m58033n = {"$this$launch", "url"}, m58034s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class AerInAppBrowserViewModel$loadStartingUrl$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AerInAppBrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerInAppBrowserViewModel$loadStartingUrl$1(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation<? super AerInAppBrowserViewModel$loadStartingUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = aerInAppBrowserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AerInAppBrowserViewModel$loadStartingUrl$1 aerInAppBrowserViewModel$loadStartingUrl$1 = new AerInAppBrowserViewModel$loadStartingUrl$1(this.this$0, continuation);
        aerInAppBrowserViewModel$loadStartingUrl$1.L$0 = obj;
        return aerInAppBrowserViewModel$loadStartingUrl$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r0 = r13.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.InterfaceC18448n0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L85
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1f:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            kotlinx.coroutines.n0 r14 = (kotlinx.coroutines.InterfaceC18448n0) r14
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r1 = r13.this$0
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r1 = r1.m28825G0()
            java.lang.String r1 = r1.m28518g()
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r3 = r13.this$0
            com.aliexpress.aer.webview.domain.usecase.w r3 = r3.m28838U0()
            com.aliexpress.aer.webview.data.pojo.Whitelist r3 = r3.m28629a()
            boolean r3 = p274ho.AbstractC15186a.m52988a(r3, r1)
            if (r3 != 0) goto L4f
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r14 = r13.this$0
            eo.g$a r0 = new eo.g$a
            java.lang.String r2 = "Url is not in whitelist"
            r0.<init>(r2)
            r14.m28841X0(r0, r1)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L4f:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r3 = r13.this$0
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r3 = r3.m28825G0()
            java.lang.String r5 = r3.m28515d()
            if (r5 == 0) goto L86
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r3 = r13.this$0
            kotlinx.coroutines.flow.w0 r12 = com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28793b0(r3)
            kotlinx.coroutines.flow.w0 r3 = com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28793b0(r3)
            java.lang.Object r3 = r3.getValue()
            r4 = r3
            com.aliexpress.aer.webview.presentation.fragment.y r4 = (com.aliexpress.aer.webview.presentation.fragment.C7606y) r4
            r10 = 30
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.aliexpress.aer.webview.presentation.fragment.y r3 = com.aliexpress.aer.webview.presentation.fragment.C7606y.m28897b(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.L$0 = r14
            r13.L$1 = r1
            r13.label = r2
            java.lang.Object r14 = r12.emit(r3, r13)
            if (r14 != r0) goto L84
            return r0
        L84:
            r0 = r1
        L85:
            r1 = r0
        L86:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r14 = r13.this$0
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r14 = r14.m28825G0()
            java.lang.String r14 = r14.m28514c()
            if (r14 == 0) goto La5
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            byte[] r14 = r14.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r0)
            if (r14 == 0) goto La5
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r0 = r13.this$0
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28810r0(r0, r1, r14)
            goto Laa
        La5:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r14 = r13.this$0
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28795d0(r14, r1)
        Laa:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel r14 = r13.this$0
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28812t0(r14, r2)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$loadStartingUrl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerInAppBrowserViewModel$loadStartingUrl$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
