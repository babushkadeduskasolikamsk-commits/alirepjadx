package androidx.core.app;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.RequiresApi;
import androidx.core.app.JobIntentService;

@RequiresApi
/* loaded from: classes3.dex */
public class VerifySafeJobServiceEngineImpl extends JobServiceEngine implements JobIntentService.InterfaceC1509b {
    private static final boolean DEBUG = false;
    private static final String TAG = "VerifySafeJobServiceEngineImpl";
    private final Object mLock;
    private JobParameters mParams;
    private final JobIntentService mService;

    /* renamed from: androidx.core.app.VerifySafeJobServiceEngineImpl$a */
    public final class C1526a implements JobIntentService.InterfaceC1512e {

        /* renamed from: a */
        public final JobWorkItem f6063a;

        public C1526a(JobWorkItem jobWorkItem) {
            this.f6063a = jobWorkItem;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1512e
        public final void complete() {
            synchronized (VerifySafeJobServiceEngineImpl.this.mLock) {
                JobParameters jobParameters = VerifySafeJobServiceEngineImpl.this.mParams;
                if (jobParameters != null) {
                    try {
                        jobParameters.completeWork(this.f6063a);
                    } catch (IllegalArgumentException | SecurityException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1512e
        public final Intent getIntent() {
            return this.f6063a.getIntent();
        }
    }

    public VerifySafeJobServiceEngineImpl(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.mLock = new Object();
        this.mService = jobIntentService;
    }

    @Override // androidx.core.app.JobIntentService.InterfaceC1509b
    public IBinder compatGetBinder() {
        return getBinder();
    }

    @Override // androidx.core.app.JobIntentService.InterfaceC1509b
    public JobIntentService.InterfaceC1512e dequeueWork() {
        JobWorkItem jobWorkItemDequeueWork;
        synchronized (this.mLock) {
            JobParameters jobParameters = this.mParams;
            if (jobParameters == null) {
                return null;
            }
            try {
                jobWorkItemDequeueWork = jobParameters.dequeueWork();
            } catch (IllegalArgumentException | SecurityException e11) {
                e11.printStackTrace();
                jobWorkItemDequeueWork = null;
            }
            if (jobWorkItemDequeueWork == null) {
                return null;
            }
            jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.mService.getClassLoader());
            return new C1526a(jobWorkItemDequeueWork);
        }
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStartJob(JobParameters jobParameters) {
        this.mParams = jobParameters;
        this.mService.m6591c(false);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStopJob(JobParameters jobParameters) {
        boolean zM6590b = this.mService.m6590b();
        synchronized (this.mLock) {
            this.mParams = null;
        }
        return zM6590b;
    }
}
