package ru.mail.verify.core.utils;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;
import p315j$.util.concurrent.ConcurrentHashMap;
import p764y.C23082f;

@RequiresApi
/* loaded from: classes6.dex */
public class VerificationJobService extends JobService {

    /* renamed from: b */
    public static final ConcurrentHashMap f63126b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ExecutorService f63127c = Executors.newCachedThreadPool();

    /* renamed from: d */
    public static final AtomicReference f63128d = new AtomicReference();

    /* renamed from: a */
    public final long f63129a = System.currentTimeMillis();

    /* renamed from: ru.mail.verify.core.utils.VerificationJobService$a */
    public class RunnableC21281a implements Runnable {
        public RunnableC21281a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis;
            AbstractC15131a.m52861j("VerificationJobService", "wait task started");
            do {
                ConcurrentHashMap concurrentHashMap = VerificationJobService.f63126b;
                if (concurrentHashMap.size() <= 0) {
                    break;
                }
                AbstractC15131a.m52861j("VerificationJobService", "wait task loop " + Integer.toString(concurrentHashMap.size()));
                try {
                    synchronized (concurrentHashMap) {
                        concurrentHashMap.wait(30000L);
                    }
                    jCurrentTimeMillis = System.currentTimeMillis() - VerificationJobService.this.f63129a;
                    if (jCurrentTimeMillis < 0) {
                        break;
                    }
                } catch (InterruptedException e11) {
                    AbstractC15131a.m52858g("VerificationJobService", "wait task failed", e11);
                }
            } while (jCurrentTimeMillis <= C23082f.UPDATE_MAX_AGE);
            AbstractC15131a.m52861j("VerificationJobService", "wait task for keep alive operation expired");
            AbstractC15131a.m52861j("VerificationJobService", "wait task completed");
            VerificationJobService.f63128d.set(null);
        }
    }

    /* renamed from: d */
    public static boolean m68374d(Context context) {
        AbstractC15131a.m52861j("VerificationJobService", "releaseAll");
        f63128d.set(null);
        ConcurrentHashMap concurrentHashMap = f63126b;
        concurrentHashMap.clear();
        synchronized (concurrentHashMap) {
            concurrentHashMap.notify();
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                return false;
            }
            jobScheduler.cancel(context.getResources().getInteger(AbstractC14831e.f43829g));
            return true;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("VerificationJobService", "failed to stop service", th2);
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m68375e(Context context, Object obj) {
        AbstractC15131a.m52861j("VerificationJobService", "acquire " + obj);
        ConcurrentHashMap concurrentHashMap = f63126b;
        if (concurrentHashMap.containsKey(obj)) {
            return true;
        }
        concurrentHashMap.put(obj, obj);
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null) {
                if (jobScheduler.schedule(new JobInfo.Builder(context.getResources().getInteger(AbstractC14831e.f43829g), new ComponentName(context, (Class<?>) VerificationJobService.class)).setRequiredNetworkType(Build.VERSION.SDK_INT >= 24 ? 3 : 1).build()) == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("VerificationJobService", "failed to start a service", th2);
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m68376f(Context context, Object obj) {
        ConcurrentHashMap concurrentHashMap = f63126b;
        if (concurrentHashMap.remove(obj) != null) {
            AbstractC15131a.m52863l("VerificationJobService", "release owner %s", obj);
            if (concurrentHashMap.size() == 0) {
                return m68374d(context);
            }
        } else {
            AbstractC15131a.m52859h("VerificationJobService", "no actions to release for owner %s", obj);
        }
        return true;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AbstractC15131a.m52863l("VerificationJobService", "service destroyed with count: %d", Integer.valueOf(f63126b.size()));
        m68374d(this);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (!AbstractC3269r.m14909a(f63128d, null, jobParameters)) {
            return true;
        }
        f63127c.submit(new RunnableC21281a());
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return f63128d.get() != null;
    }
}
