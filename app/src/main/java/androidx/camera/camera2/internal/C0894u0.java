package androidx.camera.camera2.internal;

import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.C1132y1;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.InterfaceC1010a3;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.u0 */
/* loaded from: classes3.dex */
public class C0894u0 implements C1052l0.b {

    /* renamed from: a */
    public static final C0894u0 f3123a = new C0894u0();

    @Override // androidx.camera.core.impl.C1052l0.b
    /* renamed from: a */
    public void mo3282a(InterfaceC1010a3 interfaceC1010a3, C1052l0.a aVar) {
        C1052l0 c1052l0Mo2775p = interfaceC1010a3.mo2775p(null);
        Config configM4448T = C1132y1.m4448T();
        int iM4169k = C1052l0.m4160b().m4169k();
        if (c1052l0Mo2775p != null) {
            iM4169k = c1052l0Mo2775p.m4169k();
            aVar.m4174a(c1052l0Mo2775p.m4161c());
            configM4448T = c1052l0Mo2775p.m4165g();
        }
        aVar.m4190s(configM4448T);
        C23288a c23288a = new C23288a(interfaceC1010a3);
        aVar.m4193v(c23288a.m73669U(iM4169k));
        aVar.m4176c(C0871q2.m3235e(c23288a.m73672X(AbstractC0888t0.m3278c())));
        aVar.m4178e(c23288a.m73668T());
    }
}
