package z30;

import android.os.SystemClock;
import bz.AbstractC3481l;
import com.google.android.datatransport.Priority;
import com.google.firebase.crashlytics.internal.common.AbstractC11986b0;
import com.google.firebase.crashlytics.internal.common.AbstractC12024u0;
import com.google.firebase.crashlytics.internal.common.C12010n0;
import com.google.firebase.crashlytics.internal.settings.C12077d;
import i10.C15270j;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p797yy.AbstractC23272d;
import p797yy.InterfaceC23276h;
import p797yy.InterfaceC23278j;
import t30.C21734g;

/* renamed from: z30.e */
/* loaded from: classes.dex */
public final class C23323e {

    /* renamed from: a */
    public final double f69413a;

    /* renamed from: b */
    public final double f69414b;

    /* renamed from: c */
    public final long f69415c;

    /* renamed from: d */
    public final long f69416d;

    /* renamed from: e */
    public final int f69417e;

    /* renamed from: f */
    public final BlockingQueue f69418f;

    /* renamed from: g */
    public final ThreadPoolExecutor f69419g;

    /* renamed from: h */
    public final InterfaceC23276h f69420h;

    /* renamed from: i */
    public final C12010n0 f69421i;

    /* renamed from: j */
    public int f69422j;

    /* renamed from: k */
    public long f69423k;

    /* renamed from: z30.e$b */
    /* loaded from: classes5.dex */
    public final class b implements Runnable {

        /* renamed from: a */
        public final AbstractC11986b0 f69424a;

        /* renamed from: b */
        public final C15270j f69425b;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            C23323e.this.m73796n(this.f69424a, this.f69425b);
            C23323e.this.f69421i.m43255c();
            double dM73789g = C23323e.this.m73789g();
            C21734g.m69545f().m69547b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM73789g / 1000.0d)) + " s for report: " + this.f69424a.mo43173d());
            C23323e.m73788o(dM73789g);
        }

        public b(AbstractC11986b0 abstractC11986b0, C15270j c15270j) {
            this.f69424a = abstractC11986b0;
            this.f69425b = c15270j;
        }
    }

    public C23323e(InterfaceC23276h interfaceC23276h, C12077d c12077d, C12010n0 c12010n0) {
        this(c12077d.f36392f, c12077d.f36393g, c12077d.f36394h * 1000, interfaceC23276h, c12010n0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m73782a(C23323e c23323e, C15270j c15270j, boolean z11, AbstractC11986b0 abstractC11986b0, Exception exc) {
        c23323e.getClass();
        if (exc != null) {
            c15270j.m53170d(exc);
            return;
        }
        if (z11) {
            c23323e.m73792j();
        }
        c15270j.m53171e(abstractC11986b0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m73783b(C23323e c23323e, CountDownLatch countDownLatch) {
        c23323e.getClass();
        try {
            AbstractC3481l.m15436a(c23323e.f69420h, Priority.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* renamed from: o */
    public static void m73788o(double d11) throws InterruptedException {
        try {
            Thread.sleep((long) d11);
        } catch (InterruptedException unused) {
        }
    }

    /* renamed from: g */
    public final double m73789g() {
        return Math.min(3600000.0d, (60000.0d / this.f69413a) * Math.pow(this.f69414b, m73790h()));
    }

    /* renamed from: h */
    public final int m73790h() {
        if (this.f69423k == 0) {
            this.f69423k = m73795m();
        }
        int iM73795m = (int) ((m73795m() - this.f69423k) / this.f69415c);
        int iMin = m73794l() ? Math.min(100, this.f69422j + iM73795m) : Math.max(0, this.f69422j - iM73795m);
        if (this.f69422j != iMin) {
            this.f69422j = iMin;
            this.f69423k = m73795m();
        }
        return iMin;
    }

    /* renamed from: i */
    public C15270j m73791i(AbstractC11986b0 abstractC11986b0, boolean z11) {
        synchronized (this.f69418f) {
            try {
                C15270j c15270j = new C15270j();
                if (!z11) {
                    m73796n(abstractC11986b0, c15270j);
                    return c15270j;
                }
                this.f69421i.m43254b();
                if (!m73793k()) {
                    m73790h();
                    C21734g.m69545f().m69547b("Dropping report due to queue being full: " + abstractC11986b0.mo43173d());
                    this.f69421i.m43253a();
                    c15270j.m53171e(abstractC11986b0);
                    return c15270j;
                }
                C21734g.m69545f().m69547b("Enqueueing report: " + abstractC11986b0.mo43173d());
                C21734g.m69545f().m69547b("Queue size: " + this.f69418f.size());
                this.f69419g.execute(new b(abstractC11986b0, c15270j));
                C21734g.m69545f().m69547b("Closing task for report: " + abstractC11986b0.mo43173d());
                c15270j.m53171e(abstractC11986b0);
                return c15270j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public void m73792j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: z30.d
            @Override // java.lang.Runnable
            public final void run() {
                C23323e.m73783b(this.f69411a, countDownLatch);
            }
        }).start();
        AbstractC12024u0.m43341c(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: k */
    public final boolean m73793k() {
        return this.f69418f.size() < this.f69417e;
    }

    /* renamed from: l */
    public final boolean m73794l() {
        return this.f69418f.size() == this.f69417e;
    }

    /* renamed from: m */
    public final long m73795m() {
        return System.currentTimeMillis();
    }

    /* renamed from: n */
    public final void m73796n(final AbstractC11986b0 abstractC11986b0, final C15270j c15270j) {
        C21734g.m69545f().m69547b("Sending report through Google DataTransport: " + abstractC11986b0.mo43173d());
        final boolean z11 = SystemClock.elapsedRealtime() - this.f69416d < 2000;
        this.f69420h.mo15447b(AbstractC23272d.m73655i(abstractC11986b0.mo43171b()), new InterfaceC23278j() { // from class: z30.c
            @Override // p797yy.InterfaceC23278j
            /* renamed from: a */
            public final void mo15444a(Exception exc) {
                C23323e.m73782a(this.f69407a, c15270j, z11, abstractC11986b0, exc);
            }
        });
    }

    public C23323e(double d11, double d12, long j11, InterfaceC23276h interfaceC23276h, C12010n0 c12010n0) {
        this.f69413a = d11;
        this.f69414b = d12;
        this.f69415c = j11;
        this.f69420h = interfaceC23276h;
        this.f69421i = c12010n0;
        this.f69416d = SystemClock.elapsedRealtime();
        int i11 = (int) d11;
        this.f69417e = i11;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i11);
        this.f69418f = arrayBlockingQueue;
        this.f69419g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f69422j = 0;
        this.f69423k = 0L;
    }
}
