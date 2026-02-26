package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.camera.camera2.internal.p2 */
/* loaded from: classes3.dex */
public final class C0864p2 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a */
    public final AbstractC1059n f3058a;

    public C0864p2(AbstractC1059n abstractC1059n) {
        if (abstractC1059n == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f3058a = abstractC1059n;
    }

    /* renamed from: a */
    public final int m3234a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof C1082s2) && (num = (Integer) ((C1082s2) captureRequest.getTag()).m4269d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        C1082s2 c1082s2M4267b;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            AbstractC1614i.m7163b(tag instanceof C1082s2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            c1082s2M4267b = (C1082s2) tag;
        } else {
            c1082s2M4267b = C1082s2.m4267b();
        }
        this.f3058a.mo3351b(m3234a(captureRequest), new C0805h(c1082s2M4267b, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f3058a.mo3352c(m3234a(captureRequest), new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j11, long j12) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j11, j12);
        this.f3058a.mo4206d(m3234a(captureRequest));
    }
}
