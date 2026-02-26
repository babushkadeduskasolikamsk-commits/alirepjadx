package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.InterfaceC0810h4;
import androidx.camera.camera2.internal.compat.C0727a0;
import androidx.camera.camera2.internal.compat.C0736f;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.AbstractC1123w0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;

/* renamed from: androidx.camera.camera2.internal.n4 */
/* loaded from: classes3.dex */
public abstract class AbstractC0852n4 extends InterfaceC0810h4.c implements InterfaceC0810h4, InterfaceC0810h4.a {

    /* renamed from: b */
    public final C0781d3 f3017b;

    /* renamed from: c */
    public final Handler f3018c;

    /* renamed from: d */
    public final Executor f3019d;

    /* renamed from: e */
    public final ScheduledExecutorService f3020e;

    /* renamed from: f */
    public InterfaceC0810h4.c f3021f;

    /* renamed from: g */
    public C0736f f3022g;

    /* renamed from: h */
    public InterfaceFutureC11769o f3023h;

    /* renamed from: i */
    public CallbackToFutureAdapter.C1421a f3024i;

    /* renamed from: j */
    public InterfaceFutureC11769o f3025j;

    /* renamed from: a */
    public final Object f3016a = new Object();

    /* renamed from: k */
    public List f3026k = null;

    /* renamed from: l */
    public boolean f3027l = false;

    /* renamed from: m */
    public boolean f3028m = false;

    /* renamed from: n */
    public boolean f3029n = false;

