package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.core.impl.utils.o */
/* loaded from: classes3.dex */
public abstract class AbstractC1116o {
    /* renamed from: a */
    public static void m4401a() {
        AbstractC1614i.m7171j(m4403c(), "Not in application's main thread");
    }

    /* renamed from: b */
    public static Handler m4402b() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: c */
    public static boolean m4403c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: d */
    public static void m4404d(Runnable runnable) {
        if (m4403c()) {
            runnable.run();
        } else {
            AbstractC1614i.m7171j(m4402b().post(runnable), "Unable to post to main thread");
        }
    }
}
