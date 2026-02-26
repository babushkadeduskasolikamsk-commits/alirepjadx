package com.aliexpress.aer.login.tools.utils;

import com.google.gson.Gson;

/* loaded from: classes4.dex */
public abstract class NetworkClientKt {

    /* renamed from: a */
    public static final Gson f19856a = new Gson();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m23345b(p815zg.InterfaceC23407a r4, com.aliexpress.aer.core.network.model.request.Request r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof com.aliexpress.aer.login.tools.utils.NetworkClientKt$requestWithResult$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.tools.utils.NetworkClientKt$requestWithResult$1 r0 = (com.aliexpress.aer.login.tools.utils.NetworkClientKt$requestWithResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.utils.NetworkClientKt$requestWithResult$1 r0 = new com.aliexpress.aer.login.tools.utils.NetworkClientKt$requestWithResult$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.aliexpress.aer.core.network.model.request.Request r5 = (com.aliexpress.aer.core.network.model.request.Request) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L70
            goto L46
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L70
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L70
            r0.label = r3     // Catch: java.lang.Throwable -> L70
            java.lang.Object r6 = r4.mo15941b(r5, r0)     // Catch: java.lang.Throwable -> L70
            if (r6 != r1) goto L46
            return r1
        L46:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6     // Catch: java.lang.Throwable -> L70
            com.aliexpress.aer.core.network.pojo.Raw r4 = r6.getRaw()     // Catch: java.lang.Throwable -> L70
            okhttp3.a0 r4 = r4.getOkResponse()     // Catch: java.lang.Throwable -> L70
            if (r4 == 0) goto L69
            com.aliexpress.aer.login.tools.utils.a r0 = new com.aliexpress.aer.login.tools.utils.a     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            com.aliexpress.aer.core.network.pojo.Raw r6 = r6.getRaw()     // Catch: java.lang.Throwable -> L70
            java.lang.String r6 = r6.getBody()     // Catch: java.lang.Throwable -> L70
            com.aliexpress.aer.core.network.pojo.Response r4 = r0.m23353h(r5, r4, r6)     // Catch: java.lang.Throwable -> L70
            com.aliexpress.aer.core.network.pojo.Result r4 = r4.getResult()     // Catch: java.lang.Throwable -> L70
            if (r4 != 0) goto L6b
        L69:
            com.aliexpress.aer.core.network.pojo.Result$Error$NotSuccessful r4 = com.aliexpress.aer.core.network.pojo.Result.Error.NotSuccessful.INSTANCE     // Catch: java.lang.Throwable -> L70
        L6b:
            java.lang.Object r4 = kotlin.Result.m74317constructorimpl(r4)     // Catch: java.lang.Throwable -> L70
            goto L7b
        L70:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m74317constructorimpl(r4)
        L7b:
            com.aliexpress.aer.core.network.pojo.Result$Error$NotSuccessful r5 = com.aliexpress.aer.core.network.pojo.Result.Error.NotSuccessful.INSTANCE
            boolean r6 = kotlin.Result.m74323isFailureimpl(r4)
            if (r6 == 0) goto L84
            r4 = r5
        L84:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(zg.a, com.aliexpress.aer.core.network.model.request.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
