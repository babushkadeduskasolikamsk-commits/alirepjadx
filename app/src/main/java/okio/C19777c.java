package okio;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.c */
/* loaded from: classes3.dex */
public class C19777c extends C19804l0 {

    /* renamed from: i */
    public static final a f58415i = new a(null);

    /* renamed from: j */
    public static final ReentrantLock f58416j;

    /* renamed from: k */
    public static final Condition f58417k;

    /* renamed from: l */
    public static final long f58418l;

    /* renamed from: m */
    public static final long f58419m;

    /* renamed from: n */
    public static C19777c f58420n;

    /* renamed from: f */
    public boolean f58421f;

    /* renamed from: g */
    public C19777c f58422g;

    /* renamed from: h */
    public long f58423h;

    /* renamed from: okio.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final C19777c m63748c() throws InterruptedException {
            C19777c c19777c = C19777c.f58420n;
            Intrinsics.checkNotNull(c19777c);
            C19777c c19777c2 = c19777c.f58422g;
            if (c19777c2 == null) {
                long jNanoTime = System.nanoTime();
                m63750e().await(C19777c.f58418l, TimeUnit.MILLISECONDS);
                C19777c c19777c3 = C19777c.f58420n;
                Intrinsics.checkNotNull(c19777c3);
                if (c19777c3.f58422g != null || System.nanoTime() - jNanoTime < C19777c.f58419m) {
                    return null;
                }
                return C19777c.f58420n;
            }
            long jM63744y = c19777c2.m63744y(System.nanoTime());
            if (jM63744y > 0) {
                m63750e().await(jM63744y, TimeUnit.NANOSECONDS);
                return null;
            }
            C19777c c19777c4 = C19777c.f58420n;
            Intrinsics.checkNotNull(c19777c4);
            c19777c4.f58422g = c19777c2.f58422g;
            c19777c2.f58422g = null;
            return c19777c2;
        }

        /* renamed from: d */
        public final boolean m63749d(C19777c c19777c) {
            ReentrantLock reentrantLockM63751f = C19777c.f58415i.m63751f();
            reentrantLockM63751f.lock();
            try {
                if (!c19777c.f58421f) {
                    return false;
                }
                c19777c.f58421f = false;
                for (C19777c c19777c2 = C19777c.f58420n; c19777c2 != null; c19777c2 = c19777c2.f58422g) {
                    if (c19777c2.f58422g == c19777c) {
                        c19777c2.f58422g = c19777c.f58422g;
                        c19777c.f58422g = null;
                        return false;
                    }
                }
                reentrantLockM63751f.unlock();
                return true;
            } finally {
                reentrantLockM63751f.unlock();
            }
        }

        /* renamed from: e */
        public final Condition m63750e() {
            return C19777c.f58417k;
        }

        /* renamed from: f */
        public final ReentrantLock m63751f() {
            return C19777c.f58416j;
        }

        /* renamed from: g */
        public final void m63752g(C19777c c19777c, long j11, boolean z11) {
            ReentrantLock reentrantLockM63751f = C19777c.f58415i.m63751f();
            reentrantLockM63751f.lock();
            try {
                if (c19777c.f58421f) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                c19777c.f58421f = true;
                if (C19777c.f58420n == null) {
                    C19777c.f58420n = new C19777c();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j11 != 0 && z11) {
                    c19777c.f58423h = Math.min(j11, c19777c.mo63977c() - jNanoTime) + jNanoTime;
                } else if (j11 != 0) {
                    c19777c.f58423h = j11 + jNanoTime;
                } else {
                    if (!z11) {
                        throw new AssertionError();
                    }
                    c19777c.f58423h = c19777c.mo63977c();
                }
                long jM63744y = c19777c.m63744y(jNanoTime);
                C19777c c19777c2 = C19777c.f58420n;
                Intrinsics.checkNotNull(c19777c2);
                while (c19777c2.f58422g != null) {
                    C19777c c19777c3 = c19777c2.f58422g;
                    Intrinsics.checkNotNull(c19777c3);
                    if (jM63744y < c19777c3.m63744y(jNanoTime)) {
                        break;
                    }
                    c19777c2 = c19777c2.f58422g;
                    Intrinsics.checkNotNull(c19777c2);
                }
                c19777c.f58422g = c19777c2.f58422g;
                c19777c2.f58422g = c19777c;
                if (c19777c2 == C19777c.f58420n) {
                    C19777c.f58415i.m63750e().signal();
                }
                Unit unit = Unit.INSTANCE;
                reentrantLockM63751f.unlock();
            } catch (Throwable th2) {
                reentrantLockM63751f.unlock();
                throw th2;
            }
        }

