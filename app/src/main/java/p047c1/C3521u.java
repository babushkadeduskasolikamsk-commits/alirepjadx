package p047c1;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.impl.SurfaceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p029b1.AbstractC3237d;

/* renamed from: c1.u */
/* loaded from: classes3.dex */
public class C3521u {

    /* renamed from: a */
    public final ExtraCroppingQuirk f12197a;

    public C3521u() {
        this((ExtraCroppingQuirk) AbstractC3237d.m14898b(ExtraCroppingQuirk.class));
    }

    /* renamed from: a */
    public List m15500a(SurfaceConfig.ConfigType configType, List list) {
        Size sizeM2898d;
        ExtraCroppingQuirk extraCroppingQuirk = this.f12197a;
        if (extraCroppingQuirk == null || (sizeM2898d = extraCroppingQuirk.m2898d(configType)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sizeM2898d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (!size.equals(sizeM2898d)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public C3521u(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f12197a = extraCroppingQuirk;
    }
}
