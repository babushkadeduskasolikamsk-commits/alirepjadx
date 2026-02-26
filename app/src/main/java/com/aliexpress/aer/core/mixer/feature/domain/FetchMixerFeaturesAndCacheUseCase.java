package com.aliexpress.aer.core.mixer.feature.domain;

import com.aliexpress.aer.core.mixer.feature.data.net.InterfaceC5108a;
import com.aliexpress.aer.core.mixer.feature.storage.InterfaceC5115d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FetchMixerFeaturesAndCacheUseCase {

    /* renamed from: a */
    public final InterfaceC5108a f17862a;

    /* renamed from: b */
    public final InterfaceC5115d f17863b;

    public FetchMixerFeaturesAndCacheUseCase(InterfaceC5108a getMixerFeaturesRepository, InterfaceC5115d featureValuesStorage) {
        Intrinsics.checkNotNullParameter(getMixerFeaturesRepository, "getMixerFeaturesRepository");
        Intrinsics.checkNotNullParameter(featureValuesStorage, "featureValuesStorage");
        this.f17862a = getMixerFeaturesRepository;
        this.f17863b = featureValuesStorage;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20927a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase$execute$1 r0 = (com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase$execute$1 r0 = new com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.L$0
            com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase r0 = (com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase) r0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L2d
            goto L4a
        L2d:
            r5 = move-exception
            goto L62
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2d
            com.aliexpress.aer.core.mixer.feature.data.net.a r5 = r4.f17862a     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L2d
            r0.label = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = r5.mo20921a(r0)     // Catch: java.lang.Throwable -> L2d
            if (r5 != r1) goto L49
            return r1
        L49:
            r0 = r4
        L4a:
            com.aliexpress.aer.core.mixer.feature.data.net.a$a r5 = (com.aliexpress.aer.core.mixer.feature.data.net.InterfaceC5108a.a) r5     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r5 instanceof com.aliexpress.aer.core.mixer.feature.data.net.InterfaceC5108a.a.b     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L5b
            com.aliexpress.aer.core.mixer.feature.storage.d r0 = r0.f17863b     // Catch: java.lang.Throwable -> L2d
            com.aliexpress.aer.core.mixer.feature.data.net.a$a$b r5 = (com.aliexpress.aer.core.mixer.feature.data.net.InterfaceC5108a.a.b) r5     // Catch: java.lang.Throwable -> L2d
            java.util.Map r5 = r5.m20926a()     // Catch: java.lang.Throwable -> L2d
            r0.mo20939a(r5)     // Catch: java.lang.Throwable -> L2d
        L5b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)     // Catch: java.lang.Throwable -> L2d
            goto L6c
        L62:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
        L6c:
            java.lang.Throwable r5 = kotlin.Result.m74320exceptionOrNullimpl(r5)
            if (r5 == 0) goto L7c
            s30.i r0 = s30.C21415i.m68740b()
            r0.m68743e(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L7d
        L7c:
            r5 = 0
        L7d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.feature.domain.FetchMixerFeaturesAndCacheUseCase.m20927a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
