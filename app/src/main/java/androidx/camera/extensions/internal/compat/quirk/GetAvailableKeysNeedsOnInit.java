package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class GetAvailableKeysNeedsOnInit implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m4739d() {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }
}
