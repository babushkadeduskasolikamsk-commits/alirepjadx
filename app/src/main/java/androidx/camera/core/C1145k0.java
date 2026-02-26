package androidx.camera.core;

import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.C1145k0;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;

/* renamed from: androidx.camera.core.k0 */
/* loaded from: classes3.dex */
public final class C1145k0 extends AbstractC0988i0 {

    /* renamed from: t */
    public final Executor f3992t;

    /* renamed from: u */
    public final Object f3993u = new Object();

    /* renamed from: v */
    public InterfaceC1197x0 f3994v;

    /* renamed from: w */
    public b f3995w;

    /* renamed from: androidx.camera.core.k0$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ b f3996a;

        public a(b bVar) {
            this.f3996a = bVar;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            this.f3996a.close();
        }
    }

    /* renamed from: androidx.camera.core.k0$b */
    public static class b extends AbstractC1199y {

        /* renamed from: d */
        public final WeakReference f3998d;

        public b(InterfaceC1197x0 interfaceC1197x0, C1145k0 c1145k0) {
            super(interfaceC1197x0);
            this.f3998d = new WeakReference(c1145k0);
            m4727a(new AbstractC1199y.a() { // from class: androidx.camera.core.l0
                @Override // androidx.camera.core.AbstractC1199y.a
                /* renamed from: a */
                public final void mo3850a(InterfaceC1197x0 interfaceC1197x02) {
                    C1145k0.b.m4582c(this.f4000a, interfaceC1197x02);
                }
            });
        }

        /* renamed from: c */
        public static /* synthetic */ void m4582c(b bVar, InterfaceC1197x0 interfaceC1197x0) {
            final C1145k0 c1145k0 = (C1145k0) bVar.f3998d.get();
            if (c1145k0 != null) {
                c1145k0.f3992t.execute(new Runnable() { // from class: androidx.camera.core.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        c1145k0.m4580x();
                    }
                });
            }
        }
    }

    public C1145k0(Executor executor) {
        this.f3992t = executor;
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: d */
    public InterfaceC1197x0 mo3872d(InterfaceC1045j1 interfaceC1045j1) {
        return interfaceC1045j1.mo3826b();
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: g */
    public void mo3875g() {
        synchronized (this.f3993u) {
            try {
                InterfaceC1197x0 interfaceC1197x0 = this.f3994v;
                if (interfaceC1197x0 != null) {
                    interfaceC1197x0.close();
                    this.f3994v = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.AbstractC0988i0
    /* renamed from: m */
    public void mo3878m(InterfaceC1197x0 interfaceC1197x0) {
        synchronized (this.f3993u) {
            try {
                if (!this.f3547s) {
                    interfaceC1197x0.close();
                    return;
                }
                if (this.f3995w == null) {
                    b bVar = new b(interfaceC1197x0, this);
                    this.f3995w = bVar;
                    AbstractC15002n.m52414j(m3873e(bVar), new a(bVar), AbstractC1101a.m4330a());
                } else {
                    if (interfaceC1197x0.mo3780A1().getTimestamp() <= this.f3995w.mo3780A1().getTimestamp()) {
                        interfaceC1197x0.close();
                    } else {
                        InterfaceC1197x0 interfaceC1197x02 = this.f3994v;
                        if (interfaceC1197x02 != null) {
                            interfaceC1197x02.close();
                        }
                        this.f3994v = interfaceC1197x0;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: x */
    public void m4580x() {
        synchronized (this.f3993u) {
            try {
                this.f3995w = null;
                InterfaceC1197x0 interfaceC1197x0 = this.f3994v;
                if (interfaceC1197x0 != null) {
                    this.f3994v = null;
                    mo3878m(interfaceC1197x0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
