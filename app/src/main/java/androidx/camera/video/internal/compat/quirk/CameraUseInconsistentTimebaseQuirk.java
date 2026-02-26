package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class CameraUseInconsistentTimebaseQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f4361a = new HashSet(Arrays.asList("samsungexynos7570", "samsungexynos7870", "qcom"));

    /* renamed from: b */
    public static final Set f4362b = new HashSet(Arrays.asList("sm4350", "sm6375", "sm7325"));

    /* renamed from: c */
    public static final Set f4363c = new HashSet(Arrays.asList("m2007j20cg", "m2007j20ct"));

    /* renamed from: d */
    private static boolean m4997d() {
        return f4363c.contains(Build.MODEL.toLowerCase());
    }

    /* renamed from: e */
    public static boolean m4998e() {
        return "SAMSUNG".equalsIgnoreCase(Build.BRAND) && f4361a.contains(Build.HARDWARE.toLowerCase());
    }

    /* renamed from: f */
    public static boolean m4999f() {
        return m5000g() || m4998e() || m4997d();
    }

    /* renamed from: g */
    public static boolean m5000g() {
        return Build.VERSION.SDK_INT >= 31 && f4362b.contains(Build.SOC_MODEL.toLowerCase());
    }
}
