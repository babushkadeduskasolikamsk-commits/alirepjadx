package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import p484p4.C20055d;
import p507q4.C20363d;
import p667v4.C22387u;
import p667v4.InterfaceC22388v;
import p697w4.AbstractC22659m;

/* renamed from: androidx.work.impl.u */
/* loaded from: classes.dex */
public abstract class AbstractC2976u {

    /* renamed from: a */
    public static final String f10817a = AbstractC2995m.m14049i("Schedulers");

    /* renamed from: a */
    public static InterfaceC2975t m13976a(Context context, C2949e0 c2949e0) {
        if (Build.VERSION.SDK_INT >= 23) {
            C20363d c20363d = new C20363d(context, c2949e0);
            AbstractC22659m.m72196a(context, SystemJobService.class, true);
            AbstractC2995m.m14047e().mo14050a(f10817a, "Created SystemJobScheduler and enabled SystemJobService");
            return c20363d;
        }
        InterfaceC2975t interfaceC2975tM13978c = m13978c(context);
        if (interfaceC2975tM13978c != null) {
            return interfaceC2975tM13978c;
        }
        C20055d c20055d = new C20055d(context);
        AbstractC22659m.m72196a(context, SystemAlarmService.class, true);
        AbstractC2995m.m14047e().mo14050a(f10817a, "Created SystemAlarmScheduler");
        return c20055d;
    }

    /* renamed from: b */
    public static void m13977b(C2922a c2922a, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC22388v interfaceC22388vMo13803k0 = workDatabase.mo13803k0();
        workDatabase.m12638l();
        try {
            List listMo71365p = interfaceC22388vMo13803k0.mo71365p(c2922a.m13744h());
            List listMo71361l = interfaceC22388vMo13803k0.mo71361l(200);
            if (listMo71365p != null && listMo71365p.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listMo71365p.iterator();
                while (it.hasNext()) {
                    interfaceC22388vMo13803k0.mo71363n(((C22387u) it.next()).f66478a, jCurrentTimeMillis);
                }
            }
            workDatabase.m12633c0();
            workDatabase.m12645u();
            if (listMo71365p != null && listMo71365p.size() > 0) {
                C22387u[] c22387uArr = (C22387u[]) listMo71365p.toArray(new C22387u[listMo71365p.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC2975t interfaceC2975t = (InterfaceC2975t) it2.next();
                    if (interfaceC2975t.mo13975e()) {
                        interfaceC2975t.mo13973a(c22387uArr);
                    }
                }
            }
            if (listMo71361l == null || listMo71361l.size() <= 0) {
                return;
            }
            C22387u[] c22387uArr2 = (C22387u[]) listMo71361l.toArray(new C22387u[listMo71361l.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                InterfaceC2975t interfaceC2975t2 = (InterfaceC2975t) it3.next();
                if (!interfaceC2975t2.mo13975e()) {
                    interfaceC2975t2.mo13973a(c22387uArr2);
                }
            }
        } catch (Throwable th2) {
            workDatabase.m12645u();
            throw th2;
        }
    }

    /* renamed from: c */
    public static InterfaceC2975t m13978c(Context context) {
        try {
            InterfaceC2975t interfaceC2975t = (InterfaceC2975t) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(context);
            AbstractC2995m.m14047e().mo14050a(f10817a, "Created androidx.work.impl.background.gcm.GcmScheduler");
            return interfaceC2975t;
        } catch (Throwable th2) {
            AbstractC2995m.m14047e().mo14051b(f10817a, "Unable to create GCM Scheduler", th2);
            return null;
        }
    }
}
