package io.appmetrica.analytics;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.impl.AbstractC15799Mh;
import io.appmetrica.analytics.impl.C15794Mc;
import io.appmetrica.analytics.impl.C15866Pc;
import io.appmetrica.analytics.impl.C15890Qc;
import io.appmetrica.analytics.impl.C15913Rc;
import io.appmetrica.analytics.impl.C16543r0;
import io.appmetrica.analytics.impl.C16568s0;
import io.appmetrica.analytics.impl.C16647v4;

/* loaded from: classes5.dex */
public final class ModulesFacade {

    /* renamed from: a */
    private static C15913Rc f45575a = new C15913Rc(C16647v4.m55487h().f48748c.m55175a(), new C16568s0());

    @NonNull
    public static IModuleReporter getModuleReporter(@NonNull Context context, @NonNull String str) {
        C15913Rc c15913Rc = f45575a;
        C15794Mc c15794Mc = c15913Rc.f46782c;
        c15794Mc.f46505b.mo53754a(context);
        c15794Mc.f46507d.mo53754a(str);
        c15913Rc.f46783d.f47090a.m53919a(context.getApplicationContext().getApplicationContext());
        return AbstractC15799Mh.f46542a.m54109a(context.getApplicationContext(), str);
    }

    public static boolean isActivatedForApp() {
        boolean z11;
        C15913Rc c15913Rc = f45575a;
        c15913Rc.f46782c.getClass();
        c15913Rc.f46783d.getClass();
        c15913Rc.f46781b.getClass();
        synchronized (C16543r0.class) {
            z11 = C16543r0.f48450g;
        }
        return z11;
    }

    public static void reportEvent(@NonNull ModuleEvent moduleEvent) {
        C15913Rc c15913Rc = f45575a;
        c15913Rc.f46782c.f46504a.mo53754a(null);
        c15913Rc.f46783d.getClass();
        c15913Rc.f46780a.execute(new C15866Pc(c15913Rc, moduleEvent));
    }

    public static void sendEventsBuffer() {
        C15913Rc c15913Rc = f45575a;
        c15913Rc.f46782c.getClass();
        c15913Rc.f46783d.getClass();
        AppMetrica.sendEventsBuffer();
    }

    @VisibleForTesting
    public static void setProxy(@NonNull C15913Rc c15913Rc) {
        f45575a = c15913Rc;
    }

    public static void setSessionExtra(@NonNull String str, @Nullable byte[] bArr) {
        C15913Rc c15913Rc = f45575a;
        c15913Rc.f46782c.f46506c.mo53754a(str);
        c15913Rc.f46783d.getClass();
        c15913Rc.f46780a.execute(new C15890Qc(c15913Rc, str, bArr));
    }
}
