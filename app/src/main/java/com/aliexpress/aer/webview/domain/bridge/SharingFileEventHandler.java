package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SharingFileEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7514a f23322c = new C7514a(null);

    /* renamed from: a */
    public final Function2 f23323a;

    /* renamed from: b */
    public final String f23324b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$a */
    public static final class C7514a {
        public /* synthetic */ C7514a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7514a() {
        }
    }

    public SharingFileEventHandler(Function2 onShareEventHandler) {
        Intrinsics.checkNotNullParameter(onShareEventHandler, "onShareEventHandler");
        this.f23323a = onShareEventHandler;
        this.f23324b = "SHARE_FILE";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28497a(com.aliexpress.aer.webview.data.pojo.Event r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler$handleEvent$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r9 = (com.aliexpress.aer.webview.data.pojo.Event) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb9
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Map r10 = r9.getPayload()
            java.lang.String r2 = "title"
            java.lang.Object r10 = r10.get(r2)
            boolean r2 = r10 instanceof java.lang.String
            if (r2 == 0) goto L4b
            java.lang.String r10 = (java.lang.String) r10
            goto L4c
        L4b:
            r10 = r4
        L4c:
            java.util.Map r2 = r9.getPayload()
            java.lang.String r5 = "base64"
            java.lang.Object r2 = r2.get(r5)
            boolean r5 = r2 instanceof java.lang.String
            if (r5 == 0) goto L5d
            java.lang.String r2 = (java.lang.String) r2
            goto L5e
        L5d:
            r2 = r4
        L5e:
            java.util.Map r5 = r9.getPayload()
            java.lang.String r6 = "filename"
            java.lang.Object r5 = r5.get(r6)
            boolean r6 = r5 instanceof java.lang.String
            if (r6 == 0) goto L6f
            java.lang.String r5 = (java.lang.String) r5
            goto L70
        L6f:
            r5 = r4
        L70:
            java.lang.String[] r6 = new java.lang.String[]{r2, r5}
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r7 = r6 instanceof java.util.Collection
            if (r7 == 0) goto L88
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L88
            goto La1
        L88:
            java.util.Iterator r6 = r6.iterator()
        L8c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto La1
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L8c
            java.lang.String r10 = "INCORRECT_INPUT_DATA"
            com.aliexpress.aer.webview.data.pojo.Event r9 = r9.makeError(r10)
            return r9
        La1:
            eo.i r6 = new eo.i
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r6.<init>(r10, r5, r2)
            kotlin.jvm.functions.Function2 r10 = r8.f23323a
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r10 = r10.invoke(r6, r0)
            if (r10 != r1) goto Lb9
            return r1
        Lb9:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lc6
            com.aliexpress.aer.webview.data.pojo.Event r9 = com.aliexpress.aer.webview.data.pojo.Event.makeSuccess$default(r9, r4, r3, r4)
            return r9
        Lc6:
            java.lang.String r10 = "SHARING_FAILED"
            com.aliexpress.aer.webview.data.pojo.Event r9 = r9.makeError(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
