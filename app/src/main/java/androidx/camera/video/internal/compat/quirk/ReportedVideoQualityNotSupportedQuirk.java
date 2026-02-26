package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.AbstractC1324j;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ReportedVideoQualityNotSupportedQuirk implements VideoQualityQuirk, SurfaceProcessingQuirk {
    /* renamed from: d */
    public static boolean m5037d() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5038e() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m5039f() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER) && Arrays.asList("JNY-L21A", "JNY-L01A", "JNY-L21B", "JNY-L22A", "JNY-L02A", "JNY-L22B", "JNY-LX1").contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: g */
    public static boolean m5040g() {
        return "OPPO".equalsIgnoreCase(Build.BRAND) && "PHT110".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m5041h() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    public static boolean m5042i() {
        return m5037d() || m5038e() || m5041h() || m5039f() || m5040g();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* renamed from: b */
    public boolean mo5014b(InterfaceC1012b0 interfaceC1012b0, AbstractC1324j abstractC1324j) {
        return (m5037d() || m5038e()) ? abstractC1324j == AbstractC1324j.f4542d : m5041h() ? abstractC1324j == AbstractC1324j.f4540b || abstractC1324j == AbstractC1324j.f4541c : m5039f() ? interfaceC1012b0.mo3250e() == 0 && (abstractC1324j == AbstractC1324j.f4541c || abstractC1324j == AbstractC1324j.f4540b) : m5040g() && interfaceC1012b0.mo3250e() == 1 && abstractC1324j == AbstractC1324j.f4542d;
    }

    @Override // androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk
    /* renamed from: c */
    public boolean mo2927c() {
        return m5037d() || m5038e() || m5039f() || m5040g();
    }
}
