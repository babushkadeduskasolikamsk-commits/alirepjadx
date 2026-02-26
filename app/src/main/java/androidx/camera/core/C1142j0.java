package androidx.camera.core;

import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;

/* renamed from: androidx.camera.core.j0 */
/* loaded from: classes3.dex */
public final class C1142j0 extends AbstractC0988i0 {

    /* renamed from: androidx.camera.core.j0$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC1197x0 f3982a;

        public a(InterfaceC1197x0 interfaceC1197x0) {
            this.f3982a = interfaceC1197x0;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            this.f3982a.close();
        }
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: d */
    public InterfaceC1197x0 mo3872d(InterfaceC1045j1 interfaceC1045j1) {
        return interfaceC1045j1.mo3831g();
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: g */
    public void mo3875g() {
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: m */
    public void mo3878m(InterfaceC1197x0 interfaceC1197x0) {
        AbstractC15002n.m52414j(m3873e(interfaceC1197x0), new a(interfaceC1197x0), AbstractC1101a.m4330a());
    }
}
