package ru.mail.libverify.api;

import ag0.C0227k;
import java.util.concurrent.Future;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p576k.C21149q;

/* renamed from: ru.mail.libverify.api.p */
/* loaded from: classes6.dex */
public final class C21091p implements C0227k.c {

    /* renamed from: a */
    public final /* synthetic */ C21149q f62582a;

    /* renamed from: b */
    public final /* synthetic */ C21090o1 f62583b;

    public C21091p(C21090o1 c21090o1, C21149q c21149q, VerificationApi.InterfaceC21032d interfaceC21032d) {
        this.f62583b = c21090o1;
        this.f62582a = c21149q;
    }

    @Override // ag0.C0227k.c
    /* renamed from: a */
    public final void mo716a(Future future) {
        if (future.isCancelled()) {
            return;
        }
        C21090o1 c21090o1 = this.f62583b;
        c21090o1.f62560n = null;
        VerificationApi.C21045q c21045qM67599W = c21090o1.m67599W(this.f62582a, new C21107v0(c21090o1, future, c21090o1.f62554h));
        if (c21045qM67599W.m67427l() == VerificationApi.VerificationState.SUCCEEDED) {
            this.f62583b.m67615h0(c21045qM67599W);
        }
    }
}
