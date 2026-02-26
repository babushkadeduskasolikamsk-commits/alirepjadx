package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.compat.p0 */
/* loaded from: classes3.dex */
public class C0757p0 extends C0755o0 {
    public C0757p0(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.C0755o0, androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: b */
    public CameraCharacteristics mo2835b(String str) throws CameraAccessExceptionCompat {
        try {
            return this.f2806a.getCameraCharacteristics(str);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.C0755o0, androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: d */
    public void mo2837d(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessException, CameraAccessExceptionCompat {
        try {
            this.f2806a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }
}
