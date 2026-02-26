package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2796a = Arrays.asList("NEXUS 4");

    /* renamed from: e */
    public static boolean m2952e() {
        return "GOOGLE".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT < 23 && f2796a.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: d */
    public int m2953d() {
        return 2;
    }
}
