package com.aliexpress.aer.change.data.repositories;

import com.aliexpress.aer.change.data.models.ChangePhonePrepareChangeResponse;
import com.aliexpress.aer.login.p077ui.tools.data.models.RequestCodeResult;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22258c;

/* loaded from: classes4.dex */
public final class ChangePhoneInitVerifyNewRepository implements InterfaceC22258c {

    /* renamed from: a */
    public final InterfaceC23407a f16861a;

    public ChangePhoneInitVerifyNewRepository(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16861a = networkClient;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    private final InterfaceC22258c.a.AbstractC23838a m19476b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1564453265:
                    if (str.equals("PHONE_OCCUPIED")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
                case -639121434:
                    if (str.equals("FLOW_STATE_EXPIRED")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
                    }
                    break;
                case 101553859:
                    if (str.equals("TOO_MANY_RESENDS")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
                    }
                    break;
                case 926662004:
                    if (str.equals("RESEND_TOO_EARLY")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
                    }
                    break;
                case 1023286998:
                    if (str.equals("NOT_FOUND")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
                    }
                    break;
                case 1452980244:
                    if (str.equals("INCORRECT_PHONE")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a(str2);
                    }
                    break;
                case 1456095031:
                    if (str.equals("INCORRECT_STATE")) {
                        return new InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b(str2);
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
    public java.lang.Object mo19405a(java.lang.String r9, com.aliexpress.aer.login.tools.dto.Credential r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.data.repositories.ChangePhoneInitVerifyNewRepository.mo19405a(java.lang.String, com.aliexpress.aer.login.tools.dto.Credential, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final RequestCodeResult m19477c(ChangePhonePrepareChangeResponse.Result result) {
        List listEmptyList;
        Integer resendIntervalSec;
        VerificationChannel channel = result.getChannel();
        String flowSessionId = result.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        ChangePhonePrepareChangeResponse.Result.ResendSettings resendSettings = result.getResendSettings();
        int iIntValue = (resendSettings == null || (resendIntervalSec = resendSettings.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue();
        ChangePhonePrepareChangeResponse.Result.ResendSettings resendSettings2 = result.getResendSettings();
        if (resendSettings2 == null || (listEmptyList = resendSettings2.getResendChannels()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new RequestCodeResult(channel, flowSessionId, iIntValue, listEmptyList, result.getCodeLength());
    }
}
