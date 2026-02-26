package com.aliexpress.aer.login.tools.data.repositories;

/* loaded from: classes.dex */
public final class LogoutRepositoryImpl implements InterfaceC5761f {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5761f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23224a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl$execute$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.aernetwork.core.d$a r6 = com.aliexpress.aer.aernetwork.core.C4603d.f16735t
            zg.a r6 = r6.m19293p()
            kk.g r2 = new kk.g
            java.lang.Object r4 = new java.lang.Object
            r4.<init>()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r6, r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            com.aliexpress.aer.core.network.pojo.Result r6 = (com.aliexpress.aer.core.network.pojo.Result) r6
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r1 = 0
            if (r0 == 0) goto L75
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L63
            java.lang.String r6 = r6.getCode()
            goto L64
        L63:
            r6 = r1
        L64:
            java.lang.String r0 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 == 0) goto L6f
            com.aliexpress.aer.login.tools.data.repositories.f$a$b r6 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5761f.a.b.f19792a
            return r6
        L6f:
            com.aliexpress.aer.login.tools.data.repositories.f$a$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.f$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L75:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L99
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r6 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r6
            java.lang.Object r6 = r6.getError()
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r0 == 0) goto L86
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L87
        L86:
            r6 = r1
        L87:
            if (r6 == 0) goto L93
            com.aliexpress.aer.login.tools.data.repositories.f$a$a$b r0 = new com.aliexpress.aer.login.tools.data.repositories.f$a$a$b
            java.lang.String r6 = r6.getMessage()
            r0.<init>(r6)
            return r0
        L93:
            com.aliexpress.aer.login.tools.data.repositories.f$a$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.f$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        L99:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto La3
            com.aliexpress.aer.login.tools.data.repositories.f$a$a$a r6 = new com.aliexpress.aer.login.tools.data.repositories.f$a$a$a
            r6.<init>(r1, r3, r1)
            return r6
        La3:
            com.aliexpress.aer.login.tools.data.repositories.f$a$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.f$a$a$b
            r6.<init>(r1, r3, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl.mo23224a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
