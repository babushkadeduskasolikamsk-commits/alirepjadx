package p293i9;

import com.alibaba.analytics.core.sync.C4242a;
import com.alibaba.analytics.core.sync.C4243b;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import p326j9.AbstractC17461k;
import p326j9.C17475y;

/* renamed from: i9.h */
/* loaded from: classes4.dex */
public class RunnableC15338h implements Runnable {

    /* renamed from: b */
    public static BlockingQueue f45394b = new LinkedBlockingQueue();

    /* renamed from: c */
    public static RunnableC15338h f45395c = new RunnableC15338h();

    /* renamed from: a */
    public boolean f45396a = false;

    /* renamed from: b */
    public static RunnableC15338h m53376b() {
        return f45395c;
    }

    /* renamed from: a */
    public void m53377a(String str) {
        if (f45394b.contains(str)) {
            AbstractC17461k.m57049f("", "queueCache contains", str);
            return;
        }
        try {
            f45394b.put(str);
            AbstractC17461k.m57049f("", "queueCache put", str, "queueCache size", Integer.valueOf(f45394b.size()));
        } catch (Exception e11) {
            AbstractC17461k.m57049f("", e11);
        }
    }

    /* renamed from: c */
    public synchronized void m53378c() {
        if (!this.f45396a) {
            this.f45396a = true;
            C17475y.m57107c().m57108d(null, m53376b(), 0L);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f45396a) {
            try {
                String str = (String) f45394b.take();
                AbstractC17461k.m57049f("", "take queueCache size", Integer.valueOf(f45394b.size()));
                if ("i".equals(str)) {
                    C4243b.m17873h().m17884o();
                } else if ("r".equals(str)) {
                    C4242a.m17866g().m17870i();
                }
            } catch (Throwable th2) {
                AbstractC17461k.m57049f("", th2);
            }
        }
    }
}
