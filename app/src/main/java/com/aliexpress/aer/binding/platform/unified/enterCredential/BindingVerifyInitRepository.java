package com.aliexpress.aer.binding.platform.unified.enterCredential;

import com.aliexpress.aer.binding.data.models.BindingVerifyInitResponse;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class BindingVerifyInitRepository implements InterfaceC22258c {

    /* renamed from: a */
    public final InterfaceC23407a f16851a;

    public BindingVerifyInitRepository(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16851a = networkClient;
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
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.binding.platform.unified.enterCredential.BindingVerifyInitRepository.mo19405a(java.lang.String, com.aliexpress.aer.login.tools.dto.Credential, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final InterfaceC22258c.a.AbstractC23838a m19406b(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1472778811) {
                if (iHashCode != -648962167) {
                    if (iHashCode == 1442956866 && str.equals("INCORRECT_EMAIL")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                } else if (str.equals("ATTEMPT_LIMIT")) {
                    return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
                }
            } else if (str.equals("ACCOUNT_HAS_EMAIL")) {
                return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
            }
        }
        return new InterfaceC22258c.a.AbstractC23838a.c(str2);
    }

    /* renamed from: c */
    public final RequestCodeResult m19407c(BindingVerifyInitResponse.Result result) {
        List<VerificationChannel> listEmptyList;
        Integer resendIntervalSec;
        VerificationChannel verificationChannelM19374a = result.getChannel();
        String strM19376c = result.getFlowSessionId();
        if (strM19376c == null) {
            strM19376c = "";
        }
        ResendCodeData resendCodeDataM19377d = result.getResendCodeData();
        int iIntValue = (resendCodeDataM19377d == null || (resendIntervalSec = resendCodeDataM19377d.getResendIntervalSec()) == null) ? 0 : resendIntervalSec.intValue();
        ResendCodeData resendCodeDataM19377d2 = result.getResendCodeData();
        if (resendCodeDataM19377d2 == null || (listEmptyList = resendCodeDataM19377d2.getResendChannels()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new RequestCodeResult(verificationChannelM19374a, strM19376c, iIntValue, listEmptyList, result.getCodeLength());
    }
}
