package p413m9;

import com.alibaba.appmonitor.event.C4262e;
import java.util.concurrent.ScheduledFuture;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p764y.C23082f;

/* renamed from: m9.c */
/* loaded from: classes4.dex */
public class RunnableC19059c implements Runnable {

    /* renamed from: a */
    public static boolean f55517a = false;

    /* renamed from: b */
    public static RunnableC19059c f55518b;

    /* renamed from: c */
    public static ScheduledFuture f55519c;

    /* renamed from: a */
    public static void m61142a() {
        ScheduledFuture scheduledFuture = f55519c;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            f55519c.cancel(true);
        }
        f55517a = false;
        f55518b = null;
    }

    /* renamed from: b */
    public static void m61143b() {
        if (f55517a) {
            return;
        }
        AbstractC17461k.m57049f("CleanTask", "init TimeoutEventManager");
        f55518b = new RunnableC19059c();
        f55519c = C17475y.m57107c().m57109e(f55519c, f55518b, C23082f.UPDATE_MAX_AGE);
        f55517a = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC17461k.m57049f("CleanTask", "clean TimeoutEvent");
        C4262e.m17964s().m17972h();
    }
}
