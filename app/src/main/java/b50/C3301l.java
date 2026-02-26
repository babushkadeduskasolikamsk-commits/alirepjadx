package b50;

import com.google.firebase.perf.p116v1.C12229b;
import com.google.firebase.perf.util.AbstractC12208k;
import com.google.firebase.perf.util.StorageUnit;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import w40.C22673a;

/* renamed from: b50.l */
/* loaded from: classes5.dex */
public class C3301l {

    /* renamed from: f */
    public static final C22673a f11729f = C22673a.m72213e();

    /* renamed from: a */
    public final ScheduledExecutorService f11730a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f11731b;

    /* renamed from: c */
    public final Runtime f11732c;

    /* renamed from: d */
    public ScheduledFuture f11733d;

    /* renamed from: e */
    public long f11734e;

    public C3301l() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    /* renamed from: a */
    public static /* synthetic */ void m14957a(C3301l c3301l, Timer timer) {
        C12229b c12229bM14966j = c3301l.m14966j(timer);
        if (c12229bM14966j != null) {
            c3301l.f11731b.add(c12229bM14966j);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m14958b(C3301l c3301l, Timer timer) {
        C12229b c12229bM14966j = c3301l.m14966j(timer);
        if (c12229bM14966j != null) {
            c3301l.f11731b.add(c12229bM14966j);
        }
    }

    /* renamed from: e */
    public static boolean m14959e(long j11) {
        return j11 <= 0;
    }

    /* renamed from: c */
    public void m14960c(Timer timer) {
        m14962f(timer);
    }

    /* renamed from: d */
    public final int m14961d() {
        return AbstractC12208k.m43889c(StorageUnit.BYTES.toKilobytes(this.f11732c.totalMemory() - this.f11732c.freeMemory()));
    }

    /* renamed from: f */
    public final synchronized void m14962f(final Timer timer) {
        try {
            this.f11730a.schedule(new Runnable() { // from class: b50.k
                @Override // java.lang.Runnable
                public final void run() {
                    C3301l.m14958b(this.f11727a, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f11729f.m72222j("Unable to collect Memory Metric: " + e11.getMessage());
        }
    }

    /* renamed from: g */
    public final synchronized void m14963g(long j11, final Timer timer) {
        this.f11734e = j11;
        try {
            this.f11733d = this.f11730a.scheduleAtFixedRate(new Runnable() { // from class: b50.j
                @Override // java.lang.Runnable
                public final void run() {
                    C3301l.m14957a(this.f11725a, timer);
                }
            }, 0L, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f11729f.m72222j("Unable to start collecting Memory Metrics: " + e11.getMessage());
        }
    }

    /* renamed from: h */
    public void m14964h(long j11, Timer timer) {
        if (m14959e(j11)) {
            return;
        }
        if (this.f11733d == null) {
            m14963g(j11, timer);
        } else if (this.f11734e != j11) {
            m14965i();
            m14963g(j11, timer);
        }
    }

    /* renamed from: i */
    public void m14965i() {
        ScheduledFuture scheduledFuture = this.f11733d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f11733d = null;
        this.f11734e = -1L;
    }

    /* renamed from: j */
    public final C12229b m14966j(Timer timer) {
        if (timer == null) {
            return null;
        }
        return (C12229b) C12229b.m43977U().m43980C(timer.m43860b()).m43981D(m14961d()).m45068r();
    }

    public C3301l(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f11733d = null;
        this.f11734e = -1L;
        this.f11730a = scheduledExecutorService;
        this.f11731b = new ConcurrentLinkedQueue();
        this.f11732c = runtime;
    }
}
