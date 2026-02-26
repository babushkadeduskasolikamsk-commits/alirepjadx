package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.AbstractC1365c;
import androidx.camera.view.C1367e;
import androidx.core.content.ContextCompat;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;

/* renamed from: androidx.camera.view.e */
/* loaded from: classes3.dex */
public final class C1367e extends AbstractC1365c {

    /* renamed from: e */
    public SurfaceView f4728e;

    /* renamed from: f */
    public final b f4729f;

    /* renamed from: androidx.camera.view.e$a */
    public static class a {
        /* renamed from: a */
        public static void m5409a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* renamed from: androidx.camera.view.e$b */
    public class b implements SurfaceHolder.Callback {

        /* renamed from: a */
        public Size f4730a;

        /* renamed from: b */
        public SurfaceRequest f4731b;

        /* renamed from: c */
        public SurfaceRequest f4732c;

        /* renamed from: d */
        public AbstractC1365c.a f4733d;

        /* renamed from: e */
        public Size f4734e;

        /* renamed from: f */
        public boolean f4735f = false;

        /* renamed from: g */
        public boolean f4736g = false;

        public b() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m5410a(AbstractC1365c.a aVar, SurfaceRequest.Result result) {
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.mo5397a();
            }
        }

        /* renamed from: b */
        public final boolean m5411b() {
            return (this.f4735f || this.f4731b == null || !Objects.equals(this.f4730a, this.f4734e)) ? false : true;
        }

        /* renamed from: c */
        public final void m5412c() {
            if (this.f4731b != null) {
                AbstractC0967c1.m3806a("SurfaceViewImpl", "Request canceled: " + this.f4731b);
                this.f4731b.m3716x();
            }
        }

        /* renamed from: d */
        public final void m5413d() {
            if (this.f4731b != null) {
                AbstractC0967c1.m3806a("SurfaceViewImpl", "Surface closed " + this.f4731b);
                this.f4731b.m3705m().mo3909d();
            }
        }

        /* renamed from: e */
        public void m5414e(SurfaceRequest surfaceRequest, AbstractC1365c.a aVar) {
            m5412c();
            if (this.f4736g) {
                this.f4736g = false;
                surfaceRequest.m3710r();
                return;
            }
            this.f4731b = surfaceRequest;
            this.f4733d = aVar;
            Size sizeM3708p = surfaceRequest.m3708p();
            this.f4730a = sizeM3708p;
            this.f4735f = false;
            if (m5415f()) {
                return;
            }
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Wait for new Surface creation.");
            C1367e.this.f4728e.getHolder().setFixedSize(sizeM3708p.getWidth(), sizeM3708p.getHeight());
        }

        /* renamed from: f */
        public final boolean m5415f() throws ExecutionException, InterruptedException {
            Surface surface = C1367e.this.f4728e.getHolder().getSurface();
            if (!m5411b()) {
                return false;
            }
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Surface set on Preview.");
            final AbstractC1365c.a aVar = this.f4733d;
            SurfaceRequest surfaceRequest = this.f4731b;
            Objects.requireNonNull(surfaceRequest);
            surfaceRequest.m3713u(surface, ContextCompat.m6906j(C1367e.this.f4728e.getContext()), new InterfaceC1607b() { // from class: b2.f0
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    C1367e.b.m5410a(aVar, (SurfaceRequest.Result) obj);
                }
            });
            this.f4735f = true;
            C1367e.this.m5393f();
            return true;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) throws ExecutionException, InterruptedException {
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Surface changed. Size: " + i12 + "x" + i13);
            this.f4734e = new Size(i12, i13);
            m5415f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SurfaceRequest surfaceRequest;
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Surface created.");
            if (!this.f4736g || (surfaceRequest = this.f4732c) == null) {
                return;
            }
            surfaceRequest.m3710r();
            this.f4732c = null;
            this.f4736g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AbstractC0967c1.m3806a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f4735f) {
                m5413d();
            } else {
                m5412c();
            }
            this.f4736g = true;
            SurfaceRequest surfaceRequest = this.f4731b;
            if (surfaceRequest != null) {
                this.f4732c = surfaceRequest;
            }
            this.f4735f = false;
            this.f4731b = null;
            this.f4733d = null;
            this.f4734e = null;
            this.f4730a = null;
        }
    }

    public C1367e(FrameLayout frameLayout, C1364b c1364b) {
        super(frameLayout, c1364b);
        this.f4729f = new b();
    }

    /* renamed from: k */
    public static /* synthetic */ void m5406k(Semaphore semaphore, int i11) {
        if (i11 == 0) {
            AbstractC0967c1.m3806a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            AbstractC0967c1.m3808c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i11);
        }
        semaphore.release();
    }

    /* renamed from: m */
    public static boolean m5407m(SurfaceView surfaceView, Size size, SurfaceRequest surfaceRequest) {
        return surfaceView != null && Objects.equals(size, surfaceRequest.m3708p());
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: b */
    public View mo5389b() {
        return this.f4728e;
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: c */
    public Bitmap mo5390c() {
        SurfaceView surfaceView = this.f4728e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f4728e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f4728e.getWidth(), this.f4728e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.m5409a(this.f4728e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: b2.e0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i11) {
                C1367e.m5406k(semaphore, i11);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                AbstractC0967c1.m3808c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e11) {
            AbstractC0967c1.m3809d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e11);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: d */
    public void mo5391d() {
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: e */
    public void mo5392e() {
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: g */
    public void mo5394g(final SurfaceRequest surfaceRequest, final AbstractC1365c.a aVar) {
        if (!m5407m(this.f4728e, this.f4715a, surfaceRequest)) {
            this.f4715a = surfaceRequest.m3708p();
            m5408l();
        }
        if (aVar != null) {
            surfaceRequest.m3702j(ContextCompat.m6906j(this.f4728e.getContext()), new Runnable() { // from class: b2.c0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo5397a();
                }
            });
        }
        this.f4728e.post(new Runnable() { // from class: b2.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f11642a.f4729f.m5414e(surfaceRequest, aVar);
            }
        });
    }

    @Override // androidx.camera.view.AbstractC1365c
    /* renamed from: i */
    public InterfaceFutureC11769o mo5396i() {
        return AbstractC15002n.m52420p(null);
    }

    /* renamed from: l */
    public void m5408l() {
        AbstractC1614i.m7168g(this.f4716b);
        AbstractC1614i.m7168g(this.f4715a);
        SurfaceView surfaceView = new SurfaceView(this.f4716b.getContext());
        this.f4728e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f4715a.getWidth(), this.f4715a.getHeight()));
        this.f4716b.removeAllViews();
        this.f4716b.addView(this.f4728e);
        this.f4728e.getHolder().addCallback(this.f4729f);
    }
}
