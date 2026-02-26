package gh0;

import hh0.AbstractC15131a;
import java.lang.Thread;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import uf0.C22234m;
import ug0.HandlerC22240a;
import ug0.InterfaceC22243d;

/* renamed from: gh0.l */
/* loaded from: classes6.dex */
public final class C14864l {

    /* renamed from: e */
    public static final TimeUnit f43957e = TimeUnit.SECONDS;

    /* renamed from: a */
    public ThreadPoolExecutor f43958a;

    /* renamed from: b */
    public final C22234m f43959b;

    /* renamed from: c */
    public final Thread.UncaughtExceptionHandler f43960c;

    /* renamed from: d */
    public final RejectedExecutionHandler f43961d;

    public C14864l(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, RejectedExecutionHandler rejectedExecutionHandler, InterfaceC22243d interfaceC22243d) {
        this.f43960c = uncaughtExceptionHandler;
        this.f43961d = rejectedExecutionHandler;
        this.f43959b = new C22234m("notify_core_worker", interfaceC22243d, uncaughtExceptionHandler);
    }

    /* renamed from: b */
    public final ThreadPoolExecutor m52138b() {
        if (this.f43958a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 15, 120L, f43957e, new LinkedBlockingQueue());
            this.f43958a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.f43958a.setRejectedExecutionHandler(this.f43961d);
            this.f43958a.setThreadFactory(new ThreadFactoryC14863k(this));
        }
        return this.f43958a;
    }

    /* renamed from: c */
    public final HandlerC22240a m52139c() {
        return this.f43959b.m70867a();
    }

    /* renamed from: d */
    public final void m52140d() {
        this.f43959b.m70869c();
        ThreadPoolExecutor threadPoolExecutor = this.f43958a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdownNow();
            try {
                if (!this.f43958a.awaitTermination(5000L, TimeUnit.MILLISECONDS)) {
                    AbstractC15131a.m52857f("ApiThread", "wait for shutdown failure");
                }
            } catch (InterruptedException unused) {
                AbstractC15131a.m52857f("ApiThread", "shutdown failure");
            }
            this.f43958a = null;
        }
    }
}
