package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;

/* loaded from: classes3.dex */
public final class SurfaceRequest {

    /* renamed from: p */
    public static final Range f3384p = AbstractC1070p2.f3804a;

    /* renamed from: a */
    public final Object f3385a = new Object();

    /* renamed from: b */
    public final Size f3386b;

    /* renamed from: c */
    public final DynamicRange f3387c;

    /* renamed from: d */
    public final Range f3388d;

    /* renamed from: e */
    public final CameraInternal f3389e;

    /* renamed from: f */
    public final boolean f3390f;

    /* renamed from: g */
    public final InterfaceFutureC11769o f3391g;

    /* renamed from: h */
    public final CallbackToFutureAdapter.C1421a f3392h;

    /* renamed from: i */
    public final InterfaceFutureC11769o f3393i;

    /* renamed from: j */
    public final CallbackToFutureAdapter.C1421a f3394j;

    /* renamed from: k */
    public final CallbackToFutureAdapter.C1421a f3395k;

    /* renamed from: l */
    public final DeferrableSurface f3396l;

    /* renamed from: m */
    public AbstractC0953f f3397m;

    /* renamed from: n */
    public InterfaceC0954g f3398n;

    /* renamed from: o */
    public Executor f3399o;

    public static final class RequestCancelledException extends RuntimeException {
        public RequestCancelledException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    public static abstract class Result {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ResultCode {
        }

        /* renamed from: c */
        public static Result m3717c(int i11, Surface surface) {
            return new C1141j(i11, surface);
        }

        /* renamed from: a */
        public abstract int mo3718a();

        /* renamed from: b */
        public abstract Surface mo3719b();
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$a */
    public class C0948a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f3400a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceFutureC11769o f3401b;

        public C0948a(CallbackToFutureAdapter.C1421a c1421a, InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f3400a = c1421a;
            this.f3401b = interfaceFutureC11769o;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r22) {
            AbstractC1614i.m7170i(this.f3400a.m5632c(null));
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (th2 instanceof RequestCancelledException) {
                AbstractC1614i.m7170i(this.f3401b.cancel(false));
            } else {
                AbstractC1614i.m7170i(this.f3400a.m5632c(null));
            }
        }
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$b */
    public class C0949b extends DeferrableSurface {
        public C0949b(Size size, int i11) {
            super(size, i11);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        /* renamed from: o */
        public InterfaceFutureC11769o mo3721o() {
            return SurfaceRequest.this.f3391g;
        }
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$c */
    public class C0950c implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceFutureC11769o f3404a;

        /* renamed from: b */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f3405b;

        /* renamed from: c */
        public final /* synthetic */ String f3406c;

        public C0950c(InterfaceFutureC11769o interfaceFutureC11769o, CallbackToFutureAdapter.C1421a c1421a, String str) {
            this.f3404a = interfaceFutureC11769o;
            this.f3405b = c1421a;
            this.f3406c = str;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            AbstractC15002n.m52424t(this.f3404a, this.f3405b);
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                this.f3405b.m5632c(null);
                return;
            }
            AbstractC1614i.m7170i(this.f3405b.m5635f(new RequestCancelledException(this.f3406c + " cancelled.", th2)));
        }
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$d */
    public class C0951d implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC1607b f3408a;

        /* renamed from: b */
        public final /* synthetic */ Surface f3409b;

        public C0951d(InterfaceC1607b interfaceC1607b, Surface surface) {
            this.f3408a = interfaceC1607b;
            this.f3409b = surface;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r32) {
            this.f3408a.accept(Result.m3717c(0, this.f3409b));
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            AbstractC1614i.m7171j(th2 instanceof RequestCancelledException, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f3408a.accept(Result.m3717c(1, this.f3409b));
        }
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$e */
    public class C0952e implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ Runnable f3411a;

        public C0952e(Runnable runnable) {
            this.f3411a = runnable;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
            this.f3411a.run();
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
        }
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$f */
    public static abstract class AbstractC0953f {
        /* renamed from: g */
        public static AbstractC0953f m3725g(Rect rect, int i11, int i12, boolean z11, Matrix matrix, boolean z12) {
            return new C1144k(rect, i11, i12, z11, matrix, z12);
        }

        /* renamed from: a */
        public abstract Rect mo3726a();

        /* renamed from: b */
        public abstract int mo3727b();

        /* renamed from: c */
        public abstract Matrix mo3728c();

        /* renamed from: d */
        public abstract int mo3729d();

        /* renamed from: e */
        public abstract boolean mo3730e();

        /* renamed from: f */
        public abstract boolean mo3731f();
    }

    /* renamed from: androidx.camera.core.SurfaceRequest$g */
    public interface InterfaceC0954g {
        /* renamed from: a */
        void mo3732a(AbstractC0953f abstractC0953f);
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, boolean z11, DynamicRange dynamicRange, Range range, Runnable runnable) {
        this.f3386b = size;
        this.f3389e = cameraInternal;
        this.f3390f = z11;
        this.f3387c = dynamicRange;
        this.f3388d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.v1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return SurfaceRequest.m3694b(atomicReference, str, c1421a);
            }
        });
        CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
        this.f3395k = c1421a;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        InterfaceFutureC11769o interfaceFutureC11769oM5629a2 = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.w1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a2) {
                return SurfaceRequest.m3700h(atomicReference2, str, c1421a2);
            }
        });
        this.f3393i = interfaceFutureC11769oM5629a2;
        AbstractC15002n.m52414j(interfaceFutureC11769oM5629a2, new C0948a(c1421a, interfaceFutureC11769oM5629a), AbstractC1101a.m4330a());
        CallbackToFutureAdapter.C1421a c1421a2 = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        InterfaceFutureC11769o interfaceFutureC11769oM5629a3 = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.x1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a3) {
                return SurfaceRequest.m3695c(atomicReference3, str, c1421a3);
            }
        });
        this.f3391g = interfaceFutureC11769oM5629a3;
        this.f3392h = (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference3.get());
        C0949b c0949b = new C0949b(size, 34);
        this.f3396l = c0949b;
        InterfaceFutureC11769o interfaceFutureC11769oM3916k = c0949b.m3916k();
        AbstractC15002n.m52414j(interfaceFutureC11769oM5629a3, new C0950c(interfaceFutureC11769oM3916k, c1421a2, str), AbstractC1101a.m4330a());
        interfaceFutureC11769oM3916k.mo5612b(new Runnable() { // from class: androidx.camera.core.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4137a.f3391g.cancel(true);
            }
        }, AbstractC1101a.m4330a());
        this.f3394j = m3709q(AbstractC1101a.m4330a(), runnable);
    }

    /* renamed from: b */
    public static /* synthetic */ Object m3694b(AtomicReference atomicReference, String str, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return str + "-cancellation";
    }

    /* renamed from: c */
    public static /* synthetic */ Object m3695c(AtomicReference atomicReference, String str, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return str + "-Surface";
    }

    /* renamed from: g */
    public static /* synthetic */ Object m3699g(SurfaceRequest surfaceRequest, AtomicReference atomicReference, CallbackToFutureAdapter.C1421a c1421a) {
        surfaceRequest.getClass();
        atomicReference.set(c1421a);
        return "SurfaceRequest-surface-recreation(" + surfaceRequest.hashCode() + ")";
    }

    /* renamed from: h */
    public static /* synthetic */ Object m3700h(AtomicReference atomicReference, String str, CallbackToFutureAdapter.C1421a c1421a) {
        atomicReference.set(c1421a);
        return str + "-status";
    }

    /* renamed from: j */
    public void m3702j(Executor executor, Runnable runnable) {
        this.f3395k.m5630a(runnable, executor);
    }

    /* renamed from: k */
    public void m3703k() {
        synchronized (this.f3385a) {
            this.f3398n = null;
            this.f3399o = null;
        }
    }

    /* renamed from: l */
    public CameraInternal m3704l() {
        return this.f3389e;
    }

    /* renamed from: m */
    public DeferrableSurface m3705m() {
        return this.f3396l;
    }

    /* renamed from: n */
    public DynamicRange m3706n() {
        return this.f3387c;
    }

    /* renamed from: o */
    public Range m3707o() {
        return this.f3388d;
    }

    /* renamed from: p */
    public Size m3708p() {
        return this.f3386b;
    }

    /* renamed from: q */
    public final CallbackToFutureAdapter.C1421a m3709q(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        AbstractC15002n.m52414j(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.a2
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return SurfaceRequest.m3699g(this.f3440a, atomicReference, c1421a);
            }
        }), new C0952e(runnable), executor);
        return (CallbackToFutureAdapter.C1421a) AbstractC1614i.m7168g((CallbackToFutureAdapter.C1421a) atomicReference.get());
    }

    /* renamed from: r */
    public boolean m3710r() {
        m3716x();
        return this.f3394j.m5632c(null);
    }

    /* renamed from: s */
    public boolean m3711s() {
        return this.f3390f;
    }

    /* renamed from: t */
    public boolean m3712t() {
        return this.f3391g.isDone();
    }

    /* renamed from: u */
    public void m3713u(final Surface surface, Executor executor, final InterfaceC1607b interfaceC1607b) throws ExecutionException, InterruptedException {
        if (this.f3392h.m5632c(surface) || this.f3391g.isCancelled()) {
            AbstractC15002n.m52414j(this.f3393i, new C0951d(interfaceC1607b, surface), executor);
            return;
        }
        AbstractC1614i.m7170i(this.f3391g.isDone());
        try {
            this.f3391g.get();
            executor.execute(new Runnable() { // from class: androidx.camera.core.b2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1607b.accept(SurfaceRequest.Result.m3717c(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.c2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC1607b.accept(SurfaceRequest.Result.m3717c(4, surface));
                }
            });
        }
    }

    /* renamed from: v */
    public void m3714v(Executor executor, final InterfaceC0954g interfaceC0954g) {
        final AbstractC0953f abstractC0953f;
        synchronized (this.f3385a) {
            this.f3398n = interfaceC0954g;
            this.f3399o = executor;
            abstractC0953f = this.f3397m;
        }
        if (abstractC0953f != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.z1
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC0954g.mo3732a(abstractC0953f);
                }
            });
        }
    }

    /* renamed from: w */
    public void m3715w(final AbstractC0953f abstractC0953f) {
        final InterfaceC0954g interfaceC0954g;
        Executor executor;
        synchronized (this.f3385a) {
            this.f3397m = abstractC0953f;
            interfaceC0954g = this.f3398n;
            executor = this.f3399o;
        }
        if (interfaceC0954g == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.core.u1
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC0954g.mo3732a(abstractC0953f);
            }
        });
    }

    /* renamed from: x */
    public boolean m3716x() {
        return this.f3392h.m5635f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }
}
