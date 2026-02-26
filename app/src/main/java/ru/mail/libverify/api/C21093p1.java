package ru.mail.libverify.api;

import ag0.C0227k;
import dg0.C14042g;
import hh0.AbstractC15131a;
import java.net.URI;
import java.util.concurrent.Future;
import nf0.C19459b;
import ru.mail.libverify.p571g.C21127a;
import ru.mail.libverify.p580n.C21176b;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* renamed from: ru.mail.libverify.api.p1 */
/* loaded from: classes6.dex */
public final class C21093p1 implements C0227k.c {

    /* renamed from: a */
    public final /* synthetic */ C21127a.e f62586a;

    /* renamed from: b */
    public final /* synthetic */ C21090o1 f62587b;

    public C21093p1(C21090o1 c21090o1, C21127a.e eVar) {
        this.f62587b = c21090o1;
        this.f62586a = eVar;
    }

    @Override // ag0.C0227k.c
    /* renamed from: a */
    public final void mo716a(Future future) {
        int iM49654g;
        String strM49655h = null;
        this.f62587b.f62559m = null;
        try {
            C14042g c14042g = (C14042g) future.get();
            iM49654g = c14042g.m49654g();
            strM49655h = c14042g.m49655h();
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC15131a.m52860i("VerificationSession", e11, "ModileId response error", new Object[0]);
            iM49654g = -1;
        }
        if (iM49654g >= 300 && iM49654g < 400) {
            if (strM49655h == null) {
                AbstractC15131a.m52857f("VerificationSession", "Failed to parse MobileID headers");
                C21090o1 c21090o1 = this.f62587b;
                C21176b c21176b = c21090o1.f62565s;
                if (c21176b != null) {
                    c21176b.m68096C(c21090o1);
                }
                iM49654g = (-1000) - iM49654g;
            } else {
                if (this.f62586a.m67925d() > 0) {
                    C21090o1 c21090o12 = this.f62587b;
                    String strM67926e = this.f62586a.m67926e();
                    c21090o12.getClass();
                    String string = URI.create(strM67926e).resolve(strM49655h).toString();
                    AbstractC15131a.m52855d("VerificationSession", "MobileID request redirected to %s", string);
                    C21090o1 c21090o13 = this.f62587b;
                    C21176b c21176b2 = c21090o13.f62565s;
                    if (c21176b2 != null) {
                        c21176b2.m68133i(c21090o13, string, this.f62586a.m67925d());
                    }
                    this.f62587b.f62553g.mobileIdRoutes.add(new C19459b(this.f62586a.m67926e(), iM49654g));
                    this.f62586a.m67924c(string);
                    C21127a.e eVar = this.f62586a;
                    eVar.m67923b(eVar.m67925d() - 1);
                    C21090o1 c21090o14 = this.f62587b;
                    c21090o14.f62566t = false;
                    c21090o14.m67617j0(this.f62586a, Boolean.TRUE);
                    return;
                }
                AbstractC15131a.m52857f("VerificationSession", "MobileID redirects limit is reached");
                C21090o1 c21090o15 = this.f62587b;
                C21176b c21176b3 = c21090o15.f62565s;
                if (c21176b3 != null) {
                    c21176b3.m68100G(c21090o15);
                }
                iM49654g = (-2000) - iM49654g;
            }
        }
        this.f62587b.f62553g.mobileIdRoutes.add(new C19459b(this.f62586a.m67926e(), iM49654g));
        C21090o1 c21090o16 = this.f62587b;
        c21090o16.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFICATION_SESSION_MOBILEID_RESULTS_RECEIVED, c21090o16.f62553g.f62476id, Integer.valueOf(iM49654g)));
    }
}
