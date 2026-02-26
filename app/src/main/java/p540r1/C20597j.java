package p540r1;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.C1149l1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.core.util.AbstractC1614i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;
import p420n1.C19311k0;
import p445o1.AbstractC19541c;
import p481p1.AbstractC20006e;
import p540r1.C20593f;

/* renamed from: r1.j */
/* loaded from: classes3.dex */
public class C20597j implements UseCase.InterfaceC0955a {

    /* renamed from: a */
    public final Set f60678a;

    /* renamed from: e */
    public final UseCaseConfigFactory f60682e;

    /* renamed from: f */
    public final CameraInternal f60683f;

    /* renamed from: g */
    public final CameraInternal f60684g;

    /* renamed from: i */
    public final Set f60686i;

    /* renamed from: j */
    public final Map f60687j;

    /* renamed from: k */
    public final C20589b f60688k;

    /* renamed from: l */
    public C20589b f60689l;

    /* renamed from: b */
    public final Map f60679b = new HashMap();

    /* renamed from: c */
    public final Map f60680c = new HashMap();

    /* renamed from: d */
    public final Map f60681d = new HashMap();

    /* renamed from: h */
    public final AbstractC1059n f60685h = m65892s();

    /* renamed from: r1.j$a */
    public class a extends AbstractC1059n {
        public a() {
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            super.mo3351b(i11, interfaceC1071q);
            Iterator it = C20597j.this.f60678a.iterator();
            while (it.hasNext()) {
                C20597j.m65874J(interfaceC1071q, ((UseCase) it.next()).m3771w(), i11);
            }
        }
    }

    public C20597j(CameraInternal cameraInternal, CameraInternal cameraInternal2, Set set, UseCaseConfigFactory useCaseConfigFactory, C20593f.a aVar) {
        this.f60683f = cameraInternal;
        this.f60684g = cameraInternal2;
        this.f60682e = useCaseConfigFactory;
        this.f60678a = set;
        Map mapM65875L = m65875L(cameraInternal, set, useCaseConfigFactory);
        this.f60687j = mapM65875L;
        HashSet hashSet = new HashSet(mapM65875L.values());
        this.f60686i = hashSet;
        this.f60688k = new C20589b(cameraInternal, hashSet);
        if (cameraInternal2 != null) {
            this.f60689l = new C20589b(cameraInternal2, hashSet);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            this.f60681d.put(useCase, Boolean.FALSE);
            this.f60680c.put(useCase, new C20596i(cameraInternal, this, aVar));
        }
    }

