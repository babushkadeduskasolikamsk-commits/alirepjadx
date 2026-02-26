package p047c1;

import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1034g2;

/* renamed from: c1.a0 */
/* loaded from: classes3.dex */
public class C3500a0 {

    /* renamed from: a */
    public final TorchFlashRequiredFor3aUpdateQuirk f12170a;

    public C3500a0(C1034g2 c1034g2) {
        this.f12170a = (TorchFlashRequiredFor3aUpdateQuirk) c1034g2.m4100b(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    /* renamed from: a */
    public boolean m15465a() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = this.f12170a;
        boolean z11 = torchFlashRequiredFor3aUpdateQuirk != null && torchFlashRequiredFor3aUpdateQuirk.m2978g();
        AbstractC0967c1.m3806a("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z11);
        return z11;
    }
}
