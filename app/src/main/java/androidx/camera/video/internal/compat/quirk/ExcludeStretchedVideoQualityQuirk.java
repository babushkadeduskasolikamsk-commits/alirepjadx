package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.video.AbstractC1324j;

/* loaded from: classes3.dex */
public class ExcludeStretchedVideoQualityQuirk implements VideoQualityQuirk {
    /* renamed from: d */
    public static boolean m5006d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J260F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5007e() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    private static boolean m5008f() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J530F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m5009g() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "sm-j600g".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    private static boolean m5010h() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    /* renamed from: i */
    public static boolean m5011i() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J701F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: j */
    private static boolean m5012j() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    /* renamed from: k */
    public static boolean m5013k() {
        return m5006d() || m5007e() || m5008f() || m5009g() || m5011i() || m5012j() || m5010h();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* renamed from: b */
    public boolean mo5014b(InterfaceC1012b0 interfaceC1012b0, AbstractC1324j abstractC1324j) {
        return m5007e() ? abstractC1324j == AbstractC1324j.f4541c || abstractC1324j == AbstractC1324j.f4542d : (m5006d() || m5008f() || m5009g() || m5011i() || m5012j() || m5010h()) && abstractC1324j == AbstractC1324j.f4541c;
    }
}
