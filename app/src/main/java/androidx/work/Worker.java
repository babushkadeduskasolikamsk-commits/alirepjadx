package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.AbstractC2994l;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;

/* loaded from: classes.dex */
public abstract class Worker extends AbstractC2994l {
    C2986a mFuture;

    /* renamed from: androidx.work.Worker$a */
    public class RunnableC2919a implements Runnable {
        public RunnableC2919a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.mFuture.mo14003p(Worker.this.doWork());
            } catch (Throwable th2) {
                Worker.this.mFuture.mo14004q(th2);
            }
        }
    }

    /* renamed from: androidx.work.Worker$b */
    /* loaded from: classes3.dex */
    public class RunnableC2920b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C2986a f10547a;

        public RunnableC2920b(C2986a c2986a) {
            this.f10547a = c2986a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f10547a.mo14003p(Worker.this.getForegroundInfo());
            } catch (Throwable th2) {
                this.f10547a.mo14004q(th2);
            }
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract AbstractC2994l.a doWork();

    @NonNull
    @WorkerThread
    public C2927f getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // androidx.work.AbstractC2994l
    @NonNull
    public InterfaceFutureC11769o getForegroundInfoAsync() {
        C2986a c2986aM14013t = C2986a.m14013t();
        getBackgroundExecutor().execute(new RunnableC2920b(c2986aM14013t));
        return c2986aM14013t;
    }

    @Override // androidx.work.AbstractC2994l
    @NonNull
    public final InterfaceFutureC11769o startWork() {
        this.mFuture = C2986a.m14013t();
        getBackgroundExecutor().execute(new RunnableC2919a());
        return this.mFuture;
    }
}
