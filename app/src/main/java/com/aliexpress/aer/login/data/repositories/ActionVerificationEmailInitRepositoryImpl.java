package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5669a;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class ActionVerificationEmailInitRepositoryImpl implements InterfaceC5669a {

    /* renamed from: a */
    public final InterfaceC23407a f19328a;

    public ActionVerificationEmailInitRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19328a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5669a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22824a(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl$execute$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
            zg.a r9 = r7.f19328a
            gk.m r2 = new gk.m
            com.aliexpress.aer.login.data.models.ActionVerificationEmailInitRequestBody r4 = new com.aliexpress.aer.login.data.models.ActionVerificationEmailInitRequestBody
            com.aliexpress.aer.login.tools.utils.b r5 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r5 = r5.m23356a()
            com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody$ProcessType r6 = com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            r4.<init>(r5, r8)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r9 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r9, r2, r0)
            if (r9 != r1) goto L57
            return r1
        L57:
            com.aliexpress.aer.core.network.pojo.Result r9 = (com.aliexpress.aer.core.network.pojo.Result) r9
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r8 == 0) goto L93
            com.aliexpress.aer.core.network.pojo.Result$Success r9 = (com.aliexpress.aer.core.network.pojo.Result.Success) r9
            java.lang.Object r8 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r8 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r8
            if (r8 == 0) goto L74
            com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData r8 = r8.getResult()
            if (r8 == 0) goto L74
            com.aliexpress.aer.login.data.repositories.a$a$b r9 = new com.aliexpress.aer.login.data.repositories.a$a$b
            r9.<init>(r8)
            return r9
        L74:
            java.lang.Object r8 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r8 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r8
            if (r8 == 0) goto L81
            java.lang.String r8 = r8.getCode()
            goto L82
        L81:
            r8 = r0
        L82:
            java.lang.Object r9 = r9.getData()
            com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse r9 = (com.aliexpress.aer.login.tools.data.models.ActionVerificationResponse) r9
            if (r9 == 0) goto L8e
            java.lang.String r0 = r9.getMessage()
        L8e:
            com.aliexpress.aer.login.data.repositories.a$a$a r8 = r7.m22825b(r8, r0)
            return r8
        L93:
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r8 == 0) goto Lbd
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r9 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r9
            java.lang.Object r8 = r9.getError()
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r9 == 0) goto La4
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r8 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r8
            goto La5
        La4:
            r8 = r0
        La5:
            if (r8 == 0) goto Lb7
            java.lang.String r9 = r8.getCode()
            java.lang.String r8 = r8.getMessage()
            com.aliexpress.aer.login.data.repositories.a$a$a r8 = r7.m22825b(r9, r8)
            if (r8 != 0) goto Lb6
            goto Lb7
        Lb6:
            return r8
        Lb7:
            com.aliexpress.aer.login.data.repositories.a$a$a$b r8 = new com.aliexpress.aer.login.data.repositories.a$a$a$b
            r8.<init>(r0, r3, r0)
            return r8
        Lbd:
            boolean r8 = r9 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Lc7
            com.aliexpress.aer.login.data.repositories.a$a$a$b r8 = new com.aliexpress.aer.login.data.repositories.a$a$a$b
            r8.<init>(r0, r3, r0)
            return r8
        Lc7:
            com.aliexpress.aer.login.data.repositories.a$a$a$b r8 = new com.aliexpress.aer.login.data.repositories.a$a$a$b
            r8.<init>(r0, r3, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.ActionVerificationEmailInitRepositoryImpl.mo22824a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC5669a.a.AbstractC23567a m22825b(String str, String str2) {
        return Intrinsics.areEqual(str, "INCORRECT_EMAIL") ? new InterfaceC5669a.a.AbstractC23567a.c(str2) : Intrinsics.areEqual(str, "NOT_AER_ACCOUNT") ? new InterfaceC5669a.a.AbstractC23567a.C23568a(null, 1, null) : new InterfaceC5669a.a.AbstractC23567a.b(str2);
    }
}
