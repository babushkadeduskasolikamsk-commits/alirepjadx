package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import p029b1.AbstractC3235b;

/* loaded from: classes3.dex */
public class PreviewStretchWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk {
    /* renamed from: d */
    public static boolean m2958d() {
        return "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) && "HUAWEI ALE-L04".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m2959e() {
        return "OPPO".equalsIgnoreCase(Build.MANUFACTURER) && "A37F".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m2960f() {
        return "Samsung".equalsIgnoreCase(Build.MANUFACTURER) && "sm-j111f".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m2961g() {
        return "Samsung".equalsIgnoreCase(Build.MANUFACTURER) && "sm-j320f".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m2962h() {
        return "Samsung".equalsIgnoreCase(Build.MANUFACTURER) && "sm-j510fn".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: i */
    public static boolean m2963i() {
        return "Samsung".equalsIgnoreCase(Build.MANUFACTURER) && "sm-j700f".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: j */
    public static boolean m2964j() {
        return m2958d() || m2961g() || m2963i() || m2960f() || m2959e() || m2962h();
    }

    @Override // androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk
    /* renamed from: a */
    public /* synthetic */ boolean mo2865a() {
        return AbstractC3235b.m14895a(this);
    }
}
