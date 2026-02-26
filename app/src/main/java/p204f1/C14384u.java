package p204f1;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.AbstractC1203z0;
import androidx.camera.core.C0980f1;
import androidx.camera.core.C1176q1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.InterfaceC1200y0;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.AbstractC1063o;
import androidx.camera.core.impl.C1049k1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import p204f1.C14373o0;
import p204f1.C14384u;
import p204f1.C14393y0;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;
import p420n1.C19328t;

/* renamed from: f1.u */
/* loaded from: classes3.dex */
public class C14384u {

    /* renamed from: b */
    public C1176q1 f42563b;

    /* renamed from: c */
    public C1176q1 f42564c;

    /* renamed from: d */
    public C14373o0.a f42565d;

    /* renamed from: e */
    public c f42566e;

    /* renamed from: a */
    public C14375p0 f42562a = null;

    /* renamed from: f */
    public C14352e0 f42567f = null;

    /* renamed from: f1.u$a */
    public class a extends AbstractC1059n {
        public a() {
        }

        /* renamed from: e */
        public static /* synthetic */ void m50727e(a aVar) {
            C14375p0 c14375p0 = C14384u.this.f42562a;
            if (c14375p0 != null) {
                c14375p0.m50683n();
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: d */
        public void mo4206d(int i11) {
            AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.t
                @Override // java.lang.Runnable
                public final void run() {
                    C14384u.a.m50727e(this.f42549a);
                }
            });
        }
    }

    /* renamed from: f1.u$c */
    public static abstract class c {

        /* renamed from: b */
        public DeferrableSurface f42572b;

        /* renamed from: a */
        public AbstractC1059n f42571a = new a();

        /* renamed from: c */
        public DeferrableSurface f42573c = null;

        /* renamed from: f1.u$c$a */
        public class a extends AbstractC1059n {
            public a() {
            }
        }

        /* renamed from: m */
        public static c m50729m(Size size, int i11, int i12, boolean z11, InterfaceC1200y0 interfaceC1200y0, Size size2, int i13) {
            return new C14342b(size, i11, i12, z11, interfaceC1200y0, size2, i13, new C19328t(), new C19328t());
        }

        /* renamed from: a */
        public AbstractC1059n m50730a() {
            return this.f42571a;
        }

        /* renamed from: b */
        public abstract C19328t mo50590b();

        /* renamed from: c */
        public abstract InterfaceC1200y0 mo50591c();

        /* renamed from: d */
        public abstract int mo50592d();

        /* renamed from: e */
        public abstract int mo50593e();

        /* renamed from: f */
        public abstract int mo50594f();

        /* renamed from: g */
        public abstract Size mo50595g();

        /* renamed from: h */
        public DeferrableSurface m50731h() {
            return this.f42573c;
        }

        /* renamed from: i */
        public abstract C19328t mo50596i();

        /* renamed from: j */
        public abstract Size mo50597j();

