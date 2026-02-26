package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.camera2.internal.compat.C0767s0;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.InterfaceC1018c2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class CamcorderProfileResolutionQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public final C0767s0 f2772a;

    /* renamed from: b */
    public List f2773b = null;

    public CamcorderProfileResolutionQuirk(C0776z c0776z) {
        this.f2772a = c0776z.m3008b();
    }

    /* renamed from: e */
    public static boolean m2873e(C0776z c0776z) {
        Integer num = (Integer) c0776z.m3007a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    /* renamed from: d */
    public List m2874d() {
        if (this.f2773b == null) {
            Size[] sizeArrM2995c = this.f2772a.m2995c(34);
            this.f2773b = sizeArrM2995c != null ? Arrays.asList((Size[]) sizeArrM2995c.clone()) : Collections.EMPTY_LIST;
            AbstractC0967c1.m3806a("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f2773b);
        }
        return new ArrayList(this.f2773b);
    }
}
