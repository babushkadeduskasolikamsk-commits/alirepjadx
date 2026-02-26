package com.aliexpress.aer.login.tools.usecase;

import com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a;
import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5761f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LogoutUseCase {

    /* renamed from: a */
    public final ClearLocalUserDataUseCase f19848a;

    /* renamed from: b */
    public final AerCookieManager f19849b;

    /* renamed from: c */
    public final InterfaceC5761f f19850c;

    /* renamed from: d */
    public final InterfaceC4577a f19851d;

    public LogoutUseCase(ClearLocalUserDataUseCase clearLocalUserDataUseCase, AerCookieManager aerCookieManager, InterfaceC5761f logoutRepository, InterfaceC4577a userAdultInfoLocalStorage) {
        Intrinsics.checkNotNullParameter(clearLocalUserDataUseCase, "clearLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(aerCookieManager, "aerCookieManager");
        Intrinsics.checkNotNullParameter(logoutRepository, "logoutRepository");
        Intrinsics.checkNotNullParameter(userAdultInfoLocalStorage, "userAdultInfoLocalStorage");
        this.f19848a = clearLocalUserDataUseCase;
        this.f19849b = aerCookieManager;
        this.f19850c = logoutRepository;
        this.f19851d = userAdultInfoLocalStorage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        if (r10.m20931b(r0) != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[PHI: r9
  0x008d: PHI (r9v3 boolean) = (r9v2 boolean), (r9v8 boolean) binds: [B:29:0x008a, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[PHI: r9
  0x009a: PHI (r9v4 boolean) = (r9v3 boolean), (r9v9 boolean) binds: [B:32:0x0097, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23331a(boolean r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.login.tools.usecase.LogoutUseCase$execute$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.login.tools.usecase.LogoutUseCase$execute$1 r0 = (com.aliexpress.aer.login.tools.usecase.LogoutUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.usecase.LogoutUseCase$execute$1 r0 = new com.aliexpress.aer.login.tools.usecase.LogoutUseCase$execute$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L5a
            if (r2 == r7) goto L50
            if (r2 == r6) goto L4c
            if (r2 == r5) goto L46
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            boolean r9 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto La9
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            boolean r9 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L9a
        L46:
            boolean r9 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8d
        L4c:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L7a
        L50:
            boolean r9 = r0.Z$0
            java.lang.Object r10 = r0.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6c
        L5a:
            kotlin.ResultKt.throwOnFailure(r11)
            com.aliexpress.aer.login.tools.data.repositories.f r11 = r8.f19850c
            r0.L$0 = r10
            r0.Z$0 = r9
            r0.label = r7
            java.lang.Object r11 = r11.mo23224a(r0)
            if (r11 != r1) goto L6c
            goto La8
        L6c:
            com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase r11 = r8.f19848a
            r2 = 0
            r0.L$0 = r2
            r0.label = r6
            java.lang.Object r11 = r11.m23330b(r9, r10, r0)
            if (r11 != r1) goto L7a
            goto La8
        L7a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r9 = r11.booleanValue()
            com.aliexpress.aer.core.cookie.AerCookieManager r10 = r8.f19849b
            r0.Z$0 = r9
            r0.label = r5
            java.lang.Object r10 = r10.m20229j(r0)
            if (r10 != r1) goto L8d
            goto La8
        L8d:
            com.aliexpress.aer.core.mixer.ab.domain.MixerABUseCase r10 = com.aliexpress.aer.core.mixer.p074ab.domain.MixerABUseCase.f17508a
            r0.Z$0 = r9
            r0.label = r4
            java.lang.Object r10 = r10.m20473b(r0)
            if (r10 != r1) goto L9a
            goto La8
        L9a:
            com.aliexpress.aer.core.mixer.feature.domain.MixerFeatureUseCase r10 = com.aliexpress.aer.core.mixer.feature.domain.AbstractC5110b.m20934a()
            r0.Z$0 = r9
            r0.label = r3
            java.lang.Object r10 = r10.m20931b(r0)
            if (r10 != r1) goto La9
        La8:
            return r1
        La9:
            boolean r10 = p364kf.C17759a.m57840f()
            if (r10 == 0) goto Lb6
            com.aliexpress.aer.adultSettings.localStorage.a r10 = r8.f19851d
            com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status r11 = com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo.Status.UNKNOWN
            r10.mo19174b(r11)
        Lb6:
            nk.a r10 = p433nk.C19475a.f57085b
            r10.m21510b()
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.usecase.LogoutUseCase.m23331a(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
