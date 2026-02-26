package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.core.impl.SessionConfig;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.camera.camera2.internal.a3 */
/* loaded from: classes3.dex */
public interface InterfaceC0709a3 {
    /* renamed from: a */
    SessionConfig mo2706a();

    /* renamed from: b */
    InterfaceFutureC11769o mo2707b(SessionConfig sessionConfig, CameraDevice cameraDevice, InterfaceC0810h4.a aVar);

    /* renamed from: c */
    void mo2708c(List list);

    void close();

    /* renamed from: d */
    boolean mo2709d();

    /* renamed from: e */
    void mo2710e();

    /* renamed from: f */
    InterfaceFutureC11769o mo2711f(boolean z11);

    /* renamed from: g */
    List mo2712g();

    /* renamed from: h */
    void mo2713h(SessionConfig sessionConfig);

    /* renamed from: i */
    void mo2714i(Map map);
}
