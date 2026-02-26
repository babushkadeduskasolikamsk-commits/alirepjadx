package p420n1;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.AbstractC1113l;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.processing.util.GLUtils;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;

/* renamed from: n1.s */
/* loaded from: classes3.dex */
public class C19326s implements InterfaceC19321p0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    public final C19332w f56608a;

    /* renamed from: b */
    public final HandlerThread f56609b;

    /* renamed from: c */
    public final Executor f56610c;

    /* renamed from: d */
    public final Handler f56611d;

    /* renamed from: e */
    public final AtomicBoolean f56612e;

    /* renamed from: f */
    public final float[] f56613f;

    /* renamed from: g */
    public final float[] f56614g;

    /* renamed from: h */
    public final Map f56615h;

    /* renamed from: i */
    public int f56616i;

    /* renamed from: j */
    public boolean f56617j;

    /* renamed from: k */
    public final List f56618k;

    /* renamed from: n1.s$a */
    public static class a {

        /* renamed from: a */
        public static InterfaceC21967a f56619a = new InterfaceC21967a() { // from class: n1.r
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return new C19326s((DynamicRange) obj);
            }
        };

        /* renamed from: a */
        public static InterfaceC19321p0 m62027a(DynamicRange dynamicRange) {
            return (InterfaceC19321p0) f56619a.apply(dynamicRange);
        }
    }

    /* renamed from: n1.s$b */
    public static abstract class b {
        /* renamed from: d */
        public static C19290a m62028d(int i11, int i12, CallbackToFutureAdapter.C1421a c1421a) {
            return new C19290a(i11, i12, c1421a);
        }

        /* renamed from: a */
        public abstract CallbackToFutureAdapter.C1421a mo61956a();

        /* renamed from: b */
        public abstract int mo61957b();

        /* renamed from: c */
        public abstract int mo61958c();
    }

    public C19326s(DynamicRange dynamicRange) {
        this(dynamicRange, Collections.EMPTY_MAP);
    }

    /* renamed from: f */
    public static /* synthetic */ void m62008f(C19326s c19326s, SurfaceRequest surfaceRequest, SurfaceTexture surfaceTexture, Surface surface, SurfaceRequest.Result result) {
        c19326s.getClass();
        surfaceRequest.m3703k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c19326s.f56616i--;
        c19326s.m62020r();
    }

    /* renamed from: g */
    public static /* synthetic */ void m62009g(C19326s c19326s) {
        c19326s.f56617j = true;
        c19326s.m62020r();
    }

    /* renamed from: h */
    public static /* synthetic */ void m62010h(C19326s c19326s, DynamicRange dynamicRange, Map map, CallbackToFutureAdapter.C1421a c1421a) throws Throwable {
        c19326s.getClass();
        try {
            c19326s.f56608a.mo62040h(dynamicRange, map);
            c1421a.m5632c(null);
        } catch (RuntimeException e11) {
            c1421a.m5635f(e11);
        }
    }

    /* renamed from: i */
    public static /* synthetic */ Object m62011i(final C19326s c19326s, int i11, int i12, final CallbackToFutureAdapter.C1421a c1421a) {
        c19326s.getClass();
        final C19290a c19290aM62028d = b.m62028d(i11, i12, c1421a);
        c19326s.m62022t(new Runnable() { // from class: n1.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f56538a.f56618k.add(c19290aM62028d);
            }
        }, new Runnable() { // from class: n1.h
            @Override // java.lang.Runnable
            public final void run() {
                c1421a.m5635f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    /* renamed from: j */
    public static /* synthetic */ void m62012j(C19326s c19326s, SurfaceRequest surfaceRequest, SurfaceRequest.AbstractC0953f abstractC0953f) {
        c19326s.getClass();
        GLUtils.InputFormat inputFormat = GLUtils.InputFormat.DEFAULT;
        if (surfaceRequest.m3706n().m3522d() && abstractC0953f.mo3730e()) {
            inputFormat = GLUtils.InputFormat.YUV;
        }
        c19326s.f56608a.m62047o(inputFormat);
    }

    /* renamed from: k */
    public static /* synthetic */ void m62013k(final C19326s c19326s, final SurfaceOutput surfaceOutput) {
        Surface surfaceMo3683V0 = surfaceOutput.mo3683V0(c19326s.f56610c, new InterfaceC1607b() { // from class: n1.n
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C19326s.m62014l(this.f56574a, surfaceOutput, (SurfaceOutput.Event) obj);
            }
        });
        c19326s.f56608a.m62042j(surfaceMo3683V0);
        c19326s.f56615h.put(surfaceOutput, surfaceMo3683V0);
    }

    /* renamed from: l */
    public static /* synthetic */ void m62014l(C19326s c19326s, SurfaceOutput surfaceOutput, SurfaceOutput.Event event) {
        c19326s.getClass();
        surfaceOutput.close();
        Surface surface = (Surface) c19326s.f56615h.remove(surfaceOutput);
        if (surface != null) {
            c19326s.f56608a.m62050r(surface);
        }
    }

    /* renamed from: m */
    public static /* synthetic */ Object m62015m(final C19326s c19326s, final DynamicRange dynamicRange, final Map map, final CallbackToFutureAdapter.C1421a c1421a) {
        c19326s.getClass();
        c19326s.m62021s(new Runnable() { // from class: n1.q
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C19326s.m62010h(this.f56600a, dynamicRange, map, c1421a);
            }
        });
        return "Init GlRenderer";
    }

    /* renamed from: n */
    public static /* synthetic */ void m62016n() {
    }

    /* renamed from: p */
    public static /* synthetic */ void m62018p(final C19326s c19326s, final SurfaceRequest surfaceRequest) throws ExecutionException, InterruptedException {
        c19326s.f56616i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c19326s.f56608a.m62039g());
        surfaceTexture.setDefaultBufferSize(surfaceRequest.m3708p().getWidth(), surfaceRequest.m3708p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        surfaceRequest.m3714v(c19326s.f56610c, new SurfaceRequest.InterfaceC0954g() { // from class: n1.o
            @Override // androidx.camera.core.SurfaceRequest.InterfaceC0954g
            /* renamed from: a */
            public final void mo3732a(SurfaceRequest.AbstractC0953f abstractC0953f) {
                C19326s.m62012j(this.f56594a, surfaceRequest, abstractC0953f);
            }
        });
        surfaceRequest.m3713u(surface, c19326s.f56610c, new InterfaceC1607b() { // from class: n1.p
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C19326s.m62008f(this.f56596a, surfaceRequest, surfaceTexture, surface, (SurfaceRequest.Result) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(c19326s, c19326s.f56611d);
    }

    /* renamed from: q */
    public static /* synthetic */ void m62019q(C19326s c19326s, Runnable runnable, Runnable runnable2) {
        if (c19326s.f56617j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    @Override // p420n1.InterfaceC19321p0
    /* renamed from: a */
    public void mo62005a() {
        if (this.f56612e.getAndSet(true)) {
            return;
        }
        m62021s(new Runnable() { // from class: n1.m
            @Override // java.lang.Runnable
            public final void run() {
                C19326s.m62009g(this.f56571a);
            }
        });
    }

    @Override // androidx.camera.core.InterfaceC1186t1
    /* renamed from: b */
    public void mo4704b(final SurfaceRequest surfaceRequest) {
        if (this.f56612e.get()) {
            surfaceRequest.m3716x();
            return;
        }
        Runnable runnable = new Runnable() { // from class: n1.k
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                C19326s.m62018p(this.f56548a, surfaceRequest);
            }
        };
        Objects.requireNonNull(surfaceRequest);
        m62022t(runnable, new RunnableC19312l(surfaceRequest));
    }

    @Override // p420n1.InterfaceC19321p0
    /* renamed from: c */
    public InterfaceFutureC11769o mo62006c(final int i11, final int i12) {
        return AbstractC15002n.m52423s(CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: n1.f
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C19326s.m62011i(this.f56534a, i11, i12, c1421a);
            }
        }));
    }

    @Override // androidx.camera.core.InterfaceC1186t1
    /* renamed from: d */
    public void mo4705d(final SurfaceOutput surfaceOutput) {
        if (this.f56612e.get()) {
            surfaceOutput.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: n1.i
            @Override // java.lang.Runnable
            public final void run() {
                C19326s.m62013k(this.f56543a, surfaceOutput);
            }
        };
        Objects.requireNonNull(surfaceOutput);
        m62022t(runnable, new RunnableC19308j(surfaceOutput));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) throws IOException {
        if (this.f56612e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f56613f);
        Triple triple = null;
        for (Map.Entry entry : this.f56615h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            SurfaceOutput surfaceOutput = (SurfaceOutput) entry.getKey();
            surfaceOutput.mo3682U0(this.f56614g, this.f56613f);
            if (surfaceOutput.getFormat() == 34) {
                try {
                    this.f56608a.m62046n(surfaceTexture.getTimestamp(), this.f56614g, surface);
                } catch (RuntimeException e11) {
                    AbstractC0967c1.m3809d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e11);
                }
            } else {
                AbstractC1614i.m7171j(surfaceOutput.getFormat() == 256, "Unsupported format: " + surfaceOutput.getFormat());
                AbstractC1614i.m7171j(triple == null, "Only one JPEG output is supported.");
                triple = new Triple(surface, surfaceOutput.getSize(), (float[]) this.f56614g.clone());
            }
        }
        try {
            m62026x(triple);
        } catch (RuntimeException e12) {
            m62023u(e12);
        }
    }

    /* renamed from: r */
    public final void m62020r() {
        if (this.f56617j && this.f56616i == 0) {
            Iterator it = this.f56615h.keySet().iterator();
            while (it.hasNext()) {
                ((SurfaceOutput) it.next()).close();
            }
            Iterator it2 = this.f56618k.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).mo61956a().m5635f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f56615h.clear();
            this.f56608a.mo62043k();
            this.f56609b.quit();
        }
    }

    /* renamed from: s */
    public final void m62021s(Runnable runnable) {
        m62022t(runnable, new Runnable() { // from class: n1.d
            @Override // java.lang.Runnable
            public final void run() {
                C19326s.m62016n();
            }
        });
    }

    /* renamed from: t */
    public final void m62022t(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f56610c.execute(new Runnable() { // from class: n1.e
                @Override // java.lang.Runnable
                public final void run() {
                    C19326s.m62019q(this.f56526a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e11) {
            AbstractC0967c1.m3818m("DefaultSurfaceProcessor", "Unable to executor runnable", e11);
            runnable2.run();
        }
    }

    /* renamed from: u */
    public final void m62023u(Throwable th2) {
        Iterator it = this.f56618k.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo61956a().m5635f(th2);
        }
        this.f56618k.clear();
    }

    /* renamed from: v */
    public final Bitmap m62024v(Size size, float[] fArr, int i11) {
        float[] fArr2 = (float[]) fArr.clone();
        AbstractC1113l.m4396c(fArr2, i11, 0.5f, 0.5f);
        AbstractC1113l.m4397d(fArr2, 0.5f);
        return this.f56608a.m62048p(AbstractC1117p.m4420p(size, i11), fArr2);
    }

    /* renamed from: w */
    public final void m62025w(final DynamicRange dynamicRange, final Map map) throws ExecutionException, InterruptedException {
        try {
            CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: n1.c
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C19326s.m62015m(this.f56519a, dynamicRange, map, c1421a);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e11) {
            e = e11;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    /* renamed from: x */
    public final void m62026x(Triple triple) throws IOException {
        if (this.f56618k.isEmpty()) {
            return;
        }
        if (triple == null) {
            m62023u(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = this.f56618k.iterator();
                Bitmap bitmapM62024v = null;
                byte[] byteArray = null;
                int iMo61958c = -1;
                int iMo61957b = -1;
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (iMo61958c != bVar.mo61958c() || bitmapM62024v == null) {
                        iMo61958c = bVar.mo61958c();
                        if (bitmapM62024v != null) {
                            bitmapM62024v.recycle();
                        }
                        bitmapM62024v = m62024v((Size) triple.getSecond(), (float[]) triple.getThird(), iMo61958c);
                        iMo61957b = -1;
                    }
                    if (iMo61957b != bVar.mo61957b()) {
                        byteArrayOutputStream.reset();
                        iMo61957b = bVar.mo61957b();
                        bitmapM62024v.compress(Bitmap.CompressFormat.JPEG, iMo61957b, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = (Surface) triple.getFirst();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.m3671o(surface, byteArray);
                    bVar.mo61956a().m5632c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e11) {
            m62023u(e11);
        }
    }

    public C19326s(DynamicRange dynamicRange, Map map) throws ExecutionException, InterruptedException {
        this.f56612e = new AtomicBoolean(false);
        this.f56613f = new float[16];
        this.f56614g = new float[16];
        this.f56615h = new LinkedHashMap();
        this.f56616i = 0;
        this.f56617j = false;
        this.f56618k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f56609b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f56611d = handler;
        this.f56610c = AbstractC1101a.m4334e(handler);
        this.f56608a = new C19332w();
        try {
            m62025w(dynamicRange, map);
        } catch (RuntimeException e11) {
            mo62005a();
            throw e11;
        }
    }
}
