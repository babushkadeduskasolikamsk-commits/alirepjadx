package androidx.camera.video;

import androidx.camera.core.CameraInfo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.C1068p0;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.VideoOutput;

/* renamed from: androidx.camera.video.x0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1353x0 {
    /* renamed from: a */
    public static InterfaceC1249f0 m5280a(VideoOutput videoOutput, CameraInfo cameraInfo) {
        return InterfaceC1249f0.f4338a;
    }

    /* renamed from: b */
    public static InterfaceC1124w1 m5281b(VideoOutput videoOutput) {
        return C1068p0.m4233e(null);
    }

    /* renamed from: c */
    public static InterfaceC1124w1 m5282c(VideoOutput videoOutput) {
        return StreamInfo.f4288c;
    }

    /* renamed from: d */
    public static InterfaceC1124w1 m5283d(VideoOutput videoOutput) {
        return C1068p0.m4233e(Boolean.FALSE);
    }

    /* renamed from: f */
    public static void m5285f(VideoOutput videoOutput, SurfaceRequest surfaceRequest, Timebase timebase) {
        videoOutput.mo4881a(surfaceRequest);
    }

    /* renamed from: e */
    public static void m5284e(VideoOutput videoOutput, VideoOutput.SourceState sourceState) {
    }
}
