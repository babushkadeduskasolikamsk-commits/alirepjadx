package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;

/* renamed from: androidx.camera.camera2.internal.y4 */
/* loaded from: classes3.dex */
public abstract class AbstractC0922y4 {
    /* renamed from: a */
    public static boolean m3433a(C0776z c0776z) {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) c0776z.m3007a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
            for (int i11 : iArr) {
                if (i11 == 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
