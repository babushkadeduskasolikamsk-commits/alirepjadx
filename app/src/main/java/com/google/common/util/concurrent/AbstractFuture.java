package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractC1425a;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.AbstractC11270r;
import com.google.common.base.AbstractC11272t;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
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
import p315j$.util.Objects;
import sun.misc.Unsafe;
import w20.AbstractC22627a;
import w20.AbstractC22628b;

/* loaded from: classes5.dex */
public abstract class AbstractFuture extends AbstractC22627a implements InterfaceFutureC11769o {

    /* renamed from: d */
    public static final boolean f35696d;

    /* renamed from: e */
    public static final Logger f35697e;

    /* renamed from: f */
    public static final AbstractC11731b f35698f;

    /* renamed from: g */
    public static final Object f35699g;

    /* renamed from: a */
    public volatile Object f35700a;

    /* renamed from: b */
    public volatile C11733d f35701b;

    /* renamed from: c */
    public volatile C11740k f35702c;

    public static final class Failure {

        /* renamed from: b */
        public static final Failure f35703b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: a */
        public final Throwable f35704a;

        public Failure(Throwable th2) {
            this.f35704a = (Throwable) AbstractC11267o.m40615p(th2);
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$b */
    public static abstract class AbstractC11731b {
        public AbstractC11731b() {
        }

        /* renamed from: a */
        public abstract boolean mo41882a(AbstractFuture abstractFuture, C11733d c11733d, C11733d c11733d2);

        /* renamed from: b */
        public abstract boolean mo41883b(AbstractFuture abstractFuture, Object obj, Object obj2);

        /* renamed from: c */
        public abstract boolean mo41884c(AbstractFuture abstractFuture, C11740k c11740k, C11740k c11740k2);

        /* renamed from: d */
        public abstract void mo41885d(C11740k c11740k, C11740k c11740k2);

        /* renamed from: e */
        public abstract void mo41886e(C11740k c11740k, Thread thread);
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$c */
    public static final class C11732c {

        /* renamed from: c */
        public static final C11732c f35705c;

        /* renamed from: d */
        public static final C11732c f35706d;

        /* renamed from: a */
        public final boolean f35707a;

        /* renamed from: b */
        public final Throwable f35708b;

        static {
            if (AbstractFuture.f35696d) {
                f35706d = null;
                f35705c = null;
            } else {
                f35706d = new C11732c(false, null);
                f35705c = new C11732c(true, null);
            }
        }

        public C11732c(boolean z11, Throwable th2) {
            this.f35707a = z11;
            this.f35708b = th2;
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$e */
    public static final class C11734e extends AbstractC11731b {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater f35713a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater f35714b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater f35715c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater f35716d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater f35717e;

        public C11734e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f35713a = atomicReferenceFieldUpdater;
            this.f35714b = atomicReferenceFieldUpdater2;
            this.f35715c = atomicReferenceFieldUpdater3;
            this.f35716d = atomicReferenceFieldUpdater4;
            this.f35717e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: a */
        public boolean mo41882a(AbstractFuture abstractFuture, C11733d c11733d, C11733d c11733d2) {
            return AbstractC1425a.m5639a(this.f35716d, abstractFuture, c11733d, c11733d2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: b */
        public boolean mo41883b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC1425a.m5639a(this.f35717e, abstractFuture, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: c */
        public boolean mo41884c(AbstractFuture abstractFuture, C11740k c11740k, C11740k c11740k2) {
            return AbstractC1425a.m5639a(this.f35715c, abstractFuture, c11740k, c11740k2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: d */
        public void mo41885d(C11740k c11740k, C11740k c11740k2) {
            this.f35714b.lazySet(c11740k, c11740k2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: e */
        public void mo41886e(C11740k c11740k, Thread thread) {
            this.f35713a.lazySet(c11740k, thread);
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$f */
    public static final class RunnableC11735f implements Runnable {

        /* renamed from: a */
        public final AbstractFuture f35718a;

        /* renamed from: b */
        public final InterfaceFutureC11769o f35719b;

        public RunnableC11735f(AbstractFuture abstractFuture, InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f35718a = abstractFuture;
            this.f35719b = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f35718a.f35700a != this) {
                return;
            }
            if (AbstractFuture.f35698f.mo41883b(this.f35718a, this, AbstractFuture.m41863w(this.f35719b))) {
                AbstractFuture.m41861t(this.f35718a);
            }
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$g */
    public static final class C11736g extends AbstractC11731b {
        public C11736g() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: a */
        public boolean mo41882a(AbstractFuture abstractFuture, C11733d c11733d, C11733d c11733d2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f35701b != c11733d) {
                        return false;
                    }
                    abstractFuture.f35701b = c11733d2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: b */
        public boolean mo41883b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f35700a != obj) {
                        return false;
                    }
                    abstractFuture.f35700a = obj2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: c */
        public boolean mo41884c(AbstractFuture abstractFuture, C11740k c11740k, C11740k c11740k2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f35702c != c11740k) {
                        return false;
                    }
                    abstractFuture.f35702c = c11740k2;
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: d */
        public void mo41885d(C11740k c11740k, C11740k c11740k2) {
            c11740k.f35728b = c11740k2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: e */
        public void mo41886e(C11740k c11740k, Thread thread) {
            c11740k.f35727a = thread;
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$h */
    public interface InterfaceC11737h extends InterfaceFutureC11769o {
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$i */
    public static abstract class AbstractC11738i extends AbstractFuture implements InterfaceC11737h {
        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.InterfaceFutureC11769o
        /* renamed from: b */
        public final void mo5612b(Runnable runnable, Executor executor) {
            super.mo5612b(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z11) {
            return super.cancel(z11);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get(long j11, TimeUnit timeUnit) {
            return super.get(j11, timeUnit);
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$j */
    public static final class C11739j extends AbstractC11731b {

        /* renamed from: a */
        public static final Unsafe f35720a;

        /* renamed from: b */
        public static final long f35721b;

        /* renamed from: c */
        public static final long f35722c;

        /* renamed from: d */
        public static final long f35723d;

        /* renamed from: e */
        public static final long f35724e;

        /* renamed from: f */
        public static final long f35725f;

        /* renamed from: com.google.common.util.concurrent.AbstractFuture$j$a */
        public class a implements PrivilegedExceptionAction {
            @Override // java.security.PrivilegedExceptionAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(new a());
                }
                try {
                    f35722c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));
                    f35721b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("b"));
                    f35723d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));
                    f35724e = unsafe.objectFieldOffset(C11740k.class.getDeclaredField("a"));
                    f35725f = unsafe.objectFieldOffset(C11740k.class.getDeclaredField("b"));
                    f35720a = unsafe;
                } catch (Exception e11) {
                    AbstractC11272t.m40641e(e11);
                    throw new RuntimeException(e11);
                }
            } catch (PrivilegedActionException e12) {
                throw new RuntimeException("Could not initialize intrinsics", e12.getCause());
            }
        }

        public C11739j() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: a */
        public boolean mo41882a(AbstractFuture abstractFuture, C11733d c11733d, C11733d c11733d2) {
            return AbstractC11755a.m41904a(f35720a, abstractFuture, f35721b, c11733d, c11733d2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: b */
        public boolean mo41883b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return AbstractC11755a.m41904a(f35720a, abstractFuture, f35723d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: c */
        public boolean mo41884c(AbstractFuture abstractFuture, C11740k c11740k, C11740k c11740k2) {
            return AbstractC11755a.m41904a(f35720a, abstractFuture, f35722c, c11740k, c11740k2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: d */
        public void mo41885d(C11740k c11740k, C11740k c11740k2) {
            f35720a.putObject(c11740k, f35725f, c11740k2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AbstractC11731b
        /* renamed from: e */
        public void mo41886e(C11740k c11740k, Thread thread) {
            f35720a.putObject(c11740k, f35724e, thread);
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$k */
    public static final class C11740k {

        /* renamed from: c */
        public static final C11740k f35726c = new C11740k(false);

        /* renamed from: a */
        public volatile Thread f35727a;

        /* renamed from: b */
        public volatile C11740k f35728b;

        public C11740k(boolean z11) {
        }

        /* renamed from: a */
        public void m41888a(C11740k c11740k) {
            AbstractFuture.f35698f.mo41885d(this, c11740k);
        }

        /* renamed from: b */
        public void m41889b() {
            Thread thread = this.f35727a;
            if (thread != null) {
                this.f35727a = null;
                LockSupport.unpark(thread);
            }
        }

        public C11740k() {
            AbstractFuture.f35698f.mo41886e(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.common.util.concurrent.AbstractFuture$a] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    static {
        boolean z11;
        Throwable th2;
        AbstractC11731b c11734e;
        try {
            z11 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z11 = false;
        }
        f35696d = z11;
        f35697e = Logger.getLogger(AbstractFuture.class.getName());
        ?? r52 = 0;
        r52 = 0;
        try {
            c11734e = new C11739j();
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            try {
                c11734e = new C11734e(AtomicReferenceFieldUpdater.newUpdater(C11740k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C11740k.class, C11740k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C11740k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C11733d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            } catch (Throwable th4) {
                C11736g c11736g = new C11736g();
                r52 = th4;
                c11734e = c11736g;
            }
        }
        f35698f = c11734e;
        if (r52 != 0) {
            ?? r02 = f35697e;
            Level level = Level.SEVERE;
            r02.log(level, "UnsafeAtomicHelper is broken!", th2);
            r02.log(level, "SafeAtomicHelper is broken!", r52);
        }
        f35699g = new Object();
    }

    /* renamed from: r */
    public static CancellationException m41860r(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    /* renamed from: t */
    public static void m41861t(AbstractFuture abstractFuture) {
        C11733d c11733d = null;
        while (true) {
            abstractFuture.m41866B();
            abstractFuture.mo41875o();
            C11733d c11733dM41878s = abstractFuture.m41878s(c11733d);
            while (c11733dM41878s != null) {
                c11733d = c11733dM41878s.f35712c;
                Runnable runnable = c11733dM41878s.f35710a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC11735f) {
                    RunnableC11735f runnableC11735f = (RunnableC11735f) runnable2;
                    abstractFuture = runnableC11735f.f35718a;
                    if (abstractFuture.f35700a == runnableC11735f) {
                        if (f35698f.mo41883b(abstractFuture, runnableC11735f, m41863w(runnableC11735f.f35719b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c11733dM41878s.f35711b;
                    Objects.requireNonNull(executor);
                    m41862u(runnable2, executor);
                }
                c11733dM41878s = c11733d;
            }
            return;
        }
    }

    /* renamed from: u */
    public static void m41862u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            Logger logger = f35697e;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            logger.log(level, sb2.toString(), (Throwable) e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static Object m41863w(InterfaceFutureC11769o interfaceFutureC11769o) {
        Throwable thM72050a;
        if (interfaceFutureC11769o instanceof InterfaceC11737h) {
            Object c11732c = ((AbstractFuture) interfaceFutureC11769o).f35700a;
            if (c11732c instanceof C11732c) {
                C11732c c11732c2 = (C11732c) c11732c;
                if (c11732c2.f35707a) {
                    c11732c = c11732c2.f35708b != null ? new C11732c(false, c11732c2.f35708b) : C11732c.f35706d;
                }
            }
            Objects.requireNonNull(c11732c);
            return c11732c;
        }
        if ((interfaceFutureC11769o instanceof AbstractC22627a) && (thM72050a = AbstractC22628b.m72050a((AbstractC22627a) interfaceFutureC11769o)) != null) {
            return new Failure(thM72050a);
        }
        boolean zIsCancelled = interfaceFutureC11769o.isCancelled();
        if ((!f35696d) && zIsCancelled) {
            C11732c c11732c3 = C11732c.f35706d;
            Objects.requireNonNull(c11732c3);
            return c11732c3;
        }
        try {
            Object objM41864x = m41864x(interfaceFutureC11769o);
            if (!zIsCancelled) {
                return objM41864x == null ? f35699g : objM41864x;
            }
            String strValueOf = String.valueOf(interfaceFutureC11769o);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new C11732c(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new C11732c(false, e11);
            }
            String strValueOf2 = String.valueOf(interfaceFutureC11769o);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new Failure(new IllegalArgumentException(sb3.toString(), e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new Failure(e12.getCause());
            }
            String strValueOf3 = String.valueOf(interfaceFutureC11769o);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new C11732c(false, new IllegalArgumentException(sb4.toString(), e12));
        } catch (Throwable th2) {
            return new Failure(th2);
        }
    }

    /* renamed from: x */
    private static Object m41864x(Future future) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public String mo41865A() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    /* renamed from: B */
    public final void m41866B() {
        C11740k c11740k;
        do {
            c11740k = this.f35702c;
        } while (!f35698f.mo41884c(this, c11740k, C11740k.f35726c));
        while (c11740k != null) {
            c11740k.m41889b();
            c11740k = c11740k.f35728b;
        }
    }

    /* renamed from: C */
    public final void m41867C(C11740k c11740k) {
        c11740k.f35727a = null;
        while (true) {
            C11740k c11740k2 = this.f35702c;
            if (c11740k2 == C11740k.f35726c) {
                return;
            }
            C11740k c11740k3 = null;
            while (c11740k2 != null) {
                C11740k c11740k4 = c11740k2.f35728b;
                if (c11740k2.f35727a != null) {
                    c11740k3 = c11740k2;
                } else if (c11740k3 != null) {
                    c11740k3.f35728b = c11740k4;
                    if (c11740k3.f35727a == null) {
                        break;
                    }
                } else if (!f35698f.mo41884c(this, c11740k2, c11740k4)) {
                    break;
                }
                c11740k2 = c11740k4;
            }
            return;
        }
    }

    /* renamed from: D */
    public boolean mo41868D(Object obj) {
        if (obj == null) {
            obj = f35699g;
        }
        if (!f35698f.mo41883b(this, null, obj)) {
            return false;
        }
        m41861t(this);
        return true;
    }

    /* renamed from: E */
    public boolean mo41869E(Throwable th2) {
        if (!f35698f.mo41883b(this, null, new Failure((Throwable) AbstractC11267o.m40615p(th2)))) {
            return false;
        }
        m41861t(this);
        return true;
    }

    /* renamed from: F */
    public boolean m41870F(InterfaceFutureC11769o interfaceFutureC11769o) {
        Failure failure;
        AbstractC11267o.m40615p(interfaceFutureC11769o);
        Object obj = this.f35700a;
        if (obj == null) {
            if (interfaceFutureC11769o.isDone()) {
                if (!f35698f.mo41883b(this, null, m41863w(interfaceFutureC11769o))) {
                    return false;
                }
                m41861t(this);
                return true;
            }
            RunnableC11735f runnableC11735f = new RunnableC11735f(this, interfaceFutureC11769o);
            if (f35698f.mo41883b(this, null, runnableC11735f)) {
                try {
                    interfaceFutureC11769o.mo5612b(runnableC11735f, DirectExecutor.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        failure = new Failure(th2);
                    } catch (Throwable unused) {
                        failure = Failure.f35703b;
                    }
                    f35698f.mo41883b(this, runnableC11735f, failure);
                }
                return true;
            }
            obj = this.f35700a;
        }
        if (obj instanceof C11732c) {
            interfaceFutureC11769o.cancel(((C11732c) obj).f35707a);
        }
        return false;
    }

    /* renamed from: G */
    public final boolean m41871G() {
        Object obj = this.f35700a;
        return (obj instanceof C11732c) && ((C11732c) obj).f35707a;
    }

    @Override // w20.AbstractC22627a
    /* renamed from: a */
    public final Throwable mo41872a() {
        if (!(this instanceof InterfaceC11737h)) {
            return null;
        }
        Object obj = this.f35700a;
        if (obj instanceof Failure) {
            return ((Failure) obj).f35704a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        C11733d c11733d;
        AbstractC11267o.m40616q(runnable, "Runnable was null.");
        AbstractC11267o.m40616q(executor, "Executor was null.");
        if (!isDone() && (c11733d = this.f35701b) != C11733d.f35709d) {
            C11733d c11733d2 = new C11733d(runnable, executor);
            do {
                c11733d2.f35712c = c11733d;
                if (f35698f.mo41882a(this, c11733d, c11733d2)) {
                    return;
                } else {
                    c11733d = this.f35701b;
                }
            } while (c11733d != C11733d.f35709d);
        }
        m41862u(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        C11732c c11732c;
        Object obj = this.f35700a;
        if (!(obj == null) && !(obj instanceof RunnableC11735f)) {
            return false;
        }
        if (f35696d) {
            c11732c = new C11732c(z11, new CancellationException("Future.cancel() was called."));
        } else {
            c11732c = z11 ? C11732c.f35705c : C11732c.f35706d;
            Objects.requireNonNull(c11732c);
        }
        boolean z12 = false;
        AbstractFuture abstractFuture = this;
        while (true) {
            if (f35698f.mo41883b(abstractFuture, obj, c11732c)) {
                if (z11) {
                    abstractFuture.m41880y();
                }
                m41861t(abstractFuture);
                if (!(obj instanceof RunnableC11735f)) {
                    break;
                }
                InterfaceFutureC11769o interfaceFutureC11769o = ((RunnableC11735f) obj).f35719b;
                if (!(interfaceFutureC11769o instanceof InterfaceC11737h)) {
                    interfaceFutureC11769o.cancel(z11);
                    break;
                }
                abstractFuture = (AbstractFuture) interfaceFutureC11769o;
                obj = abstractFuture.f35700a;
                if (!(obj == null) && !(obj instanceof RunnableC11735f)) {
                    break;
                }
                z12 = true;
            } else {
                obj = abstractFuture.f35700a;
                if (!(obj instanceof RunnableC11735f)) {
                    return z12;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f35700a;
        if ((obj != null) && (!(obj instanceof RunnableC11735f))) {
            return m41879v(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C11740k c11740k = this.f35702c;
            if (c11740k != C11740k.f35726c) {
                C11740k c11740k2 = new C11740k();
                do {
                    c11740k2.m41888a(c11740k);
                    if (f35698f.mo41884c(this, c11740k, c11740k2)) {
                        do {
                            AbstractC11773s.m41929a(this, nanos);
                            if (Thread.interrupted()) {
                                m41867C(c11740k2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f35700a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC11735f))) {
                                return m41879v(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m41867C(c11740k2);
                    } else {
                        c11740k = this.f35702c;
                    }
                } while (c11740k != C11740k.f35726c);
            }
            Object obj3 = this.f35700a;
            Objects.requireNonNull(obj3);
            return m41879v(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f35700a;
            if ((obj4 != null) && (!(obj4 instanceof RunnableC11735f))) {
                return m41879v(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb2.append("Waited ");
        sb2.append(j11);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j12 = -nanos;
            long jConvert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(jConvert);
            boolean z11 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 21 + String.valueOf(lowerCase).length());
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z11) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z11) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(string3).length() + 5 + String.valueOf(string).length());
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f35700a instanceof C11732c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof RunnableC11735f)) & (this.f35700a != null);
    }

    /* renamed from: m */
    public final void m41873m(StringBuilder sb2) {
        try {
            Object objM41864x = m41864x(this);
            sb2.append("SUCCESS, result=[");
            m41876p(sb2, objM41864x);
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

    /* renamed from: n */
    public final void m41874n(StringBuilder sb2) {
        String string;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f35700a;
        if (obj instanceof RunnableC11735f) {
            sb2.append(", setFuture=[");
            m41877q(sb2, ((RunnableC11735f) obj).f35719b);
            sb2.append("]");
        } else {
            try {
                string = AbstractC11270r.m40633a(mo41865A());
            } catch (RuntimeException | StackOverflowError e11) {
                String strValueOf = String.valueOf(e11.getClass());
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                sb3.append("Exception thrown from implementation: ");
                sb3.append(strValueOf);
                string = sb3.toString();
            }
            if (string != null) {
                sb2.append(", info=[");
                sb2.append(string);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            m41873m(sb2);
        }
    }

    /* renamed from: o */
    public void mo41875o() {
    }

    /* renamed from: p */
    public final void m41876p(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* renamed from: q */
    public final void m41877q(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (RuntimeException e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e12) {
            e = e12;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    /* renamed from: s */
    public final C11733d m41878s(C11733d c11733d) {
        C11733d c11733d2;
        do {
            c11733d2 = this.f35701b;
        } while (!f35698f.mo41882a(this, c11733d2, C11733d.f35709d));
        C11733d c11733d3 = c11733d;
        C11733d c11733d4 = c11733d2;
        while (c11733d4 != null) {
            C11733d c11733d5 = c11733d4.f35712c;
            c11733d4.f35712c = c11733d3;
            c11733d3 = c11733d4;
            c11733d4 = c11733d5;
        }
        return c11733d3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m41873m(sb2);
        } else {
            m41874n(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: v */
    public final Object m41879v(Object obj) throws ExecutionException {
        if (obj instanceof C11732c) {
            throw m41860r("Task was cancelled.", ((C11732c) obj).f35708b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f35704a);
        }
        return obj == f35699g ? AbstractC11772r.m41928b() : obj;
    }

    /* renamed from: y */
    public void m41880y() {
    }

    /* renamed from: z */
    public final void m41881z(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m41871G());
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractFuture$d */
    public static final class C11733d {

        /* renamed from: d */
        public static final C11733d f35709d = new C11733d();

        /* renamed from: a */
        public final Runnable f35710a;

        /* renamed from: b */
        public final Executor f35711b;

        /* renamed from: c */
        public C11733d f35712c;

        public C11733d(Runnable runnable, Executor executor) {
            this.f35710a = runnable;
            this.f35711b = executor;
        }

        public C11733d() {
            this.f35710a = null;
            this.f35711b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f35700a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC11735f))) {
                return m41879v(obj2);
            }
            C11740k c11740k = this.f35702c;
            if (c11740k != C11740k.f35726c) {
                C11740k c11740k2 = new C11740k();
                do {
                    c11740k2.m41888a(c11740k);
                    if (f35698f.mo41884c(this, c11740k, c11740k2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f35700a;
                            } else {
                                m41867C(c11740k2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC11735f))));
                        return m41879v(obj);
                    }
                    c11740k = this.f35702c;
                } while (c11740k != C11740k.f35726c);
            }
            Object obj3 = this.f35700a;
            Objects.requireNonNull(obj3);
            return m41879v(obj3);
        }
        throw new InterruptedException();
    }
}
