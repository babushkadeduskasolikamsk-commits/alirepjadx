package p832zz;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import o00.ThreadFactoryC19536b;
import z00.AbstractC23293e;

/* renamed from: zz.z */
/* loaded from: classes.dex */
public final class C23488z {

    /* renamed from: e */
    public static C23488z f69954e;

    /* renamed from: a */
    public final Context f69955a;

    /* renamed from: b */
    public final ScheduledExecutorService f69956b;

    /* renamed from: c */
    public ServiceConnectionC23483u f69957c = new ServiceConnectionC23483u(this, null);

    /* renamed from: d */
    public int f69958d = 1;

    public C23488z(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f69956b = scheduledExecutorService;
        this.f69955a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static synchronized C23488z m74257b(Context context) {
        try {
            if (f69954e == null) {
                AbstractC23293e.m73680a();
                f69954e = new C23488z(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC19536b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f69954e;
    }

    /* renamed from: c */
    public final Task m74259c(int i11, Bundle bundle) {
        return m74262g(new C23485w(m74261f(), i11, bundle));
    }

    /* renamed from: d */
    public final Task m74260d(int i11, Bundle bundle) {
        return m74262g(new C23487y(m74261f(), i11, bundle));
    }

    /* renamed from: f */
    public final synchronized int m74261f() {
        int i11;
        i11 = this.f69958d;
        this.f69958d = i11 + 1;
        return i11;
    }

    /* renamed from: g */
    public final synchronized Task m74262g(AbstractC23486x abstractC23486x) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(abstractC23486x.toString());
            }
            if (!this.f69957c.m74250g(abstractC23486x)) {
                ServiceConnectionC23483u serviceConnectionC23483u = new ServiceConnectionC23483u(this, null);
                this.f69957c = serviceConnectionC23483u;
                serviceConnectionC23483u.m74250g(abstractC23486x);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return abstractC23486x.f69951b.m53167a();
    }
}
