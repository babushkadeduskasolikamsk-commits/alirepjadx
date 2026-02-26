package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class SignalEosOutputBufferNotComeQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    private static boolean m5043d() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5044e() {
        return m5043d();
    }
}
