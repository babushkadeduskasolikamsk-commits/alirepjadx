package com.aliexpress.aer.tokenInfo.refresh.repositories;

import com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InitAerRefreshTokenRepositoryImpl implements InitAerRefreshTokenRepository {

    /* renamed from: b */
    public static final C7496a f23268b = new C7496a(null);

    /* renamed from: a */
    public final InterfaceC7497a f23269a;

    /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$a */
    public static final class C7496a {
        public /* synthetic */ C7496a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7496a() {
        }
    }

    public InitAerRefreshTokenRepositoryImpl(InterfaceC7497a refreshAerTokenNetworkRepository) {
        Intrinsics.checkNotNullParameter(refreshAerTokenNetworkRepository, "refreshAerTokenNetworkRepository");
        this.f23269a = refreshAerTokenNetworkRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28463a(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r9
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl$execute$1
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> La0
            goto L4d
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.tokenInfo.refresh.repositories.a r1 = r7.f23269a     // Catch: java.lang.Exception -> La0
            r9 = 1
            java.lang.String r2 = "RefreshToken"
            java.lang.String r3 = "v2/bx/auth/v2/app/jwt-refresh/init"
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenRequestBody r4 = new com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenRequestBody     // Catch: java.lang.Exception -> La0
            r4.<init>(r8)     // Catch: java.lang.Exception -> La0
            java.lang.Class<com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenResponseBody> r5 = com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.RefreshTokenResponseBody.class
            r6.label = r9     // Catch: java.lang.Exception -> La0
            java.lang.Object r9 = r1.mo28472a(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> La0
            if (r9 != r0) goto L4d
            return r0
        L4d:
            com.aliexpress.service.task.task.BusinessResult r9 = (com.aliexpress.service.task.task.BusinessResult) r9     // Catch: java.lang.Exception -> La0
            java.lang.Object r8 = r9.getData()     // Catch: java.lang.Exception -> La0
            boolean r9 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.RefreshTokenResponseBody     // Catch: java.lang.Exception -> La0
            if (r9 == 0) goto L89
            r9 = r8
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenResponseBody r9 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.RefreshTokenResponseBody) r9     // Catch: java.lang.Exception -> La0
            java.lang.String r9 = r9.getCode()     // Catch: java.lang.Exception -> La0
            java.lang.String r0 = "OK"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)     // Catch: java.lang.Exception -> La0
            if (r9 == 0) goto L7e
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenResponseBody r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.RefreshTokenResponseBody) r8     // Catch: java.lang.Exception -> La0
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result r8 = r8.getResult()     // Catch: java.lang.Exception -> La0
            if (r8 == 0) goto L7b
            com.aliexpress.aer.tokenInfo.AerTokenData r8 = r8.getTokens()     // Catch: java.lang.Exception -> La0
            if (r8 != 0) goto L75
            goto L7b
        L75:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$b r9 = new com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$b     // Catch: java.lang.Exception -> La0
            r9.<init>(r8)     // Catch: java.lang.Exception -> La0
            return r9
        L7b:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$c r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a     // Catch: java.lang.Exception -> La0
            return r8
        L7e:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$RefreshTokenResponseBody r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.RefreshTokenResponseBody) r8     // Catch: java.lang.Exception -> La0
            java.lang.String r8 = r8.getCode()     // Catch: java.lang.Exception -> La0
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a r8 = r7.m28471b(r8)     // Catch: java.lang.Exception -> La0
            return r8
        L89:
            boolean r9 = r8 instanceof com.aliexpress.common.apibase.exception.AeResultException     // Catch: java.lang.Exception -> La0
            if (r9 == 0) goto L96
            com.aliexpress.common.apibase.exception.AeResultException r8 = (com.aliexpress.common.apibase.exception.AeResultException) r8     // Catch: java.lang.Exception -> La0
            java.lang.String r8 = r8.code     // Catch: java.lang.Exception -> La0
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a r8 = r7.m28471b(r8)     // Catch: java.lang.Exception -> La0
            return r8
        L96:
            boolean r8 = r8 instanceof com.aliexpress.common.p085io.net.akita.exception.AkInvokeException     // Catch: java.lang.Exception -> La0
            if (r8 == 0) goto L9d
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$b r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.a.b.f23265a     // Catch: java.lang.Exception -> La0
            return r8
        L9d:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$c r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a     // Catch: java.lang.Exception -> La0
            return r8
        La0:
            com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$c r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl.mo28463a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InitAerRefreshTokenRepository.AbstractC7495a.a m28471b(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1098472079) {
                if (iHashCode != -976517004) {
                    if (iHashCode == 896955301 && str.equals("INVALID_ACCOUNT")) {
                        return new InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.C23672a(str);
                    }
                } else if (str.equals("INVALID_CREDENTIALS")) {
                    return new InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.b(str);
                }
            } else if (str.equals("INVALID_TOKEN")) {
                return new InitAerRefreshTokenRepository.AbstractC7495a.a.AbstractC23671a.c(str);
            }
        }
        return InitAerRefreshTokenRepository.AbstractC7495a.a.c.f23266a;
    }
}
