package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* renamed from: androidx.camera.camera2.internal.o2 */
/* loaded from: classes3.dex */
public abstract class AbstractC0857o2 {
    /* renamed from: a */
    public static CameraUnavailableException m3227a(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int reason = cameraAccessExceptionCompat.getReason();
        int i11 = 1;
        if (reason != 1) {
            i11 = 2;
            if (reason != 2) {
                i11 = 3;
                if (reason != 3) {
                    i11 = 4;
                    if (reason != 4) {
                        i11 = 5;
                        if (reason != 5) {
                            i11 = reason != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i11, cameraAccessExceptionCompat);
    }
}
