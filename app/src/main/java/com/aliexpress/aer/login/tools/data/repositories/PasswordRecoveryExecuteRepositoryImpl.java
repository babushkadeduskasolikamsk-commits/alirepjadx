package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5756a;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class PasswordRecoveryExecuteRepositoryImpl implements InterfaceC5756a {

    /* renamed from: a */
    public final InterfaceC23407a f19774a;

    public PasswordRecoveryExecuteRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19774a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5756a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23225a(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r7 = r9 instanceof com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl$execute$1
            if (r7 == 0) goto L13
            r7 = r9
            com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl$execute$1 r7 = (com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl$execute$1) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.label = r0
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl$execute$1 r7 = new com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl$execute$1
            r7.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            zg.a r9 = r6.f19774a
            kk.b r1 = new kk.b
            com.aliexpress.aer.login.tools.data.models.ActionPasswordChangeRequestBody r4 = new com.aliexpress.aer.login.tools.data.models.ActionPasswordChangeRequestBody
            com.aliexpress.aer.login.tools.utils.b r5 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r5 = r5.m23356a()
            java.lang.String r5 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r5, r3, r2, r3)
            r4.<init>(r5, r8)
            r1.<init>(r4)
            r7.label = r2
            java.lang.Object r9 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r9, r1, r7)
            if (r9 != r0) goto L54
            return r0
        L54:
            com.aliexpress.aer.core.network.pojo.Result r9 = (com.aliexpress.aer.core.network.pojo.Result) r9
            boolean r7 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r7 == 0) goto L94
            com.aliexpress.aer.core.network.pojo.Result$Success r9 = (com.aliexpress.aer.core.network.pojo.Result.Success) r9
            java.lang.Object r7 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r7 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r7
            if (r7 == 0) goto L69
            java.lang.String r7 = r7.getCode()
            goto L6a
        L69:
            r7 = r3
        L6a:
            java.lang.String r8 = "OK"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L75
            com.aliexpress.aer.login.tools.data.repositories.a$a$b r7 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5756a.a.b.f19780a
            return r7
        L75:
            java.lang.Object r7 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r7 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r7
            if (r7 == 0) goto L82
            java.lang.String r7 = r7.getCode()
            goto L83
        L82:
            r7 = r3
        L83:
            java.lang.Object r8 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L8f
            java.lang.String r3 = r8.getMessage()
        L8f:
            com.aliexpress.aer.login.tools.data.repositories.a$a$a r7 = r6.m23226b(r7, r3)
            return r7
        L94:
            boolean r7 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r7 == 0) goto Lbe
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r9 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r9
            java.lang.Object r7 = r9.getError()
            boolean r8 = r7 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r8 == 0) goto La5
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r7 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r7
            goto La6
        La5:
            r7 = r3
        La6:
            if (r7 == 0) goto Lb8
            java.lang.String r8 = r7.getCode()
            java.lang.String r7 = r7.getMessage()
            com.aliexpress.aer.login.tools.data.repositories.a$a$a r7 = r6.m23226b(r8, r7)
            if (r7 != 0) goto Lb7
            goto Lb8
        Lb7:
            return r7
        Lb8:
            com.aliexpress.aer.login.tools.data.repositories.a$a$a$b r7 = new com.aliexpress.aer.login.tools.data.repositories.a$a$a$b
            r7.<init>(r3)
            return r7
        Lbe:
            boolean r7 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r7 == 0) goto Lc8
            com.aliexpress.aer.login.tools.data.repositories.a$a$a$b r7 = new com.aliexpress.aer.login.tools.data.repositories.a$a$a$b
            r7.<init>(r3)
            return r7
        Lc8:
            com.aliexpress.aer.login.tools.data.repositories.a$a$a$b r7 = new com.aliexpress.aer.login.tools.data.repositories.a$a$a$b
            r7.<init>(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.PasswordRecoveryExecuteRepositoryImpl.mo23225a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC5756a.a.AbstractC23629a m23226b(String str, String str2) {
        return Intrinsics.areEqual(str, "INVALID_PASSWORD") ? new InterfaceC5756a.a.AbstractC23629a.C23630a(str2) : new InterfaceC5756a.a.AbstractC23629a.b(str2);
    }
}
