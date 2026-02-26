package cb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import db0.C14007d;
import fb0.InterfaceC14463a;
import mtopsdk.mtop.util.AbstractC19227a;
import mtopsdk.mtop.util.C19231e;

/* renamed from: cb0.f */
/* loaded from: classes3.dex */
public class C3646f implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        if (!AbstractC19227a.m61658f(c0172a.f431c.getRetCode())) {
            return "CONTINUE";
        }
        C19231e c19231e = c0172a.f435g;
        if (!c19231e.f56230b1) {
            return "CONTINUE";
        }
        c19231e.f56233c1 = true;
        InterfaceC14463a interfaceC14463a = c0172a.f429a.m61607h().f56974K;
        if (interfaceC14463a == null) {
            return "CONTINUE";
        }
        interfaceC14463a.mo50923a(new C14007d(null).getName(), c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.SignDegradedErrorAfterFilter";
    }
}
