package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class RepeatingStreamConstraintForVideoRecordingQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2965d() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m2966e() {
        return m2965d();
    }
}
