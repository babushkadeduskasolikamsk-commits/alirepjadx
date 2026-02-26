package p047c1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import p029b1.AbstractC3237d;
import p800z0.C23288a;

/* renamed from: c1.k */
/* loaded from: classes3.dex */
public class C3511k {
    /* renamed from: a */
    public void m15480a(int i11, C23288a.a aVar) {
        if (((ImageCapturePixelHDRPlusQuirk) AbstractC3237d.m14898b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i11 == 0) {
            aVar.m73678f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i11 != 1) {
                return;
            }
            aVar.m73678f(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}
