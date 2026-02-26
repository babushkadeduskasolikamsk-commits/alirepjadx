package p204f1;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p204f1.AbstractC14353e1;
import p315j$.util.Objects;

/* renamed from: f1.s0 */
/* loaded from: classes3.dex */
public class C14381s0 implements InterfaceC14385u0 {

    /* renamed from: a */
    public final AbstractC14353e1 f42540a;

    /* renamed from: b */
    public final AbstractC14353e1.a f42541b;

    /* renamed from: e */
    public CallbackToFutureAdapter.C1421a f42544e;

    /* renamed from: f */
    public CallbackToFutureAdapter.C1421a f42545f;

    /* renamed from: i */
    public InterfaceFutureC11769o f42548i;

    /* renamed from: g */
    public boolean f42546g = false;

    /* renamed from: h */
    public boolean f42547h = false;

    /* renamed from: c */
    public final InterfaceFutureC11769o f42542c = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: f1.q0
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
        /* renamed from: a */
        public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
            return C14381s0.m50689h(this.f42536a, c1421a);
        }
    });

    /* renamed from: d */
    public final InterfaceFutureC11769o f42543d = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: f1.r0
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
        /* renamed from: a */
        public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
            return C14381s0.m50690i(this.f42538a, c1421a);
        }
    });

    public C14381s0(AbstractC14353e1 abstractC14353e1, AbstractC14353e1.a aVar) {
        this.f42540a = abstractC14353e1;
        this.f42541b = aVar;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m50689h(C14381s0 c14381s0, CallbackToFutureAdapter.C1421a c1421a) {
        c14381s0.f42544e = c1421a;
        return "CaptureCompleteFuture";
    }

    /* renamed from: i */
    public static /* synthetic */ Object m50690i(C14381s0 c14381s0, CallbackToFutureAdapter.C1421a c1421a) {
        c14381s0.f42545f = c1421a;
        return "RequestCompleteFuture";
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: a */
    public void mo50691a(Bitmap bitmap) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        this.f42540a.m50630t(bitmap);
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: b */
    public void mo50692b() {
        AbstractC1116o.m4401a();
        if (this.f42546g || this.f42547h) {
            return;
        }
        this.f42547h = true;
        this.f42540a.mo50621j();
        ImageCapture.InterfaceC0940f interfaceC0940fMo50623l = this.f42540a.mo50623l();
        if (interfaceC0940fMo50623l != null) {
            interfaceC0940fMo50623l.mo3645b();
        }
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: c */
    public void mo50693c(ImageCapture.C0942h c0942h) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        m50701m();
        m50704p();
        this.f42540a.m50631u(c0942h);
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: d */
    public void mo50694d(ImageCaptureException imageCaptureException) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        m50701m();
        m50704p();
        m50705q(imageCaptureException);
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: e */
    public void mo50695e(InterfaceC1197x0 interfaceC1197x0) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            interfaceC1197x0.close();
            return;
        }
        m50701m();
        m50704p();
        this.f42540a.m50632v(interfaceC1197x0);
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: f */
    public void mo50696f(ImageCaptureException imageCaptureException) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        boolean zM50617f = this.f42540a.m50617f();
        if (!zM50617f) {
            m50705q(imageCaptureException);
        }
        m50704p();
        this.f42544e.m5635f(imageCaptureException);
        if (zM50617f) {
            this.f42541b.mo50633b(this.f42540a);
        }
    }

    @Override // p204f1.InterfaceC14385u0
    /* renamed from: g */
    public void mo50697g() {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        if (!this.f42547h) {
            mo50692b();
        }
        this.f42544e.m5632c(null);
    }

    @Override // p204f1.InterfaceC14385u0
    public boolean isAborted() {
        return this.f42546g;
    }

    /* renamed from: j */
    public final void m50698j(ImageCaptureException imageCaptureException) {
        AbstractC1116o.m4401a();
        this.f42546g = true;
        InterfaceFutureC11769o interfaceFutureC11769o = this.f42548i;
        Objects.requireNonNull(interfaceFutureC11769o);
        interfaceFutureC11769o.cancel(true);
        this.f42544e.m5635f(imageCaptureException);
        this.f42545f.m5632c(null);
    }

    /* renamed from: k */
    public void m50699k(ImageCaptureException imageCaptureException) {
        AbstractC1116o.m4401a();
        if (this.f42543d.isDone()) {
            return;
        }
        m50698j(imageCaptureException);
        m50705q(imageCaptureException);
    }

    /* renamed from: l */
    public void m50700l() {
        AbstractC1116o.m4401a();
        if (this.f42543d.isDone()) {
            return;
        }
        m50698j(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f42541b.mo50633b(this.f42540a);
    }

    /* renamed from: m */
    public final void m50701m() {
        AbstractC1614i.m7171j(this.f42542c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* renamed from: n */
    public InterfaceFutureC11769o m50702n() {
        AbstractC1116o.m4401a();
        return this.f42542c;
    }

    /* renamed from: o */
    public InterfaceFutureC11769o m50703o() {
        AbstractC1116o.m4401a();
        return this.f42543d;
    }

    @Override // p204f1.InterfaceC14385u0
    public void onCaptureProcessProgressed(int i11) {
        AbstractC1116o.m4401a();
        if (this.f42546g) {
            return;
        }
        this.f42540a.m50628r(i11);
    }

    /* renamed from: p */
    public final void m50704p() {
        AbstractC1614i.m7171j(!this.f42543d.isDone(), "The callback can only complete once.");
        this.f42545f.m5632c(null);
    }

    /* renamed from: q */
    public final void m50705q(ImageCaptureException imageCaptureException) {
        AbstractC1116o.m4401a();
        this.f42540a.m50629s(imageCaptureException);
    }

    /* renamed from: r */
    public void m50706r(InterfaceFutureC11769o interfaceFutureC11769o) {
        AbstractC1116o.m4401a();
        AbstractC1614i.m7171j(this.f42548i == null, "CaptureRequestFuture can only be set once.");
        this.f42548i = interfaceFutureC11769o;
    }
}
