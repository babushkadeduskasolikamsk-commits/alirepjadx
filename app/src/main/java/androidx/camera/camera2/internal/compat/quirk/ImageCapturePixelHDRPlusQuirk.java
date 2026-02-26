package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class ImageCapturePixelHDRPlusQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2788a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    /* renamed from: d */
    public static boolean m2929d() {
        return f2788a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26;
    }
}
