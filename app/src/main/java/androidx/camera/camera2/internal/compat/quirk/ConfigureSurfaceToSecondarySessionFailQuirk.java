package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class ConfigureSurfaceToSecondarySessionFailQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2880d(C0776z c0776z) {
        Integer num = (Integer) c0776z.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }
}
