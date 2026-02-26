package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class ExcludedSupportedSizesQuirk implements InterfaceC1018c2 {
    /* renamed from: k */
    public static boolean m2882k() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: l */
    public static boolean m2883l() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: m */
    public static boolean m2884m() {
        return "OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: n */
    public static boolean m2885n() {
        return "REDMI".equalsIgnoreCase(Build.BRAND) && "joyeuse".equalsIgnoreCase(Build.DEVICE);
    }

    /* renamed from: o */
    public static boolean m2886o() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* renamed from: p */
    public static boolean m2887p() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    /* renamed from: q */
    public static boolean m2888q() {
        return m2883l() || m2884m() || m2882k() || m2887p() || m2886o() || m2885n();
    }

    /* renamed from: d */
    public List m2889d(String str, int i11) {
        if (m2883l()) {
            return m2891f(str, i11);
        }
        if (m2884m()) {
            return m2892g(str, i11);
        }
        if (m2882k()) {
            return m2890e(str, i11, null);
        }
        if (m2887p()) {
            return m2895j(str, i11, null);
        }
        if (m2886o()) {
            return m2894i(str, i11, null);
        }
        if (m2885n()) {
            return m2893h(str, i11);
        }
        AbstractC0967c1.m3817l("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
        return Collections.EMPTY_LIST;
    }

    /* renamed from: e */
    public final List m2890e(String str, int i11, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && (i11 == 34 || i11 == 35 || cls != null)) {
            arrayList.add(new Size(720, 720));
            arrayList.add(new Size(400, 400));
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List m2891f(String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i11 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, SecExceptionCode.SEC_ERROR_ORANGE));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final List m2892g(String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i11 == 256) {
            arrayList.add(new Size(4160, 3120));
            arrayList.add(new Size(4000, SecExceptionCode.SEC_ERROR_ORANGE));
        }
        return arrayList;
    }

    /* renamed from: h */
    public final List m2893h(String str, int i11) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0") && i11 == 256) {
            arrayList.add(new Size(9280, 6944));
        }
        return arrayList;
    }

    /* renamed from: i */
    public final List m2894i(String str, int i11, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i11 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
                return arrayList;
            }
            if (i11 == 35) {
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i11 == 34 || i11 == 35 || cls != null)) {
            arrayList.add(new Size(2576, 1932));
            arrayList.add(new Size(2560, 1440));
            arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, UCCore.SPEEDUP_DEXOPT_POLICY_ART));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
        }
        return arrayList;
    }

    /* renamed from: j */
    public final List m2895j(String str, int i11, Class cls) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("0")) {
            if (i11 == 34 || cls != null) {
                arrayList.add(new Size(4128, 3096));
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
                return arrayList;
            }
            if (i11 == 35) {
                arrayList.add(new Size(4128, 2322));
                arrayList.add(new Size(3088, 3088));
                arrayList.add(new Size(3264, 2448));
                arrayList.add(new Size(3264, 1836));
                arrayList.add(new Size(2048, 1536));
                arrayList.add(new Size(2048, 1152));
                arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
                return arrayList;
            }
        } else if (str.equals("1") && (i11 == 34 || i11 == 35 || cls != null)) {
            arrayList.add(new Size(3264, 2448));
            arrayList.add(new Size(3264, 1836));
            arrayList.add(new Size(2448, 2448));
            arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, UCCore.SPEEDUP_DEXOPT_POLICY_ART));
            arrayList.add(new Size(2048, 1536));
            arrayList.add(new Size(2048, 1152));
            arrayList.add(new Size(UCCore.SPEEDUP_DEXOPT_POLICY_ART, 1080));
        }
        return arrayList;
    }
}
