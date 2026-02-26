package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.SessionConfig;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;

/* renamed from: androidx.camera.core.impl.b1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1013b1 implements CameraControlInternal {

    /* renamed from: b */
    public final CameraControlInternal f3634b;

    public AbstractC1013b1(CameraControlInternal cameraControlInternal) {
        this.f3634b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: a */
    public void mo3320a(SessionConfig.C0998b c0998b) {
        this.f3634b.mo3320a(c0998b);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: b */
    public void mo3322b() {
        this.f3634b.mo3322b();
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: c */
    public InterfaceFutureC11769o mo3324c(float f11) {
        return this.f3634b.mo3324c(f11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: d */
    public InterfaceFutureC11769o mo3326d(List list, int i11, int i12) {
        return this.f3634b.mo3326d(list, i11, i12);
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: e */
    public InterfaceFutureC11769o mo3328e(float f11) {
        return this.f3634b.mo3328e(f11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: f */
    public Rect mo3330f() {
        return this.f3634b.mo3330f();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: g */
    public void mo3332g(int i11) {
        this.f3634b.mo3332g(i11);
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: h */
    public InterfaceFutureC11769o mo3334h(boolean z11) {
        return this.f3634b.mo3334h(z11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: i */
    public Config mo3336i() {
        return this.f3634b.mo3336i();
    }

    @Override // androidx.camera.core.CameraControl
    /* renamed from: j */
    public InterfaceFutureC11769o mo3338j(FocusMeteringAction focusMeteringAction) {
        return this.f3634b.mo3338j(focusMeteringAction);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: k */
    public void mo3340k() {
        this.f3634b.mo3340k();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: l */
    public void mo3342l(Config config) {
        this.f3634b.mo3342l(config);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: m */
    public InterfaceFutureC11769o mo3343m(int i11, int i12) {
        return this.f3634b.mo3343m(i11, i12);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: n */
    public void mo3344n(ImageCapture.InterfaceC0943i interfaceC0943i) {
        this.f3634b.mo3344n(interfaceC0943i);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    /* renamed from: o */
    public void mo3345o() {
        this.f3634b.mo3345o();
    }
}
