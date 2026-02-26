package r40;

import android.content.Context;
import com.google.firebase.AbstractC12157n;
import com.google.firebase.C12096f;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.Executor;
import s40.C21424a;

/* renamed from: r40.b */
/* loaded from: classes.dex */
public class C20658b {
    public C20658b(C12096f c12096f, AbstractC12157n abstractC12157n, Executor executor) {
        Context contextM43498l = c12096f.m43498l();
        C12159a.m43689g().m43704O(contextM43498l);
        C21424a c21424aM68767b = C21424a.m68767b();
        c21424aM68767b.m68775i(contextM43498l);
        c21424aM68767b.m68776j(new C20661e());
        if (abstractC12157n != null) {
            AppStartTrace appStartTraceM43794l = AppStartTrace.m43794l();
            appStartTraceM43794l.m43805v(contextM43498l);
            executor.execute(new AppStartTrace.RunnableC12186c(appStartTraceM43794l));
        }
        SessionManager.getInstance().initializeGaugeCollection();
    }
}
