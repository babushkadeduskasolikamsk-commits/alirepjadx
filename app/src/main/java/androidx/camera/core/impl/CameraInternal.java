package androidx.camera.core.impl;

import androidx.camera.core.CameraInfo;
import androidx.camera.core.InterfaceC1147l;
import androidx.camera.core.UseCase;
import java.util.Collection;

/* loaded from: classes3.dex */
public interface CameraInternal extends InterfaceC1147l, UseCase.InterfaceC0955a {

    public enum State {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        State(boolean z11) {
            this.mHoldsCameraSlot = z11;
        }

        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // androidx.camera.core.InterfaceC1147l
    /* renamed from: a */
    CameraInfo mo2617a();

    /* renamed from: e */
    CameraControlInternal mo2622e();

    /* renamed from: f */
    CameraConfig mo2624f();

    /* renamed from: h */
    void mo2628h(boolean z11);

    /* renamed from: i */
    void mo2630i(Collection collection);

    /* renamed from: j */
    void mo2632j(Collection collection);

    /* renamed from: k */
    InterfaceC1012b0 mo2634k();

    /* renamed from: l */
    boolean mo2636l();

    /* renamed from: m */
    void mo2638m(CameraConfig cameraConfig);

    /* renamed from: n */
    InterfaceC1124w1 mo2640n();

    /* renamed from: o */
    boolean mo2642o();

    /* renamed from: p */
    void mo2644p(boolean z11);
}
