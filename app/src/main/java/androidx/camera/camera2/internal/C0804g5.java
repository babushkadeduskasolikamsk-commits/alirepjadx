package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.camera2.internal.C0899v;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraControl;
import androidx.camera.core.InterfaceC0977e2;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p285i1.AbstractC15241e;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.g5 */
/* loaded from: classes3.dex */
public final class C0804g5 {

    /* renamed from: a */
    public final C0899v f2921a;

    /* renamed from: b */
    public final Executor f2922b;

    /* renamed from: c */
    public final C0811h5 f2923c;

    /* renamed from: d */
    public final C2141c0 f2924d;

    /* renamed from: e */
    public final b f2925e;

    /* renamed from: f */
    public boolean f2926f = false;

    /* renamed from: g */
    public C0899v.c f2927g = new a();

    /* renamed from: androidx.camera.camera2.internal.g5$a */
    public class a implements C0899v.c {
        public a() {
        }

        @Override // androidx.camera.camera2.internal.C0899v.c
        /* renamed from: a */
        public boolean mo3147a(TotalCaptureResult totalCaptureResult) {
            C0804g5.this.f2925e.mo2740a(totalCaptureResult);
            return false;
        }
    }

    /* renamed from: androidx.camera.camera2.internal.g5$b */
    public interface b {
        /* renamed from: a */
        void mo2740a(TotalCaptureResult totalCaptureResult);

        /* renamed from: b */
        void mo2741b(float f11, CallbackToFutureAdapter.C1421a c1421a);

        /* renamed from: c */
        void mo2742c(C23288a.a aVar);

        /* renamed from: d */
        void mo2743d();

        /* renamed from: e */
        Rect mo2744e();

        float getMaxZoom();

        float getMinZoom();
    }

    public C0804g5(C0899v c0899v, C0776z c0776z, Executor executor) {
        this.f2921a = c0899v;
        this.f2922b = executor;
        b bVarM3135f = m3135f(c0776z);
        this.f2925e = bVarM3135f;
        C0811h5 c0811h5 = new C0811h5(bVarM3135f.getMaxZoom(), bVarM3135f.getMinZoom());
        this.f2923c = c0811h5;
        c0811h5.m3188h(1.0f);
        this.f2924d = new C2141c0(AbstractC15241e.m53110f(c0811h5));
        c0899v.m3346z(this.f2927g);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m3133c(final C0804g5 c0804g5, final InterfaceC0977e2 interfaceC0977e2, final CallbackToFutureAdapter.C1421a c1421a) {
        c0804g5.f2922b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f5
            @Override // java.lang.Runnable
            public final void run() {
                this.f2885a.m3145o(c1421a, interfaceC0977e2);
            }
        });
        return "setLinearZoom";
    }

    /* renamed from: d */
    public static /* synthetic */ Object m3134d(final C0804g5 c0804g5, final InterfaceC0977e2 interfaceC0977e2, final CallbackToFutureAdapter.C1421a c1421a) {
        c0804g5.f2922b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.e5
            @Override // java.lang.Runnable
            public final void run() {
                this.f2864a.m3145o(c1421a, interfaceC0977e2);
            }
        });
        return "setZoomRatio";
    }

    /* renamed from: f */
    public static b m3135f(C0776z c0776z) {
        return m3138k(c0776z) ? new C0719c(c0776z) : new C0788e3(c0776z);
    }

    /* renamed from: h */
    public static InterfaceC0977e2 m3136h(C0776z c0776z) {
        b bVarM3135f = m3135f(c0776z);
        C0811h5 c0811h5 = new C0811h5(bVarM3135f.getMaxZoom(), bVarM3135f.getMinZoom());
        c0811h5.m3188h(1.0f);
        return AbstractC15241e.m53110f(c0811h5);
    }

    /* renamed from: i */
    public static Range m3137i(C0776z c0776z) {
        try {
            return (Range) c0776z.m3007a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e11) {
            AbstractC0967c1.m3818m("ZoomControl", "AssertionError, fail to get camera characteristic.", e11);
            return null;
        }
    }

    /* renamed from: k */
    public static boolean m3138k(C0776z c0776z) {
        return Build.VERSION.SDK_INT >= 30 && m3137i(c0776z) != null;
    }

    /* renamed from: e */
    public void m3139e(C23288a.a aVar) {
        this.f2925e.mo2742c(aVar);
    }

    /* renamed from: g */
    public Rect m3140g() {
        return this.f2925e.mo2744e();
    }

    /* renamed from: j */
    public LiveData m3141j() {
        return this.f2924d;
    }

    /* renamed from: l */
    public void m3142l(boolean z11) {
        InterfaceC0977e2 interfaceC0977e2M53110f;
        if (this.f2926f == z11) {
            return;
        }
        this.f2926f = z11;
        if (z11) {
            return;
        }
        synchronized (this.f2923c) {
            this.f2923c.m3188h(1.0f);
            interfaceC0977e2M53110f = AbstractC15241e.m53110f(this.f2923c);
        }
        m3146p(interfaceC0977e2M53110f);
        this.f2925e.mo2743d();
        this.f2921a.m3339j0();
    }

    /* renamed from: m */
    public InterfaceFutureC11769o m3143m(float f11) {
        final InterfaceC0977e2 interfaceC0977e2M53110f;
        synchronized (this.f2923c) {
            try {
                this.f2923c.m3187g(f11);
                interfaceC0977e2M53110f = AbstractC15241e.m53110f(this.f2923c);
            } catch (IllegalArgumentException e11) {
                return AbstractC15002n.m52418n(e11);
            }
        }
        m3146p(interfaceC0977e2M53110f);
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.d5
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0804g5.m3133c(this.f2846a, interfaceC0977e2M53110f, c1421a);
            }
        });
    }

    /* renamed from: n */
    public InterfaceFutureC11769o m3144n(float f11) {
        final InterfaceC0977e2 interfaceC0977e2M53110f;
        synchronized (this.f2923c) {
            try {
                this.f2923c.m3188h(f11);
                interfaceC0977e2M53110f = AbstractC15241e.m53110f(this.f2923c);
            } catch (IllegalArgumentException e11) {
                return AbstractC15002n.m52418n(e11);
            }
        }
        m3146p(interfaceC0977e2M53110f);
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.camera2.internal.c5
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C0804g5.m3134d(this.f2691a, interfaceC0977e2M53110f, c1421a);
            }
        });
    }

    /* renamed from: o */
    public final void m3145o(CallbackToFutureAdapter.C1421a c1421a, InterfaceC0977e2 interfaceC0977e2) {
        InterfaceC0977e2 interfaceC0977e2M53110f;
        if (this.f2926f) {
            this.f2925e.mo2741b(interfaceC0977e2.mo3184d(), c1421a);
            this.f2921a.m3339j0();
            return;
        }
        synchronized (this.f2923c) {
            this.f2923c.m3188h(1.0f);
            interfaceC0977e2M53110f = AbstractC15241e.m53110f(this.f2923c);
        }
        m3146p(interfaceC0977e2M53110f);
        c1421a.m5635f(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    /* renamed from: p */
    public final void m3146p(InterfaceC0977e2 interfaceC0977e2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f2924d.mo10283o(interfaceC0977e2);
        } else {
            this.f2924d.mo10281m(interfaceC0977e2);
        }
    }
}
