package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public final class LargeJpegImageQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f3977a = new HashSet(Arrays.asList("SM-A520F", "SM-A520L", "SM-A520K", "SM-A520S", "SM-A520X", "SM-A520W", "SM-A525F", "SM-A525M", "SM-A705F", "SM-A705FN", "SM-A705GM", "SM-A705MN", "SM-A7050", "SM-A705W", "SM-A705YN", "SM-A705U", "SM-A715F", "SM-A715F/DS", "SM-A715F/DSM", "SM-A715F/DSN", "SM-A715W", "SM-A715X", "SM-A725F", "SM-A725M", "SM-M515F", "SM-M515F/DSN", "SM-G930T", "SM-G930V", "SM-S901B", "SM-S901B/DS", "SM-S906B"));

    /* renamed from: b */
    public static final Set f3978b = new HashSet(Arrays.asList("V2244A", "V2045", "V2046"));

    /* renamed from: d */
    public static boolean m4559d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND);
    }

    /* renamed from: e */
    private static boolean m4560e() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f3977a.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: f */
    public static boolean m4561f() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && f3978b.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: g */
    public static boolean m4562g() {
        return m4559d() || m4561f();
    }

    /* renamed from: h */
    public boolean m4563h(byte[] bArr) {
        return m4560e() || m4561f() || bArr.length > 10000000;
    }
}
