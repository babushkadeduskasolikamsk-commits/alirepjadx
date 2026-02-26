package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.a0 */
/* loaded from: classes3.dex */
public final class C0727a0 {

    /* renamed from: a */
    public final a f2693a;

    /* renamed from: androidx.camera.camera2.internal.compat.a0$a */
    public interface a {
        /* renamed from: a */
        void mo2785a(SessionConfigurationCompat sessionConfigurationCompat);
    }

    /* renamed from: androidx.camera.camera2.internal.compat.a0$b */
    public static final class b extends CameraDevice.StateCallback {

        /* renamed from: a */
        public final CameraDevice.StateCallback f2694a;

        /* renamed from: b */
        public final Executor f2695b;

        public b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f2695b = executor;
            this.f2694a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f2695b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2696a.f2694a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f2695b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2701a.f2694a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i11) {
            this.f2695b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2698a.f2694a.onError(cameraDevice, i11);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f2695b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2703a.f2694a.onOpened(cameraDevice);
                }
            });
        }
    }

    public C0727a0(CameraDevice cameraDevice, Handler handler) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            this.f2693a = new C0741h0(cameraDevice);
            return;
        }
        if (i11 >= 24) {
            this.f2693a = C0739g0.m2816h(cameraDevice, handler);
        } else if (i11 >= 23) {
            this.f2693a = C0737f0.m2815g(cameraDevice, handler);
        } else {
            this.f2693a = C0743i0.m2819d(cameraDevice, handler);
        }
    }

    /* renamed from: b */
    public static C0727a0 m2783b(CameraDevice cameraDevice, Handler handler) {
        return new C0727a0(cameraDevice, handler);
    }

    /* renamed from: a */
    public void m2784a(SessionConfigurationCompat sessionConfigurationCompat) {
        this.f2693a.mo2785a(sessionConfigurationCompat);
    }
}
