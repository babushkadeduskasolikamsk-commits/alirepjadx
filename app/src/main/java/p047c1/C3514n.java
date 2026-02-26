package p047c1;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.AbstractC0967c1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p029b1.AbstractC3237d;

/* renamed from: c1.n */
/* loaded from: classes3.dex */
public class C3514n {

    /* renamed from: a */
    public final String f12183a;

    /* renamed from: b */
    public final ExtraSupportedOutputSizeQuirk f12184b = (ExtraSupportedOutputSizeQuirk) AbstractC3237d.m14898b(ExtraSupportedOutputSizeQuirk.class);

    /* renamed from: c */
    public final C3505e f12185c;

    public C3514n(String str) {
        this.f12183a = str;
        this.f12185c = new C3505e(str);
    }

    /* renamed from: a */
    public final void m15483a(List list, int i11) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f12184b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] sizeArrM2901d = extraSupportedOutputSizeQuirk.m2901d(i11);
        if (sizeArrM2901d.length > 0) {
            list.addAll(Arrays.asList(sizeArrM2901d));
        }
    }

    /* renamed from: b */
    public Size[] m15484b(Size[] sizeArr, int i11) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        m15483a(arrayList, i11);
        m15485c(arrayList, i11);
        if (arrayList.isEmpty()) {
            AbstractC0967c1.m3817l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    /* renamed from: c */
    public final void m15485c(List list, int i11) {
        List listM15469a = this.f12185c.m15469a(i11);
        if (listM15469a.isEmpty()) {
            return;
        }
        list.removeAll(listM15469a);
    }
}
