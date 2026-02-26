package p379l1;

import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import p351k1.AbstractC17630b;

/* renamed from: l1.b */
/* loaded from: classes3.dex */
public class C18829b {
    /* renamed from: a */
    public boolean m60526a() {
        ImageCaptureRotationOptionQuirk imageCaptureRotationOptionQuirk = (ImageCaptureRotationOptionQuirk) AbstractC17630b.m57508b(ImageCaptureRotationOptionQuirk.class);
        return imageCaptureRotationOptionQuirk == null || imageCaptureRotationOptionQuirk.m4553h(C1052l0.f3748i);
    }

    /* renamed from: b */
    public boolean m60527b(InterfaceC1197x0 interfaceC1197x0) {
        return m60526a() && ImageUtil.m4574i(interfaceC1197x0.getFormat());
    }
}
