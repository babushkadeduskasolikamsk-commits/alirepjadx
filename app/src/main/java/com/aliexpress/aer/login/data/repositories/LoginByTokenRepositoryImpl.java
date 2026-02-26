package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LoginByTokenRepositoryImpl implements InterfaceC5670a0 {

    /* renamed from: a */
    public final Context f19348a;

    /* renamed from: b */
    public final InterfaceC23407a f19349b;

    public LoginByTokenRepositoryImpl(Context context, InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19348a = context;
        this.f19349b = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r11 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5670a0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22867a(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$execute$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r10 = r0.L$0
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L84
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5d
        L3d:
            kotlin.ResultKt.throwOnFailure(r11)
            zg.a r11 = r9.f19349b
            gk.f r2 = new gk.f
            com.aliexpress.aer.login.data.models.ActionSsoCreateTokenBody r6 = new com.aliexpress.aer.login.data.models.ActionSsoCreateTokenBody
            com.aliexpress.aer.login.data.models.Environment$a r7 = com.aliexpress.aer.login.data.models.Environment.INSTANCE
            android.content.Context r8 = r9.f19348a
            com.aliexpress.aer.login.data.models.Environment r7 = r7.m22723a(r8)
            r6.<init>(r10, r7)
            r2.<init>(r6)
            r0.label = r5
            java.lang.Object r11 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r11, r2, r0)
            if (r11 != r1) goto L5d
            goto L83
        L5d:
            r10 = r11
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            boolean r11 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r11 == 0) goto L9e
            r11 = r10
            com.aliexpress.aer.core.network.pojo.Result$Success r11 = (com.aliexpress.aer.core.network.pojo.Result.Success) r11
            java.lang.Object r11 = r11.getData()
            com.aliexpress.aer.login.data.models.ActionSsoCreateTokenResponse r11 = (com.aliexpress.aer.login.data.models.ActionSsoCreateTokenResponse) r11
            if (r11 == 0) goto L8a
            com.aliexpress.aer.login.data.models.ActionSsoCreateTokenResponse$Result r11 = r11.getResult()
            if (r11 == 0) goto L8a
            java.lang.String r11 = r11.getSsoToken()
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r11 = r9.m22868c(r11, r0)
            if (r11 != r1) goto L84
        L83:
            return r1
        L84:
            com.aliexpress.aer.login.data.repositories.a0$a r11 = (com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a) r11
            if (r11 != 0) goto L89
            goto L8a
        L89:
            return r11
        L8a:
            com.aliexpress.aer.login.data.repositories.a0$a$a r11 = new com.aliexpress.aer.login.data.repositories.a0$a$a
            com.aliexpress.aer.core.network.pojo.Result$Success r10 = (com.aliexpress.aer.core.network.pojo.Result.Success) r10
            java.lang.Object r10 = r10.getData()
            com.aliexpress.aer.login.data.models.ActionSsoCreateTokenResponse r10 = (com.aliexpress.aer.login.data.models.ActionSsoCreateTokenResponse) r10
            if (r10 == 0) goto L9a
            java.lang.String r3 = r10.getMessage()
        L9a:
            r11.<init>(r3)
            return r11
        L9e:
            boolean r11 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r11 == 0) goto Lbe
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r10 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r10
            java.lang.Object r10 = r10.getError()
            boolean r11 = r10 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r11 == 0) goto Laf
            r3 = r10
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r3 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r3
        Laf:
            if (r3 == 0) goto Lbb
            com.aliexpress.aer.login.data.repositories.a0$a$a r10 = new com.aliexpress.aer.login.data.repositories.a0$a$a
            java.lang.String r11 = r3.getMessage()
            r10.<init>(r11)
            return r10
        Lbb:
            com.aliexpress.aer.login.data.repositories.a0$a$b r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.b.f19361a
            return r10
        Lbe:
            boolean r10 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r10 == 0) goto Lc5
            com.aliexpress.aer.login.data.repositories.a0$a$c r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.c.f19362a
            return r10
        Lc5:
            com.aliexpress.aer.login.data.repositories.a0$a$b r10 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.b.f19361a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl.mo22867a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m22868c(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$loginByToken$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$loginByToken$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$loginByToken$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$loginByToken$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl$loginByToken$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            zg.a r7 = r5.f19349b
            gk.m0 r2 = new gk.m0
            com.aliexpress.aer.login.data.models.SsoLoginByTokenBody r4 = new com.aliexpress.aer.login.data.models.SsoLoginByTokenBody
            r4.<init>(r6)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r7 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r7 = (com.aliexpress.aer.core.network.pojo.Result) r7
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r6 == 0) goto L78
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.models.TokenDataResult$Result r6 = r6.getResult()
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.repositories.a0$a$d r7 = new com.aliexpress.aer.login.data.repositories.a0$a$d
            r7.<init>(r6)
            return r7
        L66:
            com.aliexpress.aer.login.data.repositories.a0$a$a r6 = new com.aliexpress.aer.login.data.repositories.a0$a$a
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r7 = (com.aliexpress.aer.login.data.models.TokenDataResult) r7
            if (r7 == 0) goto L74
            java.lang.String r0 = r7.getMessage()
        L74:
            r6.<init>(r0)
            return r6
        L78:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L98
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L89
            r0 = r6
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r0 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r0
        L89:
            if (r0 == 0) goto L95
            com.aliexpress.aer.login.data.repositories.a0$a$a r6 = new com.aliexpress.aer.login.data.repositories.a0$a$a
            java.lang.String r7 = r0.getMessage()
            r6.<init>(r7)
            return r6
        L95:
            com.aliexpress.aer.login.data.repositories.a0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.b.f19361a
            return r6
        L98:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L9f
            com.aliexpress.aer.login.data.repositories.a0$a$c r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.c.f19362a
            return r6
        L9f:
            com.aliexpress.aer.login.data.repositories.a0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5670a0.a.b.f19361a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl.m22868c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
