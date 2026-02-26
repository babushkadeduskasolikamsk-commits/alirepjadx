package p420n1;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.processing.util.GLUtils;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.C1610e;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p315j$.util.Objects;
import p481p1.AbstractC20005d;
import p481p1.AbstractC20007f;

/* renamed from: n1.w */
/* loaded from: classes3.dex */
public class C19332w {

    /* renamed from: c */
    public Thread f56626c;

    /* renamed from: g */
    public EGLConfig f56630g;

    /* renamed from: i */
    public Surface f56632i;

    /* renamed from: a */
    public final AtomicBoolean f56624a = new AtomicBoolean(false);

    /* renamed from: b */
    public final Map f56625b = new HashMap();

    /* renamed from: d */
    public EGLDisplay f56627d = EGL14.EGL_NO_DISPLAY;

    /* renamed from: e */
    public EGLContext f56628e = EGL14.EGL_NO_CONTEXT;

    /* renamed from: f */
    public int[] f56629f = GLUtils.f4047a;

    /* renamed from: h */
    public EGLSurface f56631h = EGL14.EGL_NO_SURFACE;

    /* renamed from: j */
    public Map f56633j = Collections.EMPTY_MAP;

    /* renamed from: k */
    public GLUtils.AbstractC1172e f56634k = null;

    /* renamed from: l */
    public GLUtils.InputFormat f56635l = GLUtils.InputFormat.UNKNOWN;

    /* renamed from: m */
    public int f56636m = -1;

    /* renamed from: a */
    public final void m62033a(int i11) {
        GLES20.glActiveTexture(33984);
        GLUtils.m4651g("glActiveTexture");
        GLES20.glBindTexture(36197, i11);
        GLUtils.m4651g("glBindTexture");
    }

