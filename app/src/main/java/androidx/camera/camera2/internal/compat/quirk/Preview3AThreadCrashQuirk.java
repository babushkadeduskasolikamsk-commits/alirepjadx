package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class Preview3AThreadCrashQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2954d() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
