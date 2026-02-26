package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.core.impl.AbstractC1059n;

/* renamed from: androidx.camera.camera2.internal.q2 */
/* loaded from: classes3.dex */
public final class C0871q2 extends AbstractC1059n {

    /* renamed from: a */
    public final CameraCaptureSession.CaptureCallback f3065a;

    public C0871q2(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f3065a = captureCallback;
    }

    /* renamed from: e */
    public static C0871q2 m3235e(CameraCaptureSession.CaptureCallback captureCallback) {
        return new C0871q2(captureCallback);
    }

    /* renamed from: f */
    public CameraCaptureSession.CaptureCallback m3236f() {
        return this.f3065a;
    }
}
