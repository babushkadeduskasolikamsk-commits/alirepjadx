package c50;

import android.content.Context;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.p116v1.C12234g;
import com.google.firebase.perf.p116v1.C12235h;
import com.google.firebase.perf.p116v1.SessionVerbosity;
import com.google.firebase.perf.util.AbstractC12208k;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.C12204g;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import w40.C22673a;

/* renamed from: c50.d */
/* loaded from: classes.dex */
public final class C3606d {

    /* renamed from: a */
    public final C12159a f12379a;

    /* renamed from: b */
    public final double f12380b;

    /* renamed from: c */
    public final double f12381c;

    /* renamed from: d */
    public a f12382d;

    /* renamed from: e */
    public a f12383e;

    /* renamed from: f */
    public boolean f12384f;

    /* renamed from: c50.d$a */
    public static class a {

        /* renamed from: k */
        public static final C22673a f12385k = C22673a.m72213e();

        /* renamed from: l */
        public static final long f12386l = TimeUnit.SECONDS.toMicros(1);

        /* renamed from: a */
        public final C12198a f12387a;

        /* renamed from: b */
        public final boolean f12388b;

        /* renamed from: c */
        public Timer f12389c;

        /* renamed from: d */
        public C12204g f12390d;

        /* renamed from: e */
        public long f12391e;

        /* renamed from: f */
        public double f12392f;

        /* renamed from: g */
        public C12204g f12393g;

        /* renamed from: h */
        public C12204g f12394h;

        /* renamed from: i */
        public long f12395i;

        /* renamed from: j */
        public long f12396j;

        public a(C12204g c12204g, long j11, C12198a c12198a, C12159a c12159a, String str, boolean z11) {
            this.f12387a = c12198a;
            this.f12391e = j11;
            this.f12390d = c12204g;
            this.f12392f = j11;
            this.f12389c = c12198a.m43867a();
            m15717g(c12159a, str, z11);
            this.f12388b = z11;
        }

        /* renamed from: c */
        public static long m15711c(C12159a c12159a, String str) {
            return str == "Trace" ? c12159a.m43694E() : c12159a.m43721q();
        }

        /* renamed from: d */
        public static long m15712d(C12159a c12159a, String str) {
            return str == "Trace" ? c12159a.m43724t() : c12159a.m43724t();
        }

        /* renamed from: e */
        public static long m15713e(C12159a c12159a, String str) {
            return str == "Trace" ? c12159a.m43695F() : c12159a.m43722r();
        }

        /* renamed from: f */
        public static long m15714f(C12159a c12159a, String str) {
            return str == "Trace" ? c12159a.m43724t() : c12159a.m43724t();
        }

