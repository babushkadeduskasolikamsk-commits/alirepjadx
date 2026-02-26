package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.C0776z;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1033g1;
import androidx.camera.core.impl.AbstractC1038h2;
import androidx.camera.core.impl.AbstractC1137z2;
import androidx.camera.core.impl.C1049k1;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p047c1.C3524x;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p285i1.AbstractC15247k;
import p285i1.InterfaceC15248l;

/* renamed from: androidx.camera.camera2.internal.c4 */
/* loaded from: classes3.dex */
public class C0724c4 {

    /* renamed from: a */
    public DeferrableSurface f2680a;

    /* renamed from: b */
    public SessionConfig f2681b;

    /* renamed from: d */
    public final Size f2683d;

    /* renamed from: f */
    public final c f2685f;

    /* renamed from: e */
    public final C3524x f2684e = new C3524x();

    /* renamed from: g */
    public SessionConfig.C0999c f2686g = null;

    /* renamed from: c */
    public final b f2682c = new b();

    /* renamed from: androidx.camera.camera2.internal.c4$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ Surface f2687a;

        /* renamed from: b */
        public final /* synthetic */ SurfaceTexture f2688b;

        public a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f2687a = surface;
            this.f2688b = surfaceTexture;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
            this.f2687a.release();
            this.f2688b.release();
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.c4$b */
    public static class b implements InterfaceC1010a3 {

        /* renamed from: I */
        public final Config f2690I;

