package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.video.AbstractC1324j;

/* loaded from: classes3.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    /* renamed from: d */
    private static boolean m5055d() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5056e() {
        return m5055d();
    }

    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    /* renamed from: b */
    public boolean mo5014b(InterfaceC1012b0 interfaceC1012b0, AbstractC1324j abstractC1324j) {
        return m5055d() && interfaceC1012b0.mo3250e() == 0 && abstractC1324j == AbstractC1324j.f4539a;
    }
}
