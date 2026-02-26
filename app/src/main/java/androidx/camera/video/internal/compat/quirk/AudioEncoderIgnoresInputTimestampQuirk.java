package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1018c2;

/* loaded from: classes3.dex */
public class AudioEncoderIgnoresInputTimestampQuirk implements InterfaceC1018c2 {
    /* renamed from: d */
    public static boolean m4987d() {
        return "Sony".equalsIgnoreCase(Build.BRAND) && "G3125".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m4988e() {
        return m4987d();
    }
}
