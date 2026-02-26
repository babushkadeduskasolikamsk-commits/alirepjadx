package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5680f0;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class PreCheckRepositoryImpl implements InterfaceC5680f0 {

    /* renamed from: a */
    public final InterfaceC23407a f19352a;

    public PreCheckRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19352a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5680f0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22872a(com.aliexpress.aer.login.data.models.PreCheckRequestBody r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl$execute$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r4.f19352a
            gk.h0 r2 = new gk.h0
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r5 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 3
            r1 = 0
            if (r5 == 0) goto L66
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r5 = r6.getData()
            com.aliexpress.aer.login.data.models.PreCheckResponse r5 = (com.aliexpress.aer.login.data.models.PreCheckResponse) r5
            if (r5 == 0) goto L60
            com.aliexpress.aer.login.data.repositories.f0$a$c r6 = new com.aliexpress.aer.login.data.repositories.f0$a$c
            com.aliexpress.aer.login.data.models.PreCheckResponse$Result r5 = r5.getResult()
            r6.<init>(r5)
            return r6
        L60:
            com.aliexpress.aer.login.data.repositories.f0$a$d r5 = new com.aliexpress.aer.login.data.repositories.f0$a$d
            r5.<init>(r1, r1, r0, r1)
            return r5
        L66:
            boolean r5 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r5 == 0) goto L8c
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r6 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r6
            java.lang.Object r5 = r6.getError()
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r6 == 0) goto L77
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r5 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r5
            goto L78
        L77:
            r5 = r1
        L78:
            if (r5 == 0) goto L86
            java.lang.String r5 = r5.getMessage()
            com.aliexpress.aer.login.data.repositories.f0$a r5 = r4.m22873b(r5)
            if (r5 != 0) goto L85
            goto L86
        L85:
            return r5
        L86:
            com.aliexpress.aer.login.data.repositories.f0$a$d r5 = new com.aliexpress.aer.login.data.repositories.f0$a$d
            r5.<init>(r1, r1, r0, r1)
            return r5
        L8c:
            boolean r5 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r5 == 0) goto L96
            com.aliexpress.aer.login.data.repositories.f0$a$b r5 = new com.aliexpress.aer.login.data.repositories.f0$a$b
            r5.<init>(r1, r1, r0, r1)
            return r5
        L96:
            com.aliexpress.aer.login.data.repositories.f0$a$d r5 = new com.aliexpress.aer.login.data.repositories.f0$a$d
            r5.<init>(r1, r1, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.PreCheckRepositoryImpl.mo22872a(com.aliexpress.aer.login.data.models.PreCheckRequestBody, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC5680f0.a m22873b(String str) {
        return new InterfaceC5680f0.a.C23576a(str);
    }
}
