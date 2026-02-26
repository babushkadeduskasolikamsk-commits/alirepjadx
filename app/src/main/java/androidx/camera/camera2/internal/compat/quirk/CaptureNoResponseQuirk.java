package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class CaptureNoResponseQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2876d(C0776z c0776z) {
        String str = Build.HARDWARE;
        return ("samsungexynos7420".equalsIgnoreCase(str) || "universal7420".equalsIgnoreCase(str)) && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
