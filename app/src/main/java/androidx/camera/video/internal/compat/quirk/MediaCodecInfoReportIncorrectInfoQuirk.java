package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class MediaCodecInfoReportIncorrectInfoQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f4365a = Arrays.asList("lg-k430", "redmi note 4", "m2003j15sc", "m2004j19c", "rmx3231", "v2117", "sm-a032f", "moto g(20)", "sm-a035m", "v2204", "23078pnd5g", "pht110", "23053rn02l", "rmx3710", "rmx3511", "v2207", "moto e20");

    /* renamed from: d */
    public static Set m5022d() {
        return m5023e() ? Collections.singleton(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080)) : Collections.EMPTY_SET;
    }

    /* renamed from: e */
    public static boolean m5023e() {
        return f4365a.contains(Build.MODEL.toLowerCase(Locale.US));
    }

    /* renamed from: f */
    private static boolean m5024f() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    private static boolean m5025g() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    private static boolean m5026h() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    private static boolean m5027i() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: j */
    public static boolean m5028j() {
        return "Redmi".equalsIgnoreCase(Build.BRAND) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: k */
    public static boolean m5029k() {
        return "LGE".equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: l */
    public static boolean m5030l() {
        return "infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: m */
    public static boolean m5031m() {
        return m5026h() || m5025g() || m5030l() || m5029k() || m5024f() || m5028j() || m5027i() || m5023e();
    }
}
