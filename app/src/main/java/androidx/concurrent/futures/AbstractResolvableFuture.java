package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class AbstractResolvableFuture implements InterfaceFutureC11769o {

    /* renamed from: d */
    public static final boolean f4844d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e */
    public static final Logger f4845e = Logger.getLogger(AbstractResolvableFuture.class.getName());

    /* renamed from: f */
    public static final AbstractC1415b f4846f;

    /* renamed from: g */
    public static final Object f4847g;

    /* renamed from: a */
    public volatile Object f4848a;

    /* renamed from: b */
    public volatile C1417d f4849b;

    /* renamed from: c */
    public volatile C1420g f4850c;

    /* loaded from: classes3.dex */
    public static final class Failure {

        /* renamed from: b */
        public static final Failure f4851b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.concurrent.futures.AbstractResolvableFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: a */
        public final Throwable f4852a;

        public Failure(Throwable th2) {
            this.f4852a = (Throwable) AbstractResolvableFuture.m5606i(th2);
        }
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$b */
    public static abstract class AbstractC1415b {
        public AbstractC1415b() {
        }

        /* renamed from: a */
        public abstract boolean mo5622a(AbstractResolvableFuture abstractResolvableFuture, C1417d c1417d, C1417d c1417d2);

        /* renamed from: b */
        public abstract boolean mo5623b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo5624c(AbstractResolvableFuture abstractResolvableFuture, C1420g c1420g, C1420g c1420g2);

        /* renamed from: d */
        public abstract void mo5625d(C1420g c1420g, C1420g c1420g2);

        /* renamed from: e */
        public abstract void mo5626e(C1420g c1420g, Thread thread);
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$c */
    public static final class C1416c {

        /* renamed from: c */
        public static final C1416c f4853c;

        /* renamed from: d */
        public static final C1416c f4854d;

        /* renamed from: a */
        public final boolean f4855a;

        /* renamed from: b */
        public final Throwable f4856b;

        static {
            if (AbstractResolvableFuture.f4844d) {
                f4854d = null;
                f4853c = null;
            } else {
                f4854d = new C1416c(false, null);
                f4853c = new C1416c(true, null);
            }
        }

        public C1416c(boolean z11, Throwable th2) {
            this.f4855a = z11;
            this.f4856b = th2;
        }
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$d */
    public static final class C1417d {

        /* renamed from: d */
        public static final C1417d f4857d = new C1417d(null, null);

        /* renamed from: a */
        public final Runnable f4858a;

        /* renamed from: b */
        public final Executor f4859b;

        /* renamed from: c */
        public C1417d f4860c;

        public C1417d(Runnable runnable, Executor executor) {
            this.f4858a = runnable;
            this.f4859b = executor;
        }
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$e */
    public static final class C1418e extends AbstractC1415b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater f4861a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater f4862b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater f4863c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater f4864d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater f4865e;

        public C1418e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f4861a = atomicReferenceFieldUpdater;
            this.f4862b = atomicReferenceFieldUpdater2;
            this.f4863c = atomicReferenceFieldUpdater3;
            this.f4864d = atomicReferenceFieldUpdater4;
            this.f4865e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: a */
        public boolean mo5622a(AbstractResolvableFuture abstractResolvableFuture, C1417d c1417d, C1417d c1417d2) {
            return AbstractC1425a.m5639a(this.f4864d, abstractResolvableFuture, c1417d, c1417d2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: b */
        public boolean mo5623b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            return AbstractC1425a.m5639a(this.f4865e, abstractResolvableFuture, obj, obj2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: c */
        public boolean mo5624c(AbstractResolvableFuture abstractResolvableFuture, C1420g c1420g, C1420g c1420g2) {
            return AbstractC1425a.m5639a(this.f4863c, abstractResolvableFuture, c1420g, c1420g2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: d */
        public void mo5625d(C1420g c1420g, C1420g c1420g2) {
            this.f4862b.lazySet(c1420g, c1420g2);
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: e */
        public void mo5626e(C1420g c1420g, Thread thread) {
            this.f4861a.lazySet(c1420g, thread);
        }
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$f */
    /* loaded from: classes3.dex */
    public static final class C1419f extends AbstractC1415b {
        public C1419f() {
            super();
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: a */
        public boolean mo5622a(AbstractResolvableFuture abstractResolvableFuture, C1417d c1417d, C1417d c1417d2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f4849b != c1417d) {
                        return false;
                    }
                    abstractResolvableFuture.f4849b = c1417d2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: b */
        public boolean mo5623b(AbstractResolvableFuture abstractResolvableFuture, Object obj, Object obj2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f4848a != obj) {
                        return false;
                    }
                    abstractResolvableFuture.f4848a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: c */
        public boolean mo5624c(AbstractResolvableFuture abstractResolvableFuture, C1420g c1420g, C1420g c1420g2) {
            synchronized (abstractResolvableFuture) {
                try {
                    if (abstractResolvableFuture.f4850c != c1420g) {
                        return false;
                    }
                    abstractResolvableFuture.f4850c = c1420g2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: d */
        public void mo5625d(C1420g c1420g, C1420g c1420g2) {
            c1420g.f4868b = c1420g2;
        }

        @Override // androidx.concurrent.futures.AbstractResolvableFuture.AbstractC1415b
        /* renamed from: e */
        public void mo5626e(C1420g c1420g, Thread thread) {
            c1420g.f4867a = thread;
        }
    }

    /* renamed from: androidx.concurrent.futures.AbstractResolvableFuture$g */
    public static final class C1420g {

        /* renamed from: c */
        public static final C1420g f4866c = new C1420g(false);

        /* renamed from: a */
        public volatile Thread f4867a;

        /* renamed from: b */
        public volatile C1420g f4868b;

        public C1420g(boolean z11) {
        }

        /* renamed from: a */
        public void m5627a(C1420g c1420g) {
            AbstractResolvableFuture.f4846f.mo5625d(this, c1420g);
        }

        /* renamed from: b */
        public void m5628b() {
            Thread thread = this.f4867a;
            if (thread != null) {
                this.f4867a = null;
                LockSupport.unpark(thread);
            }
        }

        public C1420g() {
            AbstractResolvableFuture.f4846f.mo5626e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC1415b c1419f;
        try {
            c1419f = new C1418e(AtomicReferenceFieldUpdater.newUpdater(C1420g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1420g.class, C1420g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, C1420g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, C1417d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c1419f = new C1419f();
        }
        f4846f = c1419f;
        if (th != null) {
            f4845e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f4847g = new Object();
    }

    /* renamed from: a */
    private void m5604a(StringBuilder sb2) {
        try {
            Object objM5610n = m5610n(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m5620u(objM5610n));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e12) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e12.getCause());
            sb2.append("]");
        }
    }

    /* renamed from: e */
    private static CancellationException m5605e(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* renamed from: i */
    public static Object m5606i(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: k */
    public static void m5607k(AbstractResolvableFuture abstractResolvableFuture) {
        abstractResolvableFuture.m5611q();
        abstractResolvableFuture.mo5613c();
        C1417d c1417dM5614j = abstractResolvableFuture.m5614j(null);
        while (c1417dM5614j != null) {
            C1417d c1417d = c1417dM5614j.f4860c;
            m5608l(c1417dM5614j.f4858a, c1417dM5614j.f4859b);
            c1417dM5614j = c1417d;
        }
    }

    /* renamed from: l */
    private static void m5608l(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            f4845e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e11);
        }
    }

    /* renamed from: m */
    private Object m5609m(Object obj) throws ExecutionException {
        if (obj instanceof C1416c) {
            throw m5605e("Task was cancelled.", ((C1416c) obj).f4856b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f4852a);
        }
        if (obj == f4847g) {
            return null;
        }
        return obj;
    }

    /* renamed from: n */
    public static Object m5610n(Future future) {
        Object obj;
        boolean z11 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: q */
    private void m5611q() {
        C1420g c1420g;
        do {
            c1420g = this.f4850c;
        } while (!f4846f.mo5624c(this, c1420g, C1420g.f4866c));
        while (c1420g != null) {
            c1420g.m5628b();
            c1420g = c1420g.f4868b;
        }
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public final void mo5612b(Runnable runnable, Executor executor) {
        m5606i(runnable);
        m5606i(executor);
        C1417d c1417d = this.f4849b;
        if (c1417d != C1417d.f4857d) {
            C1417d c1417d2 = new C1417d(runnable, executor);
            do {
                c1417d2.f4860c = c1417d;
                if (f4846f.mo5622a(this, c1417d, c1417d2)) {
                    return;
                } else {
                    c1417d = this.f4849b;
                }
            } while (c1417d != C1417d.f4857d);
        }
        m5608l(runnable, executor);
    }

    /* renamed from: c */
    public void mo5613c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z11) {
        Object obj = this.f4848a;
        if (obj == null) {
            if (f4846f.mo5623b(this, obj, f4844d ? new C1416c(z11, new CancellationException("Future.cancel() was called.")) : z11 ? C1416c.f4853c : C1416c.f4854d)) {
                if (z11) {
                    m5615o();
                }
                m5607k(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f4848a;
        if (obj != null) {
            return m5609m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1420g c1420g = this.f4850c;
            if (c1420g != C1420g.f4866c) {
                C1420g c1420g2 = new C1420g();
                do {
                    c1420g2.m5627a(c1420g);
                    if (f4846f.mo5624c(this, c1420g, c1420g2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m5617r(c1420g2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f4848a;
                            if (obj2 != null) {
                                return m5609m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m5617r(c1420g2);
                    } else {
                        c1420g = this.f4850c;
                    }
                } while (c1420g != C1420g.f4866c);
            }
            return m5609m(this.f4848a);
        }
        while (nanos > 0) {
            Object obj3 = this.f4848a;
            if (obj3 != null) {
                return m5609m(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j11 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j12 = -nanos;
            long jConvert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(jConvert);
            boolean z11 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z11) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z11) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f4848a instanceof C1416c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f4848a != null;
    }

    /* renamed from: j */
    public final C1417d m5614j(C1417d c1417d) {
        C1417d c1417d2;
        do {
            c1417d2 = this.f4849b;
        } while (!f4846f.mo5622a(this, c1417d2, C1417d.f4857d));
        C1417d c1417d3 = c1417d;
        C1417d c1417d4 = c1417d2;
        while (c1417d4 != null) {
            C1417d c1417d5 = c1417d4.f4860c;
            c1417d4.f4860c = c1417d3;
            c1417d3 = c1417d4;
            c1417d4 = c1417d5;
        }
        return c1417d3;
    }

    /* renamed from: o */
    public void m5615o() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public String mo5616p() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: r */
    public final void m5617r(C1420g c1420g) {
        c1420g.f4867a = null;
        while (true) {
            C1420g c1420g2 = this.f4850c;
            if (c1420g2 == C1420g.f4866c) {
                return;
            }
            C1420g c1420g3 = null;
            while (c1420g2 != null) {
                C1420g c1420g4 = c1420g2.f4868b;
                if (c1420g2.f4867a != null) {
                    c1420g3 = c1420g2;
                } else if (c1420g3 != null) {
                    c1420g3.f4868b = c1420g4;
                    if (c1420g3.f4867a == null) {
                        break;
                    }
                } else if (!f4846f.mo5624c(this, c1420g2, c1420g4)) {
                    break;
                }
                c1420g2 = c1420g4;
            }
            return;
        }
    }

    /* renamed from: s */
    public boolean mo5618s(Object obj) {
        if (obj == null) {
            obj = f4847g;
        }
        if (!f4846f.mo5623b(this, null, obj)) {
            return false;
        }
        m5607k(this);
        return true;
    }

    /* renamed from: t */
    public boolean mo5619t(Throwable th2) {
        if (!f4846f.mo5623b(this, null, new Failure((Throwable) m5606i(th2)))) {
            return false;
        }
        m5607k(this);
        return true;
    }

    public String toString() {
        String strMo5616p;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m5604a(sb2);
        } else {
            try {
                strMo5616p = mo5616p();
            } catch (RuntimeException e11) {
                strMo5616p = "Exception thrown from implementation: " + e11.getClass();
            }
            if (strMo5616p != null && !strMo5616p.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strMo5616p);
                sb2.append("]");
            } else if (isDone()) {
                m5604a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: u */
    public final String m5620u(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* renamed from: v */
    public final boolean m5621v() {
        Object obj = this.f4848a;
        return (obj instanceof C1416c) && ((C1416c) obj).f4855a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f4848a;
            if (obj2 != null) {
                return m5609m(obj2);
            }
            C1420g c1420g = this.f4850c;
            if (c1420g != C1420g.f4866c) {
                C1420g c1420g2 = new C1420g();
                do {
                    c1420g2.m5627a(c1420g);
                    if (f4846f.mo5624c(this, c1420g, c1420g2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f4848a;
                            } else {
                                m5617r(c1420g2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return m5609m(obj);
                    }
                    c1420g = this.f4850c;
                } while (c1420g != C1420g.f4866c);
            }
            return m5609m(this.f4848a);
        }
        throw new InterruptedException();
    }
}
