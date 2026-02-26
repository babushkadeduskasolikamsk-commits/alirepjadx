package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class CaptureOutputSurfaceOccupiedQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m4733d() {
        return Build.BRAND.equalsIgnoreCase("Xiaomi");
    }
}
