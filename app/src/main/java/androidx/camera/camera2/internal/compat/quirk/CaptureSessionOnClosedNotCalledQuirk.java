package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class CaptureSessionOnClosedNotCalledQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2877d() {
        return Build.VERSION.SDK_INT < 23;
    }
}
