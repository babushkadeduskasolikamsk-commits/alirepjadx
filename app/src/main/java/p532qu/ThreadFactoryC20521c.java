package p532qu;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: qu.c */
/* loaded from: classes.dex */
public final class ThreadFactoryC20521c implements ThreadFactory {

    /* renamed from: a */
    public final int f60310a;

    /* renamed from: b */
    public final AtomicInteger f60311b = new AtomicInteger();

    /* renamed from: c */
    public final String f60312c;

    /* renamed from: qu.c$a */
    public class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(ThreadFactoryC20521c.this.f60310a);
            super.run();
        }
    }

    public ThreadFactoryC20521c(String str, int i11) {
        this.f60312c = str;
        this.f60310a = i11;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new a(runnable, this.f60312c + '-' + this.f60311b.getAndIncrement());
    }
}
