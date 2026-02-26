package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.core.impl.C1014b2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.SessionConfig;
import p047c1.AbstractC3516p;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.g2 */
/* loaded from: classes3.dex */
public final class C0801g2 implements SessionConfig.InterfaceC1001e {

    /* renamed from: a */
    public static final C0801g2 f2892a = new C0801g2();

    @Override // androidx.camera.core.impl.SessionConfig.InterfaceC1001e
    /* renamed from: a */
    public void mo3075a(Size size, InterfaceC1010a3 interfaceC1010a3, SessionConfig.C0998b c0998b) {
        SessionConfig sessionConfigMo2771j = interfaceC1010a3.mo2771j(null);
        Config configM4448T = C1132y1.m4448T();
        int iM3978o = SessionConfig.m3965b().m3978o();
        if (sessionConfigMo2771j != null) {
            iM3978o = sessionConfigMo2771j.m3978o();
            c0998b.m3982b(sessionConfigMo2771j.m3967c());
            c0998b.m3984d(sessionConfigMo2771j.m3974k());
            c0998b.m3983c(sessionConfigMo2771j.m3972i());
            configM4448T = sessionConfigMo2771j.m3969f();
        }
        c0998b.m4001v(configM4448T);
        if (interfaceC1010a3 instanceof C1014b2) {
            AbstractC3516p.m15490b(size, c0998b);
        }
        C23288a c23288a = new C23288a(interfaceC1010a3);
        c0998b.m4005z(c23288a.m73669U(iM3978o));
        c0998b.m3986f(c23288a.m73670V(AbstractC0829k2.m3206b()));
        c0998b.m3991k(c23288a.m73673Y(AbstractC0822j2.m3203b()));
        c0998b.m3985e(C0871q2.m3235e(c23288a.m73672X(AbstractC0888t0.m3278c())));
        c0998b.m3980A(interfaceC1010a3.mo2778u());
        c0998b.m4004y(interfaceC1010a3.mo2756A());
        C1085t1 c1085t1M4272V = C1085t1.m4272V();
        c1085t1M4272V.mo4265o(C23288a.f69331P, c23288a.m73671W(null));
        c1085t1M4272V.mo4265o(C23288a.f69326K, Long.valueOf(c23288a.m73674Z(-1L)));
        c0998b.m3987g(c1085t1M4272V);
        c0998b.m3987g(c23288a.m73668T());
    }
}
