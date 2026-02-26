package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.view.AbstractC1365c;
import androidx.camera.view.C1368f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.content.ContextCompat;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;
import p254h1.InterfaceC14991c;
import p315j$.util.Objects;

/* renamed from: androidx.camera.view.f */
/* loaded from: classes3.dex */
public final class C1368f extends AbstractC1365c {

    /* renamed from: e */
    public TextureView f4738e;

    /* renamed from: f */
    public SurfaceTexture f4739f;

    /* renamed from: g */
    public InterfaceFutureC11769o f4740g;

    /* renamed from: h */
    public SurfaceRequest f4741h;

    /* renamed from: i */
    public boolean f4742i;

    /* renamed from: j */
    public SurfaceTexture f4743j;

    /* renamed from: k */
    public AtomicReference f4744k;

    /* renamed from: l */
    public AbstractC1365c.a f4745l;

    /* renamed from: m */
    public Executor f4746m;

    /* renamed from: androidx.camera.view.f$a */
    public class a implements TextureView.SurfaceTextureListener {

        /* renamed from: androidx.camera.view.f$a$a, reason: collision with other inner class name */
        public class C23494a implements InterfaceC14991c {

            /* renamed from: a */
            public final /* synthetic */ SurfaceTexture f4748a;

            public C23494a(SurfaceTexture surfaceTexture) {
                this.f4748a = surfaceTexture;
            }

            @Override // p254h1.InterfaceC14991c
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(SurfaceRequest.Result result) {
                AbstractC1614i.m7171j(result.mo3718a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                AbstractC0967c1.m3806a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f4748a.release();
                C1368f c1368f = C1368f.this;
                if (c1368f.f4743j != null) {
                    c1368f.f4743j = null;
                }
            }

            @Override // p254h1.InterfaceC14991c
            public void onFailure(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }
        }

        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            AbstractC0967c1.m3806a("TextureViewImpl", "SurfaceTexture available. Size: " + i11 + "x" + i12);
            C1368f c1368f = C1368f.this;
            c1368f.f4739f = surfaceTexture;
            if (c1368f.f4740g == null) {
                c1368f.m5423q();
                return;
            }
            AbstractC1614i.m7168g(c1368f.f4741h);
            AbstractC0967c1.m3806a("TextureViewImpl", "Surface invalidated " + C1368f.this.f4741h);
            C1368f.this.f4741h.m3705m().mo3909d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C1368f c1368f = C1368f.this;
            c1368f.f4739f = null;
            InterfaceFutureC11769o interfaceFutureC11769o = c1368f.f4740g;
            if (interfaceFutureC11769o == null) {
                AbstractC0967c1.m3806a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            AbstractC15002n.m52414j(interfaceFutureC11769o, new C23494a(surfaceTexture), ContextCompat.m6906j(C1368f.this.f4738e.getContext()));
            C1368f.this.f4743j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            AbstractC0967c1.m3806a("TextureViewImpl", "SurfaceTexture size changed: " + i11 + "x" + i12);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) C1368f.this.f4744k.getAndSet(null);
            if (c1421a != null) {
                c1421a.m5632c(null);
            }
            C1368f.this.getClass();
            Executor executor = C1368f.this.f4746m;
        }
    }

    public C1368f(FrameLayout frameLayout, C1364b c1364b) {
        super(frameLayout, c1364b);
        this.f4742i = false;
        this.f4744k = new AtomicReference();
    }

