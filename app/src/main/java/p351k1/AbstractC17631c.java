package p351k1;

import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LargeJpegImageQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.List;

/* renamed from: k1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC17631c {
    /* renamed from: a */
    public static List m57510a(C1022d2 c1022d2) {
        ArrayList arrayList = new ArrayList();
        if (c1022d2.m4065a(ImageCaptureRotationOptionQuirk.class, ImageCaptureRotationOptionQuirk.m4552i())) {
            arrayList.add(new ImageCaptureRotationOptionQuirk());
        }
        if (c1022d2.m4065a(SurfaceOrderQuirk.class, SurfaceOrderQuirk.m4565d())) {
            arrayList.add(new SurfaceOrderQuirk());
        }
        if (c1022d2.m4065a(CaptureFailedRetryQuirk.class, CaptureFailedRetryQuirk.m4546e())) {
            arrayList.add(new CaptureFailedRetryQuirk());
        }
        if (c1022d2.m4065a(LowMemoryQuirk.class, LowMemoryQuirk.m4564d())) {
            arrayList.add(new LowMemoryQuirk());
        }
        if (c1022d2.m4065a(LargeJpegImageQuirk.class, LargeJpegImageQuirk.m4562g())) {
            arrayList.add(new LargeJpegImageQuirk());
        }
        if (c1022d2.m4065a(IncorrectJpegMetadataQuirk.class, IncorrectJpegMetadataQuirk.m4555h())) {
            arrayList.add(new IncorrectJpegMetadataQuirk());
        }
        return arrayList;
    }
}
