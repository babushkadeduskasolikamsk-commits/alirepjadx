package ru.mail.libverify.fetcher;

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

@RequiresApi
/* loaded from: classes6.dex */
public class FetcherJobService extends JobService {

    /* renamed from: a */
    public static volatile JobParameters f62805a;

    /* renamed from: a */
    public static boolean m67889a(Context context) {
        AbstractC15131a.m52853b("FetcherJobService", "fetcher start requested");
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null) {
                if (jobScheduler.schedule(new JobInfo.Builder(context.getResources().getInteger(AbstractC14831e.f43823a), new ComponentName(context, (Class<?>) FetcherJobService.class)).setRequiredNetworkType(Build.VERSION.SDK_INT >= 24 ? 3 : 1).build()) == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("FetcherJobService", "failed to start service", th2);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m67890b(Context context) {
        AbstractC15131a.m52853b("FetcherJobService", "fetcher stop requested");
        f62805a = null;
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                return false;
            }
            jobScheduler.cancel(context.getResources().getInteger(AbstractC14831e.f43823a));
            return true;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("FetcherJobService", "failed to stop service", th2);
            return false;
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        f62805a = jobParameters;
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return f62805a == null;
    }
}
