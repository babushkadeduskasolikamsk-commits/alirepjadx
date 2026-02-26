package androidx.core.os;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.core.os.h */
/* loaded from: classes.dex */
public abstract class AbstractC1590h {

    /* renamed from: androidx.core.os.h$a */
    public static class a {
        /* renamed from: a */
        public static Handler m7080a(Looper looper) {
            return Handler.createAsync(looper);
        }

        /* renamed from: b */
        public static boolean m7081b(Handler handler, Runnable runnable, Object obj, long j11) {
            return handler.postDelayed(runnable, obj, j11);
        }
    }

    /* renamed from: a */
    public static Handler m7078a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7080a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: b */
    public static boolean m7079b(Handler handler, Runnable runnable, Object obj, long j11) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m7081b(handler, runnable, obj, j11);
        }
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.obj = obj;
        return handler.sendMessageDelayed(messageObtain, j11);
    }
}
