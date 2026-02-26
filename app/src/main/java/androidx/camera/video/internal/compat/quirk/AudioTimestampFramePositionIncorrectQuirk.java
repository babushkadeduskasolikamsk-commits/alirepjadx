package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* loaded from: classes3.dex */
public class AudioTimestampFramePositionIncorrectQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f4360a = Arrays.asList("cph1920", "cph1923", "cph2015", "cph2083");

    /* renamed from: d */
    private static boolean m4989d() {
        return AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO.equalsIgnoreCase(Build.BRAND) && f4360a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    /* renamed from: e */
    public static boolean m4990e() {
        return "lge".equalsIgnoreCase(Build.BRAND) && "lg-m250".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m4991f() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m4992g() {
        return "realme".equalsIgnoreCase(Build.BRAND) && "rmx1941".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m4993h() {
        return "Xiaomi".equalsIgnoreCase(Build.BRAND) && "Redmi 6A".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    public static boolean m4994i() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: j */
    public static boolean m4995j() {
        return "vivo".equalsIgnoreCase(Build.BRAND) && "VIVO Y17".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: k */
    public static boolean m4996k() {
        return m4989d() || m4990e() || m4991f() || m4992g() || m4993h() || m4994i() || m4995j();
    }
}
