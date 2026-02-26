package com.aliexpress.aer.login.tools.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class GetPhoneMasksRepositoryImpl implements InterfaceC5757b {

    /* renamed from: a */
    public final InterfaceC23407a f19771a;

    public GetPhoneMasksRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19771a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23222a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl$execute$1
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
            zg.a r6 = r5.f19771a
            kk.e r2 = new kk.e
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
            if (r0 == 0) goto L8d
            com.aliexpress.aer.core.network.pojo.Result$Success r6 = (com.aliexpress.aer.core.network.pojo.Result.Success) r6
            java.lang.Object r6 = r6.getData()
            com.aliexpress.aer.login.tools.dto.PhoneMasksDto r6 = (com.aliexpress.aer.login.tools.dto.PhoneMasksDto) r6
            if (r6 == 0) goto L8a
            java.util.List r6 = r6.getResult()
            if (r6 == 0) goto L8a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L70:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L84
            java.lang.Object r1 = r6.next()
            com.aliexpress.aer.login.tools.dto.PhoneMasksDto$PhoneMaskDto r1 = (com.aliexpress.aer.login.tools.dto.PhoneMasksDto.PhoneMaskDto) r1
            com.aliexpress.aer.login.tools.mask.PhoneMask r1 = pk.AbstractC20239j.m64780b(r1)
            r0.add(r1)
            goto L70
        L84:
            com.aliexpress.aer.login.tools.data.repositories.b$a$b r6 = new com.aliexpress.aer.login.tools.data.repositories.b$a$b
            r6.<init>(r0)
            return r6
        L8a:
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r6 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            return r6
        L8d:
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r0 == 0) goto L94
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r6 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            return r6
        L94:
            boolean r6 = r6 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto L9b
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r6 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            return r6
        L9b:
            com.aliexpress.aer.login.tools.data.repositories.b$a$a r6 = com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b.a.C23631a.f19781a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.GetPhoneMasksRepositoryImpl.mo23222a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