    /* renamed from: B */
    public static int m65873B(Set set) {
        Iterator it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((InterfaceC1010a3) it.next()).mo2780y(0));
        }
        return iMax;
    }

    /* renamed from: J */
    public static void m65874J(InterfaceC1071q interfaceC1071q, SessionConfig sessionConfig, int i11) {
        Iterator it = sessionConfig.m3972i().iterator();
        while (it.hasNext()) {
            ((AbstractC1059n) it.next()).mo3351b(i11, new C20598k(sessionConfig.m3973j().m4168j(), interfaceC1071q));
        }
    }

    /* renamed from: L */
    public static Map m65875L(CameraInternal cameraInternal, Set set, UseCaseConfigFactory useCaseConfigFactory) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            map.put(useCase, useCase.m3736D(cameraInternal.mo2634k(), null, useCase.mo3549k(true, useCaseConfigFactory)));
        }
        return map;
    }

    /* renamed from: t */
    public static void m65876t(C19311k0 c19311k0, DeferrableSurface deferrableSurface, SessionConfig sessionConfig) {
        c19311k0.m61988v();
        try {
            c19311k0.m61991y(deferrableSurface);
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            if (sessionConfig.m3968d() != null) {
                sessionConfig.m3968d().mo2730a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    /* renamed from: u */
    public static int m65877u(UseCase useCase) {
        return useCase instanceof ImageCapture ? 256 : 34;
    }

    /* renamed from: w */
    public static DeferrableSurface m65878w(UseCase useCase) {
        List listM3977n = useCase instanceof ImageCapture ? useCase.m3771w().m3977n() : useCase.m3771w().m3973j().m4167i();
        AbstractC1614i.m7170i(listM3977n.size() <= 1);
        if (listM3977n.size() == 1) {
            return (DeferrableSurface) listM3977n.get(0);
        }
        return null;
    }

    /* renamed from: x */
    public static int m65879x(UseCase useCase) {
        if (useCase instanceof C1149l1) {
            return 1;
        }
        return useCase instanceof ImageCapture ? 4 : 2;
    }

    /* renamed from: A */
    public Map m65880A(C19311k0 c19311k0, C19311k0 c19311k02, int i11, boolean z11) {
        HashMap map = new HashMap();
        for (UseCase useCase : this.f60678a) {
            C19311k0 c19311k03 = c19311k0;
            int i12 = i11;
            boolean z12 = z11;
            AbstractC20006e abstractC20006eM65891r = m65891r(useCase, this.f60688k, this.f60683f, c19311k03, i12, z12);
            C20589b c20589b = this.f60689l;
            CameraInternal cameraInternal = this.f60684g;
            Objects.requireNonNull(cameraInternal);
            C19311k0 c19311k04 = c19311k02;
            map.put(useCase, AbstractC19541c.m62574c(abstractC20006eM65891r, m65891r(useCase, c20589b, cameraInternal, c19311k04, i12, z12)));
            c19311k0 = c19311k03;
            c19311k02 = c19311k04;
            i11 = i12;
            z11 = z12;
        }
        return map;
    }

    /* renamed from: C */
    public AbstractC1059n m65881C() {
        return this.f60685h;
    }

    /* renamed from: D */
    public final C19311k0 m65882D(UseCase useCase) {
        C19311k0 c19311k0 = (C19311k0) this.f60679b.get(useCase);
        Objects.requireNonNull(c19311k0);
        return c19311k0;
    }

    /* renamed from: E */
    public final boolean m65883E(UseCase useCase) {
        Boolean bool = (Boolean) this.f60681d.get(useCase);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    /* renamed from: F */
    public void m65884F(InterfaceC1081s1 interfaceC1081s1) {
        interfaceC1081s1.mo4265o(ImageOutputConfig.f3583s, this.f60688k.m65838o(interfaceC1081s1));
        interfaceC1081s1.mo4265o(InterfaceC1010a3.f3624x, Integer.valueOf(m65873B(this.f60686i)));
        DynamicRange dynamicRangeM65804d = AbstractC20588a.m65804d(this.f60686i);
        if (dynamicRangeM65804d == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        interfaceC1081s1.mo4265o(InterfaceC1037h1.f3709i, dynamicRangeM65804d);
        for (UseCase useCase : this.f60678a) {
            if (useCase.m3759j().mo2778u() != 0) {
                interfaceC1081s1.mo4265o(InterfaceC1010a3.f3619D, Integer.valueOf(useCase.m3759j().mo2778u()));
            }
            if (useCase.m3759j().mo2756A() != 0) {
                interfaceC1081s1.mo4265o(InterfaceC1010a3.f3618C, Integer.valueOf(useCase.m3759j().mo2756A()));
            }
        }
    }

    /* renamed from: G */
    public void m65885G() {
        for (UseCase useCase : this.f60678a) {
            useCase.mo3742M();
            useCase.mo3599K();
        }
    }

    /* renamed from: H */
    public void m65886H() {
        Iterator it = this.f60678a.iterator();
        while (it.hasNext()) {
            ((UseCase) it.next()).mo3600N();
        }
    }

    /* renamed from: I */
    public void m65887I() {
        AbstractC1116o.m4401a();
        Iterator it = this.f60678a.iterator();
        while (it.hasNext()) {
            mo2626g((UseCase) it.next());
        }
    }

    /* renamed from: K */
    public void m65888K(Map map) {
        this.f60679b.clear();
        this.f60679b.putAll(map);
        for (Map.Entry entry : this.f60679b.entrySet()) {
            UseCase useCase = (UseCase) entry.getKey();
            C19311k0 c19311k0 = (C19311k0) entry.getValue();
            useCase.mo3542V(c19311k0.m61980n());
            useCase.mo3541T(c19311k0.m61984r());
            useCase.m3748Y(c19311k0.m61985s(), null);
            useCase.m3740H();
        }
    }

    /* renamed from: M */
    public void m65889M() {
        for (UseCase useCase : this.f60678a) {
            C20596i c20596i = (C20596i) this.f60680c.get(useCase);
            Objects.requireNonNull(c20596i);
            useCase.m3746W(c20596i);
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: b */
    public void mo2618b(UseCase useCase) {
        AbstractC1116o.m4401a();
        if (m65883E(useCase)) {
            return;
        }
        this.f60681d.put(useCase, Boolean.TRUE);
        DeferrableSurface deferrableSurfaceM65878w = m65878w(useCase);
        if (deferrableSurfaceM65878w != null) {
            m65876t(m65882D(useCase), deferrableSurfaceM65878w, useCase.m3771w());
        }
    }

    /* renamed from: c */
    public void m65890c() {
        for (UseCase useCase : this.f60678a) {
            C20596i c20596i = (C20596i) this.f60680c.get(useCase);
            Objects.requireNonNull(c20596i);
            useCase.m3751b(c20596i, null, null, useCase.mo3549k(true, this.f60682e));
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: d */
    public void mo2620d(UseCase useCase) {
        AbstractC1116o.m4401a();
        if (m65883E(useCase)) {
            C19311k0 c19311k0M65882D = m65882D(useCase);
            DeferrableSurface deferrableSurfaceM65878w = m65878w(useCase);
            if (deferrableSurfaceM65878w != null) {
                m65876t(c19311k0M65882D, deferrableSurfaceM65878w, useCase.m3771w());
            } else {
                c19311k0M65882D.m61979m();
            }
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: g */
    public void mo2626g(UseCase useCase) {
        DeferrableSurface deferrableSurfaceM65878w;
        AbstractC1116o.m4401a();
        C19311k0 c19311k0M65882D = m65882D(useCase);
        if (m65883E(useCase) && (deferrableSurfaceM65878w = m65878w(useCase)) != null) {
            m65876t(c19311k0M65882D, deferrableSurfaceM65878w, useCase.m3771w());
        }
    }

    @Override // androidx.camera.core.UseCase.InterfaceC0955a
    /* renamed from: q */
    public void mo2646q(UseCase useCase) {
        AbstractC1116o.m4401a();
        if (m65883E(useCase)) {
            this.f60681d.put(useCase, Boolean.FALSE);
            m65882D(useCase).m61979m();
        }
    }

    /* renamed from: r */
    public final AbstractC20006e m65891r(UseCase useCase, C20589b c20589b, CameraInternal cameraInternal, C19311k0 c19311k0, int i11, boolean z11) {
        int iMo3260o = cameraInternal.mo2617a().mo3260o(i11);
        boolean zM4416l = AbstractC1117p.m4416l(c19311k0.m61984r());
        InterfaceC1010a3 interfaceC1010a3 = (InterfaceC1010a3) this.f60687j.get(useCase);
        Objects.requireNonNull(interfaceC1010a3);
        Pair pairM65841s = c20589b.m65841s(interfaceC1010a3, c19311k0.m61980n(), AbstractC1117p.m4411g(c19311k0.m61984r()), z11);
        Rect rect = (Rect) pairM65841s.first;
        Size size = (Size) pairM65841s.second;
        int iM65893v = m65893v(useCase, this.f60683f);
        C20596i c20596i = (C20596i) this.f60680c.get(useCase);
        Objects.requireNonNull(c20596i);
        c20596i.m65872r(iM65893v);
        int iM4426v = AbstractC1117p.m4426v((c19311k0.m61983q() + iM65893v) - iMo3260o);
        return AbstractC20006e.m64291h(m65879x(useCase), m65877u(useCase), rect, AbstractC1117p.m4420p(size, iM4426v), iM4426v, useCase.m3735C(cameraInternal) ^ zM4416l);
    }

    /* renamed from: s */
    public AbstractC1059n m65892s() {
        return new a();
    }

    /* renamed from: v */
    public final int m65893v(UseCase useCase, CameraInternal cameraInternal) {
        return cameraInternal.mo2617a().mo3260o(((ImageOutputConfig) useCase.m3759j()).mo3944B(0));
    }

    /* renamed from: y */
    public Set m65894y() {
        return this.f60678a;
    }

    /* renamed from: z */
    public Map m65895z(C19311k0 c19311k0, int i11, boolean z11) {
        HashMap map = new HashMap();
        for (UseCase useCase : this.f60678a) {
            C19311k0 c19311k02 = c19311k0;
            map.put(useCase, m65891r(useCase, this.f60688k, this.f60683f, c19311k02, i11, z11));
            c19311k0 = c19311k02;
        }
        return map;
    }
}
