package p420n1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14989a;
import p315j$.util.Objects;
import p420n1.C19311k0;

/* renamed from: n1.k0 */
/* loaded from: classes3.dex */
public class C19311k0 {

    /* renamed from: a */
    public final int f56550a;

    /* renamed from: b */
    public final Matrix f56551b;

    /* renamed from: c */
    public final boolean f56552c;

    /* renamed from: d */
    public final Rect f56553d;

    /* renamed from: e */
    public final boolean f56554e;

    /* renamed from: f */
    public final int f56555f;

    /* renamed from: g */
    public final AbstractC1070p2 f56556g;

    /* renamed from: h */
    public int f56557h;

    /* renamed from: i */
    public int f56558i;

    /* renamed from: k */
    public SurfaceRequest f56560k;

    /* renamed from: l */
    public a f56561l;

    /* renamed from: j */
    public boolean f56559j = false;

    /* renamed from: m */
    public final Set f56562m = new HashSet();

    /* renamed from: n */
    public boolean f56563n = false;

    /* renamed from: o */
    public final List f56564o = new ArrayList();

    /* renamed from: n1.k0$a */
    public static class a extends DeferrableSurface {

        /* renamed from: o */
        public final InterfaceFutureC11769o f56565o;

        /* renamed from: p */
        public CallbackToFutureAdapter.C1421a f56566p;

        /* renamed from: q */
        public DeferrableSurface f56567q;

        /* renamed from: r */
        public C19317n0 f56568r;

