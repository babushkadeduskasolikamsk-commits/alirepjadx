package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class MediaStoreVideoCannotWrite implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m5033d() {
        return "itel".equalsIgnoreCase(Build.BRAND) && "itel w6004".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5034e() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m5035f() {
        return m5034e() || m5033d();
    }
}
