package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.u */
/* loaded from: classes3.dex */
public class C0770u extends C0772v {
    public C0770u(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // androidx.camera.camera2.internal.compat.C0772v, androidx.camera.camera2.internal.compat.C0736f.a
    /* renamed from: b */
    public int mo2799b(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f2820a.captureBurstRequests(list, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.C0772v, androidx.camera.camera2.internal.compat.C0736f.a
    /* renamed from: c */
    public int mo2800c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f2820a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
