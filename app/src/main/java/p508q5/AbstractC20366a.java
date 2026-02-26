package p508q5;

import anet.channel.util.ALog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: q5.a */
/* loaded from: classes.dex */
public abstract class AbstractC20366a {

    /* renamed from: a */
    public static AtomicInteger f59967a = new AtomicInteger(0);

    /* renamed from: b */
    public static ScheduledThreadPoolExecutor f59968b = null;

    /* renamed from: q5.a$a */
    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AMDC" + AbstractC20366a.f59967a.incrementAndGet());
            ALog.m14360f("awcn.AmdcThreadPoolExecutor", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    /* renamed from: b */
    public static ScheduledThreadPoolExecutor m65190b() {
        if (f59968b == null) {
            synchronized (AbstractC20366a.class) {
                try {
                    if (f59968b == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new a());
                        f59968b = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        f59968b.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f59968b;
    }

    /* renamed from: c */
    public static void m65191c(Runnable runnable, long j11) {
        try {
            m65190b().schedule(runnable, j11, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            ALog.m14358d("awcn.AmdcThreadPoolExecutor", "schedule task failed", null, e11, new Object[0]);
        }
    }

    /* renamed from: d */
    public static void m65192d(Runnable runnable) {
        try {
            m65190b().submit(runnable);
        } catch (Exception e11) {
            ALog.m14358d("awcn.AmdcThreadPoolExecutor", "submit task failed", null, e11, new Object[0]);
        }
    }
}
