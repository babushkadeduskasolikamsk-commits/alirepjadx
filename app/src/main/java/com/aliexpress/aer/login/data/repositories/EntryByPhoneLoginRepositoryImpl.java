package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5689k;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneLoginRepositoryImpl implements InterfaceC5689k {

    /* renamed from: a */
    public final InterfaceC23407a f19334a;

    public EntryByPhoneLoginRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19334a = networkClient;
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC5689k.a m22833c(EntryByPhoneLoginRepositoryImpl entryByPhoneLoginRepositoryImpl, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        return entryByPhoneLoginRepositoryImpl.m22835b(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5689k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22834a(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r12
            com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl$execute$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r12)
            goto L49
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
            zg.a r12 = r10.f19334a
            gk.v r2 = new gk.v
            com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody r4 = new com.aliexpress.aer.login.data.models.FlowSessionIdRequestBody
            r4.<init>(r11)
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r12 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r12, r2, r0)
            if (r12 != r1) goto L49
            return r1
        L49:
            com.aliexpress.aer.core.network.pojo.Result r12 = (com.aliexpress.aer.core.network.pojo.Result) r12
            boolean r11 = r12 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r11 == 0) goto L8d
            com.aliexpress.aer.core.network.pojo.Result$Success r12 = (com.aliexpress.aer.core.network.pojo.Result.Success) r12
            java.lang.Object r11 = r12.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r11 = (com.aliexpress.aer.login.data.models.TokenDataResult) r11
            if (r11 == 0) goto L68
            com.aliexpress.aer.login.data.models.TokenDataResult$Result r11 = r11.getResult()
            if (r11 == 0) goto L68
            com.aliexpress.aer.login.data.repositories.k$a$c r12 = new com.aliexpress.aer.login.data.repositories.k$a$c
            com.aliexpress.aer.login.data.models.SignInType r0 = com.aliexpress.aer.login.data.models.SignInType.LOGIN
            r12.<init>(r11, r0)
            return r12
        L68:
            java.lang.Object r11 = r12.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r11 = (com.aliexpress.aer.login.data.models.TokenDataResult) r11
            if (r11 == 0) goto L76
            java.lang.String r11 = r11.getCode()
            r2 = r11
            goto L77
        L76:
            r2 = r0
        L77:
            java.lang.Object r11 = r12.getData()
            com.aliexpress.aer.login.data.models.TokenDataResult r11 = (com.aliexpress.aer.login.data.models.TokenDataResult) r11
            if (r11 == 0) goto L83
            java.lang.String r0 = r11.getMessage()
        L83:
            r3 = r0
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r10
            com.aliexpress.aer.login.data.repositories.k$a r11 = m22833c(r1, r2, r3, r4, r5, r6)
            return r11
        L8d:
            boolean r11 = r12 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r11 == 0) goto Lbb
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r12 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r12
            java.lang.Object r11 = r12.getError()
            boolean r12 = r11 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r12 == 0) goto L9e
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r11 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r11
            goto L9f
        L9e:
            r11 = r0
        L9f:
            if (r11 == 0) goto Lb5
            java.lang.String r5 = r11.getCode()
            java.lang.String r6 = r11.getMessage()
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r10
            com.aliexpress.aer.login.data.repositories.k$a r11 = m22833c(r4, r5, r6, r7, r8, r9)
            if (r11 != 0) goto Lb4
            goto Lb5
        Lb4:
            return r11
        Lb5:
            com.aliexpress.aer.login.data.repositories.k$a$b$c r11 = new com.aliexpress.aer.login.data.repositories.k$a$b$c
            r11.<init>(r0, r3, r0)
            return r11
        Lbb:
            boolean r11 = r12 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r11 == 0) goto Lc5
            com.aliexpress.aer.login.data.repositories.k$a$b$b r11 = new com.aliexpress.aer.login.data.repositories.k$a$b$b
            r11.<init>(r0, r3, r0)
            return r11
        Lc5:
            com.aliexpress.aer.login.data.repositories.k$a$b$c r11 = new com.aliexpress.aer.login.data.repositories.k$a$b$c
            r11.<init>(r0, r3, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneLoginRepositoryImpl.mo22834a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: b */
    public final InterfaceC5689k.a m22835b(String str, String str2, String str3) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1382441435:
                    if (str.equals("PHONE_NOT_VERIFIED")) {
                        return new InterfaceC5689k.a.b.AbstractC23589a.d(str2);
                    }
                    break;
                case -953334800:
                    if (str.equals("NOT_AER_ACCOUNT")) {
                        return new InterfaceC5689k.a.b.AbstractC23589a.c(str2);
                    }
                    break;
                case -639121434:
                    if (str.equals("FLOW_STATE_EXPIRED")) {
                        return new InterfaceC5689k.a.b.AbstractC23589a.C23590a(str2);
                    }
                    break;
                case 208933730:
                    if (str.equals("ACCOUNT_STATUS_STOLEN")) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        return new InterfaceC5689k.a.AbstractC23587a.b(str3);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC5689k.a.b.AbstractC23589a.C23591b(str2);
                    }
                    break;
                case 1310804192:
                    if (str.equals("ACCOUNT_STATUS_RUBBISH")) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        return new InterfaceC5689k.a.AbstractC23587a.C23588a(str3);
                    }
                    break;
            }
        }
        return new InterfaceC5689k.a.b.c(str2);
    }
}
