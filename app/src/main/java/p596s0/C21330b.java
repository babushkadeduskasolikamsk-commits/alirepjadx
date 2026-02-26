package p596s0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: s0.b */
/* loaded from: classes.dex */
public class C21330b extends AbstractC21331c {

    /* renamed from: a */
    public final Object f63290a = new Object();

    /* renamed from: b */
    public final ExecutorService f63291b = Executors.newFixedThreadPool(4, new a());

    /* renamed from: c */
    public volatile Handler f63292c;

    /* renamed from: s0.b$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f63293a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f63293a.getAndIncrement())));
            return thread;
        }
    }

    /* renamed from: d */
    public static Handler m68553d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: a */
    public void mo68550a(Runnable runnable) {
        this.f63291b.execute(runnable);
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: b */
    public boolean mo68551b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: c */
    public void mo68552c(Runnable runnable) {
        if (this.f63292c == null) {
            synchronized (this.f63290a) {
                try {
                    if (this.f63292c == null) {
                        this.f63292c = m68553d(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f63292c.post(runnable);
    }
}
