package p204f1;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.C1179r1;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1082s2;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.core.util.AbstractC1614i;
import java.util.concurrent.Executor;
import p285i1.C15238b;
import p540r1.C20598k;

/* renamed from: f1.e0 */
/* loaded from: classes3.dex */
public class C14352e0 implements InterfaceC1045j1 {

    /* renamed from: a */
    public final InterfaceC1045j1 f42473a;

    /* renamed from: b */
    public C14375p0 f42474b;

    public C14352e0(InterfaceC1045j1 interfaceC1045j1) {
        this.f42473a = interfaceC1045j1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m50607a(C14352e0 c14352e0, InterfaceC1045j1.a aVar, InterfaceC1045j1 interfaceC1045j1) {
        c14352e0.getClass();
        aVar.mo3213a(c14352e0);
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: b */
    public InterfaceC1197x0 mo3826b() {
        return m50610j(this.f42473a.mo3826b());
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: c */
    public int mo3827c() {
        return this.f42473a.mo3827c();
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public void close() {
        this.f42473a.close();
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: d */
    public void mo3828d() {
        this.f42473a.mo3828d();
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: e */
    public int mo3829e() {
        return this.f42473a.mo3829e();
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: f */
    public void mo3830f(final InterfaceC1045j1.a aVar, Executor executor) {
        this.f42473a.mo3830f(new InterfaceC1045j1.a() { // from class: f1.d0
            @Override // androidx.camera.core.impl.InterfaceC1045j1.a
            /* renamed from: a */
            public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                C14352e0.m50607a(this.f42465a, aVar, interfaceC1045j1);
            }
        }, executor);
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: g */
    public InterfaceC1197x0 mo3831g() {
        return m50610j(this.f42473a.mo3831g());
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public Surface getSurface() {
        return this.f42473a.getSurface();
    }

    /* renamed from: h */
    public void m50608h(C14375p0 c14375p0) {
        AbstractC1614i.m7171j(this.f42474b == null, "Pending request should be null");
        this.f42474b = c14375p0;
    }

    /* renamed from: i */
    public void m50609i() {
        this.f42474b = null;
    }

    /* renamed from: j */
    public final InterfaceC1197x0 m50610j(InterfaceC1197x0 interfaceC1197x0) {
        if (interfaceC1197x0 == null) {
            return null;
        }
        C1082s2 c1082s2M4267b = this.f42474b == null ? C1082s2.m4267b() : C1082s2.m4266a(new Pair(this.f42474b.m50678i(), this.f42474b.m50677h().get(0)));
        this.f42474b = null;
        return new C1179r1(interfaceC1197x0, new Size(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q()), new C15238b(new C20598k(c1082s2M4267b, interfaceC1197x0.mo3780A1().getTimestamp())));
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: q */
    public int mo3833q() {
        return this.f42473a.mo3833q();
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: r */
    public int mo3834r() {
        return this.f42473a.mo3834r();
    }
}
