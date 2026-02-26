package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.C0776z;

/* renamed from: androidx.camera.camera2.internal.q5 */
/* loaded from: classes3.dex */
public abstract class AbstractC0874q5 {
    /* renamed from: a */
    public static boolean m3237a(C0776z c0776z, int i11) {
        int[] iArr = (int[]) c0776z.m3007a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
        }
        return false;
    }
}
