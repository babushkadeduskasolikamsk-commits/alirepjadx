package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.adjust.sdk.Constants;

/* loaded from: classes3.dex */
public class ExtensionDisabledQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m4735d() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    /* renamed from: e */
    public static boolean m4736e() {
        return Constants.REFERRER_API_GOOGLE.equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: f */
    public static boolean m4737f() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    /* renamed from: g */
    public static boolean m4738g() {
        return m4736e() || m4735d() || m4737f();
    }
}
