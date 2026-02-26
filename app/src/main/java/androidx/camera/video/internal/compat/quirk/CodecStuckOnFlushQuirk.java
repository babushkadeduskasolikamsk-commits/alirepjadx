package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class CodecStuckOnFlushQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m5001d() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: f */
    public static boolean m5002f() {
        return m5001d();
    }

    /* renamed from: e */
    public boolean m5003e(String str) {
        return "video/mp4v-es".equals(str);
    }
}