    /* renamed from: b */
    public final void m62034b(DynamicRange dynamicRange, AbstractC20005d.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f56627d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f56627d, iArr, 0, iArr, 1)) {
            this.f56627d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (aVar != null) {
            aVar.mo64276c(iArr[0] + "." + iArr[1]);
        }
        int i11 = dynamicRange.m3522d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f56627d, new int[]{12324, i11, 12323, i11, 12322, i11, 12321, dynamicRange.m3522d() ? 2 : 8, 12325, 0, 12326, 0, 12352, dynamicRange.m3522d() ? 64 : 4, 12610, dynamicRange.m3522d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f56627d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, dynamicRange.m3522d() ? 3 : 2, 12344}, 0);
        GLUtils.m4650f("eglCreateContext");
        this.f56630g = eGLConfig;
        this.f56628e = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.f56627d, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    /* renamed from: c */
    public AbstractC20007f m62035c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f56627d;
            EGLConfig eGLConfig = this.f56630g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceM4661q = GLUtils.m4661q(eGLDisplay, eGLConfig, surface, this.f56629f);
            Size sizeM4668x = GLUtils.m4668x(this.f56627d, eGLSurfaceM4661q);
            return AbstractC20007f.m64294d(eGLSurfaceM4661q, sizeM4668x.getWidth(), sizeM4668x.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e11) {
            AbstractC0967c1.m3818m("OpenGlRenderer", "Failed to create EGL surface: " + e11.getMessage(), e11);
            return null;
        }
    }

    /* renamed from: d */
    public final void m62036d() {
        EGLDisplay eGLDisplay = this.f56627d;
        EGLConfig eGLConfig = this.f56630g;
        Objects.requireNonNull(eGLConfig);
        this.f56631h = GLUtils.m4658n(eGLDisplay, eGLConfig, 1, 1);
    }

    /* renamed from: e */
    public final C1610e m62037e(DynamicRange dynamicRange) {
        GLUtils.m4653i(this.f56624a, false);
        try {
            m62034b(dynamicRange, null);
            m62036d();
            m62041i(this.f56631h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f56627d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new C1610e(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e11) {
            AbstractC0967c1.m3818m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e11.getMessage(), e11);
            return new C1610e("", "");
        } finally {
            m62044l();
        }
    }

    /* renamed from: f */
    public AbstractC20007f m62038f(Surface surface) {
        AbstractC1614i.m7171j(this.f56625b.containsKey(surface), "The surface is not registered.");
        AbstractC20007f abstractC20007f = (AbstractC20007f) this.f56625b.get(surface);
        Objects.requireNonNull(abstractC20007f);
        return abstractC20007f;
    }

    /* renamed from: g */
    public int m62039g() {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        return this.f56636m;
    }

    /* renamed from: h */
    public AbstractC20005d mo62040h(DynamicRange dynamicRange, Map map) throws Throwable {
        GLUtils.m4653i(this.f56624a, false);
        AbstractC20005d.a aVarM64290a = AbstractC20005d.m64290a();
        try {
            if (dynamicRange.m3522d()) {
                C1610e c1610eM62037e = m62037e(dynamicRange);
                String str = (String) AbstractC1614i.m7168g((String) c1610eM62037e.f6275a);
                String str2 = (String) AbstractC1614i.m7168g((String) c1610eM62037e.f6276b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    AbstractC0967c1.m3817l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    dynamicRange = DynamicRange.f3305d;
                }
                this.f56629f = GLUtils.m4655k(str2, dynamicRange);
                aVarM64290a.mo64277d(str);
                aVarM64290a.mo64275b(str2);
            }
            m62034b(dynamicRange, aVarM64290a);
            m62036d();
            m62041i(this.f56631h);
            aVarM64290a.mo64278e(GLUtils.m4667w());
            this.f56633j = GLUtils.m4659o(dynamicRange, map);
            int iM4660p = GLUtils.m4660p();
            this.f56636m = iM4660p;
            m62051s(iM4660p);
            this.f56626c = Thread.currentThread();
            this.f56624a.set(true);
            return aVarM64290a.mo64274a();
        } catch (IllegalArgumentException e11) {
            e = e11;
            m62044l();
            throw e;
        } catch (IllegalStateException e12) {
            e = e12;
            m62044l();
            throw e;
        }
    }

    /* renamed from: i */
    public void m62041i(EGLSurface eGLSurface) {
        AbstractC1614i.m7168g(this.f56627d);
        AbstractC1614i.m7168g(this.f56628e);
        if (!EGL14.eglMakeCurrent(this.f56627d, eGLSurface, eGLSurface, this.f56628e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    /* renamed from: j */
    public void m62042j(Surface surface) {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        if (this.f56625b.containsKey(surface)) {
            return;
        }
        this.f56625b.put(surface, GLUtils.f4058l);
    }

    /* renamed from: k */
    public void mo62043k() {
        if (this.f56624a.getAndSet(false)) {
            GLUtils.m4652h(this.f56626c);
            m62044l();
        }
    }

    /* renamed from: l */
    public final void m62044l() {
        Iterator it = this.f56633j.values().iterator();
        while (it.hasNext()) {
            ((GLUtils.AbstractC1172e) it.next()).m4674b();
        }
        this.f56633j = Collections.EMPTY_MAP;
        this.f56634k = null;
        if (!Objects.equals(this.f56627d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f56627d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (AbstractC20007f abstractC20007f : this.f56625b.values()) {
                if (!Objects.equals(abstractC20007f.mo64287a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f56627d, abstractC20007f.mo64287a())) {
                    GLUtils.m4649e("eglDestroySurface");
                }
            }
            this.f56625b.clear();
            if (!Objects.equals(this.f56631h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f56627d, this.f56631h);
                this.f56631h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f56628e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f56627d, this.f56628e);
                this.f56628e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f56627d);
            this.f56627d = EGL14.EGL_NO_DISPLAY;
        }
        this.f56630g = null;
        this.f56636m = -1;
        this.f56635l = GLUtils.InputFormat.UNKNOWN;
        this.f56632i = null;
        this.f56626c = null;
    }

    /* renamed from: m */
    public void m62045m(Surface surface, boolean z11) {
        if (this.f56632i == surface) {
            this.f56632i = null;
            m62041i(this.f56631h);
        }
        AbstractC20007f abstractC20007f = z11 ? (AbstractC20007f) this.f56625b.remove(surface) : (AbstractC20007f) this.f56625b.put(surface, GLUtils.f4058l);
        if (abstractC20007f == null || abstractC20007f == GLUtils.f4058l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f56627d, abstractC20007f.mo64287a());
        } catch (RuntimeException e11) {
            AbstractC0967c1.m3818m("OpenGlRenderer", "Failed to destroy EGL surface: " + e11.getMessage(), e11);
        }
    }

    /* renamed from: n */
    public void m62046n(long j11, float[] fArr, Surface surface) {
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
        if (surface != this.f56632i) {
            m62041i(abstractC20007fM62038f.mo64287a());
            this.f56632i = surface;
            GLES20.glViewport(0, 0, abstractC20007fM62038f.mo64289c(), abstractC20007fM62038f.mo64288b());
            GLES20.glScissor(0, 0, abstractC20007fM62038f.mo64289c(), abstractC20007fM62038f.mo64288b());
        }
        GLUtils.AbstractC1172e abstractC1172e = (GLUtils.AbstractC1172e) AbstractC1614i.m7168g(this.f56634k);
        if (abstractC1172e instanceof GLUtils.C1173f) {
            ((GLUtils.C1173f) abstractC1172e).m4680h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.m4651g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f56627d, abstractC20007fM62038f.mo64287a(), j11);
        if (EGL14.eglSwapBuffers(this.f56627d, abstractC20007fM62038f.mo64287a())) {
            return;
        }
        AbstractC0967c1.m3817l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m62045m(surface, false);
    }

    /* renamed from: o */
    public void m62047o(GLUtils.InputFormat inputFormat) {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        if (this.f56635l != inputFormat) {
            this.f56635l = inputFormat;
            m62051s(this.f56636m);
        }
    }

    /* renamed from: p */
    public Bitmap m62048p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        m62049q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.m3666j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    /* renamed from: q */
    public final void m62049q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        AbstractC1614i.m7163b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        AbstractC1614i.m7163b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iM4665u = GLUtils.m4665u();
        GLES20.glActiveTexture(33985);
        GLUtils.m4651g("glActiveTexture");
        GLES20.glBindTexture(3553, iM4665u);
        GLUtils.m4651g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        GLUtils.m4651g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iM4664t = GLUtils.m4664t();
        GLES20.glBindFramebuffer(36160, iM4664t);
        GLUtils.m4651g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iM4665u, 0);
        GLUtils.m4651g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        GLUtils.m4651g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f56636m);
        GLUtils.m4651g("glBindTexture");
        this.f56632i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        GLUtils.AbstractC1172e abstractC1172e = (GLUtils.AbstractC1172e) AbstractC1614i.m7168g(this.f56634k);
        if (abstractC1172e instanceof GLUtils.C1173f) {
            ((GLUtils.C1173f) abstractC1172e).m4680h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLUtils.m4651g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        GLUtils.m4651g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLUtils.m4663s(iM4665u);
        GLUtils.m4662r(iM4664t);
        m62033a(this.f56636m);
    }

    /* renamed from: r */
    public void m62050r(Surface surface) {
        GLUtils.m4653i(this.f56624a, true);
        GLUtils.m4652h(this.f56626c);
        m62045m(surface, true);
    }

    /* renamed from: s */
    public void m62051s(int i11) {
        GLUtils.AbstractC1172e abstractC1172e = (GLUtils.AbstractC1172e) this.f56633j.get(this.f56635l);
        if (abstractC1172e == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.f56635l);
        }
        if (this.f56634k != abstractC1172e) {
            this.f56634k = abstractC1172e;
            abstractC1172e.mo4677f();
            Objects.toString(this.f56635l);
            Objects.toString(this.f56634k);
        }
        m62033a(i11);
    }
}
