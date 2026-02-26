package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m5057d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT < 29;
    }
}
