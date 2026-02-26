package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {
    static final boolean DEBUG = false;
    static final String TAG = "JobIntentService";
    final ArrayList<C1511d> mCompatQueue;
    AbstractC1515h mCompatWorkEnqueuer;
    AsyncTaskC1508a mCurProcessor;
    InterfaceC1509b mJobImpl;
    static final Object sLock = new Object();
    static final HashMap<ComponentName, AbstractC1515h> sClassWorkEnqueuer = new HashMap<>();
    boolean mInterruptIfStopped = false;
    boolean mStopped = false;
    boolean mDestroyed = false;

    /* renamed from: androidx.core.app.JobIntentService$a */
    public final class AsyncTaskC1508a extends AsyncTask {
        public AsyncTaskC1508a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                InterfaceC1512e interfaceC1512eMo6579a = JobIntentService.this.mo6579a();
                if (interfaceC1512eMo6579a == null) {
                    return null;
                }
                JobIntentService.this.onHandleWork(interfaceC1512eMo6579a.getIntent());
                interfaceC1512eMo6579a.complete();
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            JobIntentService.this.m6592e();
        }

        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            JobIntentService.this.m6592e();
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$b */
    public interface InterfaceC1509b {
        IBinder compatGetBinder();

        InterfaceC1512e dequeueWork();
    }

    /* renamed from: androidx.core.app.JobIntentService$c */
    /* loaded from: classes3.dex */
    public static final class C1510c extends AbstractC1515h {

        /* renamed from: d */
        public final Context f5953d;

        /* renamed from: e */
        public final PowerManager.WakeLock f5954e;

        /* renamed from: f */
        public final PowerManager.WakeLock f5955f;

        /* renamed from: g */
        public boolean f5956g;

        /* renamed from: h */
        public boolean f5957h;

        public C1510c(Context context, ComponentName componentName) {
            super(componentName);
            this.f5953d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f5954e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f5955f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.AbstractC1515h
        /* renamed from: a */
        public void mo6596a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f5968a);
            if (this.f5953d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f5956g) {
                            this.f5956g = true;
                            if (!this.f5957h) {
                                this.f5954e.acquire(60000L);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC1515h
        /* renamed from: c */
        public void mo6597c() {
            synchronized (this) {
                try {
                    if (this.f5957h) {
                        if (this.f5956g) {
                            this.f5954e.acquire(60000L);
                        }
                        this.f5957h = false;
                        this.f5955f.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC1515h
        /* renamed from: d */
        public void mo6598d() {
            synchronized (this) {
                try {
                    if (!this.f5957h) {
                        this.f5957h = true;
                        this.f5955f.acquire(600000L);
                        this.f5954e.release();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC1515h
        /* renamed from: e */
        public void mo6599e() {
            synchronized (this) {
                this.f5956g = false;
            }
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$d */
    /* loaded from: classes3.dex */
    public final class C1511d implements InterfaceC1512e {

        /* renamed from: a */
        public final Intent f5958a;

        /* renamed from: b */
        public final int f5959b;

        public C1511d(Intent intent, int i11) {
            this.f5958a = intent;
            this.f5959b = i11;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1512e
        public void complete() {
            JobIntentService.this.stopSelf(this.f5959b);
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1512e
        public Intent getIntent() {
            return this.f5958a;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$e */
    public interface InterfaceC1512e {
        void complete();

        Intent getIntent();
    }

    /* renamed from: androidx.core.app.JobIntentService$f */
    public static final class JobServiceEngineC1513f extends JobServiceEngine implements InterfaceC1509b {

        /* renamed from: a */
        public final JobIntentService f5961a;

        /* renamed from: b */
        public final Object f5962b;

        /* renamed from: c */
        public JobParameters f5963c;

        /* renamed from: androidx.core.app.JobIntentService$f$a */
        /* loaded from: classes3.dex */
        public final class a implements InterfaceC1512e {

            /* renamed from: a */
            public final JobWorkItem f5964a;

            public a(JobWorkItem jobWorkItem) {
                this.f5964a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC1512e
            public void complete() {
                synchronized (JobServiceEngineC1513f.this.f5962b) {
                    try {
                        JobParameters jobParameters = JobServiceEngineC1513f.this.f5963c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f5964a);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.InterfaceC1512e
            public Intent getIntent() {
                return this.f5964a.getIntent();
            }
        }

        public JobServiceEngineC1513f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f5962b = new Object();
            this.f5961a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1509b
        public IBinder compatGetBinder() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.InterfaceC1509b
        public InterfaceC1512e dequeueWork() {
            synchronized (this.f5962b) {
                try {
                    JobParameters jobParameters = this.f5963c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f5961a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f5963c = jobParameters;
            this.f5961a.m6591c(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zM6590b = this.f5961a.m6590b();
            synchronized (this.f5962b) {
                this.f5963c = null;
            }
            return zM6590b;
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$g */
    public static final class C1514g extends AbstractC1515h {

        /* renamed from: d */
        public final JobInfo f5966d;

        /* renamed from: e */
        public final JobScheduler f5967e;

        public C1514g(Context context, ComponentName componentName, int i11) {
            super(componentName);
            m6600b(i11);
            this.f5966d = new JobInfo.Builder(i11, this.f5968a).setOverrideDeadline(0L).build();
            this.f5967e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.AbstractC1515h
        /* renamed from: a */
        public void mo6596a(Intent intent) {
            this.f5967e.enqueue(this.f5966d, AbstractC1534h.m6767a(intent));
        }
    }

    /* renamed from: androidx.core.app.JobIntentService$h */
    public static abstract class AbstractC1515h {

        /* renamed from: a */
        public final ComponentName f5968a;

        /* renamed from: b */
        public boolean f5969b;

        /* renamed from: c */
        public int f5970c;

        public AbstractC1515h(ComponentName componentName) {
            this.f5968a = componentName;
        }

        /* renamed from: a */
        public abstract void mo6596a(Intent intent);

        /* renamed from: b */
        public void m6600b(int i11) {
            if (!this.f5969b) {
                this.f5969b = true;
                this.f5970c = i11;
            } else {
                if (this.f5970c == i11) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i11 + " is different than previous " + this.f5970c);
            }
        }

        /* renamed from: c */
        public void mo6597c() {
        }

        /* renamed from: d */
        public void mo6598d() {
        }

        /* renamed from: e */
        public void mo6599e() {
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mCompatQueue = null;
        } else {
            this.mCompatQueue = new ArrayList<>();
        }
    }

    /* renamed from: d */
    public static AbstractC1515h m6589d(Context context, ComponentName componentName, boolean z11, int i11) {
        AbstractC1515h c1510c;
        HashMap<ComponentName, AbstractC1515h> map = sClassWorkEnqueuer;
        AbstractC1515h abstractC1515h = map.get(componentName);
        if (abstractC1515h != null) {
            return abstractC1515h;
        }
        if (Build.VERSION.SDK_INT < 26) {
            c1510c = new C1510c(context, componentName);
        } else {
            if (!z11) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            c1510c = new C1514g(context, componentName, i11);
        }
        map.put(componentName, c1510c);
        return c1510c;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull Class<?> cls, int i11, @NonNull Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i11, intent);
    }

    /* renamed from: a */
    public InterfaceC1512e mo6579a() {
        InterfaceC1509b interfaceC1509b = this.mJobImpl;
        if (interfaceC1509b != null) {
            return interfaceC1509b.dequeueWork();
        }
        synchronized (this.mCompatQueue) {
            try {
                if (this.mCompatQueue.size() <= 0) {
                    return null;
                }
                return this.mCompatQueue.remove(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public boolean m6590b() {
        AsyncTaskC1508a asyncTaskC1508a = this.mCurProcessor;
        if (asyncTaskC1508a != null) {
            asyncTaskC1508a.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    /* renamed from: c */
    public void m6591c(boolean z11) {
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new AsyncTaskC1508a();
            AbstractC1515h abstractC1515h = this.mCompatWorkEnqueuer;
            if (abstractC1515h != null && z11) {
                abstractC1515h.mo6598d();
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: e */
    public void m6592e() {
        ArrayList<C1511d> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.mCurProcessor = null;
                    ArrayList<C1511d> arrayList2 = this.mCompatQueue;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        m6591c(false);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.mo6597c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        InterfaceC1509b interfaceC1509b = this.mJobImpl;
        if (interfaceC1509b != null) {
            return interfaceC1509b.compatGetBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new JobServiceEngineC1513f(this);
            this.mCompatWorkEnqueuer = null;
        } else {
            this.mJobImpl = null;
            this.mCompatWorkEnqueuer = m6589d(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<C1511d> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mDestroyed = true;
                this.mCompatWorkEnqueuer.mo6597c();
            }
        }
    }

    public abstract void onHandleWork(@NonNull Intent intent);

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i11, int i12) {
        if (this.mCompatQueue == null) {
            return 2;
        }
        this.mCompatWorkEnqueuer.mo6599e();
        synchronized (this.mCompatQueue) {
            ArrayList<C1511d> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C1511d(intent, i12));
            m6591c(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void setInterruptIfStopped(boolean z11) {
        this.mInterruptIfStopped = z11;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull ComponentName componentName, int i11, @NonNull Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (sLock) {
            AbstractC1515h abstractC1515hM6589d = m6589d(context, componentName, true, i11);
            abstractC1515hM6589d.m6600b(i11);
            abstractC1515hM6589d.mo6596a(intent);
        }
    }
}
