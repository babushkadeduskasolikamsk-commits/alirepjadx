package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.adjust.sdk.Constants;

/* loaded from: classes3.dex */
public class CaptureSessionShouldUseMrirQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m2878d() {
        return Constants.REFERRER_API_GOOGLE.equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT >= 35;
    }
}
