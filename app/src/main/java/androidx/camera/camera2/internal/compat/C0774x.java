package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.C0776z;

/* renamed from: androidx.camera.camera2.internal.compat.x */
/* loaded from: classes3.dex */
public class C0774x implements C0776z.a {

    /* renamed from: a */
    public final CameraCharacteristics f2823a;

    public C0774x(CameraCharacteristics cameraCharacteristics) {
        this.f2823a = cameraCharacteristics;
    }

    @Override // androidx.camera.camera2.internal.compat.C0776z.a
    /* renamed from: a */
    public Object mo3004a(CameraCharacteristics.Key key) {
        return this.f2823a.get(key);
    }
}
