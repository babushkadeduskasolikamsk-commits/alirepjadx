package ru.mail.libverify.api;

import android.text.TextUtils;
import dg0.C14036a;
import hh0.AbstractC15131a;
import java.util.concurrent.Future;
import ru.mail.libverify.api.C21090o1;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* renamed from: ru.mail.libverify.api.l */
/* loaded from: classes6.dex */
public final class C21079l implements C21090o1.e {

    /* renamed from: a */
    public final /* synthetic */ Future f62510a;

    /* renamed from: b */
    public final /* synthetic */ C21090o1 f62511b;

    public C21079l(C21090o1 c21090o1, Future future) {
        this.f62511b = c21090o1;
        this.f62510a = future;
    }

    @Override // ru.mail.libverify.api.C21090o1.e
    /* renamed from: a */
    public final VerificationApi.C21045q mo67499a() {
        C21090o1 c21090o1 = this.f62511b;
        C14036a c14036a = (C14036a) this.f62510a.get();
        AbstractC15131a.m52863l("VerificationSession", "session with id = %s received AttemptApiResponse response = %s", c21090o1.f62553g.f62476id, c14036a.toString());
        c21090o1.f62550d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.VERIFICATION_SESSION_FETCHER_INFO_RECEIVED, c14036a.m49636l()));
        if (c14036a.mo49643j() != Status.OK) {
            C21056d0 c21056d0 = c21090o1.f62553g;
            c21056d0.smsCode = null;
            c21056d0.rawSmsTexts.clear();
        } else {
            if (c21090o1.f62553g.m67471j() == null) {
                c21090o1.f62553g.m67465d(new C21151o());
            }
            c21090o1.f62553g.m67471j().m68015l(c14036a.m49637m());
            c21090o1.f62553g.m67471j().m68016m(c14036a.m49635k());
            c21090o1.f62553g.m67471j().m68014k(c14036a.m49638n());
        }
        int i11 = C21090o1.a.f62574b[c14036a.mo49643j().ordinal()];
        if (i11 == 1 || i11 == 2) {
            if (TextUtils.isEmpty(c14036a.m49637m())) {
                return c21090o1.m67569G0();
            }
            VerificationApi.VerificationState verificationState = VerificationApi.VerificationState.SUCCEEDED;
            C21056d0 c21056d02 = c21090o1.f62553g;
            return c21090o1.m67597V(verificationState, c21056d02.smsCodeSource, VerificationApi.FailReason.OK, c21056d02.m67471j());
        }
        if (i11 != 5) {
            c21090o1.f62550d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_HANDLE_REQUEST_FAILURE, c14036a));
            return c21090o1.m67595U(c14036a);
        }
        int i12 = C21090o1.a.f62575c[c14036a.m49641h().ordinal()];
        if (i12 != 1 && i12 != 2) {
            return c21090o1.m67569G0();
        }
        C21056d0 c21056d03 = c21090o1.f62553g;
        VerificationApi.VerificationSource verificationSource = c21056d03.smsCodeSource;
        return verificationSource == VerificationApi.VerificationSource.USER_INPUT ? c21090o1.m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, verificationSource, VerificationApi.FailReason.INCORRECT_SMS_CODE.m67402a(c14036a.m49640g()), c21090o1.f62553g.m67471j()) : c21090o1.m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, verificationSource, VerificationApi.FailReason.OK, c21056d03.m67471j());
    }
}
