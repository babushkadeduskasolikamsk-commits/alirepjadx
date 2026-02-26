package com.aliexpress.aer.change.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class InitVerifyConfigRepositoryImpl implements InterfaceC4634a {

    /* renamed from: a */
    public final InterfaceC23407a f16862a;

    public InitVerifyConfigRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16862a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.change.data.repositories.InterfaceC4634a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19478a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl$execute$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            zg.a r6 = r5.f16862a
            yd.l r2 = new yd.l
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L6c
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse r6 = (com.aliexpress.aer.change.data.models.InitVerifyConfigResponse) r6
            if (r6 == 0) goto L66
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L66
            com.aliexpress.aer.change.data.repositories.a$a$c r0 = new com.aliexpress.aer.change.data.repositories.a$a$c
            r0.<init>(r6)
            return r0
        L66:
            com.aliexpress.aer.change.data.repositories.a$a$a r6 = new com.aliexpress.aer.change.data.repositories.a$a$a
            r6.<init>(r1)
            return r6
        L6c:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L90
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r6 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r6
            java.lang.Object r6 = r6.getError()
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r0 == 0) goto L7d
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L7e
        L7d:
            r6 = r1
        L7e:
            if (r6 == 0) goto L8a
            com.aliexpress.aer.change.data.repositories.a$a$a r0 = new com.aliexpress.aer.change.data.repositories.a$a$a
            java.lang.String r6 = r6.getMessage()
            r0.<init>(r6)
            return r0
        L8a:
            com.aliexpress.aer.change.data.repositories.a$a$a r6 = new com.aliexpress.aer.change.data.repositories.a$a$a
            r6.<init>(r1)
            return r6
        L90:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L9a
            com.aliexpress.aer.change.data.repositories.a$a$b r6 = new com.aliexpress.aer.change.data.repositories.a$a$b
            r6.<init>(r1)
            return r6
        L9a:
            com.aliexpress.aer.change.data.repositories.a$a$a r6 = new com.aliexpress.aer.change.data.repositories.a$a$a
            r6.<init>(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.InitVerifyConfigRepositoryImpl.mo19478a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
