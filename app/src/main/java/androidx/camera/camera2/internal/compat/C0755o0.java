package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.o0 */
/* loaded from: classes3.dex */
public class C0755o0 extends C0765r0 {
    public C0755o0(Context context) {
        super(context, null);
    }

    /* renamed from: h */
    public static C0755o0 m2841h(Context context) {
        return new C0755o0(context);
    }

    /* renamed from: j */
    public static boolean m2842j(Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    @Override // androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: a */
    public void mo2834a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f2806a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: b */
    public CameraCharacteristics mo2835b(String str) throws CameraAccessExceptionCompat {
        try {
            return super.mo2835b(str);
        } catch (RuntimeException e11) {
            if (m2843i(e11)) {
                m2844k(e11);
            }
            throw e11;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: d */
    public void mo2837d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, CameraAccessExceptionCompat {
        try {
            this.f2806a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        } catch (IllegalArgumentException e12) {
        } catch (SecurityException e13) {
            throw e13;
        } catch (RuntimeException e14) {
            if (m2843i(e14)) {
                m2844k(e14);
            }
            throw e14;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: f */
    public void mo2839f(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f2806a.unregisterAvailabilityCallback(availabilityCallback);
    }

    /* renamed from: i */
    public final boolean m2843i(Throwable th2) {
        return Build.VERSION.SDK_INT == 28 && m2842j(th2);
    }

    /* renamed from: k */
    public final void m2844k(Throwable th2) throws CameraAccessExceptionCompat {
        throw new CameraAccessExceptionCompat(10001, th2);
    }
}
