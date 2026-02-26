package t30;

import h50.InterfaceC15049a;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;
import w30.C22646p;

/* renamed from: t30.k */
/* loaded from: classes5.dex */
public class C21738k {

    /* renamed from: a */
    public final InterfaceC17675a f64157a;

    public C21738k(InterfaceC17675a interfaceC17675a) {
        this.f64157a = interfaceC17675a;
    }

    /* renamed from: a */
    public static /* synthetic */ void m69563a(C21732e c21732e, InterfaceC17676b interfaceC17676b) {
        ((InterfaceC15049a) interfaceC17676b.get()).mo44319a("firebase", c21732e);
        C21734g.m69545f().m69547b("Registering RemoteConfig Rollouts subscriber");
    }

    /* renamed from: b */
    public void m69564b(C22646p c22646p) {
        if (c22646p == null) {
            C21734g.m69545f().m69555k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final C21732e c21732e = new C21732e(c22646p);
            this.f64157a.mo43071a(new InterfaceC17675a.a() { // from class: t30.j
                @Override // k40.InterfaceC17675a.a
                /* renamed from: a */
                public final void mo43065a(InterfaceC17676b interfaceC17676b) {
                    C21738k.m69563a(c21732e, interfaceC17676b);
                }
            });
        }
    }
}
