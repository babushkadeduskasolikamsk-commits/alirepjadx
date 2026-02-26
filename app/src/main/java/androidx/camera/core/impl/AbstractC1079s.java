package androidx.camera.core.impl;

import android.support.v4.media.AbstractC0272a;

/* renamed from: androidx.camera.core.impl.s */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1079s {
    /* renamed from: a */
    public static InterfaceC1062n2 m4259a(CameraConfig cameraConfig, InterfaceC1062n2 interfaceC1062n2) {
        AbstractC0272a.m854a(cameraConfig.mo2769d(CameraConfig.f3554d, interfaceC1062n2));
        return null;
    }

    /* renamed from: b */
    public static int m4260b(CameraConfig cameraConfig) {
        return ((Integer) cameraConfig.mo2769d(CameraConfig.f3553c, 0)).intValue();
    }

    /* renamed from: c */
    public static UseCaseConfigFactory m4261c(CameraConfig cameraConfig) {
        return (UseCaseConfigFactory) cameraConfig.mo2769d(CameraConfig.f3551a, UseCaseConfigFactory.f3613a);
    }

    /* renamed from: d */
    public static boolean m4262d(CameraConfig cameraConfig) {
        return ((Boolean) cameraConfig.mo2769d(CameraConfig.f3557g, Boolean.FALSE)).booleanValue();
    }

    /* renamed from: e */
    public static boolean m4263e(CameraConfig cameraConfig) {
        return ((Boolean) cameraConfig.mo2769d(CameraConfig.f3556f, Boolean.FALSE)).booleanValue();
    }
}
