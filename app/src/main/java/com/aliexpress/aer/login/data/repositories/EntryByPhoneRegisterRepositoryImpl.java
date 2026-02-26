package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5693m;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneRegisterRepositoryImpl implements InterfaceC5693m {

    /* renamed from: a */
    public final InterfaceC23407a f19335a;

    public EntryByPhoneRegisterRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19335a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5693m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22836a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl$execute$1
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
            zg.a r7 = r5.f19335a
            gk.w r2 = new gk.w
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
            if (r6 == 0) goto L85
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.models.TokenDataResult$Result r6 = r6.getResult()
            if (r6 == 0) goto L66
            com.aliexpress.aer.login.data.repositories.m$a$b r7 = new com.aliexpress.aer.login.data.repositories.m$a$b
            r7.<init>(r6)
            return r7
        L66:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r6 = (com.aliexpress.aer.login.data.models.TokenDataResult) r6
            if (r6 == 0) goto L73
            java.lang.String r6 = r6.getCode()
            goto L74
        L73:
            r6 = r0
        L74:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r7 = (com.aliexpress.aer.login.data.models.TokenDataResult) r7
            if (r7 == 0) goto L80
            java.lang.String r0 = r7.getMessage()
        L80:
            com.aliexpress.aer.login.data.repositories.m$a$a r6 = r5.m22837b(r6, r0)
            return r6
        L85:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Laf
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L96
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L97
        L96:
            r6 = r0
        L97:
            if (r6 == 0) goto La9
            java.lang.String r7 = r6.getCode()
            java.lang.String r6 = r6.getMessage()
            com.aliexpress.aer.login.data.repositories.m$a$a r6 = r5.m22837b(r7, r6)
            if (r6 != 0) goto La8
            goto La9
        La8:
            return r6
        La9:
            com.aliexpress.aer.login.data.repositories.m$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.m$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        Laf:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lb9
            com.aliexpress.aer.login.data.repositories.m$a$a$b r6 = new com.aliexpress.aer.login.data.repositories.m$a$a$b
            r6.<init>(r0, r3, r0)
            return r6
        Lb9:
            com.aliexpress.aer.login.data.repositories.m$a$a$c r6 = new com.aliexpress.aer.login.data.repositories.m$a$a$c
            r6.<init>(r0, r3, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneRegisterRepositoryImpl.mo22836a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC5693m.a.AbstractC23593a m22837b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1564453265:
                    if (str.equals("PHONE_OCCUPIED")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.f(str2);
                    }
                    break;
                case -1382441435:
                    if (str.equals("PHONE_NOT_VERIFIED")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.e(str2);
                    }
                    break;
                case -953334800:
                    if (str.equals("NOT_AER_ACCOUNT")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.d(str2);
                    }
                    break;
                case -639121434:
                    if (str.equals("FLOW_STATE_EXPIRED")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.b(str2);
                    }
                    break;
                case 85443364:
                    if (str.equals("ACCOUNT_NOT_FOUND")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.C23595a(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC5693m.a.AbstractC23593a.AbstractC23594a.c(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5693m.a.AbstractC23593a.c(str2);
    }
}
