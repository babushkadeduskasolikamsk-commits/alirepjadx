package p047c1;

import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import java.util.ArrayList;
import java.util.List;
import p029b1.AbstractC3237d;

/* renamed from: c1.e */
/* loaded from: classes3.dex */
public class C3505e {

    /* renamed from: a */
    public final String f12175a;

    public C3505e(String str) {
        this.f12175a = str;
    }

    /* renamed from: a */
    public List m15469a(int i11) {
        ExcludedSupportedSizesQuirk excludedSupportedSizesQuirk = (ExcludedSupportedSizesQuirk) AbstractC3237d.m14898b(ExcludedSupportedSizesQuirk.class);
        return excludedSupportedSizesQuirk == null ? new ArrayList() : excludedSupportedSizesQuirk.m2889d(this.f12175a, i11);
    }
}
