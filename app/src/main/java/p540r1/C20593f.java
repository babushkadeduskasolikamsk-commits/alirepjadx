package p540r1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.AbstractC0958a0;
import androidx.camera.core.C0963b1;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1081s1;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;
import p420n1.C19311k0;
import p420n1.C19326s;
import p445o1.C19552n;

/* renamed from: r1.f */
/* loaded from: classes3.dex */
public class C20593f extends UseCase {

    /* renamed from: A */
    public SessionConfig.C0998b f60657A;

    /* renamed from: B */
    public SessionConfig.C0998b f60658B;

    /* renamed from: C */
    public SessionConfig.C0999c f60659C;

    /* renamed from: p */
    public final C20595h f60660p;

    /* renamed from: q */
    public final C20597j f60661q;

    /* renamed from: r */
    public final C0963b1 f60662r;

    /* renamed from: s */
    public final C0963b1 f60663s;

    /* renamed from: t */
    public SurfaceProcessorNode f60664t;

    /* renamed from: u */
    public SurfaceProcessorNode f60665u;

    /* renamed from: v */
    public DualSurfaceProcessorNode f60666v;

    /* renamed from: w */
    public C19311k0 f60667w;

    /* renamed from: x */
    public C19311k0 f60668x;

    /* renamed from: y */
    public C19311k0 f60669y;

    /* renamed from: z */
    public C19311k0 f60670z;

    /* renamed from: r1.f$a */
    public interface a {
        /* renamed from: a */
        InterfaceFutureC11769o mo65847a(int i11, int i12);
    }

    public C20593f(CameraInternal cameraInternal, CameraInternal cameraInternal2, C0963b1 c0963b1, C0963b1 c0963b12, Set set, UseCaseConfigFactory useCaseConfigFactory) {
        super(m65854m0(set));
        this.f60660p = m65854m0(set);
        this.f60662r = c0963b1;
        this.f60663s = c0963b12;
        this.f60661q = new C20597j(cameraInternal, cameraInternal2, set, useCaseConfigFactory, new a() { // from class: r1.d
            @Override // p540r1.C20593f.a
            /* renamed from: a */
            public final InterfaceFutureC11769o mo65847a(int i11, int i12) {
                return C20593f.m65849b0(this.f60650a, i11, i12);
            }
        });
    }

    /* renamed from: a0 */
    public static /* synthetic */ void m65848a0(C20593f c20593f, String str, String str2, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (c20593f.m3756g() == null) {
            return;
        }
        c20593f.m65850d0();
        c20593f.m3747X(c20593f.m65857e0(str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22));
        c20593f.m3739G();
        c20593f.f60661q.m65887I();
    }

