package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public final class ImageCaptureRotationOptionQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m4548d() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Cuttlefish") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu");
    }

    /* renamed from: e */
    public static boolean m4549e() {
        return m4548d() && Build.VERSION.SDK_INT == 21;
    }

    /* renamed from: f */
    public static boolean m4550f() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m4551g() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    public static boolean m4552i() {
        return m4551g() || m4550f() || m4549e();
    }

    /* renamed from: h */
    public boolean m4553h(Config.AbstractC0993a abstractC0993a) {
        return abstractC0993a != C1052l0.f3748i;
    }
}
