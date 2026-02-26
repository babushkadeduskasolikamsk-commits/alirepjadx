package com.yandex.pay.core.auth.repository;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public abstract class BaseAuthFacade implements InterfaceC13453a {
    /* renamed from: a */
    public static final /* synthetic */ Object m47971a(BaseAuthFacade baseAuthFacade, String str, boolean z11, Continuation continuation) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m47972b(com.yandex.pay.core.auth.repository.BaseAuthFacade r2, java.lang.String r3, boolean r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r3 = r5 instanceof com.yandex.pay.core.auth.repository.BaseAuthFacade$authorize$1
            if (r3 == 0) goto L13
            r3 = r5
            com.yandex.pay.core.auth.repository.BaseAuthFacade$authorize$1 r3 = (com.yandex.pay.core.auth.repository.BaseAuthFacade$authorize$1) r3
            int r4 = r3.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.label = r4
            goto L18
        L13:
            com.yandex.pay.core.auth.repository.BaseAuthFacade$authorize$1 r3 = new com.yandex.pay.core.auth.repository.BaseAuthFacade$authorize$1
            r3.<init>(r2, r5)
        L18:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r3.label
            r5 = 0
            if (r4 == 0) goto L4c
            r0 = 1
            if (r4 == r0) goto L2b
            r0 = 2
            r1 = 3
            if (r4 == r0) goto L39
            if (r4 != r1) goto L31
        L2b:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L31:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L39:
            java.lang.Object r4 = r3.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r3.L$0
            android.support.v4.media.AbstractC0272a.m854a(r4)
            kotlin.ResultKt.throwOnFailure(r2)
            r3.L$0 = r5
            r3.L$1 = r5
            r3.label = r1
            throw r5
        L4c:
            kotlin.ResultKt.throwOnFailure(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.auth.repository.BaseAuthFacade.m47972b(com.yandex.pay.core.auth.repository.BaseAuthFacade, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m47973c(com.yandex.pay.core.auth.repository.BaseAuthFacade r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof com.yandex.pay.core.auth.repository.BaseAuthFacade$logout$1
            if (r0 == 0) goto L13
            r0 = r5
            com.yandex.pay.core.auth.repository.BaseAuthFacade$logout$1 r0 = (com.yandex.pay.core.auth.repository.BaseAuthFacade$logout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.core.auth.repository.BaseAuthFacade$logout$1 r0 = new com.yandex.pay.core.auth.repository.BaseAuthFacade$logout$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L36
            r4 = 2
            if (r1 != r4) goto L2e
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            java.lang.Object r4 = r0.L$0
            android.support.v4.media.AbstractC0272a.m854a(r4)
            kotlin.ResultKt.throwOnFailure(r5)
            throw r2
        L3f:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.auth.repository.BaseAuthFacade.m47973c(com.yandex.pay.core.auth.repository.BaseAuthFacade, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
