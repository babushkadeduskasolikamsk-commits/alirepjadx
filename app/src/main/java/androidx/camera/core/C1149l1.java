package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.AbstractC1041i1;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1014b2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.core.resolutionselector.ResolutionStrategy;
import androidx.core.util.AbstractC1614i;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;
import p420n1.C19311k0;

/* renamed from: androidx.camera.core.l1 */
/* loaded from: classes3.dex */
public final class C1149l1 extends UseCase {

    /* renamed from: x */
    public static final b f4001x = new b();

    /* renamed from: y */
    public static final Executor f4002y = AbstractC1101a.m4333d();

    /* renamed from: p */
    public c f4003p;

    /* renamed from: q */
    public Executor f4004q;

    /* renamed from: r */
    public SessionConfig.C0998b f4005r;

    /* renamed from: s */
    public DeferrableSurface f4006s;

    /* renamed from: t */
    public C19311k0 f4007t;

    /* renamed from: u */
    public SurfaceRequest f4008u;

    /* renamed from: v */
    public SurfaceProcessorNode f4009v;

    /* renamed from: w */
    public SessionConfig.C0999c f4010w;

    /* renamed from: androidx.camera.core.l1$a */
    public static final class a implements InterfaceC1010a3.a, ImageOutputConfig.InterfaceC0996a {

        /* renamed from: a */
        public final C1085t1 f4011a;

        public a() {
            this(C1085t1.m4272V());
        }

        /* renamed from: g */
        public static a m4596g(Config config) {
            return new a(C1085t1.m4273W(config));
        }

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f4011a;
        }

