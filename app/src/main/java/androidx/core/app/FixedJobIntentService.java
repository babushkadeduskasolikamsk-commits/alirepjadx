package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import androidx.core.app.JobIntentService;

@RestrictTo
/* loaded from: classes3.dex */
public abstract class FixedJobIntentService extends JobIntentService {

    /* renamed from: androidx.core.app.FixedJobIntentService$a */
    public static final class JobServiceEngineC1505a extends JobServiceEngine implements JobIntentService.InterfaceC1509b {

        /* renamed from: a */
        public final JobIntentService f5939a;

        /* renamed from: b */
        public final Object f5940b;

        /* renamed from: c */
        public JobParameters f5941c;

        /* renamed from: androidx.core.app.FixedJobIntentService$a$a */
        public final class a implements JobIntentService.InterfaceC1512e {

            /* renamed from: a */
            public final JobWorkItem f5942a;

            public a(JobWorkItem jobWorkItem) {
                this.f5942a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC1512e
            public void complete() {
                synchronized (JobServiceEngineC1505a.this.f5940b) {
                    JobParameters jobParameters = JobServiceEngineC1505a.this.f5941c;
                    if (jobParameters != null) {
                        try {
                            jobParameters.completeWork(this.f5942a);
                        } catch (SecurityException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC1512e
            public Intent getIntent() {
                return this.f5942a.getIntent();
            }
        }

        public JobServiceEngineC1505a(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f5940b = new Object();
            this.f5939a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1509b
        public IBinder compatGetBinder() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1509b
        public JobIntentService.InterfaceC1512e dequeueWork() {
            JobWorkItem jobWorkItemDequeueWork;
            synchronized (this.f5940b) {
                JobParameters jobParameters = this.f5941c;
                if (jobParameters == null) {
                    return null;
                }
                try {
                    jobWorkItemDequeueWork = jobParameters.dequeueWork();
                } catch (SecurityException e11) {
                    e11.printStackTrace();
                    jobWorkItemDequeueWork = null;
                }
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f5939a.getClassLoader());
                return new a(jobWorkItemDequeueWork);
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f5941c = jobParameters;
            this.f5939a.m6591c(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zM6590b = this.f5939a.m6590b();
            synchronized (this.f5940b) {
                this.f5941c = null;
            }
            return zM6590b;
        }
    }

    @Override // androidx.core.app.JobIntentService
    /* renamed from: a */
    public JobIntentService.InterfaceC1512e mo6579a() {
        try {
            return super.mo6579a();
        } catch (SecurityException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new JobServiceEngineC1505a(this);
        }
    }
}
