package androidx.camera.core.impl;

import androidx.camera.core.impl.utils.AbstractC1115n;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p285i1.AbstractC15241e;

/* loaded from: classes3.dex */
public class RestrictedCameraInfo extends AbstractC1017c1 {

    /* renamed from: b */
    public final InterfaceC1012b0 f3584b;

    /* renamed from: c */
    public boolean f3585c;

    /* renamed from: d */
    public boolean f3586d;

    /* renamed from: e */
    public final CameraConfig f3587e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CameraOperation {
    }

    public RestrictedCameraInfo(InterfaceC1012b0 interfaceC1012b0, CameraConfig cameraConfig) {
        super(interfaceC1012b0);
        this.f3585c = false;
        this.f3586d = false;
        this.f3584b = interfaceC1012b0;
        this.f3587e = cameraConfig;
        cameraConfig.mo3894R(null);
        m3963t(cameraConfig.mo3891I());
        m3962s(cameraConfig.mo3893N());
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.CameraInfo
    /* renamed from: k */
    public LiveData mo3256k() {
        return !AbstractC1115n.m4400b(null, 6) ? new C2141c0(0) : this.f3584b.mo3256k();
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.impl.InterfaceC1012b0
    /* renamed from: l */
    public InterfaceC1012b0 mo3257l() {
        return this.f3584b;
    }

    @Override // androidx.camera.core.impl.AbstractC1017c1, androidx.camera.core.CameraInfo
    /* renamed from: q */
    public LiveData mo3262q() {
        return !AbstractC1115n.m4400b(null, 0) ? new C2141c0(AbstractC15241e.m53109e(1.0f, 1.0f, 1.0f, 0.0f)) : this.f3584b.mo3262q();
    }

    /* renamed from: r */
    public CameraConfig m3961r() {
        return this.f3587e;
    }

    /* renamed from: s */
    public void m3962s(boolean z11) {
        this.f3586d = z11;
    }

    /* renamed from: t */
    public void m3963t(boolean z11) {
        this.f3585c = z11;
    }
}
