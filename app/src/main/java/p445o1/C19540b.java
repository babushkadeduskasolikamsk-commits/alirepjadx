package p445o1;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.C0963b1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.processing.util.GLUtils;
import androidx.core.util.AbstractC1614i;
import java.util.Map;
import p420n1.C19332w;
import p481p1.AbstractC20005d;
import p481p1.AbstractC20007f;

/* renamed from: o1.b */
/* loaded from: classes3.dex */
public final class C19540b extends C19332w {

    /* renamed from: n */
    public int f57413n = -1;

    /* renamed from: o */
    public int f57414o = -1;

    /* renamed from: p */
    public final C0963b1 f57415p;

    /* renamed from: q */
    public final C0963b1 f57416q;

    public C19540b(C0963b1 c0963b1, C0963b1 c0963b12) {
        this.f57415p = c0963b1;
        this.f57416q = c0963b12;
    }

    /* renamed from: u */
    public static float[] m62570u(Size size, Size size2, C0963b1 c0963b1) {
        float[] fArrM4656l = GLUtils.m4656l();
        float[] fArrM4656l2 = GLUtils.m4656l();
        float[] fArrM4656l3 = GLUtils.m4656l();
        Matrix.scaleM(fArrM4656l, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArrM4656l2, 0, c0963b1.m3797c() / c0963b1.m3799e(), c0963b1.m3798d() / c0963b1.m3796b(), 0.0f);
        Matrix.multiplyMM(fArrM4656l3, 0, fArrM4656l, 0, fArrM4656l2, 0);
        return fArrM4656l3;
    }

    @Override // p420n1.C19332w
    /* renamed from: h */
    public AbstractC20005d mo62040h(DynamicRange dynamicRange, Map map) throws Throwable {
        AbstractC20005d abstractC20005dMo62040h = super.mo62040h(dynamicRange, map);
        this.f57413n = GLUtils.m4660p();
        this.f57414o = GLUtils.m4660p();
        return abstractC20005dMo62040h;
    }

    @Override // p420n1.C19332w
    /* renamed from: k */
    public void mo62043k() {
        super.mo62043k();
        this.f57413n = -1;
        this.f57414o = -1;
    }

    /* renamed from: t */
    public int m62571t(boolean z11) {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        return z11 ? this.f57413n : this.f57414o;
    }

    /* renamed from: v */
    public void m62572v(long j11, Surface surface, SurfaceOutput surfaceOutput, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        AbstractC20007f abstractC20007fM62038f = m62038f(surface);
        if (abstractC20007fM62038f == GLUtils.f4058l) {
            abstractC20007fM62038f = m62035c(surface);
            if (abstractC20007fM62038f == null) {
                return;
            } else {
                this.f56625b.put(surface, abstractC20007fM62038f);
            }
        }
        AbstractC20007f abstractC20007f = abstractC20007fM62038f;
        if (surface != this.f56632i) {
            m62041i(abstractC20007f.mo64287a());
            this.f56632i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        m62573w(abstractC20007f, surfaceOutput, surfaceTexture, this.f57415p, this.f57413n, true);
        m62573w(abstractC20007f, surfaceOutput, surfaceTexture2, this.f57416q, this.f57414o, true);
        EGLExt.eglPresentationTimeANDROID(this.f56627d, abstractC20007f.mo64287a(), j11);
        if (EGL14.eglSwapBuffers(this.f56627d, abstractC20007f.mo64287a())) {
            return;
        }
        AbstractC0967c1.m3817l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m62045m(surface, false);
    }

    /* renamed from: w */
    public final void m62573w(AbstractC20007f abstractC20007f, SurfaceOutput surfaceOutput, SurfaceTexture surfaceTexture, C0963b1 c0963b1, int i11, boolean z11) {
        m62051s(i11);
        GLES20.glViewport(0, 0, abstractC20007f.mo64289c(), abstractC20007f.mo64288b());
        GLES20.glScissor(0, 0, abstractC20007f.mo64289c(), abstractC20007f.mo64288b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        surfaceOutput.mo3681C(fArr2, fArr, z11);
        GLUtils.AbstractC1172e abstractC1172e = (GLUtils.AbstractC1172e) AbstractC1614i.m7168g(this.f56634k);
        if (abstractC1172e instanceof GLUtils.C1173f) {
            ((GLUtils.C1173f) abstractC1172e).m4680h(fArr2);
        }
        abstractC1172e.m4676e(m62570u(new Size((int) (abstractC20007f.mo64289c() * c0963b1.m3799e()), (int) (abstractC20007f.mo64288b() * c0963b1.m3796b())), new Size(abstractC20007f.mo64289c(), abstractC20007f.mo64288b()), c0963b1));
        abstractC1172e.m4675d(c0963b1.m3795a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.m4651g("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
