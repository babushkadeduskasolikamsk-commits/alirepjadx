package p029b1;

import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.core.impl.C1034g2;
import java.util.Iterator;

/* renamed from: b1.b */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3235b {
    /* renamed from: a */
    public static boolean m14895a(CaptureIntentPreviewQuirk captureIntentPreviewQuirk) {
        return true;
    }

    /* renamed from: b */
    public static boolean m14896b(C1034g2 c1034g2) {
        Iterator it = c1034g2.m4101c(CaptureIntentPreviewQuirk.class).iterator();
        while (it.hasNext()) {
            if (((CaptureIntentPreviewQuirk) it.next()).mo2865a()) {
                return true;
            }
        }
        return false;
    }
}
