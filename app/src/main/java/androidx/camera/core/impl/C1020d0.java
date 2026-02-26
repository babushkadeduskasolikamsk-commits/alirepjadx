package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.CameraValidator;

/* renamed from: androidx.camera.core.impl.d0 */
/* loaded from: classes3.dex */
public final class C1020d0 implements RetryPolicy.ExecutionState {

    /* renamed from: a */
    public final int f3642a;

    /* renamed from: b */
    public final int f3643b;

    /* renamed from: c */
    public final long f3644c;

    /* renamed from: d */
    public final Throwable f3645d;

    public C1020d0(long j11, int i11, Throwable th2) {
        this.f3644c = SystemClock.elapsedRealtime() - j11;
        this.f3643b = i11;
        if (th2 instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f3642a = 2;
            this.f3645d = th2;
            return;
        }
        if (!(th2 instanceof InitializationException)) {
            this.f3642a = 0;
            this.f3645d = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.f3645d = th2;
        if (th2 instanceof CameraUnavailableException) {
            this.f3642a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.f3642a = 1;
        } else {
            this.f3642a = 0;
        }
    }

    @Override // androidx.camera.core.RetryPolicy.ExecutionState
    /* renamed from: a */
    public Throwable mo3674a() {
        return this.f3645d;
    }

    @Override // androidx.camera.core.RetryPolicy.ExecutionState
    /* renamed from: b */
    public long mo3675b() {
        return this.f3644c;
    }

    @Override // androidx.camera.core.RetryPolicy.ExecutionState
    public int getStatus() {
        return this.f3642a;
    }
}