        public a() {
        }
    }

    /* renamed from: okio.c$b */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLockM63751f;
            C19777c c19777cM63748c;
            while (true) {
                try {
                    a aVar = C19777c.f58415i;
                    reentrantLockM63751f = aVar.m63751f();
                    reentrantLockM63751f.lock();
                    try {
                        c19777cM63748c = aVar.m63748c();
                    } finally {
                        reentrantLockM63751f.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (c19777cM63748c == C19777c.f58420n) {
                    C19777c.f58420n = null;
                    return;
                }
                Unit unit = Unit.INSTANCE;
                reentrantLockM63751f.unlock();
                if (c19777cM63748c != null) {
                    c19777cM63748c.mo61397B();
                }
            }
        }
    }

    /* renamed from: okio.c$c */
    public static final class c implements InterfaceC19790i0 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19790i0 f58425b;

        public c(InterfaceC19790i0 interfaceC19790i0) {
            this.f58425b = interfaceC19790i0;
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C19777c mo60811o() {
            return C19777c.this;
        }

        @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C19777c c19777c = C19777c.this;
            InterfaceC19790i0 interfaceC19790i0 = this.f58425b;
            c19777c.m63742v();
            try {
                interfaceC19790i0.close();
                Unit unit = Unit.INSTANCE;
                if (c19777c.m63743w()) {
                    throw c19777c.m63741p(null);
                }
            } catch (IOException e11) {
                if (!c19777c.m63743w()) {
                    throw e11;
                }
                throw c19777c.m63741p(e11);
            } finally {
                c19777c.m63743w();
            }
        }

        @Override // okio.InterfaceC19790i0, java.io.Flushable
        public void flush() throws IOException {
            C19777c c19777c = C19777c.this;
            InterfaceC19790i0 interfaceC19790i0 = this.f58425b;
            c19777c.m63742v();
            try {
                interfaceC19790i0.flush();
                Unit unit = Unit.INSTANCE;
                if (c19777c.m63743w()) {
                    throw c19777c.m63741p(null);
                }
            } catch (IOException e11) {
                if (!c19777c.m63743w()) {
                    throw e11;
                }
                throw c19777c.m63741p(e11);
            } finally {
                c19777c.m63743w();
            }
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            AbstractC19775b.m63719b(source.size(), 0L, j11);
            while (true) {
                long j12 = 0;
                if (j11 <= 0) {
                    return;
                }
                C19786g0 c19786g0 = source.f58437a;
                Intrinsics.checkNotNull(c19786g0);
                while (true) {
                    if (j12 >= 65536) {
                        break;
                    }
                    j12 += c19786g0.f58458c - c19786g0.f58457b;
                    if (j12 >= j11) {
                        j12 = j11;
                        break;
                    } else {
                        c19786g0 = c19786g0.f58461f;
                        Intrinsics.checkNotNull(c19786g0);
                    }
                }
                C19777c c19777c = C19777c.this;
                InterfaceC19790i0 interfaceC19790i0 = this.f58425b;
                c19777c.m63742v();
                try {
                    try {
                        interfaceC19790i0.mo16242l0(source, j12);
                        Unit unit = Unit.INSTANCE;
                        if (c19777c.m63743w()) {
                            throw c19777c.m63741p(null);
                        }
                        j11 -= j12;
                    } catch (IOException e11) {
                        if (!c19777c.m63743w()) {
                            throw e11;
                        }
                        throw c19777c.m63741p(e11);
                    }
                } catch (Throwable th2) {
                    c19777c.m63743w();
                    throw th2;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f58425b + ')';
        }
    }

    /* renamed from: okio.c$d */
    public static final class d implements InterfaceC19802k0 {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19802k0 f58427b;

        public d(InterfaceC19802k0 interfaceC19802k0) {
            this.f58427b = interfaceC19802k0;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            C19777c c19777c = C19777c.this;
            InterfaceC19802k0 interfaceC19802k0 = this.f58427b;
            c19777c.m63742v();
            try {
                long jMo16137Q1 = interfaceC19802k0.mo16137Q1(sink, j11);
                if (c19777c.m63743w()) {
                    throw c19777c.m63741p(null);
                }
                return jMo16137Q1;
            } catch (IOException e11) {
                if (c19777c.m63743w()) {
                    throw c19777c.m63741p(e11);
                }
                throw e11;
            } finally {
                c19777c.m63743w();
            }
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C19777c mo60810o() {
            return C19777c.this;
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C19777c c19777c = C19777c.this;
            InterfaceC19802k0 interfaceC19802k0 = this.f58427b;
            c19777c.m63742v();
            try {
                interfaceC19802k0.close();
                Unit unit = Unit.INSTANCE;
                if (c19777c.m63743w()) {
                    throw c19777c.m63741p(null);
                }
            } catch (IOException e11) {
                if (!c19777c.m63743w()) {
                    throw e11;
                }
                throw c19777c.m63741p(e11);
            } finally {
                c19777c.m63743w();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f58427b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f58416j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "lock.newCondition()");
        f58417k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f58418l = millis;
        f58419m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: A */
    public final InterfaceC19802k0 m63740A(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new d(source);
    }

    /* renamed from: B */
    public void mo61397B() {
    }

    /* renamed from: p */
    public final IOException m63741p(IOException iOException) {
        return mo61399x(iOException);
    }

    /* renamed from: v */
    public final void m63742v() {
        long jM63982h = m63982h();
        boolean zMo63979e = mo63979e();
        if (jM63982h != 0 || zMo63979e) {
            f58415i.m63752g(this, jM63982h, zMo63979e);
        }
    }

    /* renamed from: w */
    public final boolean m63743w() {
        return f58415i.m63749d(this);
    }

    /* renamed from: x */
    public IOException mo61399x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(MtopJSBridge.MtopJSParam.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: y */
    public final long m63744y(long j11) {
        return this.f58423h - j11;
    }

    /* renamed from: z */
    public final InterfaceC19790i0 m63745z(InterfaceC19790i0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new c(sink);
    }
}
