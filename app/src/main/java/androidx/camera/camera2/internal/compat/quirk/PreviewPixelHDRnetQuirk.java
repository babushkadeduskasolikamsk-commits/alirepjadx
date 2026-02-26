package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class PreviewPixelHDRnetQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2797a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    /* renamed from: d */
    public static boolean m2957d() {
        return "Google".equals(Build.MANUFACTURER) && f2797a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
