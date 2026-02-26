package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.impl.InterfaceC1045j1;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.core.q1 */
/* loaded from: classes3.dex */
public class C1176q1 implements InterfaceC1045j1 {

    /* renamed from: d */
    public final InterfaceC1045j1 f4069d;

    /* renamed from: e */
    public final Surface f4070e;

    /* renamed from: f */
    public AbstractC1199y.a f4071f;

    /* renamed from: a */
    public final Object f4066a = new Object();

    /* renamed from: b */
    public int f4067b = 0;

    /* renamed from: c */
    public boolean f4068c = false;

    /* renamed from: g */
    public final AbstractC1199y.a f4072g = new AbstractC1199y.a() { // from class: androidx.camera.core.p1
        @Override // androidx.camera.core.AbstractC1199y.a
        /* renamed from: a */
        public final void mo3850a(InterfaceC1197x0 interfaceC1197x0) {
            C1176q1.m4682h(this.f4028a, interfaceC1197x0);
        }
    };

    public C1176q1(InterfaceC1045j1 interfaceC1045j1) {
        this.f4069d = interfaceC1045j1;
        this.f4070e = interfaceC1045j1.getSurface();
    }

    /* renamed from: a */
    public static /* synthetic */ void m4681a(C1176q1 c1176q1, InterfaceC1045j1.a aVar, InterfaceC1045j1 interfaceC1045j1) {
        c1176q1.getClass();
        aVar.mo3213a(c1176q1);
    }

    /* renamed from: h */
    public static /* synthetic */ void m4682h(C1176q1 c1176q1, InterfaceC1197x0 interfaceC1197x0) {
        AbstractC1199y.a aVar;
        synchronized (c1176q1.f4066a) {
            try {
                int i11 = c1176q1.f4067b - 1;
                c1176q1.f4067b = i11;
                if (c1176q1.f4068c && i11 == 0) {
                    c1176q1.close();
                }
                aVar = c1176q1.f4071f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.mo3850a(interfaceC1197x0);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: b */
    public InterfaceC1197x0 mo3826b() {
        InterfaceC1197x0 interfaceC1197x0M4686l;
        synchronized (this.f4066a) {
            interfaceC1197x0M4686l = m4686l(this.f4069d.mo3826b());
        }
        return interfaceC1197x0M4686l;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: c */
    public int mo3827c() {
        int iMo3827c;
        synchronized (this.f4066a) {
            iMo3827c = this.f4069d.mo3827c();
        }
        return iMo3827c;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public void close() {
        synchronized (this.f4066a) {
            try {
                Surface surface = this.f4070e;
                if (surface != null) {
                    surface.release();
                }
                this.f4069d.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: d */
    public void mo3828d() {
        synchronized (this.f4066a) {
            this.f4069d.mo3828d();
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: e */
    public int mo3829e() {
        int iMo3829e;
        synchronized (this.f4066a) {
            iMo3829e = this.f4069d.mo3829e();
        }
        return iMo3829e;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: f */
    public void mo3830f(final InterfaceC1045j1.a aVar, Executor executor) {
        synchronized (this.f4066a) {
            this.f4069d.mo3830f(new InterfaceC1045j1.a() { // from class: androidx.camera.core.o1
                @Override // androidx.camera.core.impl.InterfaceC1045j1.a
                /* renamed from: a */
                public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                    C1176q1.m4681a(this.f4024a, aVar, interfaceC1045j1);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: g */
    public InterfaceC1197x0 mo3831g() {
        InterfaceC1197x0 interfaceC1197x0M4686l;
        synchronized (this.f4066a) {
            interfaceC1197x0M4686l = m4686l(this.f4069d.mo3831g());
        }
        return interfaceC1197x0M4686l;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f4066a) {
            surface = this.f4069d.getSurface();
        }
        return surface;
    }

    /* renamed from: i */
    public int m4683i() {
        int iMo3829e;
        synchronized (this.f4066a) {
            iMo3829e = this.f4069d.mo3829e() - this.f4067b;
        }
        return iMo3829e;
    }

    /* renamed from: j */
    public void m4684j() {
        synchronized (this.f4066a) {
            try {
                this.f4068c = true;
                this.f4069d.mo3828d();
                if (this.f4067b == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public void m4685k(AbstractC1199y.a aVar) {
        synchronized (this.f4066a) {
            this.f4071f = aVar;
        }
    }

    /* renamed from: l */
    public final InterfaceC1197x0 m4686l(InterfaceC1197x0 interfaceC1197x0) {
        if (interfaceC1197x0 == null) {
            return null;
        }
        this.f4067b++;
        C1183s1 c1183s1 = new C1183s1(interfaceC1197x0);
        c1183s1.m4727a(this.f4072g);
        return c1183s1;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: q */
    public int mo3833q() {
        int iMo3833q;
        synchronized (this.f4066a) {
            iMo3833q = this.f4069d.mo3833q();
        }
        return iMo3833q;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1
    /* renamed from: r */
    public int mo3834r() {
        int iMo3834r;
        synchronized (this.f4066a) {
            iMo3834r = this.f4069d.mo3834r();
        }
        return iMo3834r;
    }
}
