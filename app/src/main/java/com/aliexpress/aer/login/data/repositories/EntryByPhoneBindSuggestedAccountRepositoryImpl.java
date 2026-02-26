package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5677e;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneBindSuggestedAccountRepositoryImpl implements InterfaceC5677e {

    /* renamed from: a */
    public final InterfaceC23407a f19330a;

    public EntryByPhoneBindSuggestedAccountRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19330a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5677e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22827a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl$execute$1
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
            zg.a r7 = r5.f19330a
            gk.s r2 = new gk.s
            com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody r4 = new com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody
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
            if (r6 == 0) goto L8a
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
            com.aliexpress.aer.login.data.repositories.e$a$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5677e.a.b.f19401a
            return r6
        L6b:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r6 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r6
            if (r6 == 0) goto L78
            java.lang.String r6 = r6.getCode()
            goto L79
        L78:
            r6 = r0
        L79:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.tools.data.models.MessageResponse r7 = (com.aliexpress.aer.login.tools.data.models.MessageResponse) r7
            if (r7 == 0) goto L85
            java.lang.String r0 = r7.getMessage()
        L85:
            com.aliexpress.aer.login.data.repositories.e$a$a r6 = r5.m22828b(r6, r0)
            return r6
        L8a:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lb4
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L9b
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L9c
        L9b:
            r6 = r0
        L9c:
            if (r6 == 0) goto Lae
            java.lang.String r7 = r6.getCode()
            java.lang.String r6 = r6.getMessage()
            com.aliexpress.aer.login.data.repositories.e$a$a r6 = r5.m22828b(r7, r6)
            if (r6 != 0) goto Lad
            goto Lae
        Lad:
            return r6
        Lae:
            com.aliexpress.aer.login.data.repositories.e$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.e$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        Lb4:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lbe
            com.aliexpress.aer.login.data.repositories.e$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.e$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        Lbe:
            com.aliexpress.aer.login.data.repositories.e$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.e$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneBindSuggestedAccountRepositoryImpl.mo22827a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC5677e.a.AbstractC23573a m22828b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1564453265:
                    if (str.equals("PHONE_OCCUPIED")) {
                        return new InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.d(str2);
                    }
                    break;
                case -1382441435:
                    if (str.equals("PHONE_NOT_VERIFIED")) {
                        return new InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.c(str2);
                    }
                    break;
                case -639121434:
                    if (str.equals("FLOW_STATE_EXPIRED")) {
                        return new InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.b(str2);
                    }
                    break;
                case 85443364:
                    if (str.equals("ACCOUNT_NOT_FOUND")) {
                        return new InterfaceC5677e.a.AbstractC23573a.AbstractC23574a.C23575a(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5677e.a.AbstractC23573a.c(str2);
    }
}
