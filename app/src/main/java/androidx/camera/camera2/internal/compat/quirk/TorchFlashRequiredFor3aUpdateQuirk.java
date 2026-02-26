package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements InterfaceC1018c2 {

    /* renamed from: b */
    public static final List f2799b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* renamed from: a */
    public final C0776z f2800a;

    public TorchFlashRequiredFor3aUpdateQuirk(C0776z c0776z) {
        this.f2800a = c0776z;
    }

    /* renamed from: d */
    public static boolean m2973d(C0776z c0776z) {
        return m2974e() && m2976h(c0776z);
    }

    /* renamed from: e */
    private static boolean m2974e() {
        Iterator it = f2799b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m2975f(C0776z c0776z) {
        return Build.VERSION.SDK_INT >= 28 && C0899v.m3284N(c0776z, 5) == 5;
    }

    /* renamed from: h */
    public static boolean m2976h(C0776z c0776z) {
        return ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    /* renamed from: i */
    public static boolean m2977i(C0776z c0776z) {
        return m2973d(c0776z);
    }

    /* renamed from: g */
    public boolean m2978g() {
        return !m2975f(this.f2800a);
    }
}
