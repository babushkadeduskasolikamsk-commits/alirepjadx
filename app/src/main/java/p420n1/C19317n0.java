package p420n1;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.AbstractC1113l;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1607b;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: n1.n0 */
/* loaded from: classes3.dex */
public final class C19317n0 implements SurfaceOutput {

    /* renamed from: b */
    public final Surface f56577b;

    /* renamed from: c */
    public final int f56578c;

    /* renamed from: d */
    public final int f56579d;

    /* renamed from: e */
    public final Size f56580e;

    /* renamed from: f */
    public final SurfaceOutput.AbstractC0947a f56581f;

    /* renamed from: g */
    public final SurfaceOutput.AbstractC0947a f56582g;

    /* renamed from: h */
    public final float[] f56583h;

    /* renamed from: i */
    public final float[] f56584i;

    /* renamed from: j */
    public final float[] f56585j;

    /* renamed from: k */
    public final float[] f56586k;

    /* renamed from: l */
    public InterfaceC1607b f56587l;

    /* renamed from: m */
    public Executor f56588m;

    /* renamed from: p */
    public final InterfaceFutureC11769o f56591p;

    /* renamed from: q */
    public CallbackToFutureAdapter.C1421a f56592q;

    /* renamed from: r */
    public Matrix f56593r;

    /* renamed from: a */
    public final Object f56576a = new Object();

    /* renamed from: n */
    public boolean f56589n = false;

    /* renamed from: o */
    public boolean f56590o = false;

    public C19317n0(Surface surface, int i11, int i12, Size size, SurfaceOutput.AbstractC0947a abstractC0947a, SurfaceOutput.AbstractC0947a abstractC0947a2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f56583h = fArr;
        float[] fArr2 = new float[16];
        this.f56584i = fArr2;
        float[] fArr3 = new float[16];
        this.f56585j = fArr3;
        float[] fArr4 = new float[16];
        this.f56586k = fArr4;
        this.f56577b = surface;
        this.f56578c = i11;
        this.f56579d = i12;
        this.f56580e = size;
        this.f56581f = abstractC0947a;
        this.f56582g = abstractC0947a2;
        this.f56593r = matrix;
        m62000c(fArr, fArr3, abstractC0947a);
        m62000c(fArr2, fArr4, abstractC0947a2);
        this.f56591p = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: n1.l0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C19317n0.m61998a(this.f56570a, c1421a);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ Object m61998a(C19317n0 c19317n0, CallbackToFutureAdapter.C1421a c1421a) {
        c19317n0.f56592q = c1421a;
        return "SurfaceOutputImpl close future complete";
    }

    /* renamed from: b */
    public static /* synthetic */ void m61999b(C19317n0 c19317n0, AtomicReference atomicReference) {
        c19317n0.getClass();
        ((InterfaceC1607b) atomicReference.get()).accept(SurfaceOutput.Event.m3684c(0, c19317n0));
    }

    /* renamed from: c */
    public static void m62000c(float[] fArr, float[] fArr2, SurfaceOutput.AbstractC0947a abstractC0947a) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (abstractC0947a == null) {
            return;
        }
        AbstractC1113l.m4397d(fArr, 0.5f);
        AbstractC1113l.m4396c(fArr, abstractC0947a.mo3692e(), 0.5f, 0.5f);
        if (abstractC0947a.mo3691d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix matrixM4409e = AbstractC1117p.m4409e(AbstractC1117p.m4423s(abstractC0947a.mo3690c()), AbstractC1117p.m4423s(AbstractC1117p.m4420p(abstractC0947a.mo3690c(), abstractC0947a.mo3692e())), abstractC0947a.mo3692e(), abstractC0947a.mo3691d());
        RectF rectF = new RectF(abstractC0947a.mo3689b());
        matrixM4409e.mapRect(rectF);
        float width = rectF.left / r1.getWidth();
        float height = ((r1.getHeight() - rectF.height()) - rectF.top) / r1.getHeight();
        float fWidth = rectF.width() / r1.getWidth();
        float fHeight = rectF.height() / r1.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        m62001e(fArr2, abstractC0947a.mo3688a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    /* renamed from: e */
    public static void m62001e(float[] fArr, CameraInternal cameraInternal) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        AbstractC1113l.m4397d(fArr, 0.5f);
        if (cameraInternal != null) {
            AbstractC1614i.m7171j(cameraInternal.mo2642o(), "Camera has no transform.");
            AbstractC1113l.m4396c(fArr, cameraInternal.mo2617a().mo3246a(), 0.5f, 0.5f);
            if (cameraInternal.mo2636l()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // androidx.camera.core.SurfaceOutput
    /* renamed from: C */
    public void mo3681C(float[] fArr, float[] fArr2, boolean z11) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z11 ? this.f56583h : this.f56584i, 0);
    }

    @Override // androidx.camera.core.SurfaceOutput
    /* renamed from: U0 */
    public void mo3682U0(float[] fArr, float[] fArr2) {
        mo3681C(fArr, fArr2, true);
    }

    @Override // androidx.camera.core.SurfaceOutput
    /* renamed from: V0 */
    public Surface mo3683V0(Executor executor, InterfaceC1607b interfaceC1607b) {
        boolean z11;
        synchronized (this.f56576a) {
            this.f56588m = executor;
            this.f56587l = interfaceC1607b;
            z11 = this.f56589n;
        }
        if (z11) {
            m62003h();
        }
        return this.f56577b;
    }

    @Override // androidx.camera.core.SurfaceOutput, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f56576a) {
            try {
                if (!this.f56590o) {
                    this.f56590o = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f56592q.m5632c(null);
    }

    /* renamed from: g */
    public InterfaceFutureC11769o m62002g() {
        return this.f56591p;
    }

    @Override // androidx.camera.core.SurfaceOutput
    public int getFormat() {
        return this.f56579d;
    }

    @Override // androidx.camera.core.SurfaceOutput
    public Size getSize() {
        return this.f56580e;
    }

    /* renamed from: h */
    public void m62003h() {
        Executor executor;
        InterfaceC1607b interfaceC1607b;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f56576a) {
            try {
                if (this.f56588m == null || (interfaceC1607b = this.f56587l) == null) {
                    this.f56589n = true;
                } else if (!this.f56590o) {
                    atomicReference.set(interfaceC1607b);
                    executor = this.f56588m;
                    this.f56589n = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: n1.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19317n0.m61999b(this.f56572a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e11) {
                AbstractC0967c1.m3807b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e11);
            }
        }
    }
}
