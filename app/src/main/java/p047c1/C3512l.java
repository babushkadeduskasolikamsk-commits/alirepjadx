package p047c1;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.SurfaceConfig;
import p029b1.AbstractC3237d;

/* renamed from: c1.l */
/* loaded from: classes3.dex */
public class C3512l {

    /* renamed from: a */
    public final ExtraCroppingQuirk f12181a;

    public C3512l() {
        this((ExtraCroppingQuirk) AbstractC3237d.m14898b(ExtraCroppingQuirk.class));
    }

    /* renamed from: a */
    public Size m15481a(Size size) {
        Size sizeM2898d;
        ExtraCroppingQuirk extraCroppingQuirk = this.f12181a;
        return (extraCroppingQuirk == null || (sizeM2898d = extraCroppingQuirk.m2898d(SurfaceConfig.ConfigType.PRIV)) == null || sizeM2898d.getWidth() * sizeM2898d.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeM2898d;
    }

    public C3512l(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f12181a = extraCroppingQuirk;
    }
}
