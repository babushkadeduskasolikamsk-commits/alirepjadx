package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VerifyResultEventHandler implements InterfaceC7519d {

    /* renamed from: d */
    public static final C7515a f23325d = new C7515a(null);

    /* renamed from: a */
    public final Function1 f23326a;

    /* renamed from: b */
    public final Function1 f23327b;

    /* renamed from: c */
    public final String f23328c;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$a */
    public static final class C7515a {
        public /* synthetic */ C7515a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7515a() {
        }
    }

    public VerifyResultEventHandler(Function1 onVerifyFinishEventHandler, Function1 onVerifyLogoutEventHandler) {
        Intrinsics.checkNotNullParameter(onVerifyFinishEventHandler, "onVerifyFinishEventHandler");
        Intrinsics.checkNotNullParameter(onVerifyLogoutEventHandler, "onVerifyLogoutEventHandler");
        this.f23326a = onVerifyFinishEventHandler;
        this.f23327b = onVerifyLogoutEventHandler;
        this.f23328c = "SESSION_VERIFY";
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (r9.invoke(r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0097, code lost:
    
        if (r9.invoke(r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler$handleEvent$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L29
            if (r2 != r3) goto L32
        L29:
            java.lang.Object r8 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r8 = (com.aliexpress.aer.webview.data.pojo.Event) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.Map r9 = r8.getPayload()
            java.lang.String r2 = "status"
            java.lang.Object r9 = r9.get(r2)
            boolean r2 = r9 instanceof java.lang.String
            if (r2 == 0) goto L4e
            java.lang.String r9 = (java.lang.String) r9
            goto L4f
        L4e:
            r9 = r4
        L4f:
            if (r9 == 0) goto L9f
            int r2 = r9.hashCode()
            r6 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
            if (r2 == r6) goto L84
            r6 = -1097329270(0xffffffffbe98158a, float:-0.29703933)
            if (r2 == r6) goto L6e
            r3 = 491463348(0x1d4b22b4, float:2.6884767E-21)
            if (r2 == r3) goto L65
            goto L9a
        L65:
            java.lang.String r2 = "not_verified"
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L9a
            goto L8d
        L6e:
            java.lang.String r2 = "logout"
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L77
            goto L9a
        L77:
            kotlin.jvm.functions.Function1 r9 = r7.f23327b
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto L9a
            goto L99
        L84:
            java.lang.String r2 = "success"
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L8d
            goto L9a
        L8d:
            kotlin.jvm.functions.Function1 r9 = r7.f23326a
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto L9a
        L99:
            return r1
        L9a:
            com.aliexpress.aer.webview.data.pojo.Event r8 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r8, r4, r5, r4)
            return r8
        L9f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "status field is required"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
