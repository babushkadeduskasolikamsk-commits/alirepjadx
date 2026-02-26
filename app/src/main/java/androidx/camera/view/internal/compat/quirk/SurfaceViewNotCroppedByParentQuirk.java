package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class SurfaceViewNotCroppedByParentQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m5427d() {
        return "XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL);
    }
}
