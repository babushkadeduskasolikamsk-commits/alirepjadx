package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;

/* renamed from: androidx.camera.camera2.internal.compat.d */
/* loaded from: classes3.dex */
public abstract class AbstractC0732d {
    /* renamed from: a */
    public static void m2792a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }
}