        public a(Size size, int i11) {
            super(size, i11);
            this.f56565o = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: n1.i0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C19311k0.a.m61994r(this.f56545a, c1421a);
                }
            });
        }

        /* renamed from: q */
        public static /* synthetic */ void m61993q(a aVar) {
            C19317n0 c19317n0 = aVar.f56568r;
            if (c19317n0 != null) {
                c19317n0.m62003h();
            }
            if (aVar.f56567q == null) {
                aVar.f56566p.m5633d();
            }
        }

        /* renamed from: r */
        public static /* synthetic */ Object m61994r(a aVar, CallbackToFutureAdapter.C1421a c1421a) {
            aVar.f56566p = c1421a;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        /* renamed from: d */
        public void mo3909d() {
            super.mo3909d();
            AbstractC1116o.m4404d(new Runnable() { // from class: n1.h0
                @Override // java.lang.Runnable
                public final void run() {
                    C19311k0.a.m61993q(this.f56542a);
                }
            });
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        /* renamed from: o */
        public InterfaceFutureC11769o mo3721o() {
            return this.f56565o;
        }

        /* renamed from: s */
        public boolean m61995s() {
            AbstractC1116o.m4401a();
            return this.f56567q == null && !m3918m();
        }

        /* renamed from: t */
        public void m61996t(C19317n0 c19317n0) {
            AbstractC1614i.m7171j(this.f56568r == null, "Consumer can only be linked once.");
            this.f56568r = c19317n0;
        }

        /* renamed from: u */
        public boolean m61997u(final DeferrableSurface deferrableSurface, Runnable runnable) {
            AbstractC1116o.m4401a();
            AbstractC1614i.m7168g(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f56567q;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            AbstractC1614i.m7171j(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            AbstractC1614i.m7163b(m3913h().equals(deferrableSurface.m3913h()), String.format("The provider's size(%s) must match the parent(%s)", m3913h(), deferrableSurface.m3913h()));
            AbstractC1614i.m7163b(m3914i() == deferrableSurface.m3914i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(m3914i()), Integer.valueOf(deferrableSurface.m3914i())));
            AbstractC1614i.m7171j(!m3918m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f56567q = deferrableSurface;
            AbstractC15002n.m52424t(deferrableSurface.m3915j(), this.f56566p);
            deferrableSurface.m3917l();
            m3916k().mo5612b(new Runnable() { // from class: n1.j0
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.m3910e();
                }
            }, AbstractC1101a.m4330a());
            deferrableSurface.m3911f().mo5612b(runnable, AbstractC1101a.m4333d());
            return true;
        }
    }

    public C19311k0(int i11, int i12, AbstractC1070p2 abstractC1070p2, Matrix matrix, boolean z11, Rect rect, int i13, int i14, boolean z12) {
        this.f56555f = i11;
        this.f56550a = i12;
        this.f56556g = abstractC1070p2;
        this.f56551b = matrix;
        this.f56552c = z11;
        this.f56553d = rect;
        this.f56558i = i13;
        this.f56557h = i14;
        this.f56554e = z12;
        this.f56561l = new a(abstractC1070p2.mo4149e(), i12);
    }

    /* renamed from: a */
    public static /* synthetic */ void m61967a(final C19311k0 c19311k0) {
        c19311k0.getClass();
        AbstractC1101a.m4333d().execute(new Runnable() { // from class: n1.f0
            @Override // java.lang.Runnable
            public final void run() {
                C19311k0.m61968b(this.f56537a);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m61968b(C19311k0 c19311k0) {
        if (c19311k0.f56563n) {
            return;
        }
        c19311k0.m61988v();
    }

    /* renamed from: c */
    public static /* synthetic */ void m61969c(C19311k0 c19311k0, int i11, int i12) {
        boolean z11;
        boolean z12 = true;
        if (c19311k0.f56558i != i11) {
            c19311k0.f56558i = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        if (c19311k0.f56557h != i12) {
            c19311k0.f56557h = i12;
        } else {
            z12 = z11;
        }
        if (z12) {
            c19311k0.m61990x();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceFutureC11769o m61970d(C19311k0 c19311k0, final a aVar, int i11, SurfaceOutput.AbstractC0947a abstractC0947a, SurfaceOutput.AbstractC0947a abstractC0947a2, Surface surface) {
        c19311k0.getClass();
        AbstractC1614i.m7168g(surface);
        try {
            aVar.m3917l();
            C19317n0 c19317n0 = new C19317n0(surface, c19311k0.m61986t(), i11, c19311k0.f56556g.mo4149e(), abstractC0947a, abstractC0947a2, c19311k0.f56551b);
            c19317n0.m62002g().mo5612b(new Runnable() { // from class: n1.g0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m3910e();
                }
            }, AbstractC1101a.m4330a());
            aVar.m61996t(c19317n0);
            return AbstractC15002n.m52420p(c19317n0);
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            return AbstractC15002n.m52418n(e11);
        }
    }

    /* renamed from: e */
    public void m61971e(Runnable runnable) {
        AbstractC1116o.m4401a();
        m61974h();
        this.f56562m.add(runnable);
    }

    /* renamed from: f */
    public void m61972f(InterfaceC1607b interfaceC1607b) {
        AbstractC1614i.m7168g(interfaceC1607b);
        this.f56564o.add(interfaceC1607b);
    }

    /* renamed from: g */
    public final void m61973g() {
        AbstractC1614i.m7171j(!this.f56559j, "Consumer can only be linked once.");
        this.f56559j = true;
    }

    /* renamed from: h */
    public final void m61974h() {
        AbstractC1614i.m7171j(!this.f56563n, "Edge is already closed.");
    }

    /* renamed from: i */
    public final void m61975i() {
        AbstractC1116o.m4401a();
        this.f56561l.mo3909d();
        this.f56563n = true;
    }

    /* renamed from: j */
    public InterfaceFutureC11769o m61976j(final int i11, final SurfaceOutput.AbstractC0947a abstractC0947a, final SurfaceOutput.AbstractC0947a abstractC0947a2) {
        AbstractC1116o.m4401a();
        m61974h();
        m61973g();
        final a aVar = this.f56561l;
        return AbstractC15002n.m52429y(aVar.m3915j(), new InterfaceC14989a() { // from class: n1.e0
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                return C19311k0.m61970d(this.f56529a, aVar, i11, abstractC0947a, abstractC0947a2, (Surface) obj);
            }
        }, AbstractC1101a.m4333d());
    }

    /* renamed from: k */
    public SurfaceRequest m61977k(CameraInternal cameraInternal) {
        return m61978l(cameraInternal, true);
    }

    /* renamed from: l */
    public SurfaceRequest m61978l(CameraInternal cameraInternal, boolean z11) {
        AbstractC1116o.m4401a();
        m61974h();
        SurfaceRequest surfaceRequest = new SurfaceRequest(this.f56556g.mo4149e(), cameraInternal, z11, this.f56556g.mo4146b(), this.f56556g.mo4147c(), new Runnable() { // from class: n1.a0
            @Override // java.lang.Runnable
            public final void run() {
                C19311k0.m61967a(this.f56509a);
            }
        });
        try {
            final DeferrableSurface deferrableSurfaceM3705m = surfaceRequest.m3705m();
            a aVar = this.f56561l;
            Objects.requireNonNull(aVar);
            if (aVar.m61997u(deferrableSurfaceM3705m, new RunnableC19293b0(aVar))) {
                InterfaceFutureC11769o interfaceFutureC11769oM3916k = aVar.m3916k();
                Objects.requireNonNull(deferrableSurfaceM3705m);
                interfaceFutureC11769oM3916k.mo5612b(new Runnable() { // from class: n1.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurfaceM3705m.mo3909d();
                    }
                }, AbstractC1101a.m4330a());
            }
            this.f56560k = surfaceRequest;
            m61990x();
            return surfaceRequest;
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            throw new AssertionError("Surface is somehow already closed", e11);
        } catch (RuntimeException e12) {
            surfaceRequest.m3716x();
            throw e12;
        }
    }

    /* renamed from: m */
    public final void m61979m() {
        AbstractC1116o.m4401a();
        m61974h();
        this.f56561l.mo3909d();
    }

    /* renamed from: n */
    public Rect m61980n() {
        return this.f56553d;
    }

    /* renamed from: o */
    public DeferrableSurface m61981o() {
        AbstractC1116o.m4401a();
        m61974h();
        m61973g();
        return this.f56561l;
    }

    /* renamed from: p */
    public int m61982p() {
        return this.f56550a;
    }

    /* renamed from: q */
    public int m61983q() {
        return this.f56558i;
    }

    /* renamed from: r */
    public Matrix m61984r() {
        return this.f56551b;
    }

    /* renamed from: s */
    public AbstractC1070p2 m61985s() {
        return this.f56556g;
    }

    /* renamed from: t */
    public int m61986t() {
        return this.f56555f;
    }

    /* renamed from: u */
    public boolean m61987u() {
        return this.f56552c;
    }

    /* renamed from: v */
    public void m61988v() {
        AbstractC1116o.m4401a();
        m61974h();
        if (this.f56561l.m61995s()) {
            return;
        }
        this.f56559j = false;
        this.f56561l.mo3909d();
        this.f56561l = new a(this.f56556g.mo4149e(), this.f56550a);
        Iterator it = this.f56562m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* renamed from: w */
    public boolean m61989w() {
        return this.f56554e;
    }

    /* renamed from: x */
    public final void m61990x() {
        AbstractC1116o.m4401a();
        SurfaceRequest.AbstractC0953f abstractC0953fM3725g = SurfaceRequest.AbstractC0953f.m3725g(this.f56553d, this.f56558i, this.f56557h, m61987u(), this.f56551b, this.f56554e);
        SurfaceRequest surfaceRequest = this.f56560k;
        if (surfaceRequest != null) {
            surfaceRequest.m3715w(abstractC0953fM3725g);
        }
        Iterator it = this.f56564o.iterator();
        while (it.hasNext()) {
            ((InterfaceC1607b) it.next()).accept(abstractC0953fM3725g);
        }
    }

    /* renamed from: y */
    public void m61991y(DeferrableSurface deferrableSurface) {
        AbstractC1116o.m4401a();
        m61974h();
        a aVar = this.f56561l;
        Objects.requireNonNull(aVar);
        aVar.m61997u(deferrableSurface, new RunnableC19293b0(aVar));
    }

    /* renamed from: z */
    public void m61992z(final int i11, final int i12) {
        AbstractC1116o.m4404d(new Runnable() { // from class: n1.d0
            @Override // java.lang.Runnable
            public final void run() {
                C19311k0.m61969c(this.f56523a, i11, i12);
            }
        });
    }
}
