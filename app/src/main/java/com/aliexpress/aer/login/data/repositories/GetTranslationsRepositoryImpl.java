package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class GetTranslationsRepositoryImpl {

    /* renamed from: a */
    public final InterfaceC23407a f19337a;

    public GetTranslationsRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19337a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m22840a(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl$execute$1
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
            zg.a r7 = r5.f19337a
            gk.d0 r2 = new gk.d0
            com.aliexpress.aer.login.data.models.TranslationsRequestBody r4 = new com.aliexpress.aer.login.data.models.TranslationsRequestBody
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
            if (r6 == 0) goto L7c
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TranslationsResponse r6 = (com.aliexpress.aer.login.data.models.TranslationsResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.models.TranslationsResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.login.data.repositories.q$b r7 = new com.aliexpress.aer.login.data.repositories.q$b
            java.util.Map r6 = r6.getTranslations()
            r7.<init>(r6)
            return r7
        L6a:
            com.aliexpress.aer.login.data.repositories.q$a$b r6 = new com.aliexpress.aer.login.data.repositories.q$a$b
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.TranslationsResponse r7 = (com.aliexpress.aer.login.data.models.TranslationsResponse) r7
            if (r7 == 0) goto L78
            java.lang.String r0 = r7.getMessage()
        L78:
            r6.<init>(r0)
            return r6
        L7c:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto La0
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L8d
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L8e
        L8d:
            r6 = r0
        L8e:
            if (r6 == 0) goto L9a
            com.aliexpress.aer.login.data.repositories.q$a$b r7 = new com.aliexpress.aer.login.data.repositories.q$a$b
            java.lang.String r6 = r6.getMessage()
            r7.<init>(r6)
            return r7
        L9a:
            com.aliexpress.aer.login.data.repositories.q$a$b r6 = new com.aliexpress.aer.login.data.repositories.q$a$b
            r6.<init>(r0, r3, r0)
            return r6
        La0:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Laa
            com.aliexpress.aer.login.data.repositories.q$a$a r6 = new com.aliexpress.aer.login.data.repositories.q$a$a
            r6.<init>(r0, r3, r0)
            return r6
        Laa:
            com.aliexpress.aer.login.data.repositories.q$a$b r6 = new com.aliexpress.aer.login.data.repositories.q$a$b
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.GetTranslationsRepositoryImpl.m22840a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
