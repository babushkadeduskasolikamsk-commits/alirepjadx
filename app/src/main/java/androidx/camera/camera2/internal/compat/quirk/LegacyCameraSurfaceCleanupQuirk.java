package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class LegacyCameraSurfaceCleanupQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2950d(C0776z c0776z) {
        Integer num = (Integer) c0776z.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* renamed from: e */
    public static boolean m2951e(C0776z c0776z) {
        int i11 = Build.VERSION.SDK_INT;
        return i11 > 23 && i11 < 29 && m2950d(c0776z);
    }
}
