package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class StopCodecAfterSurfaceRemovalCrashMediaServerQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    private static boolean m5050d() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5051e() {
        return m5050d();
    }
}
