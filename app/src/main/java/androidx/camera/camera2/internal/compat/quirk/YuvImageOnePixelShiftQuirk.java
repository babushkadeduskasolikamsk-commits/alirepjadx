package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import com.adjust.sdk.Constants;

/* loaded from: classes3.dex */
public final class YuvImageOnePixelShiftQuirk implements OnePixelShiftQuirk {
    /* renamed from: d */
    public static boolean m2980d() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "MotoG3".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m2981e() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "SM-A920F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m2982f() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "SM-G532F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m2983g() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "SM-J415F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m2984h() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && "SM-J700F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    public static boolean m2985i() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && "Mi A1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: j */
    public static boolean m2986j(C0776z c0776z) {
        return m2980d() || m2982f() || m2984h() || m2981e() || m2983g() || m2985i();
    }
}
