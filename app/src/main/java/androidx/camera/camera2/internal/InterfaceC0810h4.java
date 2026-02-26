package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.C0736f;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.impl.C1034g2;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: androidx.camera.camera2.internal.h4 */
/* loaded from: classes3.dex */
public interface InterfaceC0810h4 {

    /* renamed from: androidx.camera.camera2.internal.h4$a */
    public interface a {
        /* renamed from: b */
        Executor mo3172b();

        /* renamed from: i */
        InterfaceFutureC11769o mo3173i(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list);

        /* renamed from: j */
        SessionConfigurationCompat mo3174j(int i11, List list, c cVar);

        /* renamed from: k */
        InterfaceFutureC11769o mo3175k(List list, long j11);

        boolean stop();
    }

    /* renamed from: androidx.camera.camera2.internal.h4$b */
    public static class b {

        /* renamed from: a */
        public final Executor f2940a;

        /* renamed from: b */
        public final ScheduledExecutorService f2941b;

        /* renamed from: c */
        public final Handler f2942c;

        /* renamed from: d */
        public final C0781d3 f2943d;

        /* renamed from: e */
        public final C1034g2 f2944e;

        /* renamed from: f */
        public final C1034g2 f2945f;

        public b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, C0781d3 c0781d3, C1034g2 c1034g2, C1034g2 c1034g22) {
            this.f2940a = executor;
            this.f2941b = scheduledExecutorService;
            this.f2942c = handler;
            this.f2943d = c0781d3;
            this.f2944e = c1034g2;
            this.f2945f = c1034g22;
        }

        /* renamed from: a */
        public a m3176a() {
            return new C0880r4(this.f2944e, this.f2945f, this.f2943d, this.f2940a, this.f2941b, this.f2942c);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.h4$c */
    public static abstract class c {
        /* renamed from: o */
        public void mo3177o(InterfaceC0810h4 interfaceC0810h4) {
        }

        /* renamed from: p */
        public void mo3178p(InterfaceC0810h4 interfaceC0810h4) {
        }

        /* renamed from: q */
        public void mo3179q(InterfaceC0810h4 interfaceC0810h4) {
        }

        /* renamed from: r */
        public abstract void mo2724r(InterfaceC0810h4 interfaceC0810h4);

        /* renamed from: s */
        public abstract void mo2725s(InterfaceC0810h4 interfaceC0810h4);

        /* renamed from: t */
        public abstract void mo2726t(InterfaceC0810h4 interfaceC0810h4);

        /* renamed from: u */
        public abstract void mo2727u(InterfaceC0810h4 interfaceC0810h4);

        /* renamed from: v */
        public void mo3180v(InterfaceC0810h4 interfaceC0810h4, Surface surface) {
        }
    }

    /* renamed from: a */
    void mo3162a();

    /* renamed from: c */
    c mo3163c();

    void close();

    /* renamed from: d */
    void mo3164d();

    /* renamed from: e */
    void mo3165e();

    /* renamed from: f */
    void mo3166f(int i11);

    /* renamed from: g */
    CameraDevice mo3167g();

    /* renamed from: h */
    int mo3168h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    /* renamed from: l */
    int mo3169l(List list, CameraCaptureSession.CaptureCallback captureCallback);

    /* renamed from: m */
    C0736f mo3170m();

    /* renamed from: n */
    InterfaceFutureC11769o mo3171n();
}
