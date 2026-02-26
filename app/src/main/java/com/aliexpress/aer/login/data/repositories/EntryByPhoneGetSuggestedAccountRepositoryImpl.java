package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5681g;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneGetSuggestedAccountRepositoryImpl implements InterfaceC5681g {

    /* renamed from: a */
    public final InterfaceC23407a f19331a;

    public EntryByPhoneGetSuggestedAccountRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19331a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5681g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22829a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl$execute$1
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
            zg.a r7 = r5.f19331a
            gk.t r2 = new gk.t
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
            if (r6 == 0) goto L9e
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse r6 = (com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse) r6
            if (r6 == 0) goto L5f
            java.lang.String r6 = r6.getCode()
            goto L60
        L5f:
            r6 = r0
        L60:
            java.lang.String r1 = "OK"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 == 0) goto L7f
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse r6 = (com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse) r6
            if (r6 == 0) goto L7c
            com.aliexpress.aer.login.data.models.SuggestedAccount r6 = r6.getResult()
            if (r6 == 0) goto L7c
            com.aliexpress.aer.login.data.repositories.g$a$b$a r7 = new com.aliexpress.aer.login.data.repositories.g$a$b$a
            r7.<init>(r6)
            return r7
        L7c:
            com.aliexpress.aer.login.data.repositories.g$a$b$b r6 = com.aliexpress.aer.login.data.repositories.InterfaceC5681g.a.b.C23581b.f19418a
            return r6
        L7f:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse r6 = (com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse) r6
            if (r6 == 0) goto L8c
            java.lang.String r6 = r6.getCode()
            goto L8d
        L8c:
            r6 = r0
        L8d:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse r7 = (com.aliexpress.aer.login.data.models.EntryByPhoneGetSuggestedAccountResponse) r7
            if (r7 == 0) goto L99
            java.lang.String r0 = r7.getMessage()
        L99:
            com.aliexpress.aer.login.data.repositories.g$a$a r6 = r5.m22830b(r6, r0)
            return r6
        L9e:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lc8
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto Laf
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto Lb0
        Laf:
            r6 = r0
        Lb0:
            if (r6 == 0) goto Lc2
            java.lang.String r7 = r6.getCode()
            java.lang.String r6 = r6.getMessage()
            com.aliexpress.aer.login.data.repositories.g$a$a r6 = r5.m22830b(r7, r6)
            if (r6 != 0) goto Lc1
            goto Lc2
        Lc1:
            return r6
        Lc2:
            com.aliexpress.aer.login.data.repositories.g$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.g$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        Lc8:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Ld2
            com.aliexpress.aer.login.data.repositories.g$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.g$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        Ld2:
            com.aliexpress.aer.login.data.repositories.g$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.g$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneGetSuggestedAccountRepositoryImpl.mo22829a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC5681g.a.AbstractC23577a m22830b(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1382441435) {
                if (iHashCode != -639121434) {
                    if (iHashCode == 896955301 && str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC5681g.a.AbstractC23577a.AbstractC23578a.b(str2);
                    }
                } else if (str.equals("FLOW_STATE_EXPIRED")) {
                    return new InterfaceC5681g.a.AbstractC23577a.AbstractC23578a.C23579a(str2);
                }
            } else if (str.equals("PHONE_NOT_VERIFIED")) {
                return new InterfaceC5681g.a.AbstractC23577a.AbstractC23578a.c(str2);
            }
        }
        return new InterfaceC5681g.a.AbstractC23577a.c(str2);
    }
}
