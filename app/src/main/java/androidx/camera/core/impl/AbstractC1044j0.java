package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.impl.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1044j0 {
    /* renamed from: a */
    public static AbstractC1044j0 m4140a(Executor executor, Handler handler) {
        return new C1015c(executor, handler);
    }

    /* renamed from: b */
    public abstract Executor mo4052b();

    /* renamed from: c */
    public abstract Handler mo4053c();
}
