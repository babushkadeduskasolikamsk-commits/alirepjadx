package p047c1;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.Config;
import p800z0.C23288a;

/* renamed from: c1.a */
/* loaded from: classes3.dex */
public class C3499a {

    /* renamed from: a */
    public final Range f12169a;

    public C3499a(C1034g2 c1034g2) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) c1034g2.m4100b(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.f12169a = null;
        } else {
            this.f12169a = aeFpsRangeLegacyQuirk.m2868e();
        }
    }

    /* renamed from: a */
    public void m15464a(C23288a.a aVar) {
        Range range = this.f12169a;
        if (range != null) {
            aVar.m73679g(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, Config.OptionPriority.REQUIRED);
        }
    }
}
