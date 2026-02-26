package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* renamed from: androidx.camera.camera2.internal.compat.t0 */
/* loaded from: classes3.dex */
public class C0769t0 extends C0771u0 {
    public C0769t0(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // androidx.camera.camera2.internal.compat.C0771u0, androidx.camera.camera2.internal.compat.C0767s0.a
    /* renamed from: b */
    public Size[] mo2998b(int i11) {
        return this.f2819a.getOutputSizes(i11);
    }
}
