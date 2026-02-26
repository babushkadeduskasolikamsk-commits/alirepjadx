package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.C1074q2;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.SurfaceConfig;
import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final C1074q2 f2778a = m2903d();

    /* renamed from: b */
    public static final C1074q2 f2779b = m2904e();

    /* renamed from: c */
    public static final Set f2780c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));

    /* renamed from: d */
    public static final Set f2781d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));

    /* renamed from: d */
    public static C1074q2 m2903d() {
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, SurfaceConfig.ConfigSize.VGA));
        c1074q2.m4238a(SurfaceConfig.m4028a(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, SurfaceConfig.ConfigSize.MAXIMUM));
        return c1074q2;
    }

    /* renamed from: e */
    public static C1074q2 m2904e() {
        C1074q2 c1074q2 = new C1074q2();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, SurfaceConfig.ConfigSize.PREVIEW));
        c1074q2.m4238a(SurfaceConfig.m4028a(configType, SurfaceConfig.ConfigSize.VGA));
        c1074q2.m4238a(SurfaceConfig.m4028a(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
        return c1074q2;
    }

    /* renamed from: h */
    public static boolean m2905h() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    /* renamed from: i */
    public static boolean m2906i() {
        return m2905h() || m2907j() || m2908k();
    }

    /* renamed from: j */
    public static boolean m2907j() {
        if (!Constants.REFERRER_API_GOOGLE.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f2780c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: k */
    public static boolean m2908k() {
        if (!Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = f2781d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public List m2909f(String str) {
        return m2905h() ? m2910g(str) : (m2907j() || m2908k()) ? Collections.singletonList(f2779b) : Collections.EMPTY_LIST;
    }

    /* renamed from: g */
    public final List m2910g(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f2778a);
        }
        return arrayList;
    }
}
