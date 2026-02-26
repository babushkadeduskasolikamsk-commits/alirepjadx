package androidx.camera.core.concurrent;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public interface CameraCoordinator {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CameraOperatingMode {
    }

    /* renamed from: androidx.camera.core.concurrent.CameraCoordinator$a */
    public interface InterfaceC0969a {
        /* renamed from: a */
        void mo3823a(int i11, int i12);
    }

    /* renamed from: a */
    String mo3819a(String str);

    /* renamed from: b */
    int mo3820b();

    /* renamed from: c */
    void mo3821c(InterfaceC0969a interfaceC0969a);

    /* renamed from: d */
    void mo3822d(int i11);
}