    /* renamed from: j */
    public static /* synthetic */ Object m5416j(C1368f c1368f, Surface surface, final CallbackToFutureAdapter.C1421a c1421a) throws ExecutionException, InterruptedException {
        c1368f.getClass();
        AbstractC0967c1.m3806a("TextureViewImpl", "Surface set on Preview.");
        SurfaceRequest surfaceRequest = c1368f.f4741h;
        Executor executorM4330a = AbstractC1101a.m4330a();
        Objects.requireNonNull(c1421a);
        surfaceRequest.m3713u(surface, executorM4330a, new InterfaceC1607b() { // from class: b2.g0
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                c1421a.m5632c((SurfaceRequest.Result) obj);
            }
        });
        return "provideSurface[request=" + c1368f.f4741h + " surface=" + surface + "]";
    }

    /* renamed from: k */
    public static /* synthetic */ void m5417k(C1368f c1368f, Surface surface, InterfaceFutureC11769o interfaceFutureC11769o, SurfaceRequest surfaceRequest) {
        c1368f.getClass();
        AbstractC0967c1.m3806a("TextureViewImpl", "Safe to release surface.");
        c1368f.m5421o();
        surface.release();
        if (c1368f.f4740g == interfaceFutureC11769o) {
            c1368f.f4740g = null;
        }
        if (c1368f.f4741h == surfaceRequest) {
            c1368f.f4741h = null;
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m5418l(C1368f c1368f, SurfaceRequest surfaceRequest) {
        SurfaceRequest surfaceRequest2 = c1368f.f4741h;
        if (surfaceRequest2 != null && surfaceRequest2 == surfaceRequest) {
            c1368f.f4741h = null;
            c1368f.f4740g = null;
        }
        c1368f.m5421o();
    }

    /* renamed from: m */
    public static /* synthetic */ Object m5419m(C1368f c1368f, CallbackToFutureAdapter.C1421a c1421a) {
        c1368f.f4744k.set(c1421a);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: b */
    public View mo5389b() {
        return this.f4738e;
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: c */
    public Bitmap mo5390c() {
        TextureView textureView = this.f4738e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f4738e.getBitmap();
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: d */
    public void mo5391d() {
        m5422p();
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: e */
    public void mo5392e() {
        this.f4742i = true;
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: g */
    public void mo5394g(final SurfaceRequest surfaceRequest, AbstractC1365c.a aVar) {
        this.f4715a = surfaceRequest.m3708p();
        this.f4745l = aVar;
        m5420n();
        SurfaceRequest surfaceRequest2 = this.f4741h;
        if (surfaceRequest2 != null) {
            surfaceRequest2.m3716x();
        }
        this.f4741h = surfaceRequest;
        surfaceRequest.m3702j(ContextCompat.m6906j(this.f4738e.getContext()), new Runnable() { // from class: b2.h0
            @Override // java.lang.Runnable
            public final void run() {
                C1368f.m5418l(this.f11653a, surfaceRequest);
            }
        });
        m5423q();
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: i */
    public InterfaceFutureC11769o mo5396i() {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: b2.i0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1368f.m5419m(this.f11656a, c1421a);
            }
        });
    }

    /* renamed from: n */
    public void m5420n() {
        AbstractC1614i.m7168g(this.f4716b);
        AbstractC1614i.m7168g(this.f4715a);
        TextureView textureView = new TextureView(this.f4716b.getContext());
        this.f4738e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f4715a.getWidth(), this.f4715a.getHeight()));
        this.f4738e.setSurfaceTextureListener(new a());
        this.f4716b.removeAllViews();
        this.f4716b.addView(this.f4738e);
    }

    /* renamed from: o */
    public final void m5421o() {
        AbstractC1365c.a aVar = this.f4745l;
        if (aVar != null) {
            aVar.mo5397a();
            this.f4745l = null;
        }
    }

    /* renamed from: p */
    public final void m5422p() {
        if (!this.f4742i || this.f4743j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f4738e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f4743j;
        if (surfaceTexture != surfaceTexture2) {
            this.f4738e.setSurfaceTexture(surfaceTexture2);
            this.f4743j = null;
            this.f4742i = false;
        }
    }

    /* renamed from: q */
    public void m5423q() {
        SurfaceTexture surfaceTexture;
        Size size = this.f4715a;
        if (size == null || (surfaceTexture = this.f4739f) == null || this.f4741h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f4715a.getHeight());
        final Surface surface = new Surface(this.f4739f);
        final SurfaceRequest surfaceRequest = this.f4741h;
        final InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: b2.j0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1368f.m5416j(this.f11658a, surface, c1421a);
            }
        });
        this.f4740g = interfaceFutureC11769oM5629a;
        interfaceFutureC11769oM5629a.mo5612b(new Runnable() { // from class: b2.k0
            @Override // java.lang.Runnable
            public final void run() {
                C1368f.m5417k(this.f11662a, surface, interfaceFutureC11769oM5629a, surfaceRequest);
            }
        }, ContextCompat.m6906j(this.f4738e.getContext()));
        m5393f();
    }
}
