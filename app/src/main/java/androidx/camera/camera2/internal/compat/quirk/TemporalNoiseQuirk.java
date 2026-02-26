package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.C0776z;
import p029b1.AbstractC3235b;

/* loaded from: classes3.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    /* renamed from: d */
    public static boolean m2970d() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: e */
    public static boolean m2971e(C0776z c0776z) {
        return m2970d() && ((Integer) c0776z.m3007a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    @Override // androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk
    /* renamed from: a */
    public /* synthetic */ boolean mo2865a() {
        return AbstractC3235b.m14895a(this);
    }
}
