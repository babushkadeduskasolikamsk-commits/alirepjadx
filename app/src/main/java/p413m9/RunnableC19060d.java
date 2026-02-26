package p413m9;

import com.alibaba.appmonitor.event.C4262e;
import com.alibaba.appmonitor.event.EventType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17461k;
import p326j9.C17475y;

/* renamed from: m9.d */
/* loaded from: classes4.dex */
public class RunnableC19060d implements Runnable {

    /* renamed from: d */
    public static boolean f55520d = false;

    /* renamed from: e */
    public static Map f55521e;

    /* renamed from: f */
    public static HashMap f55522f = new HashMap();

    /* renamed from: a */
    public int f55523a;

    /* renamed from: b */
    public int f55524b;

    /* renamed from: c */
    public long f55525c = System.currentTimeMillis();

    public RunnableC19060d(int i11, int i12) {
        this.f55524b = i11;
        this.f55523a = i12;
    }

    /* renamed from: a */
    public static void m61144a() {
        Iterator it = f55522f.keySet().iterator();
        while (it.hasNext()) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) f55522f.get((Integer) it.next());
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                scheduledFuture.cancel(true);
            }
        }
        f55520d = false;
        f55521e = null;
        f55522f.clear();
    }

    /* renamed from: b */
    public static void m61145b() {
        if (f55520d) {
            return;
        }
        AbstractC17461k.m57049f("CommitTask", "init StatisticsAlarmEvent");
        f55521e = new ConcurrentHashMap();
        for (EventType eventType : EventType.values()) {
            if (eventType.isOpen()) {
                int eventId = eventType.getEventId();
                RunnableC19060d runnableC19060d = new RunnableC19060d(eventId, eventType.getForegroundStatisticsInterval() * 1000);
                f55521e.put(Integer.valueOf(eventId), runnableC19060d);
                f55522f.put(Integer.valueOf(eventId), C17475y.m57107c().m57108d((ScheduledFuture) f55522f.get(Integer.valueOf(eventId)), runnableC19060d, runnableC19060d.f55523a));
            }
        }
        f55520d = true;
    }

    /* renamed from: c */
    public static void m61146c(int i11, int i12) {
        synchronized (f55521e) {
            try {
                RunnableC19060d runnableC19060d = (RunnableC19060d) f55521e.get(Integer.valueOf(i11));
                if (runnableC19060d == null) {
                    if (i12 > 0) {
                        RunnableC19060d runnableC19060d2 = new RunnableC19060d(i11, i12 * 1000);
                        f55521e.put(Integer.valueOf(i11), runnableC19060d2);
                        f55522f.put(Integer.valueOf(i11), C17475y.m57107c().m57108d((ScheduledFuture) f55522f.get(Integer.valueOf(i11)), runnableC19060d2, runnableC19060d2.f55523a));
                    }
                } else if (i12 > 0) {
                    int i13 = i12 * 1000;
                    if (runnableC19060d.f55523a != i13) {
                        runnableC19060d.f55523a = i13;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j11 = runnableC19060d.f55523a - (jCurrentTimeMillis - runnableC19060d.f55525c);
                        if (j11 < 0) {
                            j11 = 0;
                        }
                        ScheduledFuture scheduledFuture = (ScheduledFuture) f55522f.get(Integer.valueOf(i11));
                        C17475y.m57107c().m57108d(scheduledFuture, runnableC19060d, j11);
                        f55522f.put(Integer.valueOf(i11), scheduledFuture);
                        runnableC19060d.f55525c = jCurrentTimeMillis;
                    }
                } else {
                    f55521e.remove(Integer.valueOf(i11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public static void m61147d() {
        for (EventType eventType : EventType.values()) {
            C4262e.m17964s().m17985v(eventType.getEventId());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC17461k.m57049f("CommitTask", "check&commit event", Integer.valueOf(this.f55524b));
        C4262e.m17964s().m17985v(this.f55524b);
        if (f55521e.containsValue(this)) {
            this.f55525c = System.currentTimeMillis();
            f55522f.put(Integer.valueOf(this.f55524b), C17475y.m57107c().m57108d((ScheduledFuture) f55522f.get(Integer.valueOf(this.f55524b)), this, this.f55523a));
        }
    }
}
