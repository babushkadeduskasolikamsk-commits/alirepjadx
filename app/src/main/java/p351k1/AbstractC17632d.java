package p351k1;

import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import java.util.Iterator;

/* renamed from: k1.d */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC17632d {
    /* renamed from: a */
    public static boolean m57511a(SurfaceProcessingQuirk surfaceProcessingQuirk) {
        return true;
    }

    /* renamed from: b */
    public static boolean m57512b(C1034g2 c1034g2) {
        Iterator it = c1034g2.m4101c(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).mo2927c()) {
                return true;
            }
        }
        return false;
    }
}
