package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ZslDisablerQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2802a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1");

    /* renamed from: b */
    public static final List f2803b = Arrays.asList("MI 8");

    /* renamed from: d */
    public static boolean m2987d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private static boolean m2988e() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && m2987d(f2802a);
    }

    /* renamed from: f */
    public static boolean m2989f() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && m2987d(f2803b);
    }

    /* renamed from: g */
    public static boolean m2990g() {
        return m2988e() || m2989f();
    }
}
