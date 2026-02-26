package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.C0736f;
import androidx.camera.camera2.internal.compat.C0743i0;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.core.util.AbstractC1614i;
import java.util.List;
import p005a1.C0049i;

/* renamed from: androidx.camera.camera2.internal.compat.g0 */
/* loaded from: classes3.dex */
public class C0739g0 extends C0737f0 {
    public C0739g0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    /* renamed from: h */
    public static C0739g0 m2816h(CameraDevice cameraDevice, Handler handler) {
        return new C0739g0(cameraDevice, new C0743i0.a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.C0737f0, androidx.camera.camera2.internal.compat.C0743i0, androidx.camera.camera2.internal.compat.C0727a0.a
    /* renamed from: a */
    public void mo2785a(SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessException, CameraAccessExceptionCompat {
        C0743i0.m2818c(this.f2723a, sessionConfigurationCompat);
        C0736f.c cVar = new C0736f.c(sessionConfigurationCompat.m2847a(), sessionConfigurationCompat.m2851e());
        List listM2849c = sessionConfigurationCompat.m2849c();
        Handler handler = ((C0743i0.a) AbstractC1614i.m7168g((C0743i0.a) this.f2724b)).f2725a;
        C0049i c0049iM2848b = sessionConfigurationCompat.m2848b();
        try {
            if (c0049iM2848b != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) c0049iM2848b.m106a();
                AbstractC1614i.m7168g(inputConfiguration);
                this.f2723a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, SessionConfigurationCompat.m2845h(listM2849c), cVar, handler);
            } else if (sessionConfigurationCompat.m2850d() == 1) {
                this.f2723a.createConstrainedHighSpeedCaptureSession(C0743i0.m2820f(listM2849c), cVar, handler);
            } else {
                this.f2723a.createCaptureSessionByOutputConfigurations(SessionConfigurationCompat.m2845h(listM2849c), cVar, handler);
            }
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }
}
