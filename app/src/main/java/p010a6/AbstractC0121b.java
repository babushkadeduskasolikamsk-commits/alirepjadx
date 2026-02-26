package p010a6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: a6.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0121b {

    /* renamed from: a */
    public static final ExecutorService[] f233a = new ExecutorService[2];

    /* renamed from: b */
    public static AtomicInteger f234b = new AtomicInteger(0);

    /* renamed from: a6.b$a */
    public static class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("RepeaterThread:%d", Integer.valueOf(AbstractC0121b.f234b.getAndIncrement())));
        }
    }

    static {
        for (int i11 = 0; i11 < 2; i11++) {
            f233a[i11] = Executors.newSingleThreadExecutor(new a());
        }
    }

    /* renamed from: b */
    public static void m396b(int i11, Runnable runnable) {
        f233a[Math.abs(i11 % 2)].submit(runnable);
    }
}
