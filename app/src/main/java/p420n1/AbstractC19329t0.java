package p420n1;

import androidx.camera.core.impl.AbstractC1030f2;
import java.util.ArrayList;

/* renamed from: n1.t0 */
/* loaded from: classes3.dex */
public abstract class AbstractC19329t0 {
    /* renamed from: a */
    public static String m62030a(int i11) {
        ArrayList arrayList = new ArrayList();
        if ((i11 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i11 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i11 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return AbstractC1030f2.m4094a("|", arrayList);
    }

    /* renamed from: b */
    public static boolean m62031b(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