        /* renamed from: k */
        public DeferrableSurface m50732k() {
            DeferrableSurface deferrableSurface = this.f42572b;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        /* renamed from: l */
        public abstract boolean mo50598l();

        /* renamed from: n */
        public void m50733n(AbstractC1059n abstractC1059n) {
            this.f42571a = abstractC1059n;
        }

        /* renamed from: o */
        public void m50734o(Surface surface, Size size, int i11) {
            this.f42573c = new C1049k1(surface, size, i11);
        }

        /* renamed from: p */
        public void m50735p(Surface surface) {
            AbstractC1614i.m7171j(this.f42572b == null, "The surface is already set.");
            this.f42572b = new C1049k1(surface, mo50597j(), mo50592d());
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m50710a(C14384u c14384u, C14375p0 c14375p0) {
        c14384u.m50720k(c14375p0);
        c14384u.f42567f.m50608h(c14375p0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m50711b(C14384u c14384u, InterfaceC1045j1 interfaceC1045j1) {
        c14384u.getClass();
        try {
            InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
            if (interfaceC1197x0Mo3826b != null) {
                c14384u.m50721l(interfaceC1197x0Mo3826b);
            }
        } catch (IllegalStateException e11) {
            AbstractC0967c1.m3809d("CaptureNode", "Failed to acquire latest image of postview", e11);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m50713d(C14384u c14384u, InterfaceC1045j1 interfaceC1045j1) {
        c14384u.getClass();
        try {
            InterfaceC1197x0 interfaceC1197x0Mo3826b = interfaceC1045j1.mo3826b();
            if (interfaceC1197x0Mo3826b != null) {
                c14384u.m50719j(interfaceC1197x0Mo3826b);
                return;
            }
            C14375p0 c14375p0 = c14384u.f42562a;
            if (c14375p0 != null) {
                c14384u.m50724o(C14393y0.b.m50767c(c14375p0.m50674e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e11) {
            C14375p0 c14375p02 = c14384u.f42562a;
            if (c14375p02 != null) {
                c14384u.m50724o(C14393y0.b.m50767c(c14375p02.m50674e(), new ImageCaptureException(2, "Failed to acquire latest image", e11)));
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m50714e(C1176q1 c1176q1) {
        if (c1176q1 != null) {
            c1176q1.m4684j();
        }
    }

    /* renamed from: g */
    public static InterfaceC1045j1 m50716g(InterfaceC1200y0 interfaceC1200y0, int i11, int i12, int i13) {
        return interfaceC1200y0 != null ? interfaceC1200y0.m4729a(i11, i12, i13, 4, 0L) : AbstractC1203z0.m4731a(i11, i12, i13, 4);
    }

    /* renamed from: h */
    public int m50717h() {
        AbstractC1116o.m4401a();
        AbstractC1614i.m7171j(this.f42563b != null, "The ImageReader is not initialized.");
        return this.f42563b.m4683i();
    }

    /* renamed from: i */
    public final void m50718i(InterfaceC1197x0 interfaceC1197x0) {
        AbstractC1116o.m4401a();
        C14373o0.a aVar = this.f42565d;
        Objects.requireNonNull(aVar);
        aVar.mo50603a().accept(C14373o0.b.m50669c(this.f42562a, interfaceC1197x0));
        C14375p0 c14375p0 = this.f42562a;
        this.f42562a = null;
        c14375p0.m50686q();
    }

    /* renamed from: j */
    public void m50719j(InterfaceC1197x0 interfaceC1197x0) {
        AbstractC1116o.m4401a();
        if (this.f42562a == null) {
            AbstractC0967c1.m3817l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC1197x0);
            interfaceC1197x0.close();
            return;
        }
        if (((Integer) interfaceC1197x0.mo3780A1().mo3792b().m4269d(this.f42562a.m50678i())) != null) {
            m50718i(interfaceC1197x0);
        } else {
            AbstractC0967c1.m3817l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            interfaceC1197x0.close();
        }
    }

    /* renamed from: k */
    public void m50720k(C14375p0 c14375p0) {
        AbstractC1116o.m4401a();
        AbstractC1614i.m7171j(c14375p0.m50677h().size() == 1, "only one capture stage is supported.");
        AbstractC1614i.m7171j(m50717h() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f42562a = c14375p0;
        AbstractC15002n.m52414j(c14375p0.m50670a(), new b(c14375p0), AbstractC1101a.m4330a());
    }

    /* renamed from: l */
    public final void m50721l(InterfaceC1197x0 interfaceC1197x0) {
        if (this.f42562a == null) {
            AbstractC0967c1.m3817l("CaptureNode", "Postview image is closed due to request completed or aborted");
            interfaceC1197x0.close();
        } else {
            C14373o0.a aVar = this.f42565d;
            Objects.requireNonNull(aVar);
            aVar.mo50606d().accept(C14373o0.b.m50669c(this.f42562a, interfaceC1197x0));
        }
    }

    /* renamed from: m */
    public void m50722m() {
        AbstractC1116o.m4401a();
        c cVar = this.f42566e;
        Objects.requireNonNull(cVar);
        C1176q1 c1176q1 = this.f42563b;
        Objects.requireNonNull(c1176q1);
        m50723n(cVar, c1176q1, this.f42564c);
    }

    /* renamed from: n */
    public final void m50723n(c cVar, final C1176q1 c1176q1, final C1176q1 c1176q12) {
        cVar.m50732k().mo3909d();
        cVar.m50732k().m3916k().mo5612b(new Runnable() { // from class: f1.r
            @Override // java.lang.Runnable
            public final void run() {
                c1176q1.m4684j();
            }
        }, AbstractC1101a.m4333d());
        if (cVar.m50731h() != null) {
            cVar.m50731h().mo3909d();
            cVar.m50731h().m3916k().mo5612b(new Runnable() { // from class: f1.s
                @Override // java.lang.Runnable
                public final void run() {
                    C14384u.m50714e(c1176q12);
                }
            }, AbstractC1101a.m4333d());
        }
    }

    /* renamed from: o */
    public void m50724o(C14393y0.b bVar) {
        AbstractC1116o.m4401a();
        C14375p0 c14375p0 = this.f42562a;
        if (c14375p0 == null || c14375p0.m50674e() != bVar.mo50644b()) {
            return;
        }
        this.f42562a.m50681l(bVar.mo50643a());
    }

    /* renamed from: p */
    public void m50725p(AbstractC1199y.a aVar) {
        AbstractC1116o.m4401a();
        AbstractC1614i.m7171j(this.f42563b != null, "The ImageReader is not initialized.");
        this.f42563b.m4685k(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public C14373o0.a m50726q(c cVar) {
        InterfaceC1607b interfaceC1607b;
        C14352e0 c14352e0;
        AbstractC1614i.m7171j(this.f42566e == null && this.f42563b == null, "CaptureNode does not support recreation yet.");
        this.f42566e = cVar;
        Size sizeMo50597j = cVar.mo50597j();
        int iMo50592d = cVar.mo50592d();
        boolean zMo50598l = cVar.mo50598l();
        AbstractC1059n aVar = new a();
        if (zMo50598l) {
            cVar.mo50591c();
            C14352e0 c14352e02 = new C14352e0(m50716g(null, sizeMo50597j.getWidth(), sizeMo50597j.getHeight(), iMo50592d));
            this.f42567f = c14352e02;
            interfaceC1607b = new InterfaceC1607b() { // from class: f1.n
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    C14384u.m50710a(this.f42505a, (C14375p0) obj);
                }
            };
            c14352e0 = c14352e02;
        } else {
            cVar.mo50591c();
            C0980f1 c0980f1 = new C0980f1(sizeMo50597j.getWidth(), sizeMo50597j.getHeight(), iMo50592d, 4);
            aVar = AbstractC1063o.m4218b(aVar, c0980f1.m3853m());
            interfaceC1607b = new InterfaceC1607b() { // from class: f1.m
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    this.f42502a.m50720k((C14375p0) obj);
                }
            };
            c14352e0 = c0980f1;
        }
        cVar.m50733n(aVar);
        Surface surface = c14352e0.getSurface();
        Objects.requireNonNull(surface);
        cVar.m50735p(surface);
        this.f42563b = new C1176q1(c14352e0);
        c14352e0.mo3830f(new InterfaceC1045j1.a() { // from class: f1.o
            @Override // androidx.camera.core.impl.InterfaceC1045j1.a
            /* renamed from: a */
            public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                C14384u.m50713d(this.f42508a, interfaceC1045j1);
            }
        }, AbstractC1101a.m4333d());
        if (cVar.mo50595g() != null) {
            cVar.mo50591c();
            InterfaceC1045j1 interfaceC1045j1M50716g = m50716g(null, cVar.mo50595g().getWidth(), cVar.mo50595g().getHeight(), cVar.mo50594f());
            interfaceC1045j1M50716g.mo3830f(new InterfaceC1045j1.a() { // from class: f1.p
                @Override // androidx.camera.core.impl.InterfaceC1045j1.a
                /* renamed from: a */
                public final void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
                    C14384u.m50711b(this.f42523a, interfaceC1045j1);
                }
            }, AbstractC1101a.m4333d());
            this.f42564c = new C1176q1(interfaceC1045j1M50716g);
            cVar.m50734o(interfaceC1045j1M50716g.getSurface(), cVar.mo50595g(), cVar.mo50594f());
        }
        cVar.mo50596i().m62029a(interfaceC1607b);
        cVar.mo50590b().m62029a(new InterfaceC1607b() { // from class: f1.q
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                this.f42535a.m50724o((C14393y0.b) obj);
            }
        });
        C14373o0.a aVarM50668e = C14373o0.a.m50668e(cVar.mo50592d(), cVar.mo50593e());
        this.f42565d = aVarM50668e;
        return aVarM50668e;
    }

    /* renamed from: f1.u$b */
    public class b implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ C14375p0 f42569a;

        public b(C14375p0 c14375p0) {
            this.f42569a = c14375p0;
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            AbstractC1116o.m4401a();
            if (this.f42569a == C14384u.this.f42562a) {
                AbstractC0967c1.m3817l("CaptureNode", "request aborted, id=" + C14384u.this.f42562a.m50674e());
                if (C14384u.this.f42567f != null) {
                    C14384u.this.f42567f.m50609i();
                }
                C14384u.this.f42562a = null;
            }
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
        }
    }
}
