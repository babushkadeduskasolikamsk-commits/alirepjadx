package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f2782a = new HashSet();

    static {
        m2911d("sprd", "lemp");
        m2911d("sprd", "DM20C");
    }

    /* renamed from: d */
    public static void m2911d(String str, String str2) {
        Set set = f2782a;
        Locale locale = Locale.US;
        set.add(new Pair(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    /* renamed from: e */
    public static boolean m2912e() {
        Set set = f2782a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
