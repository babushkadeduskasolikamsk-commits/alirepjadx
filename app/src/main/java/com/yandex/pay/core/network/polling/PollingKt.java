package com.yandex.pay.core.network.polling;

/* loaded from: classes4.dex */
public abstract class PollingKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m48644a(kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function2 r5, com.yandex.pay.core.network.polling.C13679a r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.yandex.pay.core.network.polling.PollingKt$startPolling$1
            if (r0 == 0) goto L13
            r0 = r7
            com.yandex.pay.core.network.polling.PollingKt$startPolling$1 r0 = (com.yandex.pay.core.network.polling.PollingKt$startPolling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.core.network.polling.PollingKt$startPolling$1 r0 = new com.yandex.pay.core.network.polling.PollingKt$startPolling$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.getValue()
            return r4
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.yandex.pay.core.network.polling.Polling r7 = new com.yandex.pay.core.network.polling.Polling
            g70.a r2 = n70.AbstractC19398a.m62160a()
            r7.<init>(r4, r5, r6, r2)
            r0.label = r3
            java.lang.Object r4 = r7.m48642d(r0)
            if (r4 != r1) goto L4c
            return r1
        L4c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.polling.PollingKt.m48644a(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, com.yandex.pay.core.network.polling.a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
