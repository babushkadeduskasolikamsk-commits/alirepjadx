package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public abstract class ModernAsyncTask {

    /* renamed from: f */
    public static final ThreadFactory f7891f;

    /* renamed from: g */
    public static final BlockingQueue f7892g;

    /* renamed from: h */
    public static final Executor f7893h;

    /* renamed from: i */
    public static HandlerC2190f f7894i;

    /* renamed from: j */
    public static volatile Executor f7895j;

    /* renamed from: a */
    public final AbstractCallableC2191g f7896a;

    /* renamed from: b */
    public final FutureTask f7897b;

    /* renamed from: c */
    public volatile Status f7898c = Status.PENDING;

    /* renamed from: d */
    public final AtomicBoolean f7899d = new AtomicBoolean();

    /* renamed from: e */
    public final AtomicBoolean f7900e = new AtomicBoolean();

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$a */
    public static class ThreadFactoryC2185a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f7901a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f7901a.getAndIncrement());
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$b */
    public class C2186b extends AbstractCallableC2191g {
        public C2186b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            ModernAsyncTask.this.f7900e.set(true);
            Object objMo10451b = null;
            try {
                Process.setThreadPriority(10);
                objMo10451b = ModernAsyncTask.this.mo10451b(this.f7907a);
                Binder.flushPendingCommands();
                return objMo10451b;
            } finally {
            }
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$c */
    public class C2187c extends FutureTask {
        public C2187c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                ModernAsyncTask.this.m10460l(get());
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                ModernAsyncTask.this.m10460l(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$d */
    public static /* synthetic */ class C2188d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7904a;

        static {
            int[] iArr = new int[Status.values().length];
            f7904a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7904a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$e */
    public static class C2189e {

        /* renamed from: a */
        public final ModernAsyncTask f7905a;

        /* renamed from: b */
        public final Object[] f7906b;

        public C2189e(ModernAsyncTask modernAsyncTask, Object... objArr) {
            this.f7905a = modernAsyncTask;
            this.f7906b = objArr;
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$f */
    public static class HandlerC2190f extends Handler {
        public HandlerC2190f() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C2189e c2189e = (C2189e) message.obj;
            int i11 = message.what;
            if (i11 == 1) {
                c2189e.f7905a.m10453d(c2189e.f7906b[0]);
            } else {
                if (i11 != 2) {
                    return;
                }
                c2189e.f7905a.m10458j(c2189e.f7906b);
            }
        }
    }

    /* renamed from: androidx.loader.content.ModernAsyncTask$g */
    public static abstract class AbstractCallableC2191g implements Callable {

        /* renamed from: a */
        public Object[] f7907a;
    }

    static {
        ThreadFactoryC2185a threadFactoryC2185a = new ThreadFactoryC2185a();
        f7891f = threadFactoryC2185a;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f7892g = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC2185a);
        f7893h = threadPoolExecutor;
        f7895j = threadPoolExecutor;
    }

    public ModernAsyncTask() {
        C2186b c2186b = new C2186b();
        this.f7896a = c2186b;
        this.f7897b = new C2187c(c2186b);
    }

    /* renamed from: e */
    public static Handler m10449e() {
        HandlerC2190f handlerC2190f;
        synchronized (ModernAsyncTask.class) {
            try {
                if (f7894i == null) {
                    f7894i = new HandlerC2190f();
                }
                handlerC2190f = f7894i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerC2190f;
    }

    /* renamed from: a */
    public final boolean m10450a(boolean z11) {
        this.f7899d.set(true);
        return this.f7897b.cancel(z11);
    }

    /* renamed from: b */
    public abstract Object mo10451b(Object... objArr);

    /* renamed from: c */
    public final ModernAsyncTask m10452c(Executor executor, Object... objArr) {
        if (this.f7898c == Status.PENDING) {
            this.f7898c = Status.RUNNING;
            m10457i();
            this.f7896a.f7907a = objArr;
            executor.execute(this.f7897b);
            return this;
        }
        int i11 = C2188d.f7904a[this.f7898c.ordinal()];
        if (i11 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i11 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    /* renamed from: d */
    public void m10453d(Object obj) {
        if (m10454f()) {
            mo10455g(obj);
        } else {
            mo10456h(obj);
        }
        this.f7898c = Status.FINISHED;
    }

    /* renamed from: f */
    public final boolean m10454f() {
        return this.f7899d.get();
    }

    /* renamed from: g */
    public abstract void mo10455g(Object obj);

    /* renamed from: h */
    public abstract void mo10456h(Object obj);

    /* renamed from: i */
    public void m10457i() {
    }

    /* renamed from: j */
    public void m10458j(Object... objArr) {
    }

    /* renamed from: k */
    public Object m10459k(Object obj) {
        m10449e().obtainMessage(1, new C2189e(this, obj)).sendToTarget();
        return obj;
    }

    /* renamed from: l */
    public void m10460l(Object obj) {
        if (this.f7900e.get()) {
            return;
        }
        m10459k(obj);
    }
}
