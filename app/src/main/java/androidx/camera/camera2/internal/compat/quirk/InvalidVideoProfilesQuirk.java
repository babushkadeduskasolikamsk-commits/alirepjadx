package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class InvalidVideoProfilesQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2791a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* renamed from: b */
    public static final List f2792b = Arrays.asList("cph2417", "cph2451");

    /* renamed from: c */
    public static final List f2793c = Arrays.asList("cph2437", "cph2525", "pht110");

    /* renamed from: d */
    public static boolean m2933d() {
        return Build.VERSION.SDK_INT == 33;
    }

    /* renamed from: e */
    public static boolean m2934e() {
        return m2935f() && m2933d();
    }

    /* renamed from: f */
    public static boolean m2935f() {
        return f2792b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* renamed from: g */
    public static boolean m2936g() {
        return m2937h() && m2933d();
    }

    /* renamed from: h */
    public static boolean m2937h() {
        return f2793c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* renamed from: i */
    public static boolean m2938i() {
        return m2945p() || m2943n();
    }

    /* renamed from: j */
    public static boolean m2939j() {
        return m2940k() && m2938i();
    }

    /* renamed from: k */
    public static boolean m2940k() {
        return f2791a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* renamed from: l */
    public static boolean m2941l() {
        return Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND) && m2945p();
    }

    /* renamed from: m */
    public static boolean m2942m() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return m2944o() || m2945p();
        }
        return false;
    }

    /* renamed from: n */
    public static boolean m2943n() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    /* renamed from: o */
    public static boolean m2944o() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    /* renamed from: p */
    public static boolean m2945p() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    /* renamed from: q */
    public static boolean m2946q() {
        return m2941l() || m2939j() || m2942m() || m2934e() || m2936g();
    }
}
