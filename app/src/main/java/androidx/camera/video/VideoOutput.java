package androidx.camera.video;

import androidx.annotation.RestrictTo;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.Timebase;

/* loaded from: classes3.dex */
public interface VideoOutput {

    @RestrictTo
    public enum SourceState {
        ACTIVE_STREAMING,
        ACTIVE_NON_STREAMING,
        INACTIVE
    }

    /* renamed from: a */
    void mo4881a(SurfaceRequest surfaceRequest);

    /* renamed from: b */
    void mo4883b(SurfaceRequest surfaceRequest, Timebase timebase);

    /* renamed from: c */
    InterfaceC1124w1 mo4885c();

    /* renamed from: d */
    InterfaceC1124w1 mo4886d();

    /* renamed from: e */
    void mo4888e(SourceState sourceState);

    /* renamed from: f */
    InterfaceC1249f0 mo4890f(CameraInfo cameraInfo);

    /* renamed from: g */
    InterfaceC1124w1 mo4892g();
}