        /* renamed from: f */
        public C1149l1 m4597f() {
            C1014b2 c1014b2Mo3566e = mo3566e();
            AbstractC1041i1.m4138m(c1014b2Mo3566e);
            return new C1149l1(c1014b2Mo3566e);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1014b2 mo3566e() {
            return new C1014b2(C1132y1.m4449U(this.f4011a));
        }

        /* renamed from: i */
        public a m4599i(UseCaseConfigFactory.CaptureType captureType) {
            mo3562a().mo4265o(InterfaceC1010a3.f3617B, captureType);
            return this;
        }

        /* renamed from: j */
        public a m4600j(DynamicRange dynamicRange) {
            mo3562a().mo4265o(InterfaceC1037h1.f3709i, dynamicRange);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public a mo3564c(ResolutionSelector resolutionSelector) {
            mo3562a().mo4265o(ImageOutputConfig.f3582r, resolutionSelector);
            return this;
        }

        /* renamed from: l */
        public a m4602l(int i11) {
            mo3562a().mo4265o(InterfaceC1010a3.f3624x, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: m */
        public a m4603m(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            mo3562a().mo4265o(ImageOutputConfig.f3574j, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: n */
        public a m4604n(Class cls) {
            mo3562a().mo4265o(InterfaceC15248l.f45166G, cls);
            if (mo3562a().mo2769d(InterfaceC15248l.f45165F, null) == null) {
                m4605o(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* renamed from: o */
        public a m4605o(String str) {
            mo3562a().mo4265o(InterfaceC15248l.f45165F, str);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public a mo3565d(Size size) {
            mo3562a().mo4265o(ImageOutputConfig.f3578n, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public a mo3563b(int i11) {
            mo3562a().mo4265o(ImageOutputConfig.f3575k, Integer.valueOf(i11));
            mo3562a().mo4265o(ImageOutputConfig.f3576l, Integer.valueOf(i11));
            return this;
        }

        public a(C1085t1 c1085t1) {
            this.f4011a = c1085t1;
            Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
            if (cls != null && !cls.equals(C1149l1.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            m4599i(UseCaseConfigFactory.CaptureType.PREVIEW);
            m4604n(C1149l1.class);
            Config.AbstractC0993a abstractC0993a = ImageOutputConfig.f3577m;
            if (((Integer) c1085t1.mo2769d(abstractC0993a, -1)).intValue() == -1) {
                c1085t1.mo4265o(abstractC0993a, 2);
            }
        }
    }

    /* renamed from: androidx.camera.core.l1$b */
    public static final class b {

        /* renamed from: a */
        public static final ResolutionSelector f4012a;

        /* renamed from: b */
        public static final C1014b2 f4013b;

        /* renamed from: c */
        public static final DynamicRange f4014c;

        static {
            ResolutionSelector resolutionSelectorM4697a = new ResolutionSelector.C1180a().m4699d(AspectRatioStrategy.f4080c).m4701f(ResolutionStrategy.f4092c).m4697a();
            f4012a = resolutionSelectorM4697a;
            DynamicRange dynamicRange = DynamicRange.f3304c;
            f4014c = dynamicRange;
            f4013b = new a().m4602l(2).m4603m(0).mo3564c(resolutionSelectorM4697a).m4600j(dynamicRange).mo3566e();
        }

        /* renamed from: a */
        public C1014b2 m4608a() {
            return f4013b;
        }
    }

    /* renamed from: androidx.camera.core.l1$c */
    public interface c {
        /* renamed from: a */
        void mo4609a(SurfaceRequest surfaceRequest);
    }

    public C1149l1(C1014b2 c1014b2) {
        super(c1014b2);
        this.f4004q = f4002y;
    }

    /* renamed from: a0 */
    public static /* synthetic */ void m4584a0(C1149l1 c1149l1, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (c1149l1.m3756g() == null) {
            return;
        }
        c1149l1.m4595l0((C1014b2) c1149l1.m3759j(), c1149l1.m3754e());
        c1149l1.m3739G();
    }

    /* renamed from: d0 */
    private void m4586d0() {
        SessionConfig.C0999c c0999c = this.f4010w;
        if (c0999c != null) {
            c0999c.m4006b();
            this.f4010w = null;
        }
        DeferrableSurface deferrableSurface = this.f4006s;
        if (deferrableSurface != null) {
            deferrableSurface.mo3909d();
            this.f4006s = null;
        }
        SurfaceProcessorNode surfaceProcessorNode = this.f4009v;
        if (surfaceProcessorNode != null) {
            surfaceProcessorNode.m4622f();
            this.f4009v = null;
        }
        C19311k0 c19311k0 = this.f4007t;
        if (c19311k0 != null) {
            c19311k0.m61975i();
            this.f4007t = null;
        }
        this.f4008u = null;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: L */
    public InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        aVar.mo3562a().mo4265o(InterfaceC1037h1.f3708h, 34);
        return aVar.mo3566e();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: O */
    public AbstractC1070p2 mo3538O(Config config) {
        this.f4005r.m3987g(config);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f4005r.m3995o()}));
        return m3754e().mo4151g().mo4155d(config).mo4152a();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: P */
    public AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        m4595l0((C1014b2) m3759j(), abstractC1070p2);
        return abstractC1070p2;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: Q */
    public void mo3540Q() {
        m4586d0();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: V */
    public void mo3542V(Rect rect) {
        super.mo3542V(rect);
        m4591h0();
    }

    /* renamed from: c0 */
    public final void m4587c0(SessionConfig.C0998b c0998b, AbstractC1070p2 abstractC1070p2) {
        if (this.f4003p != null) {
            c0998b.m3993m(this.f4006s, abstractC1070p2.mo4146b(), m3764p(), m3762n());
        }
        SessionConfig.C0999c c0999c = this.f4010w;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: androidx.camera.core.k1
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                C1149l1.m4584a0(this.f3999a, sessionConfig, sessionError);
            }
        });
        this.f4010w = c0999c2;
        c0998b.m3999t(c0999c2);
    }

    /* renamed from: e0 */
    public final SessionConfig.C0998b m4588e0(C1014b2 c1014b2, AbstractC1070p2 abstractC1070p2) {
        AbstractC1116o.m4401a();
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        CameraInternal cameraInternal = cameraInternalM3756g;
        m4586d0();
        AbstractC1614i.m7170i(this.f4007t == null);
        Matrix matrixM3770v = m3770v();
        boolean zMo2642o = cameraInternal.mo2642o();
        Rect rectM4589f0 = m4589f0(abstractC1070p2.mo4149e());
        Objects.requireNonNull(rectM4589f0);
        this.f4007t = new C19311k0(1, 34, abstractC1070p2, matrixM3770v, zMo2642o, rectM4589f0, m3766r(cameraInternal, m3735C(cameraInternal)), m3753d(), m4594k0(cameraInternal));
        m3760l();
        this.f4007t.m61971e(new Runnable() { // from class: androidx.camera.core.i1
            @Override // java.lang.Runnable
            public final void run() {
                this.f3548a.m3739G();
            }
        });
        SurfaceRequest surfaceRequestM61977k = this.f4007t.m61977k(cameraInternal);
        this.f4008u = surfaceRequestM61977k;
        this.f4006s = surfaceRequestM61977k.m3705m();
        if (this.f4003p != null) {
            m4590g0();
        }
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(c1014b2, abstractC1070p2.mo4149e());
        c0998bM3979q.m4000u(abstractC1070p2.mo4147c());
        c0998bM3979q.m4004y(c1014b2.mo2756A());
        if (abstractC1070p2.mo4148d() != null) {
            c0998bM3979q.m3987g(abstractC1070p2.mo4148d());
        }
        m4587c0(c0998bM3979q, abstractC1070p2);
        return c0998bM3979q;
    }

    /* renamed from: f0 */
    public final Rect m4589f0(Size size) {
        if (m3733A() != null) {
            return m3733A();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* renamed from: g0 */
    public final void m4590g0() {
        m4591h0();
        final c cVar = (c) AbstractC1614i.m7168g(this.f4003p);
        final SurfaceRequest surfaceRequest = (SurfaceRequest) AbstractC1614i.m7168g(this.f4008u);
        this.f4004q.execute(new Runnable() { // from class: androidx.camera.core.j1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo4609a(surfaceRequest);
            }
        });
    }

    /* renamed from: h0 */
    public final void m4591h0() {
        CameraInternal cameraInternalM3756g = m3756g();
        C19311k0 c19311k0 = this.f4007t;
        if (cameraInternalM3756g == null || c19311k0 == null) {
            return;
        }
        c19311k0.m61992z(m3766r(cameraInternalM3756g, m3735C(cameraInternalM3756g)), m3753d());
    }

    /* renamed from: i0 */
    public void m4592i0(c cVar) {
        m4593j0(f4002y, cVar);
    }

    /* renamed from: j0 */
    public void m4593j0(Executor executor, c cVar) {
        AbstractC1116o.m4401a();
        if (cVar == null) {
            this.f4003p = null;
            m3738F();
            return;
        }
        this.f4003p = cVar;
        this.f4004q = executor;
        if (m3755f() != null) {
            m4595l0((C1014b2) m3759j(), m3754e());
            m3739G();
        }
        m3737E();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: k */
    public InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory) {
        b bVar = f4001x;
        Config configMo3158a = useCaseConfigFactory.mo3158a(bVar.m4608a().mo2762L(), 1);
        if (z11) {
            configMo3158a = AbstractC1060n0.m4208b(configMo3158a, bVar.m4608a());
        }
        if (configMo3158a == null) {
            return null;
        }
        return mo3556z(configMo3158a).mo3566e();
    }

    /* renamed from: k0 */
    public final boolean m4594k0(CameraInternal cameraInternal) {
        return cameraInternal.mo2642o() && m3735C(cameraInternal);
    }

    /* renamed from: l0 */
    public final void m4595l0(C1014b2 c1014b2, AbstractC1070p2 abstractC1070p2) {
        SessionConfig.C0998b c0998bM4588e0 = m4588e0(c1014b2, abstractC1070p2);
        this.f4005r = c0998bM4588e0;
        m3747X(AbstractC0958a0.m3789a(new Object[]{c0998bM4588e0.m3995o()}));
    }

    public String toString() {
        return "Preview:" + m3763o();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: x */
    public Set mo3616x() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: z */
    public InterfaceC1010a3.a mo3556z(Config config) {
        return a.m4596g(config);
    }
}
