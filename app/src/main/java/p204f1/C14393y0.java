package p204f1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.C1610e;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import p204f1.AbstractC14353e1;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;

/* renamed from: f1.y0 */
/* loaded from: classes3.dex */
public class C14393y0 implements AbstractC1199y.a, AbstractC14353e1.a {

    /* renamed from: b */
    public final InterfaceC14390x f42588b;

    /* renamed from: c */
    public C14392y f42589c;

    /* renamed from: d */
    public C14381s0 f42590d;

    /* renamed from: e */
    public final List f42591e;

    /* renamed from: a */
    public final Deque f42587a = new ArrayDeque();

    /* renamed from: f */
    public boolean f42592f = false;

    /* renamed from: f1.y0$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ C14366l f42593a;

        public a(C14366l c14366l) {
            this.f42593a = c14366l;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r12) {
            C14393y0.this.f42588b.mo3622c();
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            if (this.f42593a.m50651b()) {
                return;
            }
            int iM4164f = ((C1052l0) this.f42593a.m50650a().get(0)).m4164f();
            if (th2 instanceof ImageCaptureException) {
                C14393y0.this.f42589c.m50751j(b.m50767c(iM4164f, (ImageCaptureException) th2));
            } else {
                C14393y0.this.f42589c.m50751j(b.m50767c(iM4164f, new ImageCaptureException(2, "Failed to submit capture request", th2)));
            }
            C14393y0.this.f42588b.mo3622c();
        }
    }

    /* renamed from: f1.y0$b */
    public static abstract class b {
        /* renamed from: c */
        public static b m50767c(int i11, ImageCaptureException imageCaptureException) {
            return new C14356g(i11, imageCaptureException);
        }

        /* renamed from: a */
        public abstract ImageCaptureException mo50643a();

        /* renamed from: b */
        public abstract int mo50644b();
    }

    public C14393y0(InterfaceC14390x interfaceC14390x) {
        AbstractC1116o.m4401a();
        this.f42588b = interfaceC14390x;
        this.f42591e = new ArrayList();
    }

    /* renamed from: c */
    public static /* synthetic */ void m50755c(C14393y0 c14393y0) {
        c14393y0.f42590d = null;
        c14393y0.m50759g();
    }

    @Override // androidx.camera.core.AbstractC1199y.a
    /* renamed from: a */
    public void mo3850a(InterfaceC1197x0 interfaceC1197x0) {
        AbstractC1101a.m4333d().execute(new Runnable() { // from class: f1.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f42579a.m50759g();
            }
        });
    }

    @Override // p204f1.AbstractC14353e1.a
    /* renamed from: b */
    public void mo50633b(AbstractC14353e1 abstractC14353e1) {
        AbstractC1116o.m4401a();
        AbstractC0967c1.m3806a("TakePictureManager", "Add a new request for retrying.");
        this.f42587a.addFirst(abstractC14353e1);
        m50759g();
    }

    /* renamed from: e */
    public void m50757e() {
        AbstractC1116o.m4401a();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        Iterator it = this.f42587a.iterator();
        while (it.hasNext()) {
            ((AbstractC14353e1) it.next()).m50629s(imageCaptureException);
        }
        this.f42587a.clear();
        Iterator it2 = new ArrayList(this.f42591e).iterator();
        while (it2.hasNext()) {
            ((C14381s0) it2.next()).m50699k(imageCaptureException);
        }
    }

    /* renamed from: f */
    public boolean m50758f() {
        return this.f42590d != null;
    }

    /* renamed from: g */
    public void m50759g() {
        AbstractC14353e1 abstractC14353e1;
        AbstractC1116o.m4401a();
        if (m50758f() || this.f42592f || this.f42589c.m50749h() == 0 || (abstractC14353e1 = (AbstractC14353e1) this.f42587a.poll()) == null) {
            return;
        }
        C14381s0 c14381s0 = new C14381s0(abstractC14353e1, this);
        m50765m(c14381s0);
        C1610e c1610eM50746e = this.f42589c.m50746e(abstractC14353e1, c14381s0, c14381s0.m50702n());
        C14366l c14366l = (C14366l) c1610eM50746e.f6275a;
        Objects.requireNonNull(c14366l);
        C14375p0 c14375p0 = (C14375p0) c1610eM50746e.f6276b;
        Objects.requireNonNull(c14375p0);
        this.f42589c.m50754m(c14375p0);
        c14381s0.m50706r(m50764l(c14366l));
    }

    /* renamed from: h */
    public void m50760h(AbstractC14353e1 abstractC14353e1) {
        AbstractC1116o.m4401a();
        this.f42587a.offer(abstractC14353e1);
        m50759g();
    }

    /* renamed from: i */
    public void m50761i() {
        AbstractC1116o.m4401a();
        this.f42592f = true;
        C14381s0 c14381s0 = this.f42590d;
        if (c14381s0 != null) {
            c14381s0.m50700l();
        }
    }

    /* renamed from: j */
    public void m50762j() {
        AbstractC1116o.m4401a();
        this.f42592f = false;
        m50759g();
    }

    /* renamed from: k */
    public void m50763k(C14392y c14392y) {
        AbstractC1116o.m4401a();
        this.f42589c = c14392y;
        c14392y.m50752k(this);
    }

    /* renamed from: l */
    public final InterfaceFutureC11769o m50764l(C14366l c14366l) {
        AbstractC1116o.m4401a();
        this.f42588b.mo3621b();
        InterfaceFutureC11769o interfaceFutureC11769oMo3620a = this.f42588b.mo3620a(c14366l.m50650a());
        AbstractC15002n.m52414j(interfaceFutureC11769oMo3620a, new a(c14366l), AbstractC1101a.m4333d());
        return interfaceFutureC11769oMo3620a;
    }

    /* renamed from: m */
    public final void m50765m(final C14381s0 c14381s0) {
        AbstractC1614i.m7170i(!m50758f());
        this.f42590d = c14381s0;
        c14381s0.m50702n().mo5612b(new Runnable() { // from class: f1.v0
            @Override // java.lang.Runnable
            public final void run() {
                C14393y0.m50755c(this.f42575a);
            }
        }, AbstractC1101a.m4330a());
        this.f42591e.add(c14381s0);
        c14381s0.m50703o().mo5612b(new Runnable() { // from class: f1.w0
            @Override // java.lang.Runnable
            public final void run() {
                this.f42577a.f42591e.remove(c14381s0);
            }
        }, AbstractC1101a.m4330a());
    }
}
