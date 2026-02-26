package com.aliexpress.aer.change.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22259d;

/* loaded from: classes4.dex */
public final class PasswordChangeExecuteRepositoryImpl implements InterfaceC22259d {

    /* renamed from: a */
    public final InterfaceC23407a f16865a;

    public PasswordChangeExecuteRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16865a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22259d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19483a(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl$execute$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            zg.a r8 = r5.f16865a
            yd.f r2 = new yd.f
            com.aliexpress.aer.change.data.models.ChangePasswordExecuteRequestBody r4 = new com.aliexpress.aer.change.data.models.ChangePasswordExecuteRequestBody
            r4.<init>(r7, r6)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r8 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r8 = (com.aliexpress.aer.core.network.pojo.Result) r8
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r7 = 0
            if (r6 == 0) goto L7d
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r6 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L5f
            java.lang.String r6 = r6.getCode()
            goto L60
        L5f:
            r6 = r7
        L60:
            java.lang.String r0 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 == 0) goto L6b
            uk.d$a$b r6 = uk.InterfaceC22259d.a.b.f65996a
            return r6
        L6b:
            uk.d$a$a$a r6 = new uk.d$a$a$a
            java.lang.Object r8 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L79
            java.lang.String r7 = r8.getMessage()
        L79:
            r6.<init>(r7)
            return r6
        L7d:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto La1
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r8 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r8
            java.lang.Object r6 = r8.getError()
            boolean r8 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r8 == 0) goto L8e
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L8f
        L8e:
            r6 = r7
        L8f:
            if (r6 == 0) goto L9b
            uk.d$a$a$a r7 = new uk.d$a$a$a
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            return r7
        L9b:
            uk.d$a$a$c r6 = new uk.d$a$a$c
            r6.<init>(r7, r3, r7)
            return r6
        La1:
            boolean r6 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lab
            uk.d$a$a$b r6 = new uk.d$a$a$b
            r6.<init>(r7)
            return r6
        Lab:
            uk.d$a$a$c r6 = new uk.d$a$a$c
            r6.<init>(r7, r3, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.PasswordChangeExecuteRepositoryImpl.mo19483a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
