package p445o1;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C0963b1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function3;
import p315j$.util.Objects;
import p420n1.AbstractC19319o0;
import p420n1.InterfaceC19321p0;
import p420n1.RunnableC19308j;
import p420n1.RunnableC19312l;

/* renamed from: o1.n */
/* loaded from: classes3.dex */
public class C19552n implements InterfaceC19321p0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a */
    public final C19540b f57437a;

    /* renamed from: b */
    public final HandlerThread f57438b;

    /* renamed from: c */
    public final Executor f57439c;

    /* renamed from: d */
    public final Handler f57440d;

    /* renamed from: e */
    public int f57441e;

    /* renamed from: f */
    public boolean f57442f;

    /* renamed from: g */
    public final AtomicBoolean f57443g;

    /* renamed from: h */
    public final Map f57444h;

    /* renamed from: i */
    public SurfaceTexture f57445i;

    /* renamed from: j */
    public SurfaceTexture f57446j;

    /* renamed from: o1.n$a */
    public static class a {

        /* renamed from: a */
        public static Function3 f57447a = new Function3() { // from class: o1.m
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new C19552n((DynamicRange) obj, (C0963b1) obj2, (C0963b1) obj3);
            }
        };

        /* renamed from: a */
        public static InterfaceC19321p0 m62588a(DynamicRange dynamicRange, C0963b1 c0963b1, C0963b1 c0963b12) {
            return (InterfaceC19321p0) f57447a.invoke(dynamicRange, c0963b1, c0963b12);
        }
    }

    public C19552n(DynamicRange dynamicRange, C0963b1 c0963b1, C0963b1 c0963b12) {
        this(dynamicRange, Collections.EMPTY_MAP, c0963b1, c0963b12);
    }

    /* renamed from: e */
    public static /* synthetic */ void m62575e(C19552n c19552n, Runnable runnable, Runnable runnable2) {
        if (c19552n.f57442f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m62576f() {
    }

    /* renamed from: g */
    public static /* synthetic */ void m62577g(C19552n c19552n, SurfaceTexture surfaceTexture, Surface surface, SurfaceRequest.Result result) {
        c19552n.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c19552n.f57441e--;
        c19552n.m62584n();
    }

    /* renamed from: h */
    public static /* synthetic */ void m62578h(C19552n c19552n) {
        c19552n.f57442f = true;
        c19552n.m62584n();
    }

    /* renamed from: i */
    public static /* synthetic */ void m62579i(C19552n c19552n, SurfaceOutput surfaceOutput, SurfaceOutput.Event event) {
        c19552n.getClass();
        surfaceOutput.close();
        Surface surface = (Surface) c19552n.f57444h.remove(surfaceOutput);
        if (surface != null) {
            c19552n.f57437a.m62050r(surface);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m62580j(final C19552n c19552n, final SurfaceOutput surfaceOutput) {
        Surface surfaceMo3683V0 = surfaceOutput.mo3683V0(c19552n.f57439c, new InterfaceC1607b() { // from class: o1.i
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C19552n.m62579i(this.f57429a, surfaceOutput, (SurfaceOutput.Event) obj);
            }
        });
        c19552n.f57437a.m62042j(surfaceMo3683V0);
        c19552n.f57444h.put(surfaceOutput, surfaceMo3683V0);
    }

    /* renamed from: k */
    public static /* synthetic */ void m62581k(final C19552n c19552n, SurfaceRequest surfaceRequest) throws ExecutionException, InterruptedException {
        c19552n.f57441e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c19552n.f57437a.m62571t(surfaceRequest.m3711s()));
        surfaceTexture.setDefaultBufferSize(surfaceRequest.m3708p().getWidth(), surfaceRequest.m3708p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        surfaceRequest.m3713u(surface, c19552n.f57439c, new InterfaceC1607b() { // from class: o1.l
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C19552n.m62577g(this.f57434a, surfaceTexture, surface, (SurfaceRequest.Result) obj);
            }
        });
        if (surfaceRequest.m3711s()) {
            c19552n.f57445i = surfaceTexture;
        } else {
            c19552n.f57446j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(c19552n, c19552n.f57440d);
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m62582l(C19552n c19552n, DynamicRange dynamicRange, Map map, CallbackToFutureAdapter.C1421a c1421a) throws Throwable {
        c19552n.getClass();
        try {
            c19552n.f57437a.mo62040h(dynamicRange, map);
            c1421a.m5632c(null);
        } catch (RuntimeException e11) {
            c1421a.m5635f(e11);
        }
    }

    /* renamed from: m */
    public static /* synthetic */ Object m62583m(final C19552n c19552n, final DynamicRange dynamicRange, final Map map, final CallbackToFutureAdapter.C1421a c1421a) {
        c19552n.getClass();
        c19552n.m62585o(new Runnable() { // from class: o1.h
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C19552n.m62582l(this.f57425a, dynamicRange, map, c1421a);
            }
        });
        return "Init GlRenderer";
    }

    /* renamed from: n */
    private void m62584n() {
        if (this.f57442f && this.f57441e == 0) {
            Iterator it = this.f57444h.keySet().iterator();
            while (it.hasNext()) {
                ((SurfaceOutput) it.next()).close();
            }
            this.f57444h.clear();
            this.f57437a.mo62043k();
            this.f57438b.quit();
        }
    }

    /* renamed from: o */
    private void m62585o(Runnable runnable) {
        m62586p(runnable, new Runnable() { // from class: o1.k
            @Override // java.lang.Runnable
            public final void run() {
                C19552n.m62576f();
            }
        });
    }

    /* renamed from: p */
    private void m62586p(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f57439c.execute(new Runnable() { // from class: o1.j
                @Override // java.lang.Runnable
                public final void run() {
                    C19552n.m62575e(this.f57431a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e11) {
            AbstractC0967c1.m3818m("DualSurfaceProcessor", "Unable to executor runnable", e11);
            runnable2.run();
        }
    }

    /* renamed from: q */
    private void m62587q(final DynamicRange dynamicRange, final Map map) throws ExecutionException, InterruptedException {
        try {
            CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: o1.f
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
                /* renamed from: a */
                public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                    return C19552n.m62583m(this.f57420a, dynamicRange, map, c1421a);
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

    @Override // p420n1.InterfaceC19321p0
    /* renamed from: a */
    public void mo62005a() {
        if (this.f57443g.getAndSet(true)) {
            return;
        }
        m62585o(new Runnable() { // from class: o1.d
            @Override // java.lang.Runnable
            public final void run() {
                C19552n.m62578h(this.f57417a);
            }
        });
    }

    @Override // androidx.camera.core.InterfaceC1186t1
    /* renamed from: b */
    public void mo4704b(final SurfaceRequest surfaceRequest) {
        if (this.f57443g.get()) {
            surfaceRequest.m3716x();
            return;
        }
        Runnable runnable = new Runnable() { // from class: o1.e
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                C19552n.m62581k(this.f57418a, surfaceRequest);
            }
        };
        Objects.requireNonNull(surfaceRequest);
        m62586p(runnable, new RunnableC19312l(surfaceRequest));
    }

    @Override // p420n1.InterfaceC19321p0
    /* renamed from: c */
    public /* synthetic */ InterfaceFutureC11769o mo62006c(int i11, int i12) {
        return AbstractC19319o0.m62004a(this, i11, i12);
    }

    @Override // androidx.camera.core.InterfaceC1186t1
    /* renamed from: d */
    public void mo4705d(final SurfaceOutput surfaceOutput) {
        if (this.f57443g.get()) {
            surfaceOutput.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: o1.g
            @Override // java.lang.Runnable
            public final void run() {
                C19552n.m62580j(this.f57423a, surfaceOutput);
            }
        };
        Objects.requireNonNull(surfaceOutput);
        m62586p(runnable, new RunnableC19308j(surfaceOutput));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f57443g.get() || (surfaceTexture2 = this.f57445i) == null || this.f57446j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f57446j.updateTexImage();
        for (Map.Entry entry : this.f57444h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            SurfaceOutput surfaceOutput = (SurfaceOutput) entry.getKey();
            if (surfaceOutput.getFormat() == 34) {
                try {
                    this.f57437a.m62572v(surfaceTexture.getTimestamp(), surface, surfaceOutput, this.f57445i, this.f57446j);
                } catch (RuntimeException e11) {
                    AbstractC0967c1.m3809d("DualSurfaceProcessor", "Failed to render with OpenGL.", e11);
                }
            }
        }
    }

    public C19552n(DynamicRange dynamicRange, Map map, C0963b1 c0963b1, C0963b1 c0963b12) throws ExecutionException, InterruptedException {
        this.f57441e = 0;
        this.f57442f = false;
        this.f57443g = new AtomicBoolean(false);
        this.f57444h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f57438b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f57440d = handler;
        this.f57439c = AbstractC1101a.m4334e(handler);
        this.f57437a = new C19540b(c0963b1, c0963b12);
        try {
            m62587q(dynamicRange, map);
        } catch (RuntimeException e11) {
            mo62005a();
            throw e11;
        }
    }
}
