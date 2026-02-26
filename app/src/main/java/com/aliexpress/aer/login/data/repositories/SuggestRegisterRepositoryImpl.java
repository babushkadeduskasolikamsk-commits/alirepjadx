package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class SuggestRegisterRepositoryImpl implements InterfaceC5694m0 {

    /* renamed from: a */
    public final InterfaceC23407a f19354a;

    public SuggestRegisterRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19354a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5694m0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22876a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$suggest$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$suggest$1 r0 = (com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$suggest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$suggest$1 r0 = new com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$suggest$1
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
            zg.a r7 = r5.f19354a
            gk.j r2 = new gk.j
            com.aliexpress.aer.login.data.models.ActionIdBody r4 = new com.aliexpress.aer.login.data.models.ActionIdBody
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
            if (r6 == 0) goto L7d
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L5f
            java.lang.String r6 = r6.getCode()
            goto L60
        L5f:
            r6 = r0
        L60:
            java.lang.String r1 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 == 0) goto L6b
            com.aliexpress.aer.login.data.repositories.m0$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.d.f19468a
            return r6
        L6b:
            com.aliexpress.aer.login.data.repositories.m0$a$a r6 = new com.aliexpress.aer.login.data.repositories.m0$a$a
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r7 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r7
            if (r7 == 0) goto L79
            java.lang.String r0 = r7.getMessage()
        L79:
            r6.<init>(r0)
            return r6
        L7d:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L9d
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L8e
            r0 = r6
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r0 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r0
        L8e:
            if (r0 == 0) goto L9a
            com.aliexpress.aer.login.data.repositories.m0$a$a r6 = new com.aliexpress.aer.login.data.repositories.m0$a$a
            java.lang.String r7 = r0.getMessage()
            r6.<init>(r7)
            return r6
        L9a:
            com.aliexpress.aer.login.data.repositories.m0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.b.f19466a
            return r6
        L9d:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto La4
            com.aliexpress.aer.login.data.repositories.m0$a$c r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.c.f19467a
            return r6
        La4:
            com.aliexpress.aer.login.data.repositories.m0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.b.f19466a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl.mo22876a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5694m0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22877b(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$skip$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$skip$1 r0 = (com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$skip$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$skip$1 r0 = new com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl$skip$1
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
            zg.a r7 = r5.f19354a
            gk.i r2 = new gk.i
            com.aliexpress.aer.login.data.models.ActionIdBody r4 = new com.aliexpress.aer.login.data.models.ActionIdBody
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
            if (r6 == 0) goto L7d
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L5f
            java.lang.String r6 = r6.getCode()
            goto L60
        L5f:
            r6 = r0
        L60:
            java.lang.String r1 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 == 0) goto L6b
            com.aliexpress.aer.login.data.repositories.m0$a$d r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.d.f19468a
            return r6
        L6b:
            com.aliexpress.aer.login.data.repositories.m0$a$a r6 = new com.aliexpress.aer.login.data.repositories.m0$a$a
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r7 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r7
            if (r7 == 0) goto L79
            java.lang.String r0 = r7.getMessage()
        L79:
            r6.<init>(r0)
            return r6
        L7d:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto L9d
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L8e
            r0 = r6
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r0 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r0
        L8e:
            if (r0 == 0) goto L9a
            com.aliexpress.aer.login.data.repositories.m0$a$a r6 = new com.aliexpress.aer.login.data.repositories.m0$a$a
            java.lang.String r7 = r0.getMessage()
            r6.<init>(r7)
            return r6
        L9a:
            com.aliexpress.aer.login.data.repositories.m0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.b.f19466a
            return r6
        L9d:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto La4
            com.aliexpress.aer.login.data.repositories.m0$a$c r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.c.f19467a
            return r6
        La4:
            com.aliexpress.aer.login.data.repositories.m0$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5694m0.a.b.f19466a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.SuggestRegisterRepositoryImpl.mo22877b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
