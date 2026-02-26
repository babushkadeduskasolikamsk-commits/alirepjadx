package androidx.camera.core.impl;

import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.impl.utils.AbstractC1115n;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p254h1.AbstractC15002n;

/* renamed from: androidx.camera.core.impl.k2 */
/* loaded from: classes3.dex */
public class C1050k2 extends AbstractC1013b1 {

    /* renamed from: c */
    public final CameraControlInternal f3744c;

    public C1050k2(CameraControlInternal cameraControlInternal, InterfaceC1062n2 interfaceC1062n2) {
        super(cameraControlInternal);
        this.f3744c = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.AbstractC1013b1, androidx.camera.core.CameraControl
    /* renamed from: c */
    public InterfaceFutureC11769o mo3324c(float f11) {
        return !AbstractC1115n.m4400b(null, 0) ? AbstractC15002n.m52418n(new IllegalStateException("Zoom is not supported")) : this.f3744c.mo3324c(f11);
    }

    @Override // androidx.camera.core.impl.AbstractC1013b1, androidx.camera.core.CameraControl
    /* renamed from: e */
    public InterfaceFutureC11769o mo3328e(float f11) {
        return !AbstractC1115n.m4400b(null, 0) ? AbstractC15002n.m52418n(new IllegalStateException("Zoom is not supported")) : this.f3744c.mo3328e(f11);
    }

    @Override // androidx.camera.core.impl.AbstractC1013b1, androidx.camera.core.CameraControl
    /* renamed from: h */
    public InterfaceFutureC11769o mo3334h(boolean z11) {
        return !AbstractC1115n.m4400b(null, 6) ? AbstractC15002n.m52418n(new IllegalStateException("Torch is not supported")) : this.f3744c.mo3334h(z11);
    }

    @Override // androidx.camera.core.impl.AbstractC1013b1, androidx.camera.core.CameraControl
    /* renamed from: j */
    public InterfaceFutureC11769o mo3338j(FocusMeteringAction focusMeteringAction) {
        FocusMeteringAction focusMeteringActionM4399a = AbstractC1115n.m4399a(null, focusMeteringAction);
        return focusMeteringActionM4399a == null ? AbstractC15002n.m52418n(new IllegalStateException("FocusMetering is not supported")) : this.f3744c.mo3338j(focusMeteringActionM4399a);
    }
}
