package p544r5;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: r5.a */
/* loaded from: classes.dex */
public class C20663a extends ThreadPoolExecutor {
    public C20663a(int i11, int i12, long j11, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i11, i12, j11, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new a(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Callable callable) {
        return new a(callable);
    }

    /* renamed from: r5.a$a */
    /* loaded from: classes3.dex */
    public class a extends FutureTask implements Comparable {

        /* renamed from: a */
        public Object f60831a;

        public a(Callable callable) {
            super(callable);
            this.f60831a = callable;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            if (this == aVar) {
                return 0;
            }
            if (aVar == null) {
                return -1;
            }
            Object obj = this.f60831a;
            if (obj != null && aVar.f60831a != null && obj.getClass().equals(aVar.f60831a.getClass())) {
                Object obj2 = this.f60831a;
                if (obj2 instanceof Comparable) {
                    return ((Comparable) obj2).compareTo(aVar.f60831a);
                }
            }
            return 0;
        }

        public a(Runnable runnable, Object obj) {
            super(runnable, obj);
            this.f60831a = runnable;
        }
    }
}
