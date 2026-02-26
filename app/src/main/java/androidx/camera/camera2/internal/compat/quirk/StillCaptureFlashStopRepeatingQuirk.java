package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Locale;

/* loaded from: classes3.dex */
public class StillCaptureFlashStopRepeatingQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2969d() {
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return "SAMSUNG".equals(str.toUpperCase(locale)) && Build.MODEL.toUpperCase(locale).startsWith("SM-A716");
    }
}
