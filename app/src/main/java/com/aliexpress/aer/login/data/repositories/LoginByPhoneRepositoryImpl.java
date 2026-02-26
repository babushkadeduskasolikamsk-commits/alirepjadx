package com.aliexpress.aer.login.data.repositories;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class LoginByPhoneRepositoryImpl implements InterfaceC5709x {

    /* renamed from: a */
    public final Context f19341a;

    /* renamed from: b */
    public final InterfaceC23407a f19342b;

    /* renamed from: c */
    public String f19343c;

    /* renamed from: d */
    public String f19344d;

    /* renamed from: e */
    public String f19345e;

    public LoginByPhoneRepositoryImpl(Context context, InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19341a = context;
        this.f19342b = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5709x
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22853a(java.lang.String r11, java.lang.String r12, java.lang.String r13, com.aliexpress.aer.login.tools.dto.LoginVerificationChannel r14, kotlin.coroutines.Continuation r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl$execute$1
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r15)
            goto L76
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r15)
            r10.f19344d = r12
            r10.f19345e = r13
            r10.f19343c = r11
            zg.a r11 = r10.f19342b
            gk.l0 r15 = new gk.l0
            com.aliexpress.aer.login.data.sources.remote.requests.SMSLoginCodeRequestBody r4 = new com.aliexpress.aer.login.data.sources.remote.requests.SMSLoginCodeRequestBody
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "+"
            r2.append(r5)
            r2.append(r12)
            r2.append(r13)
            java.lang.String r5 = r2.toString()
            java.lang.String r6 = com.aliexpress.aer.core.localization.tools.C4886a.m20334a()
            vp.b r12 = p682vp.C22568b.f67111a
            java.lang.String r7 = r12.mo71947b()
            com.aliexpress.aer.login.data.models.Environment$a r12 = com.aliexpress.aer.login.data.models.Environment.INSTANCE
            android.content.Context r13 = r10.f19341a
            com.aliexpress.aer.login.data.models.Environment r9 = r12.m22723a(r13)
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            r15.<init>(r4)
            r0.label = r3
            java.lang.Object r15 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r11, r15, r0)
            if (r15 != r1) goto L76
            return r1
        L76:
            com.aliexpress.aer.core.network.pojo.Result r15 = (com.aliexpress.aer.core.network.pojo.Result) r15
            boolean r11 = r15 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r11 == 0) goto L98
            com.aliexpress.aer.core.network.pojo.Result$Success r15 = (com.aliexpress.aer.core.network.pojo.Result.Success) r15
            java.lang.Object r11 = r15.getData()
            if (r11 == 0) goto L95
            com.aliexpress.aer.login.data.repositories.x$a$d r11 = new com.aliexpress.aer.login.data.repositories.x$a$d
            java.lang.Object r12 = r15.getData()
            java.lang.String r13 = "null cannot be cast to non-null type com.aliexpress.aer.login.data.models.SMSLoginPhoneResult"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r13)
            com.aliexpress.aer.login.data.models.SMSLoginPhoneResult r12 = (com.aliexpress.aer.login.data.models.SMSLoginPhoneResult) r12
            r11.<init>(r12)
            return r11
        L95:
            com.aliexpress.aer.login.data.repositories.x$a$b r11 = com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.b.f19512a
            return r11
        L98:
            boolean r11 = r15 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            r12 = 0
            if (r11 == 0) goto Lba
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r15 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r15
            java.lang.Object r11 = r15.getError()
            boolean r13 = r11 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r13 == 0) goto Laa
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r11 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r11
            goto Lab
        Laa:
            r11 = r12
        Lab:
            if (r11 == 0) goto Lb7
            com.aliexpress.aer.login.data.repositories.x$a$a r13 = new com.aliexpress.aer.login.data.repositories.x$a$a
            java.lang.String r11 = r11.getMessage()
            r13.<init>(r12, r11, r3, r12)
            return r13
        Lb7:
            com.aliexpress.aer.login.data.repositories.x$a$b r11 = com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.b.f19512a
            return r11
        Lba:
            boolean r11 = r15 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r11 == 0) goto Lc5
            com.aliexpress.aer.login.data.repositories.x$a$c r11 = new com.aliexpress.aer.login.data.repositories.x$a$c
            r13 = 3
            r11.<init>(r12, r12, r13, r12)
            return r11
        Lc5:
            com.aliexpress.aer.login.data.repositories.x$a$b r11 = com.aliexpress.aer.login.data.repositories.InterfaceC5709x.a.b.f19512a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.LoginByPhoneRepositoryImpl.mo22853a(java.lang.String, java.lang.String, java.lang.String, com.aliexpress.aer.login.tools.dto.LoginVerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
