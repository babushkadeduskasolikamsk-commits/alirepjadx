package p540r1;

import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.AbstractC1016c0;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.utils.AbstractC1116o;
import java.util.Collection;
import p540r1.C20593f;

/* renamed from: r1.i */
/* loaded from: classes3.dex */
public class C20596i implements CameraInternal {

    /* renamed from: a */
    public final CameraInternal f60674a;

    /* renamed from: b */
    public final C20602o f60675b;

    /* renamed from: c */
    public final C20603p f60676c;

    /* renamed from: d */
    public final UseCase.InterfaceC0955a f60677d;

    public C20596i(CameraInternal cameraInternal, UseCase.InterfaceC0955a interfaceC0955a, C20593f.a aVar) {
        this.f60674a = cameraInternal;
        this.f60677d = interfaceC0955a;
        this.f60675b = new C20602o(cameraInternal.mo2622e(), aVar);
        this.f60676c = new C20603p(cameraInternal.mo2634k());
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.InterfaceC1147l
    /* renamed from: a */
    public /* synthetic */ CameraInfo mo2617a() {
        return AbstractC1016c0.m4055b(this);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: b */
    public void mo2618b(UseCase useCase) {
        AbstractC1116o.m4401a();
        this.f60677d.mo2618b(useCase);
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: c */
    public /* synthetic */ CameraControl mo2619c() {
        return AbstractC1016c0.m4054a(this);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: d */
    public void mo2620d(UseCase useCase) {
        AbstractC1116o.m4401a();
        this.f60677d.mo2620d(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: e */
    public CameraControlInternal mo2622e() {
        return this.f60675b;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: f */
    public /* synthetic */ CameraConfig mo2624f() {
        return AbstractC1016c0.m4056c(this);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: g */
    public void mo2626g(UseCase useCase) {
        AbstractC1116o.m4401a();
        this.f60677d.mo2626g(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: h */
    public /* synthetic */ void mo2628h(boolean z11) {
        AbstractC1016c0.m4059f(this, z11);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: i */
    public void mo2630i(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: j */
    public void mo2632j(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: k */
    public InterfaceC1012b0 mo2634k() {
        return this.f60676c;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: l */
    public /* synthetic */ boolean mo2636l() {
        return AbstractC1016c0.m4058e(this);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: m */
    public /* synthetic */ void mo2638m(CameraConfig cameraConfig) {
        AbstractC1016c0.m4060g(this, cameraConfig);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: n */
    public InterfaceC1124w1 mo2640n() {
        return this.f60674a.mo2640n();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: o */
    public boolean mo2642o() {
        return false;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    /* renamed from: p */
    public /* synthetic */ void mo2644p(boolean z11) {
        AbstractC1016c0.m4061h(this, z11);
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: q */
    public void mo2646q(UseCase useCase) {
        AbstractC1116o.m4401a();
        this.f60677d.mo2646q(useCase);
    }

    /* renamed from: r */
    public void m65872r(int i11) {
        this.f60676c.m65901r(i11);
    }
}
