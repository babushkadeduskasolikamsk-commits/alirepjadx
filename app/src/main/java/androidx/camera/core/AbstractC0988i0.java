package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import android.os.Build;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.InterfaceC1045j1;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.OperationCanceledException;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import p254h1.AbstractC15002n;
import p318j1.AbstractC17380a;

/* renamed from: androidx.camera.core.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC0988i0 implements InterfaceC1045j1.a {

    /* renamed from: a */
    public ImageAnalysis.InterfaceC0932a f3529a;

    /* renamed from: b */
    public volatile int f3530b;

    /* renamed from: c */
    public volatile int f3531c;

    /* renamed from: e */
    public volatile boolean f3533e;

    /* renamed from: f */
    public volatile boolean f3534f;

    /* renamed from: g */
    public Executor f3535g;

    /* renamed from: h */
    public C1176q1 f3536h;

    /* renamed from: i */
    public ImageWriter f3537i;

    /* renamed from: n */
    public ByteBuffer f3542n;

    /* renamed from: o */
    public ByteBuffer f3543o;

    /* renamed from: p */
    public ByteBuffer f3544p;

    /* renamed from: q */
    public ByteBuffer f3545q;

    /* renamed from: d */
    public volatile int f3532d = 1;

    /* renamed from: j */
    public Rect f3538j = new Rect();

    /* renamed from: k */
    public Rect f3539k = new Rect();

    /* renamed from: l */
    public Matrix f3540l = new Matrix();

    /* renamed from: m */
    public Matrix f3541m = new Matrix();

    /* renamed from: r */
    public final Object f3546r = new Object();

    /* renamed from: s */
    public boolean f3547s = true;

    /* renamed from: b */
    public static /* synthetic */ void m3867b(AbstractC0988i0 abstractC0988i0, InterfaceC1197x0 interfaceC1197x0, Matrix matrix, InterfaceC1197x0 interfaceC1197x02, Rect rect, ImageAnalysis.InterfaceC0932a interfaceC0932a, CallbackToFutureAdapter.C1421a c1421a) {
        if (!abstractC0988i0.f3547s) {
            c1421a.m5635f(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        C1179r1 c1179r1 = new C1179r1(interfaceC1197x02, AbstractC0959a1.m3790d(interfaceC1197x0.mo3780A1().mo3792b(), interfaceC1197x0.mo3780A1().getTimestamp(), abstractC0988i0.f3533e ? 0 : abstractC0988i0.f3530b, matrix));
        if (!rect.isEmpty()) {
            c1179r1.mo3783p0(rect);
        }
        interfaceC0932a.mo3560d(c1179r1);
        c1421a.m5632c(null);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m3868c(final AbstractC0988i0 abstractC0988i0, Executor executor, final InterfaceC1197x0 interfaceC1197x0, final Matrix matrix, final InterfaceC1197x0 interfaceC1197x02, final Rect rect, final ImageAnalysis.InterfaceC0932a interfaceC0932a, final CallbackToFutureAdapter.C1421a c1421a) {
        abstractC0988i0.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.h0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0988i0.m3867b(this.f3519a, interfaceC1197x0, matrix, interfaceC1197x02, rect, interfaceC0932a, c1421a);
            }
        });
        return "analyzeImage";
    }

    /* renamed from: i */
    public static C1176q1 m3869i(int i11, int i12, int i13, int i14, int i15) {
        boolean z11 = i13 == 90 || i13 == 270;
        int i16 = z11 ? i12 : i11;
        if (!z11) {
            i11 = i12;
        }
        return new C1176q1(AbstractC1203z0.m4731a(i16, i11, i14, i15));
    }

    /* renamed from: k */
    public static Matrix m3870k(int i11, int i12, int i13, int i14, int i15) {
        Matrix matrix = new Matrix();
        if (i15 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i11, i12), AbstractC1117p.f3928a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i15);
            matrix.postConcat(AbstractC1117p.m4407c(new RectF(0.0f, 0.0f, i13, i14)));
        }
        return matrix;
    }

    /* renamed from: l */
    public static Rect m3871l(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @Override // androidx.camera.core.impl.InterfaceC1045j1.a
    /* renamed from: a */
    public void mo3213a(InterfaceC1045j1 interfaceC1045j1) {
        try {
            InterfaceC1197x0 interfaceC1197x0Mo3872d = mo3872d(interfaceC1045j1);
            if (interfaceC1197x0Mo3872d != null) {
                mo3878m(interfaceC1197x0Mo3872d);
            }
        } catch (IllegalStateException e11) {
            AbstractC0967c1.m3809d("ImageAnalysisAnalyzer", "Failed to acquire image.", e11);
        }
    }

    /* renamed from: d */
    public abstract InterfaceC1197x0 mo3872d(InterfaceC1045j1 interfaceC1045j1);

    /* renamed from: e */
    public InterfaceFutureC11769o m3873e(final InterfaceC1197x0 interfaceC1197x0) throws Throwable {
        Object obj;
        final Executor executor;
        final ImageAnalysis.InterfaceC0932a interfaceC0932a;
        boolean z11;
        C1176q1 c1176q1;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        InterfaceC1197x0 interfaceC1197x02;
        InterfaceC1197x0 interfaceC1197x0M3669m;
        int i11 = this.f3533e ? this.f3530b : 0;
        Object obj2 = this.f3546r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f3535g;
                    interfaceC0932a = this.f3529a;
                    z11 = this.f3533e && i11 != this.f3531c;
                    if (z11) {
                        m3880o(interfaceC1197x0, i11);
                    }
                    if (this.f3533e) {
                        m3876h(interfaceC1197x0);
                    }
                    try {
                        c1176q1 = this.f3536h;
                        try {
                            imageWriter = this.f3537i;
                            byteBuffer = this.f3542n;
                            try {
                                byteBuffer2 = this.f3543o;
                                byteBuffer3 = this.f3544p;
                                byteBuffer4 = this.f3545q;
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    obj = obj2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
        if (interfaceC0932a == null || executor == null || !this.f3547s) {
            return AbstractC15002n.m52418n(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (c1176q1 == null) {
            interfaceC1197x02 = null;
        } else {
            if (this.f3532d == 2) {
                interfaceC1197x0M3669m = ImageProcessingUtil.m3663g(interfaceC1197x0, c1176q1, byteBuffer, i11, this.f3534f);
            } else {
                if (this.f3532d == 1) {
                    if (this.f3534f) {
                        ImageProcessingUtil.m3659c(interfaceC1197x0);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        interfaceC1197x0M3669m = ImageProcessingUtil.m3669m(interfaceC1197x0, c1176q1, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i11);
                    }
                }
                interfaceC1197x02 = null;
            }
            interfaceC1197x02 = interfaceC1197x0M3669m;
        }
        boolean z12 = interfaceC1197x02 == null;
        final InterfaceC1197x0 interfaceC1197x03 = z12 ? interfaceC1197x0 : interfaceC1197x02;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f3546r) {
            if (z11 && !z12) {
                try {
                    m3879n(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q(), interfaceC1197x03.mo3785r(), interfaceC1197x03.mo3784q());
                } finally {
                }
            }
            this.f3531c = i11;
            rect.set(this.f3539k);
            matrix.set(this.f3541m);
        }
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.g0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC0988i0.m3868c(this.f3503a, executor, interfaceC1197x0, matrix, interfaceC1197x03, rect, interfaceC0932a, c1421a);
            }
        });
    }

    /* renamed from: f */
    public void m3874f() {
        this.f3547s = true;
    }

    /* renamed from: g */
    public abstract void mo3875g();

    /* renamed from: h */
    public final void m3876h(InterfaceC1197x0 interfaceC1197x0) {
        if (this.f3532d != 1) {
            if (this.f3532d == 2 && this.f3542n == null) {
                this.f3542n = ByteBuffer.allocateDirect(interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q() * 4);
                return;
            }
            return;
        }
        if (this.f3543o == null) {
            this.f3543o = ByteBuffer.allocateDirect(interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q());
        }
        this.f3543o.position(0);
        if (this.f3544p == null) {
            this.f3544p = ByteBuffer.allocateDirect((interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q()) / 4);
        }
        this.f3544p.position(0);
        if (this.f3545q == null) {
            this.f3545q = ByteBuffer.allocateDirect((interfaceC1197x0.mo3785r() * interfaceC1197x0.mo3784q()) / 4);
        }
        this.f3545q.position(0);
    }

    /* renamed from: j */
    public void m3877j() {
        this.f3547s = false;
        mo3875g();
    }

    /* renamed from: m */
    public abstract void mo3878m(InterfaceC1197x0 interfaceC1197x0);

    /* renamed from: n */
    public final void m3879n(int i11, int i12, int i13, int i14) {
        Matrix matrixM3870k = m3870k(i11, i12, i13, i14, this.f3530b);
        this.f3539k = m3871l(this.f3538j, matrixM3870k);
        this.f3541m.setConcat(this.f3540l, matrixM3870k);
    }

    /* renamed from: o */
    public final void m3880o(InterfaceC1197x0 interfaceC1197x0, int i11) {
        C1176q1 c1176q1 = this.f3536h;
        if (c1176q1 == null) {
            return;
        }
        c1176q1.m4684j();
        this.f3536h = m3869i(interfaceC1197x0.mo3785r(), interfaceC1197x0.mo3784q(), i11, this.f3536h.mo3827c(), this.f3536h.mo3829e());
        if (Build.VERSION.SDK_INT < 23 || this.f3532d != 1) {
            return;
        }
        ImageWriter imageWriter = this.f3537i;
        if (imageWriter != null) {
            AbstractC17380a.m56567a(imageWriter);
        }
        this.f3537i = AbstractC17380a.m56569c(this.f3536h.getSurface(), this.f3536h.mo3829e());
    }

    /* renamed from: p */
    public void m3881p(Executor executor, ImageAnalysis.InterfaceC0932a interfaceC0932a) {
        if (interfaceC0932a == null) {
            mo3875g();
        }
        synchronized (this.f3546r) {
            this.f3529a = interfaceC0932a;
            this.f3535g = executor;
        }
    }

    /* renamed from: q */
    public void m3882q(boolean z11) {
        this.f3534f = z11;
    }

    /* renamed from: r */
    public void m3883r(int i11) {
        this.f3532d = i11;
    }

    /* renamed from: s */
    public void m3884s(boolean z11) {
        this.f3533e = z11;
    }

    /* renamed from: t */
    public void m3885t(C1176q1 c1176q1) {
        synchronized (this.f3546r) {
            this.f3536h = c1176q1;
        }
    }

    /* renamed from: u */
    public void m3886u(int i11) {
        this.f3530b = i11;
    }

    /* renamed from: v */
    public void m3887v(Matrix matrix) {
        synchronized (this.f3546r) {
            this.f3540l = matrix;
            this.f3541m = new Matrix(this.f3540l);
        }
    }

    /* renamed from: w */
    public void m3888w(Rect rect) {
        synchronized (this.f3546r) {
            this.f3538j = rect;
            this.f3539k = new Rect(this.f3538j);
        }
    }
}
