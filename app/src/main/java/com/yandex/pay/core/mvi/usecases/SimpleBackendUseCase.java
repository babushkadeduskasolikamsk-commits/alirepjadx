package com.yandex.pay.core.mvi.usecases;

/* loaded from: classes4.dex */
public abstract class SimpleBackendUseCase extends BackendUseCase {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m48012e(com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase r3, kotlin.Unit r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r4 = r5 instanceof com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase$performRequest$1
            if (r4 == 0) goto L13
            r4 = r5
            com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase$performRequest$1 r4 = (com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase$performRequest$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase$performRequest$1 r4 = new com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase$performRequest$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r4.label
            r0 = 1
            if (r5 == 0) goto L36
            if (r5 != r0) goto L2e
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Result r3 = (kotlin.Result) r3
            java.lang.Object r3 = r3.getValue()
            return r3
        L2e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L36:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase.m48012e(com.yandex.pay.core.mvi.usecases.SimpleBackendUseCase, kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
