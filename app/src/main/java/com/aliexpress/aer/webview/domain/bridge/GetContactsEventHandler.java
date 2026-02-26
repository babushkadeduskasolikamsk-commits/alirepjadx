package com.aliexpress.aer.webview.domain.bridge;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetContactsEventHandler implements InterfaceC7519d {

    /* renamed from: c */
    public static final C7507a f23302c = new C7507a(null);

    /* renamed from: a */
    public final Function1 f23303a;

    /* renamed from: b */
    public final String f23304b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$a */
    public static final class C7507a {
        public /* synthetic */ C7507a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7507a() {
        }
    }

    public GetContactsEventHandler(Function1 onGetContactsEventHandler) {
        Intrinsics.checkNotNullParameter(onGetContactsEventHandler, "onGetContactsEventHandler");
        this.f23303a = onGetContactsEventHandler;
        this.f23304b = "GET_CONTACTS";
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
            boolean r0 = r6 instanceof com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$handleEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$handleEvent$1 r0 = (com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$handleEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$handleEvent$1 r0 = new com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler$handleEvent$1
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
            kotlin.jvm.functions.Function1 r6 = r4.f23303a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            eo.c r6 = (p194eo.InterfaceC14278c) r6
            eo.c$b r0 = p194eo.InterfaceC14278c.b.f42187a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L56
            java.lang.String r6 = "PERMISSION_DENIED"
            com.aliexpress.aer.webview.data.pojo.Event r5 = r5.makeError(r6)
            return r5
        L56:
            eo.c$a r0 = p194eo.InterfaceC14278c.a.f42186a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L65
            java.lang.String r6 = "CONTACTS_FETCH_FAILED"
            com.aliexpress.aer.webview.data.pojo.Event r5 = r5.makeError(r6)
            return r5
        L65:
            boolean r0 = r6 instanceof p194eo.InterfaceC14278c.c
            if (r0 == 0) goto L7e
            eo.c$c r6 = (p194eo.InterfaceC14278c.c) r6
            java.util.List r6 = r6.m50413a()
            java.lang.String r0 = "contacts"
            kotlin.Pair r6 = kotlin.TuplesKt.m57998to(r0, r6)
            java.util.Map r6 = kotlin.collections.MapsKt.mapOf(r6)
            com.aliexpress.aer.webview.data.pojo.Event r5 = r5.makeSuccess(r6)
            return r5
        L7e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler.mo28497a(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
