package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.SurfaceConfig;
import com.adjust.sdk.Constants;
import com.p125uc.webview.export.extension.UCCore;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class ExtraCroppingQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Map f2776a;

    /* renamed from: androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk$a */
    public static /* synthetic */ class C0763a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2777a;

        static {
            int[] iArr = new int[SurfaceConfig.ConfigType.values().length];
            f2777a = iArr;
            try {
                iArr[SurfaceConfig.ConfigType.PRIV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2777a[SurfaceConfig.ConfigType.YUV.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2777a[SurfaceConfig.ConfigType.JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f2776a = map;
        map.put("SM-T580", null);
        map.put("SM-J710MN", new Range(21, 26));
        map.put("SM-A320FL", null);
        map.put("SM-G570M", null);
        map.put("SM-G610F", null);
        map.put("SM-G610M", new Range(21, 26));
    }

    /* renamed from: e */
    public static boolean m2896e() {
        if (!Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        Map map = f2776a;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (!map.containsKey(str.toUpperCase(locale))) {
            return false;
        }
        Range range = (Range) map.get(str.toUpperCase(locale));
        if (range == null) {
            return true;
        }
        return range.contains((Range) Integer.valueOf(Build.VERSION.SDK_INT));
    }

    /* renamed from: f */
    public static boolean m2897f() {
        return m2896e();
    }

    /* renamed from: d */
    public Size m2898d(SurfaceConfig.ConfigType configType) {
        if (!m2896e()) {
            return null;
        }
        int i11 = C0763a.f2777a[configType.ordinal()];
        if (i11 == 1) {
            return new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080);
        }
        if (i11 == 2) {
            return new Size(1280, 720);
        }
        if (i11 != 3) {
            return null;
        }
        return new Size(3264, 1836);
    }
}
