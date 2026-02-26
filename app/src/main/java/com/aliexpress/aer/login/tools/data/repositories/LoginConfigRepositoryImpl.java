package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LoginConfigRepositoryImpl implements InterfaceC5759d {

    /* renamed from: a */
    public final InterfaceC23407a f19772a;

    /* renamed from: b */
    public LoginConfig f19773b;

    public LoginConfigRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19772a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23223a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl$execute$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.tools.data.models.LoginConfig r6 = r5.f19773b
            if (r6 == 0) goto L3e
            com.aliexpress.aer.login.tools.data.repositories.d$a$b r0 = new com.aliexpress.aer.login.tools.data.repositories.d$a$b
            r0.<init>(r6)
            return r0
        L3e:
            zg.a r6 = r5.f19772a
            kk.f r2 = new kk.f
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L8c
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r0 = r6.getData()
            com.aliexpress.aer.login.tools.data.models.LoginConfigResponse r0 = (com.aliexpress.aer.login.tools.data.models.LoginConfigResponse) r0
            if (r0 == 0) goto L7a
            com.aliexpress.aer.login.tools.data.models.LoginConfigResponse$Result r0 = r0.getResult()
            if (r0 == 0) goto L7a
            com.aliexpress.aer.login.tools.data.repositories.d$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.d$a$b
            com.aliexpress.aer.login.tools.data.models.LoginConfig r0 = p336jk.AbstractC17526a.m57260a(r0)
            r6.<init>(r0)
            com.aliexpress.aer.login.tools.data.models.LoginConfig r0 = r6.m23242a()
            r5.f19773b = r0
            return r6
        L7a:
            com.aliexpress.aer.login.tools.data.repositories.d$a$a$b r0 = new com.aliexpress.aer.login.tools.data.repositories.d$a$a$b
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.tools.data.models.LoginConfigResponse r6 = (com.aliexpress.aer.login.tools.data.models.LoginConfigResponse) r6
            if (r6 == 0) goto L88
            java.lang.String r1 = r6.getMessage()
        L88:
            r0.<init>(r1)
            return r0
        L8c:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto Lb0
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r6 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r6
            java.lang.Object r6 = r6.getError()
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r0 == 0) goto L9d
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L9e
        L9d:
            r6 = r1
        L9e:
            if (r6 == 0) goto Laa
            com.aliexpress.aer.login.tools.data.repositories.d$a$a$b r0 = new com.aliexpress.aer.login.tools.data.repositories.d$a$a$b
            java.lang.String r6 = r6.getMessage()
            r0.<init>(r6)
            return r0
        Laa:
            com.aliexpress.aer.login.tools.data.repositories.d$a$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.d$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        Lb0:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lba
            com.aliexpress.aer.login.tools.data.repositories.d$a$a$a r6 = new com.aliexpress.aer.login.tools.data.repositories.d$a$a$a
            r6.<init>(r1, r3, r1)
            return r6
        Lba:
            com.aliexpress.aer.login.tools.data.repositories.d$a$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.d$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl.mo23223a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
