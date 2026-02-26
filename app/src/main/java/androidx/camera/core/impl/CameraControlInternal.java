package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.camera.core.C1196x;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.SessionConfig;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Collections;
import java.util.List;
import p254h1.AbstractC15002n;

/* loaded from: classes3.dex */
public interface CameraControlInternal extends CameraControl {

    /* renamed from: a */
    public static final CameraControlInternal f3558a = new C0990a();

    /* renamed from: androidx.camera.core.impl.CameraControlInternal$a */
    public class C0990a implements CameraControlInternal {
        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: a */
        public void mo3320a(SessionConfig.C0998b c0998b) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: b */
        public /* synthetic */ void mo3322b() {
            AbstractC1126x.m4438a(this);
        }

        @Override // androidx.camera.core.CameraControl
        /* renamed from: c */
        public InterfaceFutureC11769o mo3324c(float f11) {
            return AbstractC15002n.m52420p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: d */
        public InterfaceFutureC11769o mo3326d(List list, int i11, int i12) {
            return AbstractC15002n.m52420p(Collections.EMPTY_LIST);
        }

        @Override // androidx.camera.core.CameraControl
        /* renamed from: e */
        public InterfaceFutureC11769o mo3328e(float f11) {
            return AbstractC15002n.m52420p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: f */
        public Rect mo3330f() {
            return new Rect();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: g */
        public void mo3332g(int i11) {
        }

        @Override // androidx.camera.core.CameraControl
        /* renamed from: h */
        public InterfaceFutureC11769o mo3334h(boolean z11) {
            return AbstractC15002n.m52420p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: i */
        public Config mo3336i() {
            return null;
        }

        @Override // androidx.camera.core.CameraControl
        /* renamed from: j */
        public InterfaceFutureC11769o mo3338j(FocusMeteringAction focusMeteringAction) {
            return AbstractC15002n.m52420p(C1196x.m4725b());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: k */
        public /* synthetic */ void mo3340k() {
            AbstractC1126x.m4440c(this);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: l */
        public void mo3342l(Config config) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: m */
        public /* synthetic */ InterfaceFutureC11769o mo3343m(int i11, int i12) {
            return AbstractC1126x.m4439b(this, i11, i12);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: n */
        public /* synthetic */ void mo3344n(ImageCapture.InterfaceC0943i interfaceC0943i) {
            AbstractC1126x.m4441d(this, interfaceC0943i);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        /* renamed from: o */
        public void mo3345o() {
        }
    }

    /* renamed from: androidx.camera.core.impl.CameraControlInternal$b */
    public interface InterfaceC0991b {
        /* renamed from: a */
        void mo2664a();

        /* renamed from: b */
        void mo2665b(List list);
    }

    /* renamed from: a */
    void mo3320a(SessionConfig.C0998b c0998b);

    /* renamed from: b */
    void mo3322b();

    /* renamed from: d */
    InterfaceFutureC11769o mo3326d(List list, int i11, int i12);

    /* renamed from: f */
    Rect mo3330f();

    /* renamed from: g */
    void mo3332g(int i11);

    /* renamed from: i */
    Config mo3336i();

    /* renamed from: k */
    void mo3340k();

    /* renamed from: l */
    void mo3342l(Config config);

    /* renamed from: m */
    InterfaceFutureC11769o mo3343m(int i11, int i12);

    /* renamed from: n */
    void mo3344n(ImageCapture.InterfaceC0943i interfaceC0943i);

    /* renamed from: o */
    void mo3345o();

    public static final class CameraControlException extends Exception {

        @NonNull
        private CameraCaptureFailure mCameraCaptureFailure;

        public CameraControlException(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }

        @NonNull
        public CameraCaptureFailure getCameraCaptureFailure() {
            return this.mCameraCaptureFailure;
        }

        public CameraControlException(@NonNull CameraCaptureFailure cameraCaptureFailure, @NonNull Throwable th2) {
            super(th2);
            this.mCameraCaptureFailure = cameraCaptureFailure;
        }
    }
}
