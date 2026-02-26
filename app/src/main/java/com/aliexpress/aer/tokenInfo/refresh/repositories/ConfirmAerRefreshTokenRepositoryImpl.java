package com.aliexpress.aer.tokenInfo.refresh.repositories;

import com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ConfirmAerRefreshTokenRepositoryImpl implements ConfirmAerRefreshTokenRepository {

    /* renamed from: b */
    public static final C7494a f23259b = new C7494a(null);

    /* renamed from: a */
    public final InterfaceC7497a f23260a;

    /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$a */
    public static final class C7494a {
        public /* synthetic */ C7494a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7494a() {
        }
    }

    public ConfirmAerRefreshTokenRepositoryImpl(InterfaceC7497a aerTokenNetworkRepository) {
        Intrinsics.checkNotNullParameter(aerTokenNetworkRepository, "aerTokenNetworkRepository");
        this.f23260a = aerTokenNetworkRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo28457a(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r9
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$execute$1) r0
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
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl$execute$1
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L8b
            goto L4d
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.tokenInfo.refresh.repositories.a r1 = r7.f23260a     // Catch: java.lang.Exception -> L8b
            r9 = 1
            java.lang.String r2 = "RefreshTokenConfirm"
            java.lang.String r3 = "v2/bx/auth/v2/app/jwt-refresh/confirm"
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenRequestBody r4 = new com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenRequestBody     // Catch: java.lang.Exception -> L8b
            r4.<init>(r8)     // Catch: java.lang.Exception -> L8b
            java.lang.Class<com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenResponseBody> r5 = com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.ConfirmRefreshTokenResponseBody.class
            r6.label = r9     // Catch: java.lang.Exception -> L8b
            java.lang.Object r9 = r1.mo28472a(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L8b
            if (r9 != r0) goto L4d
            return r0
        L4d:
            com.aliexpress.service.task.task.BusinessResult r9 = (com.aliexpress.service.task.task.BusinessResult) r9     // Catch: java.lang.Exception -> L8b
            java.lang.Object r8 = r9.getData()     // Catch: java.lang.Exception -> L8b
            boolean r9 = r8 instanceof com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.ConfirmRefreshTokenResponseBody     // Catch: java.lang.Exception -> L8b
            if (r9 == 0) goto L74
            r9 = r8
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenResponseBody r9 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.ConfirmRefreshTokenResponseBody) r9     // Catch: java.lang.Exception -> L8b
            java.lang.String r9 = r9.getCode()     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = "OK"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)     // Catch: java.lang.Exception -> L8b
            if (r9 == 0) goto L69
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$b r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.b.f23258a     // Catch: java.lang.Exception -> L8b
            return r8
        L69:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenResponseBody r8 = (com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.ConfirmRefreshTokenResponseBody) r8     // Catch: java.lang.Exception -> L8b
            java.lang.String r8 = r8.getCode()     // Catch: java.lang.Exception -> L8b
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a r8 = r7.m28462b(r8)     // Catch: java.lang.Exception -> L8b
            return r8
        L74:
            boolean r9 = r8 instanceof com.aliexpress.common.apibase.exception.AeResultException     // Catch: java.lang.Exception -> L8b
            if (r9 == 0) goto L81
            com.aliexpress.common.apibase.exception.AeResultException r8 = (com.aliexpress.common.apibase.exception.AeResultException) r8     // Catch: java.lang.Exception -> L8b
            java.lang.String r8 = r8.code     // Catch: java.lang.Exception -> L8b
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a r8 = r7.m28462b(r8)     // Catch: java.lang.Exception -> L8b
            return r8
        L81:
            boolean r8 = r8 instanceof com.aliexpress.common.p085io.net.akita.exception.AkInvokeException     // Catch: java.lang.Exception -> L8b
            if (r8 == 0) goto L88
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$b r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.a.b.f23256a     // Catch: java.lang.Exception -> L8b
            return r8
        L88:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$c r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.a.c.f23257a     // Catch: java.lang.Exception -> L8b
            return r8
        L8b:
            com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$c r8 = com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository.AbstractC7493a.a.c.f23257a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl.mo28457a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final ConfirmAerRefreshTokenRepository.AbstractC7493a.a m28462b(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1098472079) {
                if (iHashCode != -976517004) {
                    if (iHashCode == 896955301 && str.equals("INVALID_ACCOUNT")) {
                        return new ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.C23670a(str);
                    }
                } else if (str.equals("INVALID_CREDENTIALS")) {
                    return new ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.b(str);
                }
            } else if (str.equals("INVALID_TOKEN")) {
                return new ConfirmAerRefreshTokenRepository.AbstractC7493a.a.AbstractC23669a.c(str);
            }
        }
        return ConfirmAerRefreshTokenRepository.AbstractC7493a.a.c.f23257a;
    }
}
