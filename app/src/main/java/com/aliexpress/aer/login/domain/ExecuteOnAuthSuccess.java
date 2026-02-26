package com.aliexpress.aer.login.domain;

/* loaded from: classes4.dex */
public final class ExecuteOnAuthSuccess {
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r7.m20931b(r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23035a(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess$invoke$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess$invoke$1 r0 = (com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess$invoke$1 r0 = new com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess$invoke$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f
            goto L86
        L2f:
            r7 = move-exception
            goto L89
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f
            goto L79
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2f
            goto L6e
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            android.content.Context r8 = com.aliexpress.service.app.AbstractC8160a.m30717b()     // Catch: java.lang.Exception -> L2f
            kr.AbstractC18761a.m60374a(r8)     // Catch: java.lang.Exception -> L2f
            if (r7 == 0) goto L50
            com.alibaba.aliexpress.masonry.track.TrackUtil.onUserLogin(r7)     // Catch: java.lang.Exception -> L2f
        L50:
            java.lang.Class<com.aliexpress.framework.inject.traffic.TrafficService> r7 = com.aliexpress.framework.inject.traffic.TrafficService.class
            r9.c r7 = p548r9.AbstractC20694c.getServiceInstance(r7)     // Catch: java.lang.Exception -> L2f
            com.aliexpress.framework.inject.traffic.TrafficService r7 = (com.aliexpress.framework.inject.traffic.TrafficService) r7     // Catch: java.lang.Exception -> L2f
            if (r7 == 0) goto L5f
            java.lang.String r8 = "login"
            r7.trackEvent(r8)     // Catch: java.lang.Exception -> L2f
        L5f:
            com.aliexpress.aer.core.cookie.e r7 = com.aliexpress.aer.core.cookie.C4855e.f17346a     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.core.cookie.AerCookieManager r7 = r7.m20250g()     // Catch: java.lang.Exception -> L2f
            r0.label = r5     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = r7.m20229j(r0)     // Catch: java.lang.Exception -> L2f
            if (r7 != r1) goto L6e
            goto L85
        L6e:
            com.aliexpress.aer.core.mixer.ab.domain.MixerABUseCase r7 = com.aliexpress.aer.core.mixer.p074ab.domain.MixerABUseCase.f17508a     // Catch: java.lang.Exception -> L2f
            r0.label = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = r7.m20473b(r0)     // Catch: java.lang.Exception -> L2f
            if (r7 != r1) goto L79
            goto L85
        L79:
            com.aliexpress.aer.core.mixer.feature.domain.MixerFeatureUseCase r7 = com.aliexpress.aer.core.mixer.feature.domain.AbstractC5110b.m20934a()     // Catch: java.lang.Exception -> L2f
            r0.label = r3     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = r7.m20931b(r0)     // Catch: java.lang.Exception -> L2f
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L2f
            return r7
        L89:
            java.lang.String r8 = "OnLoginSuccess"
            java.lang.String r0 = "Error on executing after auth success"
            int r7 = android.util.Log.e(r8, r0, r7)
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.domain.ExecuteOnAuthSuccess.m23035a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
