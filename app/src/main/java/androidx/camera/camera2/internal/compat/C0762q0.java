package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* renamed from: androidx.camera.camera2.internal.compat.q0 */
/* loaded from: classes3.dex */
public class C0762q0 extends C0757p0 {
    public C0762q0(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.C0765r0, androidx.camera.camera2.internal.compat.C0751m0.b
    /* renamed from: c */
    public Set mo2836c() throws CameraAccessExceptionCompat {
        try {
            return this.f2806a.getConcurrentCameraIds();
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.toCameraAccessExceptionCompat(e11);
        }
    }
}
