package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class LowMemoryQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f3979a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    /* renamed from: d */
    public static boolean m4564d() {
        return f3979a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
