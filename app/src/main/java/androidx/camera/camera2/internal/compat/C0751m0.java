package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.core.impl.utils.AbstractC1112k;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.m0 */
/* loaded from: classes3.dex */
public final class C0751m0 {

    /* renamed from: a */
    public final b f2747a;

    /* renamed from: b */
    public final Map f2748b = new ArrayMap(4);

    /* renamed from: androidx.camera.camera2.internal.compat.m0$a */
    public static final class a extends CameraManager.AvailabilityCallback {

        /* renamed from: a */
        public final Executor f2749a;

        /* renamed from: b */
        public final CameraManager.AvailabilityCallback f2750b;

        /* renamed from: c */
        public final Object f2751c = new Object();

        /* renamed from: d */
        public boolean f2752d = false;

        public a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f2749a = executor;
            this.f2750b = availabilityCallback;
        }

        /* renamed from: d */
        public void m2833d() {
            synchronized (this.f2751c) {
                this.f2752d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f2751c) {
                try {
                    if (!this.f2752d) {
                        this.f2749a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.k0
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC0734e.m2793a(this.f2736a.f2750b);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f2751c) {
                try {
                    if (!this.f2752d) {
                        this.f2749a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.j0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f2730a.f2750b.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f2751c) {
                try {
                    if (!this.f2752d) {
                        this.f2749a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f2742a.f2750b.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: androidx.camera.camera2.internal.compat.m0$b */
    public interface b {
        /* renamed from: a */
        void mo2834a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        /* renamed from: b */
        CameraCharacteristics mo2835b(String str);

        /* renamed from: c */
        Set mo2836c();

        /* renamed from: d */
        void mo2837d(String str, Executor executor, CameraDevice.StateCallback stateCallback);

        /* renamed from: e */
        String[] mo2838e();

        /* renamed from: f */
        void mo2839f(CameraManager.AvailabilityCallback availabilityCallback);
    }

    public C0751m0(b bVar) {
        this.f2747a = bVar;
    }

    /* renamed from: a */
    public static C0751m0 m2822a(Context context) {
        return m2823b(context, AbstractC1112k.m4393a());
    }

    /* renamed from: b */
    public static C0751m0 m2823b(Context context, Handler handler) {
        return new C0751m0(AbstractC0753n0.m2840a(context, handler));
    }

    /* renamed from: c */
    public C0776z m2824c(String str) {
        C0776z c0776zM3006e;
        synchronized (this.f2748b) {
            c0776zM3006e = (C0776z) this.f2748b.get(str);
            if (c0776zM3006e == null) {
                try {
                    c0776zM3006e = C0776z.m3006e(this.f2747a.mo2835b(str), str);
                    this.f2748b.put(str, c0776zM3006e);
                } catch (AssertionError e11) {
                    throw new CameraAccessExceptionCompat(10002, e11.getMessage(), e11);
                }
            }
        }
        return c0776zM3006e;
    }

    /* renamed from: d */
    public String[] m2825d() {
        return this.f2747a.mo2838e();
    }

    /* renamed from: e */
    public Set m2826e() {
        return this.f2747a.mo2836c();
    }

    /* renamed from: f */
    public void m2827f(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f2747a.mo2837d(str, executor, stateCallback);
    }

    /* renamed from: g */
    public void m2828g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f2747a.mo2834a(executor, availabilityCallback);
    }

    /* renamed from: h */
    public void m2829h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f2747a.mo2839f(availabilityCallback);
    }
}
