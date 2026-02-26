package p047c1;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.core.impl.C1034g2;
import p029b1.AbstractC3237d;

/* renamed from: c1.b */
/* loaded from: classes3.dex */
public class C3501b {

    /* renamed from: a */
    public final boolean f12171a;

    /* renamed from: b */
    public final boolean f12172b;

    public C3501b(C1034g2 c1034g2) {
        this.f12171a = c1034g2.m4099a(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f12172b = AbstractC3237d.m14898b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    /* renamed from: a */
    public int m15466a(int i11) {
        if ((this.f12171a || this.f12172b) && i11 == 2) {
            return 1;
        }
        return i11;
    }
}
