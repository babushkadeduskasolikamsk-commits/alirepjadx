package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class AfRegionFlipHorizontallyQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2870d(C0776z c0776z) {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
