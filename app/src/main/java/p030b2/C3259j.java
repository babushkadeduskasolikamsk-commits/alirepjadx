package p030b2;

import android.content.Context;
import androidx.camera.core.C0973d2;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.view.CameraController;
import androidx.view.InterfaceC2178v;

/* renamed from: b2.j */
/* loaded from: classes3.dex */
public final class C3259j extends CameraController {

    /* renamed from: M */
    public InterfaceC2178v f11657M;

    public C3259j(Context context) {
        super(context);
    }

    @Override // androidx.camera.view.CameraController
    /* renamed from: L */
    public InterfaceC1147l mo5301L() {
        C0973d2 c0973d2M5323k;
        if (this.f11657M == null || this.f4660u == null || (c0973d2M5323k = m5323k()) == null) {
            return null;
        }
        try {
            return this.f4660u.mo14913b(this.f11657M, this.f4640a, c0973d2M5323k);
        } catch (IllegalArgumentException e11) {
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e11);
        }
    }

    /* renamed from: a0 */
    public void m14903a0(InterfaceC2178v interfaceC2178v) {
        AbstractC1116o.m4401a();
        this.f11657M = interfaceC2178v;
        m5302M();
    }

    /* renamed from: b0 */
    public void m14904b0() {
        AbstractC1116o.m4401a();
        this.f11657M = null;
        this.f4659t = null;
        InterfaceC3274w interfaceC3274w = this.f4660u;
        if (interfaceC3274w != null) {
            interfaceC3274w.mo14912a();
        }
    }
}
