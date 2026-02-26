package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class SurfaceViewStretchedQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m5428d() {
        return "LENOVO".equalsIgnoreCase(Build.MANUFACTURER) && "Q706F".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: e */
    public static boolean m5429e() {
        return "OPPO".equalsIgnoreCase(Build.MANUFACTURER) && "OP4E75L1".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: f */
    public static boolean m5430f() {
        if (!"SAMSUNG".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        String str = Build.DEVICE;
        return "F2Q".equalsIgnoreCase(str) || "Q2Q".equalsIgnoreCase(str);
    }

    /* renamed from: g */
    public static boolean m5431g() {
        if (Build.VERSION.SDK_INT < 33) {
            return m5430f() || m5429e() || m5428d();
        }
        return false;
    }
}
