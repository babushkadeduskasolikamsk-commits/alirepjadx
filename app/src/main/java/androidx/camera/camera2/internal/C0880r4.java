package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p047c1.C3508h;
import p047c1.C3509i;
import p047c1.C3520t;
import p047c1.C3522v;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;

/* renamed from: androidx.camera.camera2.internal.r4 */
/* loaded from: classes3.dex */
public class C0880r4 extends AbstractC0852n4 {

    /* renamed from: o */
    public final ScheduledExecutorService f3079o;

    /* renamed from: p */
    public final Object f3080p;

    /* renamed from: q */
    public List f3081q;

    /* renamed from: r */
    public InterfaceFutureC11769o f3082r;

    /* renamed from: s */
    public final C3509i f3083s;

    /* renamed from: t */
    public final C3508h f3084t;

    /* renamed from: u */
    public final C3520t f3085u;

    /* renamed from: v */
    public final C3522v f3086v;

    /* renamed from: w */
    public final AtomicBoolean f3087w;

    public C0880r4(C1034g2 c1034g2, C1034g2 c1034g22, C0781d3 c0781d3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c0781d3, executor, scheduledExecutorService, handler);
        this.f3080p = new Object();
        this.f3087w = new AtomicBoolean(false);
        this.f3083s = new C3509i(c1034g2, c1034g22);
        this.f3085u = new C3520t(c1034g2.m4099a(CaptureSessionStuckQuirk.class) || c1034g2.m4099a(IncorrectCaptureStateQuirk.class));
        this.f3084t = new C3508h(c1034g22);
        this.f3086v = new C3522v(c1034g22);
        this.f3079o = scheduledExecutorService;
    }

    /* renamed from: G */
    public static /* synthetic */ InterfaceFutureC11769o m3242G(C0880r4 c0880r4, CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list, List list2) {
        if (c0880r4.f3086v.m15501a()) {
            c0880r4.m3244I();
        }
        c0880r4.m3245J("start openCaptureSession");
        return super.mo3173i(cameraDevice, sessionConfigurationCompat, list);
    }

    /* renamed from: H */
    public static /* synthetic */ void m3243H(C0880r4 c0880r4) {
        c0880r4.m3245J("Session call super.close()");
        super.close();
    }

    /* renamed from: I */
    public final void m3244I() {
        Iterator it = this.f3017b.m3022d().iterator();
        while (it.hasNext()) {
            ((InterfaceC0810h4) it.next()).close();
        }
    }

    /* renamed from: J */
    public void m3245J(String str) {
        AbstractC0967c1.m3806a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4
    public void close() {
        if (!this.f3087w.compareAndSet(false, true)) {
            m3245J("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f3086v.m15501a()) {
            try {
                m3245J("Call abortCaptures() before closing session.");
                mo3162a();
            } catch (Exception e11) {
                m3245J("Exception when calling abortCaptures()" + e11);
            }
        }
        m3245J("Session call close()");
        this.f3085u.m15495e().mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.p4
            @Override // java.lang.Runnable
            public final void run() {
                C0880r4.m3243H(this.f3060a);
            }
        }, mo3172b());
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: e */
    public void mo3165e() {
        super.mo3165e();
        this.f3085u.m15497g();
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: f */
    public void mo3166f(int i11) {
        super.mo3166f(i11);
        if (i11 == 5) {
            synchronized (this.f3080p) {
                try {
                    if (m3224D() && this.f3081q != null) {
                        m3245J("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator it = this.f3081q.iterator();
                        while (it.hasNext()) {
                            ((DeferrableSurface) it.next()).mo3909d();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: h */
    public int mo3168h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.mo3168h(captureRequest, this.f3085u.m15494d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: i */
    public InterfaceFutureC11769o mo3173i(final CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat, final List list) {
        InterfaceFutureC11769o interfaceFutureC11769oM52423s;
        synchronized (this.f3080p) {
            try {
                List listM3022d = this.f3017b.m3022d();
                ArrayList arrayList = new ArrayList();
                Iterator it = listM3022d.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC0810h4) it.next()).mo3171n());
                }
                InterfaceFutureC11769o interfaceFutureC11769oM52427w = AbstractC15002n.m52427w(arrayList);
                this.f3082r = interfaceFutureC11769oM52427w;
                interfaceFutureC11769oM52423s = AbstractC15002n.m52423s(C14992d.m52400a(interfaceFutureC11769oM52427w).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.q4
                    @Override // p254h1.InterfaceC14989a
                    public final InterfaceFutureC11769o apply(Object obj) {
                        return C0880r4.m3242G(this.f3069a, cameraDevice, sessionConfigurationCompat, list, (List) obj);
                    }
                }, mo3172b()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceFutureC11769oM52423s;
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: k */
    public InterfaceFutureC11769o mo3175k(List list, long j11) {
        InterfaceFutureC11769o interfaceFutureC11769oMo3175k;
        synchronized (this.f3080p) {
            this.f3081q = list;
            interfaceFutureC11769oMo3175k = super.mo3175k(list, j11);
        }
        return interfaceFutureC11769oMo3175k;
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: l */
    public int mo3169l(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        return super.mo3169l(list, this.f3085u.m15494d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: n */
    public InterfaceFutureC11769o mo3171n() {
        return AbstractC15002n.m52421q(1500L, this.f3079o, this.f3085u.m15495e());
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: q */
    public void mo3179q(InterfaceC0810h4 interfaceC0810h4) {
        synchronized (this.f3080p) {
            this.f3083s.m15477a(this.f3081q);
        }
        m3245J("onClosed()");
        super.mo3179q(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: s */
    public void mo2725s(InterfaceC0810h4 interfaceC0810h4) {
        m3245J("Session onConfigured()");
        this.f3084t.m15475c(interfaceC0810h4, this.f3017b.m3023e(), this.f3017b.m3022d(), new C3508h.a() { // from class: androidx.camera.camera2.internal.o4
            @Override // p047c1.C3508h.a
            /* renamed from: a */
            public final void mo3228a(InterfaceC0810h4 interfaceC0810h42) {
                super/*androidx.camera.camera2.internal.n4*/.mo2725s(interfaceC0810h42);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.AbstractC0852n4, androidx.camera.camera2.internal.InterfaceC0810h4.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f3080p) {
            try {
                if (m3224D()) {
                    this.f3083s.m15477a(this.f3081q);
                } else {
                    InterfaceFutureC11769o interfaceFutureC11769o = this.f3082r;
                    if (interfaceFutureC11769o != null) {
                        interfaceFutureC11769o.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zStop;
    }
}
