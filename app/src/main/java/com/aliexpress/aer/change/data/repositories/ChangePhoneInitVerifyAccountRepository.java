package com.aliexpress.aer.change.data.repositories;

import com.aliexpress.aer.change.data.models.ChangePhoneInitResponse;
import com.aliexpress.aer.change.data.repositories.InterfaceC4635b;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class ChangePhoneInitVerifyAccountRepository implements InterfaceC4635b {

    /* renamed from: a */
    public final InterfaceC23407a f16860a;

    public ChangePhoneInitVerifyAccountRepository(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16860a = networkClient;
    }

    /* renamed from: b */
    private final InterfaceC4635b.a m19474b(String str, String str2) {
        return Intrinsics.areEqual(str, "BLOCKED") ? new InterfaceC4635b.a.C23542a(str2) : new InterfaceC4635b.a.d(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.change.data.repositories.InterfaceC4635b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19469a(com.aliexpress.aer.login.tools.dto.VerificationChannel r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository$execute$1 r0 = (com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository$execute$1 r0 = new com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository$execute$1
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
            zg.a r7 = r5.f16860a
            yd.i r2 = new yd.i
            com.aliexpress.aer.change.data.models.ChangeInitRequestBody r4 = new com.aliexpress.aer.change.data.models.ChangeInitRequestBody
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
            if (r6 == 0) goto L89
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.change.data.models.ChangePhoneInitResponse r6 = (com.aliexpress.aer.change.data.models.ChangePhoneInitResponse) r6
            if (r6 == 0) goto L6a
            com.aliexpress.aer.change.data.models.ChangePhoneInitResponse$Result r6 = r6.getResult()
            if (r6 == 0) goto L6a
            com.aliexpress.aer.change.data.repositories.b$a$c r7 = new com.aliexpress.aer.change.data.repositories.b$a$c
            com.aliexpress.aer.login.ui.tools.data.models.RequestCodeResult r6 = r5.m19475c(r6)
            r7.<init>(r6)
            return r7
        L6a:
            java.lang.Object r6 = r7.getData()
            com.aliexpress.aer.change.data.models.ChangePhoneInitResponse r6 = (com.aliexpress.aer.change.data.models.ChangePhoneInitResponse) r6
            if (r6 == 0) goto L77
            java.lang.String r6 = r6.getCode()
            goto L78
        L77:
            r6 = r0
        L78:
            java.lang.Object r7 = r7.getData()
            com.aliexpress.aer.change.data.models.ChangePhoneInitResponse r7 = (com.aliexpress.aer.change.data.models.ChangePhoneInitResponse) r7
            if (r7 == 0) goto L84
            java.lang.String r0 = r7.getMessage()
        L84:
            com.aliexpress.aer.change.data.repositories.b$a r6 = r5.m19474b(r6, r0)
            return r6
        L89:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject
            if (r6 == 0) goto Lb3
            com.aliexpress.aer.core.network.pojo.Result$Error$HasErrorObject r7 = (com.aliexpress.aer.core.network.pojo.Result.Error.HasErrorObject) r7
            java.lang.Object r6 = r7.getError()
            boolean r7 = r6 instanceof com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error
            if (r7 == 0) goto L9a
            com.aliexpress.aer.core.network.shared.impl.response.MixerResponse$Error r6 = (com.aliexpress.aer.core.network.shared.impl.response.MixerResponse.Error) r6
            goto L9b
        L9a:
            r6 = r0
        L9b:
            if (r6 == 0) goto Lad
            java.lang.String r7 = r6.getCode()
            java.lang.String r6 = r6.getMessage()
            com.aliexpress.aer.change.data.repositories.b$a r6 = r5.m19474b(r7, r6)
            if (r6 != 0) goto Lac
            goto Lad
        Lac:
            return r6
        Lad:
            com.aliexpress.aer.change.data.repositories.b$a$d r6 = new com.aliexpress.aer.change.data.repositories.b$a$d
            r6.<init>(r0)
            return r6
        Lb3:
            boolean r6 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto Lbd
            com.aliexpress.aer.change.data.repositories.b$a$b r6 = new com.aliexpress.aer.change.data.repositories.b$a$b
            r6.<init>(r0)
            return r6
        Lbd:
            com.aliexpress.aer.change.data.repositories.b$a$d r6 = new com.aliexpress.aer.change.data.repositories.b$a$d
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyAccountRepository.mo19469a(com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final RequestCodeResult m19475c(ChangePhoneInitResponse.Result result) {
        List listEmptyList;
        Integer resendIntervalSec;
        VerificationChannel channel = result.getChannel();
        String flowSessionId = result.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        ChangePhoneInitResponse.Result.ResendSettings resendSettings = result.getResendSettings();
        int iIntValue = (resendSettings == null || (resendIntervalSec = resendSettings.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue();
        ChangePhoneInitResponse.Result.ResendSettings resendSettings2 = result.getResendSettings();
        if (resendSettings2 == null || (listEmptyList = resendSettings2.getResendChannels()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new RequestCodeResult(channel, flowSessionId, iIntValue, listEmptyList, result.getCodeLength());
    }
}
