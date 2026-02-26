package p254h1;

import androidx.camera.core.AbstractC0967c1;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: h1.o */
/* loaded from: classes3.dex */
public abstract class AbstractC15003o implements InterfaceFutureC11769o {

    /* renamed from: h1.o$a */
    public static class a extends AbstractC15003o {

        /* renamed from: a */
        public final Throwable f44326a;

        public a(Throwable th2) {
            this.f44326a = th2;
        }

        @Override // p254h1.AbstractC15003o, java.util.concurrent.Future
        public Object get() throws ExecutionException {
            throw new ExecutionException(this.f44326a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f44326a + "]]";
        }
    }

    /* renamed from: h1.o$b */
    public static final class b extends a implements ScheduledFuture {
        public b(Throwable th2) {
            super(th2);
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* renamed from: h1.o$c */
    public static final class c extends AbstractC15003o {

        /* renamed from: b */
        public static final AbstractC15003o f44327b = new c(null);

        /* renamed from: a */
        public final Object f44328a;

        public c(Object obj) {
            this.f44328a = obj;
        }

        @Override // p254h1.AbstractC15003o, java.util.concurrent.Future
        public Object get() {
            return this.f44328a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f44328a + "]]";
        }
    }

    /* renamed from: a */
    public static InterfaceFutureC11769o m52431a() {
        return c.f44327b;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        AbstractC1614i.m7168g(runnable);
        AbstractC1614i.m7168g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            AbstractC0967c1.m3809d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e11);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract Object get();

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        AbstractC1614i.m7168g(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
