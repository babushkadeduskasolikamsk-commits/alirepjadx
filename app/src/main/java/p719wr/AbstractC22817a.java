package p719wr;

import android.os.Looper;
import android.os.Process;
import p164dr.C14075a;

/* renamed from: wr.a */
/* loaded from: classes.dex */
public abstract class AbstractC22817a {

    /* renamed from: a */
    public static boolean f67719a;

    /* renamed from: b */
    public static final Object f67720b = new Object();

    /* renamed from: wr.a$a */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-8);
            C14075a.m49735b();
        }
    }

    /* renamed from: a */
    public static void m72459a() {
        if (f67719a) {
            return;
        }
        synchronized (f67720b) {
            try {
                if (!f67719a) {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        Thread thread = new Thread(new a());
                        thread.setName("thread_wcm");
                        thread.setPriority(10);
                        thread.start();
                    } else {
                        C14075a.m49735b();
                    }
                    f67719a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
