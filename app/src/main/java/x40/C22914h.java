package x40;

import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.p116v1.C12235h;
import com.google.firebase.perf.p116v1.C12236i;
import com.google.firebase.perf.session.PerfSession;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: x40.h */
/* loaded from: classes.dex */
public class C22914h {

    /* renamed from: a */
    public final Trace f67835a;

    public C22914h(Trace trace) {
        this.f67835a = trace;
    }

    /* renamed from: a */
    public C12236i m72591a() {
        C12236i.b bVarM44131L = C12236i.m44101x0().m44132M(this.f67835a.getName()).m44130K(this.f67835a.m43817g().m43863e()).m44131L(this.f67835a.m43817g().m43862d(this.f67835a.m43815e()));
        for (Counter counter : this.f67835a.m43814d().values()) {
            bVarM44131L.m44128I(counter.getName(), counter.m43807a());
        }
        List listM43818h = this.f67835a.m43818h();
        if (!listM43818h.isEmpty()) {
            Iterator it = listM43818h.iterator();
            while (it.hasNext()) {
                bVarM44131L.m44125F(new C22914h((Trace) it.next()).m72591a());
            }
        }
        bVarM44131L.m44127H(this.f67835a.getAttributes());
        C12235h[] c12235hArrM43840b = PerfSession.m43840b(this.f67835a.m43816f());
        if (c12235hArrM43840b != null) {
            bVarM44131L.m44122C(Arrays.asList(c12235hArrM43840b));
        }
        return (C12236i) bVarM44131L.m45068r();
    }
}
