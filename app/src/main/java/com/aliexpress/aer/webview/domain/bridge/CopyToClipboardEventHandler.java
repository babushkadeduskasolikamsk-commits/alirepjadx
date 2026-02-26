package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CopyToClipboardEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7505a f23291c = new C7505a(null);

    /* renamed from: a */
    public final Function2 f23292a;

    /* renamed from: b */
    public final String f23293b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$a */
    public static final class C7505a {
        public /* synthetic */ C7505a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7505a() {
        }
    }

    public CopyToClipboardEventHandler(Function2 onCopyToClipboardEventHandler) {
        Intrinsics.checkNotNullParameter(onCopyToClipboardEventHandler, "onCopyToClipboardEventHandler");
        this.f23292a = onCopyToClipboardEventHandler;
        this.f23293b = "CLIPBOARD_COPY";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler$handleEvent$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r6 = (com.aliexpress.aer.webview.data.pojo.Event) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Map r7 = r6.getPayload()
            java.lang.String r2 = "text"
            java.lang.Object r7 = r7.get(r2)
            boolean r2 = r7 instanceof java.lang.String
            if (r2 == 0) goto L4a
            java.lang.String r7 = (java.lang.String) r7
            goto L4b
        L4a:
            r7 = r3
        L4b:
            if (r7 == 0) goto L5f
            kotlin.jvm.functions.Function2 r2 = r5.f23292a
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r2.invoke(r7, r0)
            if (r7 != r1) goto L5a
            return r1
        L5a:
            com.aliexpress.aer.webview.data.pojo.Event r6 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r6, r3, r4, r3)
            return r6
        L5f:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "text field is required"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
