package p047c1;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import p029b1.AbstractC3237d;

/* renamed from: c1.d */
/* loaded from: classes3.dex */
public class C3504d {

    /* renamed from: a */
    public final SmallDisplaySizeQuirk f12174a = (SmallDisplaySizeQuirk) AbstractC3237d.m14898b(SmallDisplaySizeQuirk.class);

    /* renamed from: a */
    public Size m15468a() {
        SmallDisplaySizeQuirk smallDisplaySizeQuirk = this.f12174a;
        if (smallDisplaySizeQuirk != null) {
            return smallDisplaySizeQuirk.m2968d();
        }
        return null;
    }
}
