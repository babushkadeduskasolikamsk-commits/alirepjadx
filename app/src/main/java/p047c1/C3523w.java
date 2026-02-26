package p047c1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import java.util.Iterator;
import java.util.List;
import p029b1.AbstractC3237d;

/* renamed from: c1.w */
/* loaded from: classes3.dex */
public class C3523w {

    /* renamed from: a */
    public final boolean f12199a;

    public C3523w() {
        this.f12199a = ((StillCaptureFlashStopRepeatingQuirk) AbstractC3237d.m14898b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }

    /* renamed from: a */
    public boolean m15502a(List list, boolean z11) {
        if (this.f12199a && z11) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
