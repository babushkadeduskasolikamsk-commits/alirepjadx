package b60;

import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: b60.b */
/* loaded from: classes5.dex */
public class C3305b implements InterfaceC19766u {
    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a aVar) {
        C19687a0 c19687a0Mo57730a = aVar.mo57730a(aVar.mo57731b());
        return c19687a0Mo57730a.m62863g() == 403 ? c19687a0Mo57730a.m62852E().m62877g(401).m62883m("Unauthorized").m62873c() : c19687a0Mo57730a;
    }
}
