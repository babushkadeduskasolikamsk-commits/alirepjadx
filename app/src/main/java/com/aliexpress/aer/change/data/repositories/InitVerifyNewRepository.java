package com.aliexpress.aer.change.data.repositories;

import com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class InitVerifyNewRepository implements InterfaceC22258c {

    /* renamed from: a */
    public final InterfaceC23407a f16863a;

    public InitVerifyNewRepository(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16863a = networkClient;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    private final InterfaceC22258c.a.AbstractC23838a m19479b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -258253823:
                    if (str.equals("EMAIL_OCCUPIED")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
                case 1442956866:
                    if (str.equals("INCORRECT_EMAIL")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
                case 1754153828:
                    if (str.equals("ALREADY_USED")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
                case 1833298761:
                    if (str.equals("EMAIL_SAME")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
            }
        }
        return new InterfaceC22258c.a.AbstractC23838a.c(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22258c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19405a(java.lang.String r8, com.aliexpress.aer.login.tools.dto.Credential r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository$execute$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository$execute$1 r0 = (com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository$execute$1 r0 = new com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository$execute$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5d
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r8 != 0) goto L3d
            uk.c$a$a$c r8 = new uk.c$a$a$c
            r8.<init>(r4, r3, r4)
            return r8
        L3d:
            zg.a r10 = r7.f16863a
            yd.b r2 = new yd.b
            com.aliexpress.aer.change.data.models.ChangeEmailInitNewRequestBody r5 = new com.aliexpress.aer.change.data.models.ChangeEmailInitNewRequestBody
            java.lang.String r6 = "null cannot be cast to non-null type com.aliexpress.aer.login.tools.dto.Credential.Email"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r6)
            com.aliexpress.aer.login.tools.dto.Credential$Email r9 = (com.aliexpress.aer.login.tools.dto.Credential.Email) r9
            java.lang.String r9 = r9.getAddress()
            r5.<init>(r9, r8)
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r10 = com.aliexpress.aer.login.tools.utils.NetworkClientKt.m23345b(r10, r2, r0)
            if (r10 != r1) goto L5d
            return r1
        L5d:
            com.aliexpress.aer.core.network.pojo.Result r10 = (com.aliexpress.aer.core.network.pojo.Result) r10
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L9c
            com.aliexpress.aer.core.network.pojo.Result$Success r10 = (com.aliexpress.aer.core.network.pojo.Result.Success) r10
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse r8 = (com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse) r8
            if (r8 == 0) goto L7d
            com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse$Result r8 = r8.getResult()
            if (r8 == 0) goto L7d
            uk.c$a$b r9 = new uk.c$a$b
            com.aliexpress.aer.login.ui.tools.data.models.RequestCodeResult r8 = r7.m19480c(r8)
            r9.<init>(r8)
            return r9
        L7d:
            java.lang.Object r8 = r10.getData()
            com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse r8 = (com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse) r8
            if (r8 == 0) goto L8a
            java.lang.String r8 = r8.getCode()
            goto L8b
        L8a:
            r8 = r4
        L8b:
            java.lang.Object r9 = r10.getData()
            com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse r9 = (com.aliexpress.aer.change.data.models.ChangeEmailInitNewResponse) r9
            if (r9 == 0) goto L97
            java.lang.String r4 = r9.getMessage()
        L97:
            uk.c$a$a r8 = r7.m19479b(r8, r4)
            return r8
        L9c:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r8 == 0) goto Lc6
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r10 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r10
            java.lang.Object r8 = r10.getError()
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r9 == 0) goto Lad
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r8 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r8
            goto Lae
        Lad:
            r8 = r4
        Lae:
            if (r8 == 0) goto Lc0
            java.lang.String r9 = r8.getCode()
            java.lang.String r8 = r8.getMessage()
            uk.c$a$a r8 = r7.m19479b(r9, r8)
            if (r8 != 0) goto Lbf
            goto Lc0
        Lbf:
            return r8
        Lc0:
            uk.c$a$a$c r8 = new uk.c$a$a$c
            r8.<init>(r4, r3, r4)
            return r8
        Lc6:
            boolean r8 = r10 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r8 == 0) goto Ld0
            uk.c$a$a$b r8 = new uk.c$a$a$b
            r8.<init>(r4)
            return r8
        Ld0:
            uk.c$a$a$c r8 = new uk.c$a$a$c
            r8.<init>(r4, r3, r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.InitVerifyNewRepository.mo19405a(java.lang.String, com.aliexpress.aer.login.tools.dto.Credential, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final RequestCodeResult m19480c(ChangeEmailInitNewResponse.Result result) {
        List listEmptyList;
        Integer resendIntervalSec;
        VerificationChannel channel = result.getChannel();
        if (channel == null) {
            channel = VerificationChannel.EMAIL;
        }
        String flowSessionId = result.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        ChangeEmailInitNewResponse.Result.ResendSettings resendSettings = result.getResendSettings();
        int iIntValue = (resendSettings == null || (resendIntervalSec = resendSettings.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue();
        ChangeEmailInitNewResponse.Result.ResendSettings resendSettings2 = result.getResendSettings();
        if (resendSettings2 == null || (listEmptyList = resendSettings2.getResendChannels()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new RequestCodeResult(channel, flowSessionId, iIntValue, listEmptyList, result.getCodeLength());
    }
}
