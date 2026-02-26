package androidx.camera.camera2.internal;

import androidx.camera.core.impl.C1029f1;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.InterfaceC1010a3;
import p047c1.C3511k;
import p800z0.C23288a;

/* renamed from: androidx.camera.camera2.internal.y3 */
/* loaded from: classes3.dex */
public final class C0921y3 extends C0894u0 {

    /* renamed from: c */
    public static final C0921y3 f3228c = new C0921y3(new C3511k());

    /* renamed from: b */
    public final C3511k f3229b;

    public C0921y3(C3511k c3511k) {
        this.f3229b = c3511k;
    }

    @Override // androidx.camera.camera2.internal.C0894u0, androidx.camera.core.impl.C1052l0.b
    /* renamed from: a */
    public void mo3282a(InterfaceC1010a3 interfaceC1010a3, C1052l0.a aVar) {
        super.mo3282a(interfaceC1010a3, aVar);
        if (!(interfaceC1010a3 instanceof C1029f1)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C1029f1 c1029f1 = (C1029f1) interfaceC1010a3;
        C23288a.a aVar2 = new C23288a.a();
        if (c1029f1.m4093a0()) {
            this.f3229b.m15480a(c1029f1.m4086T(), aVar2);
        }
        aVar.m4178e(aVar2.m73675b());
    }
}
