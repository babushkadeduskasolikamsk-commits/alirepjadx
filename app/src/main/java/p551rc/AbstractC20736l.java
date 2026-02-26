package p551rc;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* renamed from: rc.l */
/* loaded from: classes4.dex */
public abstract class AbstractC20736l {

    /* renamed from: a */
    public static Handler f61313a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public static volatile Handler f61314b = null;

    /* renamed from: rc.l$a */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                Object obj = message.obj;
                if (obj == null || !(obj instanceof Runnable)) {
                    return;
                }
                AbstractC20736l.m66403a((Runnable) obj);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m66403a(Runnable runnable) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(runnable);
    }

    /* renamed from: b */
    public static void m66404b(int i11, Runnable runnable, long j11) {
        try {
            if (f61314b == null) {
                m66407e();
            }
            Message messageObtain = Message.obtain(f61314b, i11);
            messageObtain.obj = runnable;
            f61314b.sendMessageDelayed(messageObtain, j11);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TaskExecutor", th2.getMessage(), th2);
        }
    }

    /* renamed from: c */
    public static void m66405c(Runnable runnable, long j11) {
        m66404b(0, runnable, j11);
    }

    /* renamed from: d */
    public static boolean m66406d(int i11) {
        try {
            if (f61314b == null) {
                m66407e();
            }
            return f61314b.hasMessages(i11);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TaskExecutor", th2.getMessage(), th2);
            return false;
        }
    }

    /* renamed from: e */
    public static synchronized void m66407e() {
        if (f61314b != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("TaskExecutor");
        handlerThread.start();
        f61314b = new a(handlerThread.getLooper());
    }

    /* renamed from: f */
    public static void m66408f(int i11) {
        try {
            if (f61314b == null) {
                m66407e();
            }
            f61314b.removeMessages(i11);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TaskExecutor", th2.getMessage(), th2);
        }
    }
}
