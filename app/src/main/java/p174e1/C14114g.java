package p174e1;

import androidx.camera.camera2.internal.C0899v;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.Config;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p800z0.C23288a;

/* renamed from: e1.g */
/* loaded from: classes3.dex */
public final class C14114g {

    /* renamed from: c */
    public final C0899v f41705c;

    /* renamed from: d */
    public final Executor f41706d;

    /* renamed from: g */
    public CallbackToFutureAdapter.C1421a f41709g;

    /* renamed from: a */
    public boolean f41703a = false;

    /* renamed from: b */
    public boolean f41704b = false;

    /* renamed from: e */
    public final Object f41707e = new Object();

    /* renamed from: f */
    public C23288a.a f41708f = new C23288a.a();

    public C14114g(C0899v c0899v, Executor executor) {
        this.f41705c = c0899v;
        this.f41706d = executor;
    }

    /* renamed from: a */
    public static /* synthetic */ Object m49860a(final C14114g c14114g, final CallbackToFutureAdapter.C1421a c1421a) {
        c14114g.f41706d.execute(new Runnable() { // from class: e1.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f41701a.m49876q(c1421a);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* renamed from: b */
    public static /* synthetic */ Object m49861b(final C14114g c14114g, final CallbackToFutureAdapter.C1421a c1421a) {
        c14114g.f41706d.execute(new Runnable() { // from class: e1.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f41698a.m49876q(c1421a);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* renamed from: g */
    public InterfaceFutureC11769o m49866g(C14117j c14117j) {
        m49867h(c14117j);
        return AbstractC15002n.m52423s(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: e1.a
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C14114g.m49860a(this.f41694a, c1421a);
            }
        }));
    }

    /* renamed from: h */
    public final void m49867h(C14117j c14117j) {
        synchronized (this.f41707e) {
            this.f41708f.m73676c(c14117j);
        }
    }

    /* renamed from: i */
    public void m49868i(C23288a.a aVar) {
        synchronized (this.f41707e) {
            aVar.m73677d(this.f41708f.mo3562a(), Config.OptionPriority.ALWAYS_OVERRIDE);
        }
    }

    /* renamed from: j */
    public InterfaceFutureC11769o m49869j() {
        m49870k();
        return AbstractC15002n.m52423s(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: e1.c
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C14114g.m49861b(this.f41697a, c1421a);
            }
        }));
    }

    /* renamed from: k */
    public final void m49870k() {
        synchronized (this.f41707e) {
            this.f41708f = new C23288a.a();
        }
    }

    /* renamed from: l */
    public final void m49871l() {
        CallbackToFutureAdapter.C1421a c1421a = this.f41709g;
        if (c1421a != null) {
            c1421a.m5632c(null);
            this.f41709g = null;
        }
    }

    /* renamed from: m */
    public final void m49872m(Exception exc) {
        CallbackToFutureAdapter.C1421a c1421a = this.f41709g;
        if (c1421a != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            c1421a.m5635f(exc);
            this.f41709g = null;
        }
    }

    /* renamed from: n */
    public C23288a m49873n() {
        C23288a c23288aM73675b;
        synchronized (this.f41707e) {
            c23288aM73675b = this.f41708f.m73675b();
        }
        return c23288aM73675b;
    }

    /* renamed from: o */
    public void m49874o(final boolean z11) {
        this.f41706d.execute(new Runnable() { // from class: e1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f41695a.m49875p(z11);
            }
        });
    }

    /* renamed from: p */
    public final void m49875p(boolean z11) {
        if (this.f41703a == z11) {
            return;
        }
        this.f41703a = z11;
        if (!z11) {
            m49872m(new CameraControl.OperationCanceledException("The camera control has became inactive."));
        } else if (this.f41704b) {
            m49877r();
        }
    }

    /* renamed from: q */
    public final void m49876q(CallbackToFutureAdapter.C1421a c1421a) {
        this.f41704b = true;
        m49872m(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f41709g = c1421a;
        if (this.f41703a) {
            m49877r();
        }
    }

    /* renamed from: r */
    public final void m49877r() {
        this.f41705c.m3337i0().mo5612b(new Runnable() { // from class: e1.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f41700a.m49871l();
            }
        }, this.f41706d);
        this.f41704b = false;
    }
}
