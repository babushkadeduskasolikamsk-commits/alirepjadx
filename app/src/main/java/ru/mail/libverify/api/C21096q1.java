package ru.mail.libverify.api;

import android.text.TextUtils;
import lf0.AbstractC18921a;
import qg0.InterfaceC20476a;
import ru.mail.libverify.api.VerificationApi;

/* renamed from: ru.mail.libverify.api.q1 */
/* loaded from: classes6.dex */
public final class C21096q1 implements InterfaceC20476a.a {

    /* renamed from: a */
    public final /* synthetic */ C21090o1 f62655a;

    public C21096q1(C21090o1 c21090o1) {
        this.f62655a = c21090o1;
    }

    @Override // qg0.InterfaceC20476a.a
    /* renamed from: a */
    public final void mo65472a(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC18921a.m60818a().m52114n().getClass();
        C21090o1 c21090o1 = this.f62655a;
        c21090o1.m67612e0(AbstractC21106v.m67746c(str, c21090o1.m67580M0()), str, VerificationApi.VerificationSource.SMS_RETRIEVER);
    }
}