        /* renamed from: a */
        public synchronized void m15715a(boolean z11) {
            try {
                this.f12390d = z11 ? this.f12393g : this.f12394h;
                this.f12391e = z11 ? this.f12395i : this.f12396j;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: b */
        public synchronized boolean m15716b(C12234g c12234g) {
            try {
                Timer timerM43867a = this.f12387a.m43867a();
                double dM43862d = (this.f12389c.m43862d(timerM43867a) * this.f12390d.m43883a()) / f12386l;
                if (dM43862d > 0.0d) {
                    this.f12392f = Math.min(this.f12392f + dM43862d, this.f12391e);
                    this.f12389c = timerM43867a;
                }
                double d11 = this.f12392f;
                if (d11 >= 1.0d) {
                    this.f12392f = d11 - 1.0d;
                    return true;
                }
                if (this.f12388b) {
                    f12385k.m72222j("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: g */
        public final void m15717g(C12159a c12159a, String str, boolean z11) {
            long jM15714f = m15714f(c12159a, str);
            long jM15713e = m15713e(c12159a, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C12204g c12204g = new C12204g(jM15713e, jM15714f, timeUnit);
            this.f12393g = c12204g;
            this.f12395i = jM15713e;
            if (z11) {
                f12385k.m72215b("Foreground %s logging rate:%f, burst capacity:%d", str, c12204g, Long.valueOf(jM15713e));
            }
            long jM15712d = m15712d(c12159a, str);
            long jM15711c = m15711c(c12159a, str);
            C12204g c12204g2 = new C12204g(jM15711c, jM15712d, timeUnit);
            this.f12394h = c12204g2;
            this.f12396j = jM15711c;
            if (z11) {
                f12385k.m72215b("Background %s logging rate:%f, capacity:%d", str, c12204g2, Long.valueOf(jM15711c));
            }
        }
    }

    public C3606d(Context context, C12204g c12204g, long j11) {
        this(c12204g, j11, new C12198a(), m15701b(), m15701b(), C12159a.m43689g());
        this.f12384f = AbstractC12208k.m43888b(context);
    }

    /* renamed from: b */
    public static double m15701b() {
        return new Random().nextDouble();
    }

    /* renamed from: a */
    public void m15702a(boolean z11) {
        this.f12382d.m15715a(z11);
        this.f12383e.m15715a(z11);
    }

    /* renamed from: c */
    public final boolean m15703c(List list) {
        return list.size() > 0 && ((C12235h) list.get(0)).m44083X() > 0 && ((C12235h) list.get(0)).m44082W(0) == SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS;
    }

    /* renamed from: d */
    public final boolean m15704d() {
        return this.f12381c < this.f12379a.m43711f();
    }

    /* renamed from: e */
    public final boolean m15705e() {
        return this.f12380b < this.f12379a.m43723s();
    }

    /* renamed from: f */
    public final boolean m15706f() {
        return this.f12380b < this.f12379a.m43696G();
    }

    /* renamed from: g */
    public boolean m15707g(C12234g c12234g) {
        boolean zM15716b;
        if (!m15710j(c12234g)) {
            return false;
        }
        if (c12234g.mo44066d()) {
            zM15716b = this.f12383e.m15716b(c12234g);
        } else {
            if (!c12234g.mo44068h()) {
                return true;
            }
            zM15716b = this.f12382d.m15716b(c12234g);
        }
        return !zM15716b;
    }

    /* renamed from: h */
    public boolean m15708h(C12234g c12234g) {
        if (c12234g.mo44068h() && !m15706f() && !m15703c(c12234g.mo44069j().m44115q0())) {
            return false;
        }
        if (!m15709i(c12234g) || m15704d() || m15703c(c12234g.mo44069j().m44115q0())) {
            return !c12234g.mo44066d() || m15705e() || m15703c(c12234g.mo44067e().m43927m0());
        }
        return false;
    }

    /* renamed from: i */
    public boolean m15709i(C12234g c12234g) {
        return c12234g.mo44068h() && c12234g.mo44069j().m44114p0().startsWith("_st_") && c12234g.mo44069j().m44107f0("Hosting_activity");
    }

    /* renamed from: j */
    public boolean m15710j(C12234g c12234g) {
        return (!c12234g.mo44068h() || (!(c12234g.mo44069j().m44114p0().equals(Constants$TraceNames.FOREGROUND_TRACE_NAME.toString()) || c12234g.mo44069j().m44114p0().equals(Constants$TraceNames.BACKGROUND_TRACE_NAME.toString())) || c12234g.mo44069j().m44109i0() <= 0)) && !c12234g.mo44064c();
    }

    public C3606d(C12204g c12204g, long j11, C12198a c12198a, double d11, double d12, C12159a c12159a) {
        this.f12382d = null;
        this.f12383e = null;
        boolean z11 = false;
        this.f12384f = false;
        AbstractC12208k.m43887a(0.0d <= d11 && d11 < 1.0d, "Sampling bucket ID should be in range [0.0, 1.0).");
        if (0.0d <= d12 && d12 < 1.0d) {
            z11 = true;
        }
        AbstractC12208k.m43887a(z11, "Fragment sampling bucket ID should be in range [0.0, 1.0).");
        this.f12380b = d11;
        this.f12381c = d12;
        this.f12379a = c12159a;
        this.f12382d = new a(c12204g, j11, c12198a, c12159a, "Trace", this.f12384f);
        this.f12383e = new a(c12204g, j11, c12198a, c12159a, "Network", this.f12384f);
    }
}
