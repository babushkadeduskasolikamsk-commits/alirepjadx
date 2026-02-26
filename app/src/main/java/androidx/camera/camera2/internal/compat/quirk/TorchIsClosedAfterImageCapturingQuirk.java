package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class TorchIsClosedAfterImageCapturingQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f2801a = Arrays.asList("mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi note 5", "redmi note 5 pro", "redmi 6 pro");

    /* renamed from: d */
    public static boolean m2979d() {
        return f2801a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
