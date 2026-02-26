package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.camera2.internal.compat.h0 */
/* loaded from: classes3.dex */
public class C0741h0 extends C0739g0 {
    public C0741h0(CameraDevice cameraDevice) {
        super((CameraDevice) AbstractC1614i.m7168g(cameraDevice), null);
    }

    @Override // androidx.camera.camera2.internal.compat.C0739g0, androidx.camera.camera2.internal.compat.C0737f0, androidx.camera.camera2.internal.compat.C0743i0, androidx.camera.camera2.internal.compat.C0727a0.a
    /* renamed from: a */
    public void mo2785a(SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessException, CameraAccessExceptionCompat {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) sessionConfigurationCompat.m2854j();
        AbstractC1614i.m7168g(sessionConfiguration);
        try {
            this.f2723a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }
}
