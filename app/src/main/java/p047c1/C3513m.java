package p047c1;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.C0983g1;
import androidx.camera.core.impl.C1034g2;

/* renamed from: c1.m */
/* loaded from: classes3.dex */
public class C3513m {

    /* renamed from: a */
    public final C1034g2 f12182a;

    public C3513m(C1034g2 c1034g2) {
        this.f12182a = c1034g2;
    }

    /* renamed from: a */
    public PointF m15482a(C0983g1 c0983g1, int i11) {
        return (i11 == 1 && this.f12182a.m4099a(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - c0983g1.m3860c(), c0983g1.m3861d()) : new PointF(c0983g1.m3860c(), c0983g1.m3861d());
    }
}
