package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class CaptureFailedRetryQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Set f3975a = new HashSet(Collections.singletonList(Pair.create("SAMSUNG", "SM-G981U1")));

    /* renamed from: e */
    public static boolean m4546e() {
        String str = Build.BRAND;
        Locale locale = Locale.US;
        return f3975a.contains(Pair.create(str.toUpperCase(locale), Build.MODEL.toUpperCase(locale)));
    }

    /* renamed from: d */
    public int m4547d() {
        return 1;
    }
}