        public b() {
            C1085t1 c1085t1M4272V = C1085t1.m4272V();
            c1085t1M4272V.mo4265o(InterfaceC1010a3.f3622v, new C0801g2());
            c1085t1M4272V.mo4265o(InterfaceC1037h1.f3708h, 34);
            m2765S(c1085t1M4272V);
            this.f2690I = c1085t1M4272V;
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: A */
        public /* synthetic */ int mo2756A() {
            return AbstractC1137z2.m4491f(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1037h1
        /* renamed from: C */
        public /* synthetic */ DynamicRange mo2757C() {
            return AbstractC1033g1.m4095a(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1037h1
        /* renamed from: E */
        public /* synthetic */ boolean mo2758E() {
            return AbstractC1033g1.m4097c(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: G */
        public /* synthetic */ SessionConfig mo2759G() {
            return AbstractC1137z2.m4489d(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: H */
        public /* synthetic */ boolean mo2760H(boolean z11) {
            return AbstractC1137z2.m4497l(this, z11);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: K */
        public /* synthetic */ Config.OptionPriority mo2761K(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4104c(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: L */
        public UseCaseConfigFactory.CaptureType mo2762L() {
            return UseCaseConfigFactory.CaptureType.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: O */
        public /* synthetic */ boolean mo2763O(boolean z11) {
            return AbstractC1137z2.m4496k(this, z11);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: P */
        public /* synthetic */ SessionConfig.InterfaceC1001e mo2764P(SessionConfig.InterfaceC1001e interfaceC1001e) {
            return AbstractC1137z2.m4492g(this, interfaceC1001e);
        }

        /* renamed from: S */
        public final void m2765S(C1085t1 c1085t1) {
            c1085t1.mo4265o(InterfaceC15248l.f45166G, C0724c4.class);
            c1085t1.mo4265o(InterfaceC15248l.f45165F, C0724c4.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: a */
        public /* synthetic */ Object mo2766a(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4107f(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: b */
        public /* synthetic */ boolean mo2767b(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4102a(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: c */
        public /* synthetic */ Set mo2768c() {
            return AbstractC1038h2.m4106e(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2, androidx.camera.core.impl.Config
        /* renamed from: d */
        public /* synthetic */ Object mo2769d(Config.AbstractC0993a abstractC0993a, Object obj) {
            return AbstractC1038h2.m4108g(this, abstractC0993a, obj);
        }

        @Override // androidx.camera.core.impl.InterfaceC1042i2
        public Config getConfig() {
            return this.f2690I;
        }

        @Override // p285i1.InterfaceC15248l
        public /* synthetic */ String getTargetName() {
            return AbstractC15247k.m53144a(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1037h1
        /* renamed from: i */
        public /* synthetic */ int mo2770i() {
            return AbstractC1033g1.m4096b(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: j */
        public /* synthetic */ SessionConfig mo2771j(SessionConfig sessionConfig) {
            return AbstractC1137z2.m4490e(this, sessionConfig);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: l */
        public /* synthetic */ void mo2772l(String str, Config.InterfaceC0994b interfaceC0994b) {
            AbstractC1038h2.m4103b(this, str, interfaceC0994b);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: m */
        public /* synthetic */ Object mo2773m(Config.AbstractC0993a abstractC0993a, Config.OptionPriority optionPriority) {
            return AbstractC1038h2.m4109h(this, abstractC0993a, optionPriority);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: n */
        public /* synthetic */ C1052l0.b mo2774n(C1052l0.b bVar) {
            return AbstractC1137z2.m4486a(this, bVar);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: p */
        public /* synthetic */ C1052l0 mo2775p(C1052l0 c1052l0) {
            return AbstractC1137z2.m4488c(this, c1052l0);
        }

        @Override // p285i1.InterfaceC15248l
        /* renamed from: r */
        public /* synthetic */ String mo2776r(String str) {
            return AbstractC15247k.m53145b(this, str);
        }

        @Override // androidx.camera.core.impl.Config
        /* renamed from: t */
        public /* synthetic */ Set mo2777t(Config.AbstractC0993a abstractC0993a) {
            return AbstractC1038h2.m4105d(this, abstractC0993a);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: u */
        public /* synthetic */ int mo2778u() {
            return AbstractC1137z2.m4495j(this);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: w */
        public /* synthetic */ Range mo2779w(Range range) {
            return AbstractC1137z2.m4494i(this, range);
        }

        @Override // androidx.camera.core.impl.InterfaceC1010a3
        /* renamed from: y */
        public /* synthetic */ int mo2780y(int i11) {
            return AbstractC1137z2.m4493h(this, i11);
        }
    }

    /* renamed from: androidx.camera.camera2.internal.c4$c */
    public interface c {
        /* renamed from: a */
        void mo2781a();
    }

    public C0724c4(C0776z c0776z, C0795f3 c0795f3, c cVar) {
        this.f2685f = cVar;
        Size sizeM2752g = m2752g(c0776z, c0795f3);
        this.f2683d = sizeM2752g;
        AbstractC0967c1.m3806a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeM2752g);
        this.f2681b = m2749d();
    }

    /* renamed from: a */
    public static /* synthetic */ void m2746a(C0724c4 c0724c4, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        c0724c4.f2681b = c0724c4.m2749d();
        c cVar = c0724c4.f2685f;
        if (cVar != null) {
            cVar.mo2781a();
        }
    }

    /* renamed from: c */
    public void m2748c() {
        AbstractC0967c1.m3806a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f2680a;
        if (deferrableSurface != null) {
            deferrableSurface.mo3909d();
        }
        this.f2680a = null;
    }

    /* renamed from: d */
    public SessionConfig m2749d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f2683d.getWidth(), this.f2683d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(this.f2682c, this.f2683d);
        c0998bM3979q.m4005z(1);
        C1049k1 c1049k1 = new C1049k1(surface);
        this.f2680a = c1049k1;
        AbstractC15002n.m52414j(c1049k1.m3916k(), new a(surface, surfaceTexture), AbstractC1101a.m4330a());
        c0998bM3979q.m3992l(this.f2680a);
        SessionConfig.C0999c c0999c = this.f2686g;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: androidx.camera.camera2.internal.a4
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                C0724c4.m2746a(this.f2664a, sessionConfig, sessionError);
            }
        });
        this.f2686g = c0999c2;
        c0998bM3979q.m3999t(c0999c2);
        return c0998bM3979q.m3995o();
    }

    /* renamed from: e */
    public Size m2750e() {
        return this.f2683d;
    }

    /* renamed from: f */
    public String m2751f() {
        return "MeteringRepeating";
    }

    /* renamed from: g */
    public final Size m2752g(C0776z c0776z, C0795f3 c0795f3) {
        Size[] sizeArrM2995c = c0776z.m3008b().m2995c(34);
        if (sizeArrM2995c == null) {
            AbstractC0967c1.m3808c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrM15503a = this.f2684e.m15503a(sizeArrM2995c);
        List listAsList = Arrays.asList(sizeArrM15503a);
        Collections.sort(listAsList, new Comparator() { // from class: androidx.camera.camera2.internal.b4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
            }
        });
        Size sizeM3071f = c0795f3.m3071f();
        long jMin = Math.min(sizeM3071f.getWidth() * sizeM3071f.getHeight(), 307200L);
        int length = sizeArrM15503a.length;
        Size size = null;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Size size2 = sizeArrM15503a[i11];
            long width = size2.getWidth() * size2.getHeight();
            if (width == jMin) {
                return size2;
            }
            if (width <= jMin) {
                i11++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) listAsList.get(0);
    }

    /* renamed from: h */
    public SessionConfig m2753h() {
        return this.f2681b;
    }

    /* renamed from: i */
    public InterfaceC1010a3 m2754i() {
        return this.f2682c;
    }
}
