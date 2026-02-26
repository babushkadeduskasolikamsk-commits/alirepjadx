package p047c1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.Iterator;
import java.util.List;
import p029b1.AbstractC3237d;
import p800z0.C23288a;

/* renamed from: c1.z */
/* loaded from: classes3.dex */
public class C3526z {

    /* renamed from: a */
    public final boolean f12205a;

    public C3526z() {
        this.f12205a = AbstractC3237d.m14898b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    /* renamed from: a */
    public C1052l0 m15505a(C1052l0 c1052l0) {
        C1052l0.a aVar = new C1052l0.a();
        aVar.m4193v(c1052l0.m4169k());
        Iterator it = c1052l0.m4167i().iterator();
        while (it.hasNext()) {
            aVar.m4179f((DeferrableSurface) it.next());
        }
        aVar.m4178e(c1052l0.m4165g());
        C23288a.a aVar2 = new C23288a.a();
        aVar2.m73678f(CaptureRequest.FLASH_MODE, 0);
        aVar.m4178e(aVar2.m73675b());
        return aVar.m4181h();
    }

    /* renamed from: b */
    public boolean m15506b(List list, boolean z11) {
        if (!this.f12205a || !z11) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}
