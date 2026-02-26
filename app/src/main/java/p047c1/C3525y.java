package p047c1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.core.impl.C1034g2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p029b1.AbstractC3235b;

/* renamed from: c1.y */
/* loaded from: classes3.dex */
public class C3525y {

    /* renamed from: a */
    public final boolean f12203a;

    /* renamed from: b */
    public final boolean f12204b;

    public C3525y(C1034g2 c1034g2) {
        this.f12203a = AbstractC3235b.m14896b(c1034g2);
        this.f12204b = c1034g2.m4099a(ImageCaptureFailedForVideoSnapshotQuirk.class);
    }

    /* renamed from: a */
    public Map m15504a(int i11) {
        if (i11 == 3 && this.f12203a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            return Collections.unmodifiableMap(map);
        }
        if (i11 != 4 || !this.f12204b) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap();
        map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        return Collections.unmodifiableMap(map2);
    }
}
