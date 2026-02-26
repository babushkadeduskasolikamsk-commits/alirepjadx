package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class ExtraSupportedOutputSizeQuirk implements InterfaceC1018c2 {
    /* renamed from: f */
    public static boolean m2899f() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: g */
    public static boolean m2900g() {
        return m2899f();
    }

    /* renamed from: d */
    public Size[] m2901d(int i11) {
        return (i11 == 34 && m2899f()) ? m2902e() : new Size[0];
    }

    /* renamed from: e */
    public final Size[] m2902e() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }
}
