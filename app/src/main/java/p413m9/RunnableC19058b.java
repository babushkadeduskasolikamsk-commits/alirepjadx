package p413m9;

import android.app.Application;
import com.alibaba.appmonitor.event.EventType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p489p9.C20107b;

/* renamed from: m9.b */
/* loaded from: classes4.dex */
public class RunnableC19058b implements Runnable {

    /* renamed from: c */
    public static boolean f55512c = false;

    /* renamed from: d */
    public static ScheduledFuture f55513d;

    /* renamed from: e */
    public static List f55514e = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public Application f55515a;

    /* renamed from: b */
    public boolean f55516b = true;

    /* renamed from: m9.b$a */
    public interface a {
        /* renamed from: c */
        void mo17901c();

        /* renamed from: d */
        void mo17902d();
    }

    public RunnableC19058b(Application application) {
        this.f55515a = application;
    }

    /* renamed from: a */
    public static void m61140a(Application application) {
        if (f55512c) {
            return;
        }
        AbstractC17461k.m57049f("init BackgroundTrigger", new Object[0]);
        f55513d = C17475y.m57107c().m57109e(f55513d, new RunnableC19058b(application), 60000L);
        f55512c = true;
    }

    /* renamed from: b */
    public static void m61141b(a aVar) {
        f55514e.add(aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM56995g = AbstractC17449a.m56995g(this.f55515a.getApplicationContext());
        if (this.f55516b != zM56995g) {
            this.f55516b = zM56995g;
            if (zM56995g) {
                C20107b.m64478h().m64494q();
                for (EventType eventType : EventType.values()) {
                    AbstractC19057a.m61113m(eventType, eventType.getForegroundStatisticsInterval());
                }
            } else {
                for (EventType eventType2 : EventType.values()) {
                    AbstractC19057a.m61113m(eventType2, eventType2.getBackgroundStatisticsInterval());
                }
                AbstractC19057a.m61114n();
            }
            for (int i11 = 0; i11 < f55514e.size(); i11++) {
                if (zM56995g) {
                    ((a) f55514e.get(i11)).mo17901c();
                } else {
                    ((a) f55514e.get(i11)).mo17902d();
                }
            }
        }
    }
}
