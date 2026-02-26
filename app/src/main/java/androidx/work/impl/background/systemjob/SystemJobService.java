package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.AbstractC2995m;
import androidx.work.WorkerParameters;
import androidx.work.impl.C2949e0;
import androidx.work.impl.C2987v;
import androidx.work.impl.C2988w;
import androidx.work.impl.InterfaceC2948e;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p667v4.C22379m;

@RequiresApi
@RestrictTo
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC2948e {

    /* renamed from: d */
    public static final String f10683d = AbstractC2995m.m14049i("SystemJobService");

    /* renamed from: a */
    public C2949e0 f10684a;

    /* renamed from: b */
    public final Map f10685b = new HashMap();

    /* renamed from: c */
    public final C2988w f10686c = new C2988w();

    /* renamed from: androidx.work.impl.background.systemjob.SystemJobService$a */
    public static class C2942a {
        /* renamed from: a */
        public static String[] m13880a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        /* renamed from: b */
        public static Uri[] m13881b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* renamed from: androidx.work.impl.background.systemjob.SystemJobService$b */
    public static class C2943b {
        /* renamed from: a */
        public static Network m13882a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* renamed from: a */
    public static C22379m m13879a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C22379m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        JobParameters jobParameters;
        AbstractC2995m.m14047e().mo14050a(f10683d, c22379m.m71324b() + " executed on JobScheduler");
        synchronized (this.f10685b) {
            jobParameters = (JobParameters) this.f10685b.remove(c22379m);
        }
        this.f10686c.m14016b(c22379m);
        if (jobParameters != null) {
            jobFinished(jobParameters, z11);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C2949e0 c2949e0M13893p = C2949e0.m13893p(getApplicationContext());
            this.f10684a = c2949e0M13893p;
            c2949e0M13893p.m13904r().m13961g(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            AbstractC2995m.m14047e().mo14057k(f10683d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C2949e0 c2949e0 = this.f10684a;
        if (c2949e0 != null) {
            c2949e0.m13904r().m13965l(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.C2921a c2921a;
        if (this.f10684a == null) {
            AbstractC2995m.m14047e().mo14050a(f10683d, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        C22379m c22379mM13879a = m13879a(jobParameters);
        if (c22379mM13879a == null) {
            AbstractC2995m.m14047e().mo14052c(f10683d, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f10685b) {
            try {
                if (this.f10685b.containsKey(c22379mM13879a)) {
                    AbstractC2995m.m14047e().mo14050a(f10683d, "Job is already being executed by SystemJobService: " + c22379mM13879a);
                    return false;
                }
                AbstractC2995m.m14047e().mo14050a(f10683d, "onStartJob for " + c22379mM13879a);
                this.f10685b.put(c22379mM13879a, jobParameters);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 24) {
                    c2921a = new WorkerParameters.C2921a();
                    if (C2942a.m13881b(jobParameters) != null) {
                        c2921a.f10561b = Arrays.asList(C2942a.m13881b(jobParameters));
                    }
                    if (C2942a.m13880a(jobParameters) != null) {
                        c2921a.f10560a = Arrays.asList(C2942a.m13880a(jobParameters));
                    }
                    if (i11 >= 28) {
                        c2921a.f10562c = C2943b.m13882a(jobParameters);
                    }
                } else {
                    c2921a = null;
                }
                this.f10684a.m13895B(this.f10686c.m14018d(c22379mM13879a), c2921a);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f10684a == null) {
            AbstractC2995m.m14047e().mo14050a(f10683d, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C22379m c22379mM13879a = m13879a(jobParameters);
        if (c22379mM13879a == null) {
            AbstractC2995m.m14047e().mo14052c(f10683d, "WorkSpec id not found!");
            return false;
        }
        AbstractC2995m.m14047e().mo14050a(f10683d, "onStopJob for " + c22379mM13879a);
        synchronized (this.f10685b) {
            this.f10685b.remove(c22379mM13879a);
        }
        C2987v c2987vM14016b = this.f10686c.m14016b(c22379mM13879a);
        if (c2987vM14016b != null) {
            this.f10684a.m13897D(c2987vM14016b);
        }
        return !this.f10684a.m13904r().m13963j(c22379mM13879a.m71324b());
    }
}
