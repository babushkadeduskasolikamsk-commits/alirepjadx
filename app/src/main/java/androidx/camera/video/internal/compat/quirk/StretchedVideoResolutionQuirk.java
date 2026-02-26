package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class StretchedVideoResolutionQuirk implements InterfaceC1018c2 {
    /* renamed from: e */
    private static boolean m5052e() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m5053f() {
        return m5052e();
    }

    /* renamed from: d */
    public Size m5054d(int i11) {
        if (i11 == 4) {
            return new Size(640, 480);
        }
        if (i11 == 5) {
            return new Size(960, 720);
        }
        if (i11 != 6) {
            return null;
        }
        return new Size(1440, 1080);
    }
}
