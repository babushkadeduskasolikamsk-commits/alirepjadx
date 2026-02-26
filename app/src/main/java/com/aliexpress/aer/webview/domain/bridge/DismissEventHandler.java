package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DismissEventHandler implements InterfaceC7519d {

    /* renamed from: a */
    public final Function1 f23294a;

    /* renamed from: b */
    public final String f23295b;

    public DismissEventHandler(Function1 onDismissEventHandler) {
        Intrinsics.checkNotNullParameter(onDismissEventHandler, "onDismissEventHandler");
        this.f23294a = onDismissEventHandler;
        this.f23295b = "DISMISS";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.webview.domain.bridge.DismissEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.webview.domain.bridge.DismissEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.DismissEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.DismissEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.DismissEventHandler$handleEvent$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r5 = (com.aliexpress.aer.webview.data.pojo.Event) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function1 r6 = r4.f23294a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r6 = 0
            com.aliexpress.aer.webview.data.pojo.Event r5 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r5, r6, r3, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.DismissEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
