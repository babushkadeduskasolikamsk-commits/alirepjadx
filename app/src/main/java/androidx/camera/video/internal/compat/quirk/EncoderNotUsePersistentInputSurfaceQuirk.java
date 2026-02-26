package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final List f4364a = Arrays.asList("SM-N9208", "SM-G920V");

    /* renamed from: d */
    public static boolean m5005d() {
        return Build.VERSION.SDK_INT <= 22 || f4364a.contains(Build.MODEL.toUpperCase());
    }
}
