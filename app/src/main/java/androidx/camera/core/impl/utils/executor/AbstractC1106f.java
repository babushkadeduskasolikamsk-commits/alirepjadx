package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: androidx.camera.core.impl.utils.executor.f */
/* loaded from: classes3.dex */
public abstract class AbstractC1106f {

    /* renamed from: a */
    public static volatile ScheduledExecutorService f3895a;

    /* renamed from: a */
    public static ScheduledExecutorService m4343a() {
        if (f3895a != null) {
            return f3895a;
        }
        synchronized (AbstractC1106f.class) {
            try {
                if (f3895a == null) {
                    f3895a = new ScheduledExecutorServiceC1103c(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f3895a;
    }
}
