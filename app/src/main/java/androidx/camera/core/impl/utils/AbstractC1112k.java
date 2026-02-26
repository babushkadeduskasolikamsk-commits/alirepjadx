package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.AbstractC1590h;

/* renamed from: androidx.camera.core.impl.utils.k */
/* loaded from: classes3.dex */
public abstract class AbstractC1112k {

    /* renamed from: a */
    public static volatile Handler f3926a;

    /* renamed from: a */
    public static Handler m4393a() {
        if (f3926a != null) {
            return f3926a;
        }
        synchronized (AbstractC1112k.class) {
            try {
                if (f3926a == null) {
                    f3926a = AbstractC1590h.m7078a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f3926a;
    }
}