    /* renamed from: androidx.camera.camera2.internal.n4$a */
    public class a implements InterfaceC14991c {
        public a() {
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            AbstractC0852n4.this.mo3165e();
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.f3017b.m3027i(abstractC0852n4);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.n4$b */
    public class b extends CameraCaptureSession.StateCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            AbstractC0852n4.this.m3222B(cameraCaptureSession);
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.mo3177o(abstractC0852n4);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            AbstractC0852n4.this.m3222B(cameraCaptureSession);
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.mo3178p(abstractC0852n4);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            AbstractC0852n4.this.m3222B(cameraCaptureSession);
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.mo3179q(abstractC0852n4);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            CallbackToFutureAdapter.C1421a c1421a;
            try {
                AbstractC0852n4.this.m3222B(cameraCaptureSession);
                AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
                abstractC0852n4.mo2724r(abstractC0852n4);
                synchronized (AbstractC0852n4.this.f3016a) {
                    AbstractC1614i.m7169h(AbstractC0852n4.this.f3024i, "OpenCaptureSession completer should not null");
                    AbstractC0852n4 abstractC0852n42 = AbstractC0852n4.this;
                    c1421a = abstractC0852n42.f3024i;
                    abstractC0852n42.f3024i = null;
                }
                c1421a.m5635f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th2) {
                synchronized (AbstractC0852n4.this.f3016a) {
                    AbstractC1614i.m7169h(AbstractC0852n4.this.f3024i, "OpenCaptureSession completer should not null");
                    AbstractC0852n4 abstractC0852n43 = AbstractC0852n4.this;
                    CallbackToFutureAdapter.C1421a c1421a2 = abstractC0852n43.f3024i;
                    abstractC0852n43.f3024i = null;
                    c1421a2.m5635f(new IllegalStateException("onConfigureFailed"));
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            CallbackToFutureAdapter.C1421a c1421a;
            try {
                AbstractC0852n4.this.m3222B(cameraCaptureSession);
                AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
                abstractC0852n4.mo2725s(abstractC0852n4);
                synchronized (AbstractC0852n4.this.f3016a) {
                    AbstractC1614i.m7169h(AbstractC0852n4.this.f3024i, "OpenCaptureSession completer should not null");
                    AbstractC0852n4 abstractC0852n42 = AbstractC0852n4.this;
                    c1421a = abstractC0852n42.f3024i;
                    abstractC0852n42.f3024i = null;
                }
                c1421a.m5632c(null);
            } catch (Throwable th2) {
                synchronized (AbstractC0852n4.this.f3016a) {
                    AbstractC1614i.m7169h(AbstractC0852n4.this.f3024i, "OpenCaptureSession completer should not null");
                    AbstractC0852n4 abstractC0852n43 = AbstractC0852n4.this;
                    CallbackToFutureAdapter.C1421a c1421a2 = abstractC0852n43.f3024i;
                    abstractC0852n43.f3024i = null;
                    c1421a2.m5632c(null);
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            AbstractC0852n4.this.m3222B(cameraCaptureSession);
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.mo2726t(abstractC0852n4);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            AbstractC0852n4.this.m3222B(cameraCaptureSession);
            AbstractC0852n4 abstractC0852n4 = AbstractC0852n4.this;
            abstractC0852n4.mo3180v(abstractC0852n4, surface);
        }
    }

    public AbstractC0852n4(C0781d3 c0781d3, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f3017b = c0781d3;
        this.f3018c = handler;
        this.f3019d = executor;
        this.f3020e = scheduledExecutorService;
    }

    /* renamed from: w */
    public static /* synthetic */ void m3218w(AbstractC0852n4 abstractC0852n4, InterfaceC0810h4 interfaceC0810h4) {
        abstractC0852n4.f3017b.m3025g(abstractC0852n4);
        abstractC0852n4.m3217A(interfaceC0810h4);
        if (abstractC0852n4.f3022g != null) {
            Objects.requireNonNull(abstractC0852n4.f3021f);
            abstractC0852n4.f3021f.mo3179q(interfaceC0810h4);
            return;
        }
        AbstractC0967c1.m3817l("SyncCaptureSessionBase", "[" + abstractC0852n4 + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    /* renamed from: x */
    public static /* synthetic */ Object m3219x(AbstractC0852n4 abstractC0852n4, List list, C0727a0 c0727a0, SessionConfigurationCompat sessionConfigurationCompat, CallbackToFutureAdapter.C1421a c1421a) {
        String str;
        synchronized (abstractC0852n4.f3016a) {
            abstractC0852n4.m3223C(list);
            AbstractC1614i.m7171j(abstractC0852n4.f3024i == null, "The openCaptureSessionCompleter can only set once!");
            abstractC0852n4.f3024i = c1421a;
            c0727a0.m2784a(sessionConfigurationCompat);
            str = "openCaptureSession[session=" + abstractC0852n4 + "]";
        }
        return str;
    }

    /* renamed from: y */
    public static /* synthetic */ void m3220y(AbstractC0852n4 abstractC0852n4, InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(abstractC0852n4.f3021f);
        abstractC0852n4.f3021f.m3217A(interfaceC0810h4);
    }

    /* renamed from: z */
    public static /* synthetic */ InterfaceFutureC11769o m3221z(AbstractC0852n4 abstractC0852n4, List list, List list2) {
        abstractC0852n4.getClass();
        AbstractC0967c1.m3806a("SyncCaptureSessionBase", "[" + abstractC0852n4 + "] getSurface done with results: " + list2);
        return list2.isEmpty() ? AbstractC15002n.m52418n(new IllegalArgumentException("Unable to open capture session without surfaces")) : list2.contains(null) ? AbstractC15002n.m52418n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null)))) : AbstractC15002n.m52420p(list2);
    }

    /* renamed from: B */
    public void m3222B(CameraCaptureSession cameraCaptureSession) {
        if (this.f3022g == null) {
            this.f3022g = C0736f.m2794d(cameraCaptureSession, this.f3018c);
        }
    }

    /* renamed from: C */
    public void m3223C(List list) {
        synchronized (this.f3016a) {
            m3225E();
            AbstractC1123w0.m4435d(list);
            this.f3026k = list;
        }
    }

    /* renamed from: D */
    public boolean m3224D() {
        boolean z11;
        synchronized (this.f3016a) {
            z11 = this.f3023h != null;
        }
        return z11;
    }

    /* renamed from: E */
    public void m3225E() {
        synchronized (this.f3016a) {
            try {
                List list = this.f3026k;
                if (list != null) {
                    AbstractC1123w0.m4434c(list);
                    this.f3026k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: a */
    public void mo3162a() {
        AbstractC1614i.m7169h(this.f3022g, "Need to call openCaptureSession before using this API.");
        this.f3022g.m2797c().abortCaptures();
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: b */
    public Executor mo3172b() {
        return this.f3019d;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: c */
    public InterfaceC0810h4.c mo3163c() {
        return this;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    public void close() {
        AbstractC1614i.m7169h(this.f3022g, "Need to call openCaptureSession before using this API.");
        this.f3017b.m3026h(this);
        this.f3022g.m2797c().close();
        mo3172b().execute(new Runnable() { // from class: androidx.camera.camera2.internal.l4
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0852n4 abstractC0852n4 = this.f2998a;
                abstractC0852n4.m3217A(abstractC0852n4);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: d */
    public void mo3164d() throws CameraAccessException {
        AbstractC1614i.m7169h(this.f3022g, "Need to call openCaptureSession before using this API.");
        this.f3022g.m2797c().stopRepeating();
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: e */
    public void mo3165e() {
        m3225E();
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: f */
    public void mo3166f(int i11) {
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: g */
    public CameraDevice mo3167g() {
        AbstractC1614i.m7168g(this.f3022g);
        return this.f3022g.m2797c().getDevice();
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: h */
    public int mo3168h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        AbstractC1614i.m7169h(this.f3022g, "Need to call openCaptureSession before using this API.");
        return this.f3022g.m2796b(captureRequest, mo3172b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: i */
    public InterfaceFutureC11769o mo3173i(CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat, final List list) {
        synchronized (this.f3016a) {
            try {
                if (this.f3028m) {
                    return AbstractC15002n.m52418n(new CancellationException("Opener is disabled"));
                }
                this.f3017b.m3029k(this);
                final C0727a0 c0727a0M2783b = C0727a0.m2783b(cameraDevice, this.f3018c);
                InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.m4
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                    /* renamed from: a */
                    public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                        return AbstractC0852n4.m3219x(this.f3005a, list, c0727a0M2783b, sessionConfigurationCompat, c1421a);
                    }
                });
                this.f3023h = interfaceFutureC11769oM5629a;
                AbstractC15002n.m52414j(interfaceFutureC11769oM5629a, new a(), AbstractC1101a.m4330a());
                return AbstractC15002n.m52423s(this.f3023h);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: j */
    public SessionConfigurationCompat mo3174j(int i11, List list, InterfaceC0810h4.c cVar) {
        this.f3021f = cVar;
        return new SessionConfigurationCompat(i11, list, mo3172b(), new b());
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.a
    /* renamed from: k */
    public InterfaceFutureC11769o mo3175k(final List list, long j11) {
        synchronized (this.f3016a) {
            try {
                if (this.f3028m) {
                    return AbstractC15002n.m52418n(new CancellationException("Opener is disabled"));
                }
                C14992d c14992dM52404f = C14992d.m52400a(AbstractC1123w0.m4436e(list, false, j11, mo3172b(), this.f3020e)).m52404f(new InterfaceC14989a() { // from class: androidx.camera.camera2.internal.j4
                    @Override // p254h1.InterfaceC14989a
                    public final InterfaceFutureC11769o apply(Object obj) {
                        return AbstractC0852n4.m3221z(this.f2976a, list, (List) obj);
                    }
                }, mo3172b());
                this.f3025j = c14992dM52404f;
                return AbstractC15002n.m52423s(c14992dM52404f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: l */
    public int mo3169l(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        AbstractC1614i.m7169h(this.f3022g, "Need to call openCaptureSession before using this API.");
        return this.f3022g.m2795a(list, mo3172b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4
    /* renamed from: m */
    public C0736f mo3170m() {
        AbstractC1614i.m7168g(this.f3022g);
        return this.f3022g;
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: o */
    public void mo3177o(InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(this.f3021f);
        this.f3021f.mo3177o(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: p */
    public void mo3178p(InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(this.f3021f);
        this.f3021f.mo3178p(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: q */
    public void mo3179q(final InterfaceC0810h4 interfaceC0810h4) {
        InterfaceFutureC11769o interfaceFutureC11769o;
        synchronized (this.f3016a) {
            try {
                if (this.f3027l) {
                    interfaceFutureC11769o = null;
                } else {
                    this.f3027l = true;
                    AbstractC1614i.m7169h(this.f3023h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC11769o = this.f3023h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mo3165e();
        if (interfaceFutureC11769o != null) {
            interfaceFutureC11769o.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.i4
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0852n4.m3218w(this.f2959a, interfaceC0810h4);
                }
            }, AbstractC1101a.m4330a());
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: r */
    public void mo2724r(InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(this.f3021f);
        mo3165e();
        this.f3017b.m3027i(this);
        this.f3021f.mo2724r(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: s */
    public void mo2725s(InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(this.f3021f);
        this.f3017b.m3028j(this);
        this.f3021f.mo2725s(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.a
    public boolean stop() {
        boolean z11;
        try {
            synchronized (this.f3016a) {
                try {
                    if (!this.f3028m) {
                        InterfaceFutureC11769o interfaceFutureC11769o = this.f3025j;
                        interfaceFutureC11769o = interfaceFutureC11769o != null ? interfaceFutureC11769o : null;
                        this.f3028m = true;
                    }
                    z11 = !m3224D();
                } finally {
                }
            }
            return z11;
        } finally {
            if (interfaceFutureC11769o != null) {
                interfaceFutureC11769o.cancel(true);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: t */
    public void mo2726t(InterfaceC0810h4 interfaceC0810h4) {
        Objects.requireNonNull(this.f3021f);
        this.f3021f.mo2726t(interfaceC0810h4);
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void m3217A(final InterfaceC0810h4 interfaceC0810h4) {
        InterfaceFutureC11769o interfaceFutureC11769o;
        synchronized (this.f3016a) {
            try {
                if (this.f3029n) {
                    interfaceFutureC11769o = null;
                } else {
                    this.f3029n = true;
                    AbstractC1614i.m7169h(this.f3023h, "Need to call openCaptureSession before using this API.");
                    interfaceFutureC11769o = this.f3023h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceFutureC11769o != null) {
            interfaceFutureC11769o.mo5612b(new Runnable() { // from class: androidx.camera.camera2.internal.k4
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0852n4.m3220y(this.f2988a, interfaceC0810h4);
                }
            }, AbstractC1101a.m4330a());
        }
    }

    @Override // androidx.camera.camera2.internal.InterfaceC0810h4.c
    /* renamed from: v */
    public void mo3180v(InterfaceC0810h4 interfaceC0810h4, Surface surface) {
        Objects.requireNonNull(this.f3021f);
        this.f3021f.mo3180v(interfaceC0810h4, surface);
    }
}
