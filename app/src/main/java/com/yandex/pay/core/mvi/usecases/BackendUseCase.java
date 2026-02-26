package com.yandex.pay.core.mvi.usecases;

/* loaded from: classes4.dex */
public abstract class BackendUseCase extends UseCase {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m48011d(com.yandex.pay.core.mvi.usecases.BackendUseCase r3, java.lang.Object r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r4 = r5 instanceof com.yandex.pay.core.mvi.usecases.BackendUseCase$run$1
            if (r4 == 0) goto L13
            r4 = r5
            com.yandex.pay.core.mvi.usecases.BackendUseCase$run$1 r4 = (com.yandex.pay.core.mvi.usecases.BackendUseCase$run$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            com.yandex.pay.core.mvi.usecases.BackendUseCase$run$1 r4 = new com.yandex.pay.core.mvi.usecases.BackendUseCase$run$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r4.label
            r0 = 0
            if (r5 == 0) goto L47
            r1 = 1
            if (r5 != r1) goto L3f
            java.lang.Object r4 = r4.L$0
            android.support.v4.media.AbstractC0272a.m854a(r4)
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L4b
            kotlin.Result r3 = (kotlin.Result) r3     // Catch: java.lang.Exception -> L4b
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Exception -> L4b
            boolean r4 = kotlin.Result.m74324isSuccessimpl(r3)     // Catch: java.lang.Exception -> L4b
            if (r4 != 0) goto L3e
            java.lang.Object r3 = kotlin.Result.m74317constructorimpl(r3)     // Catch: java.lang.Exception -> L4b
            goto L56
        L3e:
            throw r0     // Catch: java.lang.Exception -> L4b
        L3f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L47:
            kotlin.ResultKt.throwOnFailure(r3)
            throw r0     // Catch: java.lang.Exception -> L4b
        L4b:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m74317constructorimpl(r3)
        L56:
            kotlin.Result r3 = kotlin.Result.m74316boximpl(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.mvi.usecases.BackendUseCase.m48011d(com.yandex.pay.core.mvi.usecases.BackendUseCase, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
