package anet.channel.detect;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: anet.channel.detect.c */
/* loaded from: classes.dex */
public abstract class AbstractC3017c {

    /* renamed from: a */
    public static C3015a f10964a = new C3015a();

    /* renamed from: b */
    public static ExceptionDetector f10965b = new ExceptionDetector();

    /* renamed from: c */
    public static C3016b f10966c = new C3016b();

    /* renamed from: d */
    public static AtomicBoolean f10967d = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m14175a(RequestStatistic requestStatistic) {
        if (f10967d.get()) {
            f10965b.m14153i(requestStatistic);
        }
    }

    /* renamed from: b */
    public static void m14176b() {
        if (f10967d.compareAndSet(false, true)) {
            ALog.m14360f("awcn.NetworkDetector", "registerListener", null, new Object[0]);
            f10964a.m14163d();
            f10965b.m14158n();
            f10966c.m14173c();
        }
    }
}
