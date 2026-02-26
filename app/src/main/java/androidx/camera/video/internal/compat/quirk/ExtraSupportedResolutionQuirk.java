package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import p351k1.AbstractC17632d;

/* loaded from: classes3.dex */
public class ExtraSupportedResolutionQuirk implements SurfaceProcessingQuirk {
    /* renamed from: d */
    private static boolean m5020d() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m5021e() {
        return m5020d();
    }

    @Override // androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk
    /* renamed from: c */
    public /* synthetic */ boolean mo2927c() {
        return AbstractC17632d.m57511a(this);
    }
}