    /* renamed from: b0 */
    public static /* synthetic */ InterfaceFutureC11769o m65849b0(C20593f c20593f, int i11, int i12) {
        SurfaceProcessorNode surfaceProcessorNode = c20593f.f60665u;
        return surfaceProcessorNode != null ? surfaceProcessorNode.m4621e().mo62006c(i11, i12) : AbstractC15002n.m52418n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    /* renamed from: d0 */
    private void m65850d0() {
        SessionConfig.C0999c c0999c = this.f60659C;
        if (c0999c != null) {
            c0999c.m4006b();
            this.f60659C = null;
        }
        C19311k0 c19311k0 = this.f60667w;
        if (c19311k0 != null) {
            c19311k0.m61975i();
            this.f60667w = null;
        }
        C19311k0 c19311k02 = this.f60668x;
        if (c19311k02 != null) {
            c19311k02.m61975i();
            this.f60668x = null;
        }
        C19311k0 c19311k03 = this.f60669y;
        if (c19311k03 != null) {
            c19311k03.m61975i();
            this.f60669y = null;
        }
        C19311k0 c19311k04 = this.f60670z;
        if (c19311k04 != null) {
            c19311k04.m61975i();
            this.f60670z = null;
        }
        SurfaceProcessorNode surfaceProcessorNode = this.f60665u;
        if (surfaceProcessorNode != null) {
            surfaceProcessorNode.m4622f();
            this.f60665u = null;
        }
        DualSurfaceProcessorNode dualSurfaceProcessorNode = this.f60666v;
        if (dualSurfaceProcessorNode != null) {
            dualSurfaceProcessorNode.m4635d();
            this.f60666v = null;
        }
        SurfaceProcessorNode surfaceProcessorNode2 = this.f60664t;
        if (surfaceProcessorNode2 != null) {
            surfaceProcessorNode2.m4622f();
            this.f60664t = null;
        }
    }

    /* renamed from: i0 */
    public static List m65851i0(UseCase useCase) {
        ArrayList arrayList = new ArrayList();
        if (!m65855q0(useCase)) {
            arrayList.add(useCase.m3759j().mo2762L());
            return arrayList;
        }
        Iterator it = ((C20593f) useCase).m65861k0().iterator();
        while (it.hasNext()) {
            arrayList.add(((UseCase) it.next()).m3759j().mo2762L());
        }
        return arrayList;
    }

    /* renamed from: j0 */
    public static int m65852j0(UseCase useCase) {
        return useCase.m3759j().mo2759G().m3978o();
    }

    /* renamed from: l0 */
    private Rect m65853l0(Size size) {
        return m3733A() != null ? m3733A() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    /* renamed from: m0 */
    public static C20595h m65854m0(Set set) {
        InterfaceC1081s1 interfaceC1081s1Mo3562a = new C20594g().mo3562a();
        interfaceC1081s1Mo3562a.mo4265o(InterfaceC1037h1.f3708h, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (useCase.m3759j().mo2767b(InterfaceC1010a3.f3617B)) {
                arrayList.add(useCase.m3759j().mo2762L());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        interfaceC1081s1Mo3562a.mo4265o(C20595h.f60672J, arrayList);
        interfaceC1081s1Mo3562a.mo4265o(ImageOutputConfig.f3577m, 2);
        return new C20595h(C1132y1.m4449U(interfaceC1081s1Mo3562a));
    }

    /* renamed from: q0 */
    public static boolean m65855q0(UseCase useCase) {
        return useCase instanceof C20593f;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: J */
    public void mo3536J() {
        super.mo3536J();
        this.f60661q.m65890c();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: L */
    public InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar) {
        this.f60661q.m65884F(aVar.mo3562a());
        return aVar.mo3566e();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: M */
    public void mo3742M() {
        super.mo3742M();
        this.f60661q.m65885G();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: N */
    public void mo3600N() {
        super.mo3600N();
        this.f60661q.m65886H();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: O */
    public AbstractC1070p2 mo3538O(Config config) {
        this.f60657A.m3987g(config);
        m3747X(AbstractC0958a0.m3789a(new Object[]{this.f60657A.m3995o()}));
        return m3754e().mo4151g().mo4155d(config).mo4152a();
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: P */
    public AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        m3747X(m65857e0(m3758i(), m3768t(), m3759j(), abstractC1070p2, abstractC1070p22));
        m3737E();
        return abstractC1070p2;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: Q */
    public void mo3540Q() {
        super.mo3540Q();
        m65850d0();
        this.f60661q.m65889M();
    }

    /* renamed from: c0 */
    public final void m65856c0(SessionConfig.C0998b c0998b, final String str, final String str2, final InterfaceC1010a3 interfaceC1010a3, final AbstractC1070p2 abstractC1070p2, final AbstractC1070p2 abstractC1070p22) {
        SessionConfig.C0999c c0999c = this.f60659C;
        if (c0999c != null) {
            c0999c.m4006b();
        }
        SessionConfig.C0999c c0999c2 = new SessionConfig.C0999c(new SessionConfig.InterfaceC1000d() { // from class: r1.e
            @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1000d
            /* renamed from: a */
            public final void mo2730a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                C20593f.m65848a0(this.f60651a, str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22, sessionConfig, sessionError);
            }
        });
        this.f60659C = c0999c2;
        c0998b.m3999t(c0999c2);
    }

    /* renamed from: e0 */
    public final List m65857e0(String str, String str2, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        AbstractC1116o.m4401a();
        if (abstractC1070p22 != null) {
            m65858f0(str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22);
            m65859g0(str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22);
            this.f60666v = m65862n0(m3756g(), m3767s(), abstractC1070p2, this.f60662r, this.f60663s);
            Map mapM65880A = this.f60661q.m65880A(this.f60669y, this.f60670z, m3772y(), m3733A() != null);
            DualSurfaceProcessorNode.Out outM4638g = this.f60666v.m4638g(DualSurfaceProcessorNode.AbstractC1166b.m4641d(this.f60669y, this.f60670z, new ArrayList(mapM65880A.values())));
            HashMap map = new HashMap();
            for (Map.Entry entry : mapM65880A.entrySet()) {
                map.put((UseCase) entry.getKey(), outM4638g.get(entry.getValue()));
            }
            this.f60661q.m65888K(map);
            return AbstractC0958a0.m3789a(new Object[]{this.f60657A.m3995o(), this.f60658B.m3995o()});
        }
        m65858f0(str, str2, interfaceC1010a3, abstractC1070p2, null);
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        this.f60665u = m65864p0(cameraInternalM3756g, abstractC1070p2);
        Map mapM65895z = this.f60661q.m65895z(this.f60669y, m3772y(), m3733A() != null);
        SurfaceProcessorNode.Out outM4626j = this.f60665u.m4626j(SurfaceProcessorNode.AbstractC1163b.m4629c(this.f60669y, new ArrayList(mapM65895z.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry entry2 : mapM65895z.entrySet()) {
            map2.put((UseCase) entry2.getKey(), outM4626j.get(entry2.getValue()));
        }
        this.f60661q.m65888K(map2);
        return AbstractC0958a0.m3789a(new Object[]{this.f60657A.m3995o()});
    }

    /* renamed from: f0 */
    public final void m65858f0(String str, String str2, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        Matrix matrixM3770v = m3770v();
        CameraInternal cameraInternalM3756g = m3756g();
        Objects.requireNonNull(cameraInternalM3756g);
        boolean zMo2642o = cameraInternalM3756g.mo2642o();
        Rect rectM65853l0 = m65853l0(abstractC1070p2.mo4149e());
        Objects.requireNonNull(rectM65853l0);
        CameraInternal cameraInternalM3756g2 = m3756g();
        Objects.requireNonNull(cameraInternalM3756g2);
        int iM3765q = m3765q(cameraInternalM3756g2);
        CameraInternal cameraInternalM3756g3 = m3756g();
        Objects.requireNonNull(cameraInternalM3756g3);
        C19311k0 c19311k0 = new C19311k0(3, 34, abstractC1070p2, matrixM3770v, zMo2642o, rectM65853l0, iM3765q, -1, m3735C(cameraInternalM3756g3));
        this.f60667w = c19311k0;
        CameraInternal cameraInternalM3756g4 = m3756g();
        Objects.requireNonNull(cameraInternalM3756g4);
        this.f60669y = m65863o0(c19311k0, cameraInternalM3756g4);
        SessionConfig.C0998b c0998bM65860h0 = m65860h0(this.f60667w, interfaceC1010a3, abstractC1070p2);
        this.f60657A = c0998bM65860h0;
        m65856c0(c0998bM65860h0, str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22);
    }

    /* renamed from: g0 */
    public final void m65859g0(String str, String str2, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        Matrix matrixM3770v = m3770v();
        CameraInternal cameraInternalM3767s = m3767s();
        Objects.requireNonNull(cameraInternalM3767s);
        boolean zMo2642o = cameraInternalM3767s.mo2642o();
        Rect rectM65853l0 = m65853l0(abstractC1070p22.mo4149e());
        Objects.requireNonNull(rectM65853l0);
        CameraInternal cameraInternalM3767s2 = m3767s();
        Objects.requireNonNull(cameraInternalM3767s2);
        int iM3765q = m3765q(cameraInternalM3767s2);
        CameraInternal cameraInternalM3767s3 = m3767s();
        Objects.requireNonNull(cameraInternalM3767s3);
        C19311k0 c19311k0 = new C19311k0(3, 34, abstractC1070p22, matrixM3770v, zMo2642o, rectM65853l0, iM3765q, -1, m3735C(cameraInternalM3767s3));
        this.f60668x = c19311k0;
        CameraInternal cameraInternalM3767s4 = m3767s();
        Objects.requireNonNull(cameraInternalM3767s4);
        this.f60670z = m65863o0(c19311k0, cameraInternalM3767s4);
        SessionConfig.C0998b c0998bM65860h0 = m65860h0(this.f60668x, interfaceC1010a3, abstractC1070p22);
        this.f60658B = c0998bM65860h0;
        m65856c0(c0998bM65860h0, str, str2, interfaceC1010a3, abstractC1070p2, abstractC1070p22);
    }

    /* renamed from: h0 */
    public final SessionConfig.C0998b m65860h0(C19311k0 c19311k0, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2) {
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(interfaceC1010a3, abstractC1070p2.mo4149e());
        m65866s0(c0998bM3979q);
        m65865r0(abstractC1070p2.mo4149e(), c0998bM3979q);
        c0998bM3979q.m3993m(c19311k0.m61981o(), abstractC1070p2.mo4146b(), null, -1);
        c0998bM3979q.m3990j(this.f60661q.m65881C());
        if (abstractC1070p2.mo4148d() != null) {
            c0998bM3979q.m3987g(abstractC1070p2.mo4148d());
        }
        return c0998bM3979q;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: k */
    public InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory) {
        Config configMo3158a = useCaseConfigFactory.mo3158a(this.f60660p.mo2762L(), 1);
        if (z11) {
            configMo3158a = AbstractC1060n0.m4208b(configMo3158a, this.f60660p.getConfig());
        }
        if (configMo3158a == null) {
            return null;
        }
        return mo3556z(configMo3158a).mo3566e();
    }

    /* renamed from: k0 */
    public Set m65861k0() {
        return this.f60661q.m65894y();
    }

    /* renamed from: n0 */
    public final DualSurfaceProcessorNode m65862n0(CameraInternal cameraInternal, CameraInternal cameraInternal2, AbstractC1070p2 abstractC1070p2, C0963b1 c0963b1, C0963b1 c0963b12) {
        return new DualSurfaceProcessorNode(cameraInternal, cameraInternal2, C19552n.a.m62588a(abstractC1070p2.mo4146b(), c0963b1, c0963b12));
    }

    /* renamed from: o0 */
    public final C19311k0 m65863o0(C19311k0 c19311k0, CameraInternal cameraInternal) {
        m3760l();
        return c19311k0;
    }

    /* renamed from: p0 */
    public final SurfaceProcessorNode m65864p0(CameraInternal cameraInternal, AbstractC1070p2 abstractC1070p2) {
        m3760l();
        return new SurfaceProcessorNode(cameraInternal, C19326s.a.m62027a(abstractC1070p2.mo4146b()));
    }

    /* renamed from: r0 */
    public final void m65865r0(Size size, SessionConfig.C0998b c0998b) {
        Iterator it = m65861k0().iterator();
        while (it.hasNext()) {
            SessionConfig sessionConfigM3995o = SessionConfig.C0998b.m3979q(((UseCase) it.next()).m3759j(), size).m3995o();
            c0998b.m3983c(sessionConfigM3995o.m3972i());
            c0998b.m3981a(sessionConfigM3995o.m3976m());
            c0998b.m3984d(sessionConfigM3995o.m3974k());
            c0998b.m3982b(sessionConfigM3995o.m3967c());
            c0998b.m3987g(sessionConfigM3995o.m3969f());
        }
    }

    /* renamed from: s0 */
    public final void m65866s0(SessionConfig.C0998b c0998b) {
        Iterator it = m65861k0().iterator();
        int iM3966e = -1;
        while (it.hasNext()) {
            iM3966e = SessionConfig.m3966e(iM3966e, m65852j0((UseCase) it.next()));
        }
        if (iM3966e != -1) {
            c0998b.m4005z(iM3966e);
        }
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: x */
    public Set mo3616x() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // androidx.camera.core.UseCase
    /* renamed from: z */
    public InterfaceC1010a3.a mo3556z(Config config) {
        return new C20594g(C1085t1.m4273W(config));
    }
}
