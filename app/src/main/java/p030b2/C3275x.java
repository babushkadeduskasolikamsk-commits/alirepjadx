package p030b2;

import androidx.camera.core.C0973d2;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.view.InterfaceC2178v;

/* renamed from: b2.x */
/* loaded from: classes3.dex */
public class C3275x implements InterfaceC3274w {

    /* renamed from: a */
    public final ProcessCameraProvider f11686a;

    public C3275x(ProcessCameraProvider processCameraProvider) {
        this.f11686a = processCameraProvider;
    }

    @Override // p030b2.InterfaceC3274w
    /* renamed from: a */
    public void mo14912a() {
        this.f11686a.m4800B();
    }

    @Override // p030b2.InterfaceC3274w
    /* renamed from: b */
    public InterfaceC1147l mo14913b(InterfaceC2178v interfaceC2178v, CameraSelector cameraSelector, C0973d2 c0973d2) {
        return this.f11686a.m4801n(interfaceC2178v, cameraSelector, c0973d2);
    }

    @Override // p030b2.InterfaceC3274w
    /* renamed from: c */
    public CameraInfo mo14914c(CameraSelector cameraSelector) {
        return this.f11686a.m4804q(cameraSelector);
    }

    @Override // p030b2.InterfaceC3274w
    /* renamed from: d */
    public void mo14915d(UseCase... useCaseArr) {
        this.f11686a.m4799A(useCaseArr);
    }
}
