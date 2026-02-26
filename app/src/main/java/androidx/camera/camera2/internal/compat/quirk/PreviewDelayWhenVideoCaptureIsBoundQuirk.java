package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import p029b1.AbstractC3235b;
import p351k1.AbstractC17632d;

/* loaded from: classes3.dex */
public class PreviewDelayWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk, SurfaceProcessingQuirk {
    /* renamed from: d */
    public static boolean m2955d() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER);
    }

    @Override // androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk
    /* renamed from: a */
    public /* synthetic */ boolean mo2865a() {
        return AbstractC3235b.m14895a(this);
    }

    @Override // androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk
    /* renamed from: c */
    public /* synthetic */ boolean mo2927c() {
        return AbstractC17632d.m57511a(this);
    }
}
