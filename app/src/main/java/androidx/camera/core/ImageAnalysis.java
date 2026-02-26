package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.AbstractC1041i1;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1025e1;
import androidx.camera.core.impl.C1049k1;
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
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.core.resolutionselector.ResolutionStrategy;
import androidx.core.util.AbstractC1614i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import p285i1.InterfaceC15248l;
import p285i1.InterfaceC15250n;
import p315j$.util.Objects;
import p405m1.AbstractC19013c;
import p504q1.InterfaceC20343a;

/* loaded from: classes3.dex */
public final class ImageAnalysis extends UseCase {

    /* renamed from: v */
    public static final C0934c f3322v = new C0934c();

    /* renamed from: w */
    public static final Boolean f3323w = null;

    /* renamed from: p */
    public final AbstractC0988i0 f3324p;

    /* renamed from: q */
    public final Object f3325q;

    /* renamed from: r */
    public InterfaceC0932a f3326r;

    /* renamed from: s */
    public SessionConfig.C0998b f3327s;

    /* renamed from: t */
    public DeferrableSurface f3328t;

    /* renamed from: u */
    public SessionConfig.C0999c f3329u;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BackpressureStrategy {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OutputImageFormat {
    }

    /* renamed from: androidx.camera.core.ImageAnalysis$a */
    public interface InterfaceC0932a {
        /* renamed from: a */
        Size mo3557a();

        /* renamed from: b */
        int mo3558b();

        /* renamed from: c */
        void mo3559c(Matrix matrix);

        /* renamed from: d */
        void mo3560d(InterfaceC1197x0 interfaceC1197x0);
    }

    /* renamed from: androidx.camera.core.ImageAnalysis$b */
    public static final class C0933b implements ImageOutputConfig.InterfaceC0996a, InterfaceC1010a3.a {

        /* renamed from: a */
        public final C1085t1 f3330a;

        public C0933b() {
            this(C1085t1.m4272V());
        }

        /* renamed from: g */
        public static C0933b m3561g(Config config) {
            return new C0933b(C1085t1.m4273W(config));
        }

        @Override // androidx.camera.core.InterfaceC1193w
        /* renamed from: a */
        public InterfaceC1081s1 mo3562a() {
            return this.f3330a;
        }

        /* renamed from: f */
        public ImageAnalysis m3567f() {
            C1025e1 c1025e1Mo3566e = mo3566e();
            AbstractC1041i1.m4138m(c1025e1Mo3566e);
            return new ImageAnalysis(c1025e1Mo3566e);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1025e1 mo3566e() {
            return new C1025e1(C1132y1.m4449U(this.f3330a));
        }

        /* renamed from: i */
        public C0933b m3569i(Executor executor) {
            mo3562a().mo4265o(InterfaceC15250n.f45167H, executor);
            return this;
        }

        /* renamed from: j */
        public C0933b m3570j(int i11) {
            mo3562a().mo4265o(C1025e1.f3662J, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: k */
        public C0933b m3571k(UseCaseConfigFactory.CaptureType captureType) {
            mo3562a().mo4265o(InterfaceC1010a3.f3617B, captureType);
            return this;
        }

        /* renamed from: l */
        public C0933b m3572l(Size size) {
            mo3562a().mo4265o(ImageOutputConfig.f3579o, size);
            return this;
        }

        /* renamed from: m */
        public C0933b m3573m(DynamicRange dynamicRange) {
            if (!Objects.equals(DynamicRange.f3305d, dynamicRange)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            mo3562a().mo4265o(InterfaceC1037h1.f3709i, dynamicRange);
            return this;
        }

        /* renamed from: n */
        public C0933b m3574n(int i11) {
            mo3562a().mo4265o(C1025e1.f3663K, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: o */
        public C0933b m3575o(int i11) {
            mo3562a().mo4265o(C1025e1.f3665M, Integer.valueOf(i11));
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public C0933b mo3564c(ResolutionSelector resolutionSelector) {
            mo3562a().mo4265o(ImageOutputConfig.f3582r, resolutionSelector);
            return this;
        }

        /* renamed from: q */
        public C0933b m3577q(int i11) {
            mo3562a().mo4265o(InterfaceC1010a3.f3624x, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: r */
        public C0933b m3578r(int i11) {
            if (i11 == -1) {
                i11 = 0;
            }
            mo3562a().mo4265o(ImageOutputConfig.f3574j, Integer.valueOf(i11));
            return this;
        }

        /* renamed from: s */
        public C0933b m3579s(Class cls) {
            mo3562a().mo4265o(InterfaceC15248l.f45166G, cls);
            if (mo3562a().mo2769d(InterfaceC15248l.f45165F, null) == null) {
                m3580t(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* renamed from: t */
        public C0933b m3580t(String str) {
            mo3562a().mo4265o(InterfaceC15248l.f45165F, str);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public C0933b mo3565d(Size size) {
            mo3562a().mo4265o(ImageOutputConfig.f3578n, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.InterfaceC0996a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public C0933b mo3563b(int i11) {
            mo3562a().mo4265o(ImageOutputConfig.f3575k, Integer.valueOf(i11));
            return this;
        }

        public C0933b(C1085t1 c1085t1) {
            this.f3330a = c1085t1;
            Class cls = (Class) c1085t1.mo2769d(InterfaceC15248l.f45166G, null);
            if (cls == null || cls.equals(ImageAnalysis.class)) {
                m3571k(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
                m3579s(ImageAnalysis.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* renamed from: androidx.camera.core.ImageAnalysis$c */
    public static final class C0934c {

        /* renamed from: a */
        public static final Size f3331a;

        /* renamed from: b */
        public static final DynamicRange f3332b;

        /* renamed from: c */
        public static final ResolutionSelector f3333c;

        /* renamed from: d */
        public static final C1025e1 f3334d;

        static {
            Size size = new Size(640, 480);
            f3331a = size;
            DynamicRange dynamicRange = DynamicRange.f3305d;
            f3332b = dynamicRange;
            ResolutionSelector resolutionSelectorM4697a = new ResolutionSelector.C1180a().m4699d(AspectRatioStrategy.f4080c).m4701f(new ResolutionStrategy(AbstractC19013c.f55385c, 1)).m4697a();
            f3333c = resolutionSelectorM4697a;
            f3334d = new C0933b().m3572l(size).m3577q(1).m3578r(0).mo3564c(resolutionSelectorM4697a).m3573m(dynamicRange).mo3566e();
        }

        /* renamed from: a */
        public C1025e1 m3583a() {
            return f3334d;
        }
    }

    public ImageAnalysis(C1025e1 c1025e1) {
        super(c1025e1);
        this.f3325q = new Object();
        if (((C1025e1) m3759j()).m4072T(0) == 1) {
            this.f3324p = new C1142j0();
        } else {
            this.f3324p = new C1145k0(c1025e1.m4071S(AbstractC1101a.m4331b()));
        }
        this.f3324p.m3883r(m3550k0());
        this.f3324p.m3884s(m3552m0());
    }

    /* renamed from: a0 */
    public static /* synthetic */ void m3532a0(ImageAnalysis imageAnalysis, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (imageAnalysis.m3756g() == null) {
            return;
        }
        imageAnalysis.m3544f0();
        imageAnalysis.f3324p.mo3875g();
        SessionConfig.C0998b c0998bM3545g0 = imageAnalysis.m3545g0(imageAnalysis.m3758i(), (C1025e1) imageAnalysis.m3759j(), (AbstractC1070p2) AbstractC1614i.m7168g(imageAnalysis.m3754e()));
        imageAnalysis.f3327s = c0998bM3545g0;
        imageAnalysis.m3747X(AbstractC0958a0.m3789a(new Object[]{c0998bM3545g0.m3995o()}));
        imageAnalysis.m3739G();
    }

    /* renamed from: b0 */
    public static /* synthetic */ void m3533b0(C1176q1 c1176q1, C1176q1 c1176q12) {
        c1176q1.m4684j();
        if (c1176q12 != null) {
            c1176q12.m4684j();
        }
    }

    /* renamed from: d0 */
    public static /* synthetic */ List m3535d0(Size size, List list, int i11) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: J */
    public void mo3536J() {
        this.f3324p.m3874f();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: L */
    public InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        final Size sizeMo3557a;
        Boolean boolM3548j0 = m3548j0();
        boolean zM4099a = interfaceC1012b0.mo3252g().m4099a(OnePixelShiftQuirk.class);
        AbstractC0988i0 abstractC0988i0 = this.f3324p;
        if (boolM3548j0 != null) {
            zM4099a = boolM3548j0.booleanValue();
        }
        abstractC0988i0.m3882q(zM4099a);
        synchronized (this.f3325q) {
            try {
                InterfaceC0932a interfaceC0932a = this.f3326r;
                sizeMo3557a = interfaceC0932a != null ? interfaceC0932a.mo3557a() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sizeMo3557a == null) {
            return aVar.mo3566e();
        }
        if (interfaceC1012b0.mo3260o(((Integer) aVar.mo3562a().mo2769d(ImageOutputConfig.f3575k, 0)).intValue()) % 180 == 90) {
            sizeMo3557a = new Size(sizeMo3557a.getHeight(), sizeMo3557a.getWidth());
        }
        InterfaceC1010a3 interfaceC1010a3Mo3566e = aVar.mo3566e();
        Config.AbstractC0993a abstractC0993a = ImageOutputConfig.f3578n;
        if (!interfaceC1010a3Mo3566e.mo2767b(abstractC0993a)) {
            aVar.mo3562a().mo4265o(abstractC0993a, sizeMo3557a);
        }
        InterfaceC1010a3 interfaceC1010a3Mo3566e2 = aVar.mo3566e();
        Config.AbstractC0993a abstractC0993a2 = ImageOutputConfig.f3582r;
        if (interfaceC1010a3Mo3566e2.mo2767b(abstractC0993a2)) {
            ResolutionSelector resolutionSelector = (ResolutionSelector) m3752c().mo2769d(abstractC0993a2, null);
            ResolutionSelector.C1180a c1180a = resolutionSelector == null ? new ResolutionSelector.C1180a() : ResolutionSelector.C1180a.m4696b(resolutionSelector);
            if (resolutionSelector == null || resolutionSelector.m4695d() == null) {
                c1180a.m4701f(new ResolutionStrategy(sizeMo3557a, 1));
            }
            if (resolutionSelector == null) {
                c1180a.m4700e(new InterfaceC20343a() { // from class: androidx.camera.core.e0
                    @Override // p504q1.InterfaceC20343a
                    /* renamed from: a */
                    public final List mo3843a(List list, int i11) {
                        return ImageAnalysis.m3535d0(sizeMo3557a, list, i11);
                    }
                });
            }
            aVar.mo3562a().mo4265o(abstractC0993a2, c1180a.m4697a());
        }
        return aVar.mo3566e();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: O */
    public AbstractC1070p2 mo3538O(Config config) {
        this.f3327s.m3987g(config);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f3327s.m3995o()}));
        return m3754e().mo4151g().mo4155d(config).mo4152a();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: P */
    public AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        SessionConfig.C0998b c0998bM3545g0 = m3545g0(m3758i(), (C1025e1) m3759j(), abstractC1070p2);
        this.f3327s = c0998bM3545g0;
        m3747X(AbstractC0958a0.m3789a(new Object[]{c0998bM3545g0.m3995o()}));
        return abstractC1070p2;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: Q */
    public void mo3540Q() {
        m3544f0();
        this.f3324p.m3877j();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: T */
    public void mo3541T(Matrix matrix) {
        super.mo3541T(matrix);
        this.f3324p.m3887v(matrix);
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: V */
    public void mo3542V(Rect rect) {
        super.mo3542V(rect);
        this.f3324p.m3888w(rect);
    }

    /* renamed from: e0 */
    public void m3543e0() {
        synchronized (this.f3325q) {
            try {
                this.f3324p.m3881p(null, null);
                if (this.f3326r != null) {
                    m3738F();
                }
                this.f3326r = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f0 */
    public void m3544f0() {
        AbstractC1116o.m4401a();
        SessionConfig.C0999c c0999c = this.f3329u;
        if (c0999c != null) {
            c0999c.m4006b();
            this.f3329u = null;
        }
        DeferrableSurface deferrableSurface = this.f3328t;
        if (deferrableSurface != null) {
            deferrableSurface.mo3909d();
            this.f3328t = null;
        }
    }

    /* renamed from: g0 */
    public SessionConfig.C0998b m3545g0(String str, C1025e1 c1025e1, AbstractC1070p2 abstractC1070p2) {
        AbstractC1116o.m4401a();
        Size sizeMo4149e = abstractC1070p2.mo4149e();
        Executor executor = (Executor) AbstractC1614i.m7168g(c1025e1.m4071S(AbstractC1101a.m4331b()));
        boolean z11 = true;
        int iM3547i0 = m3546h0() == 1 ? m3547i0() : 4;
        c1025e1.m4074V();
        final C1176q1 c1176q1 = new C1176q1(AbstractC1203z0.m4731a(sizeMo4149e.getWidth(), sizeMo4149e.getHeight(), m3761m(), iM3547i0));
        boolean zM3551l0 = m3756g() != null ? m3551l0(m3756g()) : false;
        int height = zM3551l0 ? sizeMo4149e.getHeight() : sizeMo4149e.getWidth();
        int width = zM3551l0 ? sizeMo4149e.getWidth() : sizeMo4149e.getHeight();
        int i11 = m3550k0() == 2 ? 1 : 35;
        boolean z12 = m3761m() == 35 && m3550k0() == 2;
        if (m3761m() != 35 || ((m3756g() == null || m3765q(m3756g()) == 0) && !Boolean.TRUE.equals(m3548j0()))) {
            z11 = false;
        }
        final C1176q1 c1176q12 = (z12 || z11) ? new C1176q1(AbstractC1203z0.m4731a(height, width, i11, c1176q1.mo3829e())) : null;
        if (c1176q12 != null) {
            this.f3324p.m3885t(c1176q12);
        }
        m3555p0();
        c1176q1.mo3830f(this.f3324p, executor);
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(c1025e1, abstractC1070p2.mo4149e());
        if (abstractC1070p2.mo4148d() != null) {
            c0998bM3979q.m3987g(abstractC1070p2.mo4148d());
        }
        DeferrableSurface deferrableSurface = this.f3328t;
        if (deferrableSurface != null) {
            deferrableSurface.mo3909d();
        }
        C1049k1 c1049k1 = new C1049k1(c1176q1.getSurface(), sizeMo4149e, m3761m());
        this.f3328t = c1049k1;
        c1049k1.m3916k().mo5612b(new Runnable() { // from class: androidx.camera.core.c0
            @Override // java.lang.Runnable
            public final void run() {
                ImageAnalysis.m3533b0(c1176q1, c1176q12);
            }
        }, AbstractC1101a.m4333d());
        c0998bM3979q.m4000u(abstractC1070p2.mo4147c());
        c0998bM3979q.m3993m(this.f3328t, abstractC1070p2.mo4146b(), null, -1);
        SessionConfig.C0999c c0999c = this.f3329u;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: androidx.camera.core.d0
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                ImageAnalysis.m3532a0(this.f3469a, sessionConfig, sessionError);
            }
        });
        this.f3329u = c0999c2;
        c0998bM3979q.m3999t(c0999c2);
        return c0998bM3979q;
    }

    /* renamed from: h0 */
    public int m3546h0() {
        return ((C1025e1) m3759j()).m4072T(0);
    }

    /* renamed from: i0 */
    public int m3547i0() {
        return ((C1025e1) m3759j()).m4073U(6);
    }

    /* renamed from: j0 */
    public Boolean m3548j0() {
        return ((C1025e1) m3759j()).m4075W(f3323w);
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: k */
    public InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory) {
        C0934c c0934c = f3322v;
        Config configMo3158a = useCaseConfigFactory.mo3158a(c0934c.m3583a().mo2762L(), 1);
        if (z11) {
            configMo3158a = AbstractC1060n0.m4208b(configMo3158a, c0934c.m3583a());
        }
        if (configMo3158a == null) {
            return null;
        }
        return mo3556z(configMo3158a).mo3566e();
    }

    /* renamed from: k0 */
    public int m3550k0() {
        return ((C1025e1) m3759j()).m4076X(1);
    }

    /* renamed from: l0 */
    public final boolean m3551l0(CameraInternal cameraInternal) {
        return m3552m0() && m3765q(cameraInternal) % 180 != 0;
    }

    /* renamed from: m0 */
    public boolean m3552m0() {
        return ((C1025e1) m3759j()).m4077Y(Boolean.FALSE).booleanValue();
    }

    /* renamed from: n0 */
    public void m3553n0(Executor executor, final InterfaceC0932a interfaceC0932a) {
        synchronized (this.f3325q) {
            try {
                this.f3324p.m3881p(executor, new InterfaceC0932a() { // from class: androidx.camera.core.b0
                    @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
                    /* renamed from: a */
                    public /* synthetic */ Size mo3557a() {
                        return AbstractC0979f0.m3844a(this);
                    }

                    @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
                    /* renamed from: b */
                    public /* synthetic */ int mo3558b() {
                        return AbstractC0979f0.m3845b(this);
                    }

                    @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
                    /* renamed from: c */
                    public /* synthetic */ void mo3559c(Matrix matrix) {
                        AbstractC0979f0.m3846c(this, matrix);
                    }

                    @Override // androidx.camera.core.ImageAnalysis.InterfaceC0932a
                    /* renamed from: d */
                    public final void mo3560d(InterfaceC1197x0 interfaceC1197x0) {
                        interfaceC0932a.mo3560d(interfaceC1197x0);
                    }
                });
                if (this.f3326r == null) {
                    m3737E();
                }
                this.f3326r = interfaceC0932a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o0 */
    public void m3554o0(int i11) {
        if (m3745U(i11)) {
            m3555p0();
        }
    }

    /* renamed from: p0 */
    public final void m3555p0() {
        CameraInternal cameraInternalM3756g = m3756g();
        if (cameraInternalM3756g != null) {
            this.f3324p.m3886u(m3765q(cameraInternalM3756g));
        }
    }

    public String toString() {
        return "ImageAnalysis:" + m3763o();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: z */
    public InterfaceC1010a3.a mo3556z(Config config) {
        return C0933b.m3561g(config);
    }
}
