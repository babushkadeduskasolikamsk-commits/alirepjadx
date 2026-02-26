package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5676d0;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class PhoneBindRepositoryImpl implements InterfaceC5676d0 {

    /* renamed from: a */
    public final InterfaceC23407a f19351a;

    public PhoneBindRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19351a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5676d0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22870a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl$execute$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            zg.a r8 = r7.f19351a
            gk.b r2 = new gk.b
            com.aliexpress.aer.login.data.models.ActionIdBody r5 = new com.aliexpress.aer.login.data.models.ActionIdBody
            com.aliexpress.aer.login.tools.utils.b r6 = com.aliexpress.aer.login.tools.utils.C5789b.f19857a
            j$.util.concurrent.ConcurrentHashMap r6 = r6.m23356a()
            java.lang.String r6 = com.aliexpress.aer.login.tools.utils.AbstractC5790c.m23364d(r6, r4, r3, r4)
            r5.<init>(r6)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r8 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r8, r2, r0)
            if (r8 != r1) goto L54
            return r1
        L54:
            com.aliexpress.aer.core.network.pojo.Result r8 = (com.aliexpress.aer.core.network.pojo.Result) r8
            boolean r0 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r0 == 0) goto La1
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r0 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r0 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r0
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.getCode()
            goto L6a
        L69:
            r0 = r4
        L6a:
            java.lang.String r1 = "OK"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r0 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r0
            if (r0 == 0) goto L7f
            com.aliexpress.aer.login.data.repositories.d0$a$c r0 = com.aliexpress.aer.login.data.repositories.InterfaceC5676d0.a.c.f19391a
            if (r0 == 0) goto L7f
            return r0
        L7f:
            java.lang.Object r8 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L8b
            java.lang.String r4 = r8.getMessage()
        L8b:
            com.aliexpress.aer.login.data.repositories.d0$a r8 = r7.m22871b(r4)
            return r8
        L90:
            java.lang.Object r8 = r8.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r8 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r8
            if (r8 == 0) goto L9c
            java.lang.String r4 = r8.getMessage()
        L9c:
            com.aliexpress.aer.login.data.repositories.d0$a r8 = r7.m22871b(r4)
            return r8
        La1:
            boolean r0 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto Lc7
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r8 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r8
            java.lang.Object r8 = r8.getError()
            boolean r0 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r0 == 0) goto Lb2
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r8 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r8
            goto Lb3
        Lb2:
            r8 = r4
        Lb3:
            if (r8 == 0) goto Lc1
            java.lang.String r8 = r8.getMessage()
            com.aliexpress.aer.login.data.repositories.d0$a r8 = r7.m22871b(r8)
            if (r8 != 0) goto Lc0
            goto Lc1
        Lc0:
            return r8
        Lc1:
            com.aliexpress.aer.login.data.repositories.d0$a$d r8 = new com.aliexpress.aer.login.data.repositories.d0$a$d
            r8.<init>(r4, r3, r4)
            return r8
        Lc7:
            boolean r8 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Ld1
            com.aliexpress.aer.login.data.repositories.d0$a$b r8 = new com.aliexpress.aer.login.data.repositories.d0$a$b
            r8.<init>(r4, r3, r4)
            return r8
        Ld1:
            com.aliexpress.aer.login.data.repositories.d0$a$d r8 = new com.aliexpress.aer.login.data.repositories.d0$a$d
            r8.<init>(r4, r3, r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.PhoneBindRepositoryImpl.mo22870a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC5676d0.a m22871b(String str) {
        return new InterfaceC5676d0.a.C23572a(str);
    }
}
