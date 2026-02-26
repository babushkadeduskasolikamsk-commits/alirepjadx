package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.impl.c */
/* loaded from: classes3.dex */
public final class C1015c extends AbstractC1044j0 {

    /* renamed from: a */
    public final Executor f3636a;

    /* renamed from: b */
    public final Handler f3637b;

    public C1015c(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f3636a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f3637b = handler;
    }

    @Override // androidx.camera.core.impl.AbstractC1044j0
    /* renamed from: b */
    public Executor mo4052b() {
        return this.f3636a;
    }

    @Override // androidx.camera.core.impl.AbstractC1044j0
    /* renamed from: c */
    public Handler mo4053c() {
        return this.f3637b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1044j0) {
            AbstractC1044j0 abstractC1044j0 = (AbstractC1044j0) obj;
            if (this.f3636a.equals(abstractC1044j0.mo4052b()) && this.f3637b.equals(abstractC1044j0.mo4053c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3636a.hashCode() ^ 1000003) * 1000003) ^ this.f3637b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f3636a + ", schedulerHandler=" + this.f3637b + "}";
    }
}
