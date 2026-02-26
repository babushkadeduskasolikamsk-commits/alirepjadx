package androidx.work.impl.utils.futures;

import androidx.concurrent.futures.AbstractC1425a;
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
public abstract class AbstractFuture implements InterfaceFutureC11769o {

    /* renamed from: d */
    public static final boolean f10825d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e */
    public static final Logger f10826e = Logger.getLogger(AbstractFuture.class.getName());

    /* renamed from: f */
    public static final AbstractC2979b f10827f;

    /* renamed from: g */
    public static final Object f10828g;

    /* renamed from: a */
    public volatile Object f10829a;

    /* renamed from: b */
    public volatile C2981d f10830b;

    /* renamed from: c */
    public volatile C2985h f10831c;

    public static final class Failure {

        /* renamed from: b */
        public static final Failure f10832b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.futures.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: a */
        public final Throwable f10833a;

        public Failure(Throwable th2) {
            this.f10833a = (Throwable) AbstractFuture.m13990e(th2);
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$b */
    public static abstract class AbstractC2979b {
        public AbstractC2979b() {
        }

        /* renamed from: a */
        public abstract boolean mo14006a(AbstractFuture abstractFuture, C2981d c2981d, C2981d c2981d2);

        /* renamed from: b */
        public abstract boolean mo14007b(AbstractFuture abstractFuture, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo14008c(AbstractFuture abstractFuture, C2985h c2985h, C2985h c2985h2);

        /* renamed from: d */
        public abstract void mo14009d(C2985h c2985h, C2985h c2985h2);

        /* renamed from: e */
        public abstract void mo14010e(C2985h c2985h, Thread thread);
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$c */
    public static final class C2980c {

        /* renamed from: c */
        public static final C2980c f10834c;

        /* renamed from: d */
        public static final C2980c f10835d;

        /* renamed from: a */
        public final boolean f10836a;

        /* renamed from: b */
        public final Throwable f10837b;

        static {
            if (AbstractFuture.f10825d) {
                f10835d = null;
                f10834c = null;
            } else {
                f10835d = new C2980c(false, null);
                f10834c = new C2980c(true, null);
            }
        }

        public C2980c(boolean z11, Throwable th2) {
            this.f10836a = z11;
            this.f10837b = th2;
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$d */
    public static final class C2981d {

        /* renamed from: d */
        public static final C2981d f10838d = new C2981d(null, null);

        /* renamed from: a */
        public final Runnable f10839a;

        /* renamed from: b */
        public final Executor f10840b;

        /* renamed from: c */
        public C2981d f10841c;

        public C2981d(Runnable runnable, Executor executor) {
            this.f10839a = runnable;
            this.f10840b = executor;
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$e */
    public static final class C2982e extends AbstractC2979b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater f10842a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater f10843b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater f10844c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater f10845d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater f10846e;

        public C2982e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f10842a = atomicReferenceFieldUpdater;
            this.f10843b = atomicReferenceFieldUpdater2;
            this.f10844c = atomicReferenceFieldUpdater3;
            this.f10845d = atomicReferenceFieldUpdater4;
            this.f10846e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: a */
        public boolean mo14006a(AbstractFuture abstractFuture, C2981d c2981d, C2981d c2981d2) {
            return AbstractC1425a.m5639a(this.f10845d, abstractFuture, c2981d, c2981d2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: b */
        public boolean mo14007b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC1425a.m5639a(this.f10846e, abstractFuture, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: c */
        public boolean mo14008c(AbstractFuture abstractFuture, C2985h c2985h, C2985h c2985h2) {
            return AbstractC1425a.m5639a(this.f10844c, abstractFuture, c2985h, c2985h2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: d */
        public void mo14009d(C2985h c2985h, C2985h c2985h2) {
            this.f10843b.lazySet(c2985h, c2985h2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: e */
        public void mo14010e(C2985h c2985h, Thread thread) {
            this.f10842a.lazySet(c2985h, thread);
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$f */
    public static final class RunnableC2983f implements Runnable {

        /* renamed from: a */
        public final AbstractFuture f10847a;

        /* renamed from: b */
        public final InterfaceFutureC11769o f10848b;

        public RunnableC2983f(AbstractFuture abstractFuture, InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f10847a = abstractFuture;
            this.f10848b = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10847a.f10829a != this) {
                return;
            }
            if (AbstractFuture.f10827f.mo14007b(this.f10847a, this, AbstractFuture.m13994j(this.f10848b))) {
                AbstractFuture.m13991g(this.f10847a);
            }
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$g */
    /* loaded from: classes3.dex */
    public static final class C2984g extends AbstractC2979b {
        public C2984g() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: a */
        public boolean mo14006a(AbstractFuture abstractFuture, C2981d c2981d, C2981d c2981d2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f10830b != c2981d) {
                        return false;
                    }
                    abstractFuture.f10830b = c2981d2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: b */
        public boolean mo14007b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f10829a != obj) {
                        return false;
                    }
                    abstractFuture.f10829a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: c */
        public boolean mo14008c(AbstractFuture abstractFuture, C2985h c2985h, C2985h c2985h2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f10831c != c2985h) {
                        return false;
                    }
                    abstractFuture.f10831c = c2985h2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: d */
        public void mo14009d(C2985h c2985h, C2985h c2985h2) {
            c2985h.f10851b = c2985h2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractFuture.AbstractC2979b
        /* renamed from: e */
        public void mo14010e(C2985h c2985h, Thread thread) {
            c2985h.f10850a = thread;
        }
    }

    /* renamed from: androidx.work.impl.utils.futures.AbstractFuture$h */
    public static final class C2985h {

        /* renamed from: c */
        public static final C2985h f10849c = new C2985h(false);

        /* renamed from: a */
        public volatile Thread f10850a;

        /* renamed from: b */
        public volatile C2985h f10851b;

        public C2985h(boolean z11) {
        }

        /* renamed from: a */
        public void m14011a(C2985h c2985h) {
            AbstractFuture.f10827f.mo14009d(this, c2985h);
        }

        /* renamed from: b */
        public void m14012b() {
            Thread thread = this.f10850a;
            if (thread != null) {
                this.f10850a = null;
                LockSupport.unpark(thread);
            }
        }

        public C2985h() {
            AbstractFuture.f10827f.mo14010e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC2979b c2984g;
        try {
            c2984g = new C2982e(AtomicReferenceFieldUpdater.newUpdater(C2985h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C2985h.class, C2985h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C2985h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C2981d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c2984g = new C2984g();
        }
        f10827f = c2984g;
        if (th != null) {
            f10826e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f10828g = new Object();
    }

    /* renamed from: a */
    private void m13988a(StringBuilder sb2) {
        try {
            Object objM13995k = m13995k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m13997s(objM13995k));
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

    /* renamed from: d */
    private static CancellationException m13989d(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* renamed from: e */
    public static Object m13990e(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: g */
    public static void m13991g(AbstractFuture abstractFuture) {
        C2981d c2981d = null;
        while (true) {
            abstractFuture.m13996n();
            abstractFuture.m13998c();
            C2981d c2981dM13999f = abstractFuture.m13999f(c2981d);
            while (c2981dM13999f != null) {
                c2981d = c2981dM13999f.f10841c;
                Runnable runnable = c2981dM13999f.f10839a;
                if (runnable instanceof RunnableC2983f) {
                    RunnableC2983f runnableC2983f = (RunnableC2983f) runnable;
                    abstractFuture = runnableC2983f.f10847a;
                    if (abstractFuture.f10829a == runnableC2983f) {
                        if (f10827f.mo14007b(abstractFuture, runnableC2983f, m13994j(runnableC2983f.f10848b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m13992h(runnable, c2981dM13999f.f10840b);
                }
                c2981dM13999f = c2981d;
            }
            return;
        }
    }

    /* renamed from: h */
    private static void m13992h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            f10826e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e11);
        }
    }

    /* renamed from: i */
    private Object m13993i(Object obj) throws ExecutionException {
        if (obj instanceof C2980c) {
            throw m13989d("Task was cancelled.", ((C2980c) obj).f10837b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f10833a);
        }
        if (obj == f10828g) {
            return null;
        }
        return obj;
    }

    /* renamed from: j */
    public static Object m13994j(InterfaceFutureC11769o interfaceFutureC11769o) {
        if (interfaceFutureC11769o instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) interfaceFutureC11769o).f10829a;
            if (!(obj instanceof C2980c)) {
                return obj;
            }
            C2980c c2980c = (C2980c) obj;
            return c2980c.f10836a ? c2980c.f10837b != null ? new C2980c(false, c2980c.f10837b) : C2980c.f10835d : obj;
        }
        boolean zIsCancelled = interfaceFutureC11769o.isCancelled();
        if ((!f10825d) && zIsCancelled) {
            return C2980c.f10835d;
        }
        try {
            Object objM13995k = m13995k(interfaceFutureC11769o);
            return objM13995k == null ? f10828g : objM13995k;
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new C2980c(false, e11);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC11769o, e11));
        } catch (ExecutionException e12) {
            return new Failure(e12.getCause());
        } catch (Throwable th2) {
            return new Failure(th2);
        }
    }

    /* renamed from: k */
    private static Object m13995k(Future future) {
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

    /* renamed from: n */
    private void m13996n() {
        C2985h c2985h;
        do {
            c2985h = this.f10831c;
        } while (!f10827f.mo14008c(this, c2985h, C2985h.f10849c));
        while (c2985h != null) {
            c2985h.m14012b();
            c2985h = c2985h.f10851b;
        }
    }

    /* renamed from: s */
    private String m13997s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public final void mo5612b(Runnable runnable, Executor executor) {
        m13990e(runnable);
        m13990e(executor);
        C2981d c2981d = this.f10830b;
        if (c2981d != C2981d.f10838d) {
            C2981d c2981d2 = new C2981d(runnable, executor);
            do {
                c2981d2.f10841c = c2981d;
                if (f10827f.mo14006a(this, c2981d, c2981d2)) {
                    return;
                } else {
                    c2981d = this.f10830b;
                }
            } while (c2981d != C2981d.f10838d);
        }
        m13992h(runnable, executor);
    }

    /* renamed from: c */
    public void m13998c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z11) {
        Object obj = this.f10829a;
        if (!(obj == null) && !(obj instanceof RunnableC2983f)) {
            return false;
        }
        C2980c c2980c = f10825d ? new C2980c(z11, new CancellationException("Future.cancel() was called.")) : z11 ? C2980c.f10834c : C2980c.f10835d;
        boolean z12 = false;
        AbstractFuture abstractFuture = this;
        while (true) {
            if (f10827f.mo14007b(abstractFuture, obj, c2980c)) {
                if (z11) {
                    abstractFuture.m14000l();
                }
                m13991g(abstractFuture);
                if (!(obj instanceof RunnableC2983f)) {
                    break;
                }
                InterfaceFutureC11769o interfaceFutureC11769o = ((RunnableC2983f) obj).f10848b;
                if (!(interfaceFutureC11769o instanceof AbstractFuture)) {
                    interfaceFutureC11769o.cancel(z11);
                    break;
                }
                abstractFuture = (AbstractFuture) interfaceFutureC11769o;
                obj = abstractFuture.f10829a;
                if (!(obj == null) && !(obj instanceof RunnableC2983f)) {
                    break;
                }
                z12 = true;
            } else {
                obj = abstractFuture.f10829a;
                if (!(obj instanceof RunnableC2983f)) {
                    return z12;
                }
            }
        }
        return true;
    }

    /* renamed from: f */
    public final C2981d m13999f(C2981d c2981d) {
        C2981d c2981d2;
        do {
            c2981d2 = this.f10830b;
        } while (!f10827f.mo14006a(this, c2981d2, C2981d.f10838d));
        C2981d c2981d3 = c2981d;
        C2981d c2981d4 = c2981d2;
        while (c2981d4 != null) {
            C2981d c2981d5 = c2981d4.f10841c;
            c2981d4.f10841c = c2981d3;
            c2981d3 = c2981d4;
            c2981d4 = c2981d5;
        }
        return c2981d3;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f10829a;
        if ((obj != null) && (!(obj instanceof RunnableC2983f))) {
            return m13993i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2985h c2985h = this.f10831c;
            if (c2985h != C2985h.f10849c) {
                C2985h c2985h2 = new C2985h();
                do {
                    c2985h2.m14011a(c2985h);
                    if (f10827f.mo14008c(this, c2985h, c2985h2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m14002o(c2985h2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f10829a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC2983f))) {
                                return m13993i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m14002o(c2985h2);
                    } else {
                        c2985h = this.f10831c;
                    }
                } while (c2985h != C2985h.f10849c);
            }
            return m13993i(this.f10829a);
        }
        while (nanos > 0) {
            Object obj3 = this.f10829a;
            if ((obj3 != null) && (!(obj3 instanceof RunnableC2983f))) {
                return m13993i(obj3);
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
        return this.f10829a instanceof C2980c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof RunnableC2983f)) & (this.f10829a != null);
    }

    /* renamed from: l */
    public void m14000l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public String m14001m() {
        Object obj = this.f10829a;
        if (obj instanceof RunnableC2983f) {
            return "setFuture=[" + m13997s(((RunnableC2983f) obj).f10848b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: o */
    public final void m14002o(C2985h c2985h) {
        c2985h.f10850a = null;
        while (true) {
            C2985h c2985h2 = this.f10831c;
            if (c2985h2 == C2985h.f10849c) {
                return;
            }
            C2985h c2985h3 = null;
            while (c2985h2 != null) {
                C2985h c2985h4 = c2985h2.f10851b;
                if (c2985h2.f10850a != null) {
                    c2985h3 = c2985h2;
                } else if (c2985h3 != null) {
                    c2985h3.f10851b = c2985h4;
                    if (c2985h3.f10850a == null) {
                        break;
                    }
                } else if (!f10827f.mo14008c(this, c2985h2, c2985h4)) {
                    break;
                }
                c2985h2 = c2985h4;
            }
            return;
        }
    }

    /* renamed from: p */
    public boolean mo14003p(Object obj) {
        if (obj == null) {
            obj = f10828g;
        }
        if (!f10827f.mo14007b(this, null, obj)) {
            return false;
        }
        m13991g(this);
        return true;
    }

    /* renamed from: q */
    public boolean mo14004q(Throwable th2) {
        if (!f10827f.mo14007b(this, null, new Failure((Throwable) m13990e(th2)))) {
            return false;
        }
        m13991g(this);
        return true;
    }

    /* renamed from: r */
    public boolean mo14005r(InterfaceFutureC11769o interfaceFutureC11769o) {
        Failure failure;
        m13990e(interfaceFutureC11769o);
        Object obj = this.f10829a;
        if (obj == null) {
            if (interfaceFutureC11769o.isDone()) {
                if (!f10827f.mo14007b(this, null, m13994j(interfaceFutureC11769o))) {
                    return false;
                }
                m13991g(this);
                return true;
            }
            RunnableC2983f runnableC2983f = new RunnableC2983f(this, interfaceFutureC11769o);
            if (f10827f.mo14007b(this, null, runnableC2983f)) {
                try {
                    interfaceFutureC11769o.mo5612b(runnableC2983f, DirectExecutor.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        failure = new Failure(th2);
                    } catch (Throwable unused) {
                        failure = Failure.f10832b;
                    }
                    f10827f.mo14007b(this, runnableC2983f, failure);
                }
                return true;
            }
            obj = this.f10829a;
        }
        if (obj instanceof C2980c) {
            interfaceFutureC11769o.cancel(((C2980c) obj).f10836a);
        }
        return false;
    }

    public String toString() {
        String strM14001m;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m13988a(sb2);
        } else {
            try {
                strM14001m = m14001m();
            } catch (RuntimeException e11) {
                strM14001m = "Exception thrown from implementation: " + e11.getClass();
            }
            if (strM14001m != null && !strM14001m.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strM14001m);
                sb2.append("]");
            } else if (isDone()) {
                m13988a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f10829a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC2983f))) {
                return m13993i(obj2);
            }
            C2985h c2985h = this.f10831c;
            if (c2985h != C2985h.f10849c) {
                C2985h c2985h2 = new C2985h();
                do {
                    c2985h2.m14011a(c2985h);
                    if (f10827f.mo14008c(this, c2985h, c2985h2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f10829a;
                            } else {
                                m14002o(c2985h2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC2983f))));
                        return m13993i(obj);
                    }
                    c2985h = this.f10831c;
                } while (c2985h != C2985h.f10849c);
            }
            return m13993i(this.f10829a);
        }
        throw new InterruptedException();
    }
}
