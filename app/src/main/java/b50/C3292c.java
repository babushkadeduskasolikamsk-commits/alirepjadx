package b50;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.p116v1.C12231d;
import com.google.firebase.perf.util.Timer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import w40.C22673a;

/* renamed from: b50.c */
/* loaded from: classes5.dex */
public class C3292c {

    /* renamed from: g */
    public static final C22673a f11706g = C22673a.m72213e();

    /* renamed from: h */
    public static final long f11707h = TimeUnit.SECONDS.toMicros(1);

    /* renamed from: e */
    public ScheduledFuture f11712e = null;

    /* renamed from: f */
    public long f11713f = -1;

    /* renamed from: a */
    public final ConcurrentLinkedQueue f11708a = new ConcurrentLinkedQueue();

    /* renamed from: b */
    public final ScheduledExecutorService f11709b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c */
    public final String f11710c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* renamed from: d */
    public final long f11711d = m14948e();

    /* renamed from: a */
    public static /* synthetic */ void m14943a(C3292c c3292c, Timer timer) throws IOException {
        C12231d c12231dM14953k = c3292c.m14953k(timer);
        if (c12231dM14953k != null) {
            c3292c.f11708a.add(c12231dM14953k);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m14944b(C3292c c3292c, Timer timer) throws IOException {
        C12231d c12231dM14953k = c3292c.m14953k(timer);
        if (c12231dM14953k != null) {
            c3292c.f11708a.add(c12231dM14953k);
        }
    }

    /* renamed from: f */
    public static boolean m14945f(long j11) {
        return j11 <= 0;
    }

    /* renamed from: c */
    public void m14946c(Timer timer) {
        m14949g(timer);
    }

    /* renamed from: d */
    public final long m14947d(long j11) {
        return Math.round((j11 / this.f11711d) * f11707h);
    }

    /* renamed from: e */
    public final long m14948e() {
        return Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    /* renamed from: g */
    public final synchronized void m14949g(final Timer timer) {
        try {
            this.f11709b.schedule(new Runnable() { // from class: b50.b
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C3292c.m14944b(this.f11704a, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f11706g.m72222j("Unable to collect Cpu Metric: " + e11.getMessage());
        }
    }

    /* renamed from: h */
    public final synchronized void m14950h(long j11, final Timer timer) {
        this.f11713f = j11;
        try {
            this.f11712e = this.f11709b.scheduleAtFixedRate(new Runnable() { // from class: b50.a
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C3292c.m14943a(this.f11702a, timer);
                }
            }, 0L, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            f11706g.m72222j("Unable to start collecting Cpu Metrics: " + e11.getMessage());
        }
    }

    /* renamed from: i */
    public void m14951i(long j11, Timer timer) {
        long j12 = this.f11711d;
        if (j12 == -1 || j12 == 0 || m14945f(j11)) {
            return;
        }
        if (this.f11712e == null) {
            m14950h(j11, timer);
        } else if (this.f11713f != j11) {
            m14952j();
            m14950h(j11, timer);
        }
    }

    /* renamed from: j */
    public void m14952j() {
        ScheduledFuture scheduledFuture = this.f11712e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f11712e = null;
        this.f11713f = -1L;
    }

    /* renamed from: k */
    public final C12231d m14953k(Timer timer) throws IOException {
        if (timer == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f11710c));
            try {
                long jM43860b = timer.m43860b();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                C12231d c12231d = (C12231d) C12231d.m44011V().m44015C(jM43860b).m44016D(m14947d(Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[16]))).m44017E(m14947d(Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[15]))).m45068r();
                bufferedReader.close();
                return c12231d;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e11) {
            f11706g.m72222j("Unable to read 'proc/[pid]/stat' file: " + e11.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e12) {
            e = e12;
            f11706g.m72222j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e13) {
            e = e13;
            f11706g.m72222j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e14) {
            e = e14;
            f11706g.m72222j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }
}
