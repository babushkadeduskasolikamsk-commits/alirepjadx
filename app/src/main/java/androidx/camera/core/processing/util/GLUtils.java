package androidx.camera.core.processing.util;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.DynamicRange;
import androidx.core.util.AbstractC1614i;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p315j$.util.Objects;
import p420n1.InterfaceC19335z;
import p481p1.AbstractC20007f;

/* loaded from: classes3.dex */
public abstract class GLUtils {

    /* renamed from: a */
    public static final int[] f4047a = {12344};

    /* renamed from: b */
    public static final int[] f4048b = {12445, 13632, 12344};

    /* renamed from: c */
    public static final String f4049c;

    /* renamed from: d */
    public static final String f4050d;

    /* renamed from: e */
    public static final InterfaceC19335z f4051e;

    /* renamed from: f */
    public static final InterfaceC19335z f4052f;

    /* renamed from: g */
    public static final InterfaceC19335z f4053g;

    /* renamed from: h */
    public static final float[] f4054h;

    /* renamed from: i */
    public static final FloatBuffer f4055i;

    /* renamed from: j */
    public static final float[] f4056j;

    /* renamed from: k */
    public static final FloatBuffer f4057k;

    /* renamed from: l */
    public static final AbstractC20007f f4058l;

    public enum InputFormat {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$a */
    public class C1168a implements InterfaceC19335z {
        @Override // p420n1.InterfaceC19335z
        /* renamed from: a */
        public String mo4671a(String str, String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$b */
    public class C1169b implements InterfaceC19335z {
        @Override // p420n1.InterfaceC19335z
        /* renamed from: a */
        public String mo4671a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$c */
    public class C1170c implements InterfaceC19335z {
        @Override // p420n1.InterfaceC19335z
        /* renamed from: a */
        public String mo4671a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$d */
    public static class C1171d extends AbstractC1172e {
        public C1171d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$e */
    public static abstract class AbstractC1172e {

        /* renamed from: a */
        public int f4059a;

        /* renamed from: b */
        public int f4060b = -1;

        /* renamed from: c */
        public int f4061c = -1;

        /* renamed from: d */
        public int f4062d = -1;

        /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public AbstractC1172e(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.String r0 = "glAttachShader"
                r6.<init>()
                r1 = -1
                r6.f4060b = r1
                r6.f4061c = r1
                r6.f4062d = r1
                r2 = 35633(0x8b31, float:4.9932E-41)
                int r7 = androidx.camera.core.processing.util.GLUtils.m4669y(r2, r7)     // Catch: java.lang.IllegalArgumentException -> L6f java.lang.IllegalStateException -> L72
                r2 = 35632(0x8b30, float:4.9931E-41)
                int r8 = androidx.camera.core.processing.util.GLUtils.m4669y(r2, r8)     // Catch: java.lang.IllegalArgumentException -> L6a java.lang.IllegalStateException -> L6d
                int r2 = android.opengl.GLES20.glCreateProgram()     // Catch: java.lang.IllegalArgumentException -> L65 java.lang.IllegalStateException -> L68
                java.lang.String r3 = "glCreateProgram"
                androidx.camera.core.processing.util.GLUtils.m4651g(r3)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                android.opengl.GLES20.glAttachShader(r2, r7)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                androidx.camera.core.processing.util.GLUtils.m4651g(r0)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                android.opengl.GLES20.glAttachShader(r2, r8)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                androidx.camera.core.processing.util.GLUtils.m4651g(r0)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                android.opengl.GLES20.glLinkProgram(r2)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r0 = 1
                int[] r3 = new int[r0]     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r4 = 35714(0x8b82, float:5.0046E-41)
                r5 = 0
                android.opengl.GLES20.glGetProgramiv(r2, r4, r3, r5)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r3 = r3[r5]     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                if (r3 != r0) goto L4a
                r6.f4059a = r2     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r6.m4673c()
                return
            L46:
                r0 = move-exception
                goto L74
            L48:
                r0 = move-exception
                goto L74
            L4a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r3.<init>()     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                java.lang.String r4 = "Could not link program: "
                r3.append(r4)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                java.lang.String r4 = android.opengl.GLES20.glGetProgramInfoLog(r2)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r3.append(r4)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                java.lang.String r3 = r3.toString()     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                r0.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
                throw r0     // Catch: java.lang.IllegalArgumentException -> L46 java.lang.IllegalStateException -> L48
            L65:
                r0 = move-exception
            L66:
                r2 = -1
                goto L74
            L68:
                r0 = move-exception
                goto L66
            L6a:
                r0 = move-exception
            L6b:
                r8 = -1
                goto L66
            L6d:
                r0 = move-exception
                goto L6b
            L6f:
                r0 = move-exception
            L70:
                r7 = -1
                goto L6b
            L72:
                r0 = move-exception
                goto L70
            L74:
                if (r7 == r1) goto L79
                android.opengl.GLES20.glDeleteShader(r7)
            L79:
                if (r8 == r1) goto L7e
                android.opengl.GLES20.glDeleteShader(r8)
            L7e:
                if (r2 == r1) goto L83
                android.opengl.GLES20.glDeleteProgram(r2)
            L83:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.util.GLUtils.AbstractC1172e.<init>(java.lang.String, java.lang.String):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m4673c() {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f4059a, "aPosition");
            this.f4062d = iGlGetAttribLocation;
            GLUtils.m4654j(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f4059a, "uTransMatrix");
            this.f4060b = iGlGetUniformLocation;
            GLUtils.m4654j(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f4059a, "uAlphaScale");
            this.f4061c = iGlGetUniformLocation2;
            GLUtils.m4654j(iGlGetUniformLocation2, "uAlphaScale");
        }

        /* renamed from: b */
        public void m4674b() {
            GLES20.glDeleteProgram(this.f4059a);
        }

        /* renamed from: d */
        public void m4675d(float f11) {
            GLES20.glUniform1f(this.f4061c, f11);
            GLUtils.m4651g("glUniform1f");
        }

        /* renamed from: e */
        public void m4676e(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f4060b, 1, false, fArr, 0);
            GLUtils.m4651g("glUniformMatrix4fv");
        }

        /* renamed from: f */
        public void mo4677f() {
            GLES20.glUseProgram(this.f4059a);
            GLUtils.m4651g("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f4062d);
            GLUtils.m4651g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f4062d, 2, 5126, false, 0, (Buffer) GLUtils.f4055i);
            GLUtils.m4651g("glVertexAttribPointer");
            m4676e(GLUtils.m4656l());
            m4675d(1.0f);
        }
    }

    /* renamed from: androidx.camera.core.processing.util.GLUtils$f */
    public static class C1173f extends AbstractC1172e {

        /* renamed from: e */
        public int f4063e;

        /* renamed from: f */
        public int f4064f;

        /* renamed from: g */
        public int f4065g;

        public C1173f(DynamicRange dynamicRange, InputFormat inputFormat) {
            this(dynamicRange, m4678g(dynamicRange, inputFormat));
        }

        /* renamed from: g */
        public static InterfaceC19335z m4678g(DynamicRange dynamicRange, InputFormat inputFormat) {
            if (!dynamicRange.m3522d()) {
                return GLUtils.f4051e;
            }
            AbstractC1614i.m7163b(inputFormat != InputFormat.UNKNOWN, "No default sampler shader available for" + inputFormat);
            return inputFormat == InputFormat.YUV ? GLUtils.f4053g : GLUtils.f4052f;
        }

        /* renamed from: c */
        public final void m4679c() {
            m4673c();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f4059a, "sTexture");
            this.f4063e = iGlGetUniformLocation;
            GLUtils.m4654j(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f4059a, "aTextureCoord");
            this.f4065g = iGlGetAttribLocation;
            GLUtils.m4654j(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f4059a, "uTexMatrix");
            this.f4064f = iGlGetUniformLocation2;
            GLUtils.m4654j(iGlGetUniformLocation2, "uTexMatrix");
        }

        @Override // androidx.camera.core.processing.util.GLUtils.AbstractC1172e
        /* renamed from: f */
        public void mo4677f() {
            super.mo4677f();
            GLES20.glUniform1i(this.f4063e, 0);
            GLES20.glEnableVertexAttribArray(this.f4065g);
            GLUtils.m4651g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f4065g, 2, 5126, false, 0, (Buffer) GLUtils.f4057k);
            GLUtils.m4651g("glVertexAttribPointer");
        }

        /* renamed from: h */
        public void m4680h(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f4064f, 1, false, fArr, 0);
            GLUtils.m4651g("glUniformMatrix4fv");
        }

        public C1173f(DynamicRange dynamicRange, InterfaceC19335z interfaceC19335z) {
            super(dynamicRange.m3522d() ? GLUtils.f4050d : GLUtils.f4049c, GLUtils.m4666v(interfaceC19335z));
            this.f4063e = -1;
            this.f4064f = -1;
            this.f4065g = -1;
            m4679c();
        }
    }

    static {
        Locale locale = Locale.US;
        f4049c = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f4050d = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f4051e = new C1168a();
        f4052f = new C1169b();
        f4053g = new C1170c();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f4054h = fArr;
        f4055i = m4657m(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f4056j = fArr2;
        f4057k = m4657m(fArr2);
        f4058l = AbstractC20007f.m64294d(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    /* renamed from: e */
    public static void m4649e(String str) {
        try {
            m4650f(str);
        } catch (IllegalStateException e11) {
            AbstractC0967c1.m3809d("GLUtils", e11.toString(), e11);
        }
    }

    /* renamed from: f */
    public static void m4650f(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    /* renamed from: g */
    public static void m4651g(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(iGlGetError));
    }

    /* renamed from: h */
    public static void m4652h(Thread thread) {
        AbstractC1614i.m7171j(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    /* renamed from: i */
    public static void m4653i(AtomicBoolean atomicBoolean, boolean z11) {
        AbstractC1614i.m7171j(z11 == atomicBoolean.get(), z11 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    /* renamed from: j */
    public static void m4654j(int i11, String str) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalStateException("Unable to locate '" + str + "' in program");
    }

    /* renamed from: k */
    public static int[] m4655k(String str, DynamicRange dynamicRange) {
        int[] iArr = f4047a;
        if (dynamicRange.m3521b() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f4048b;
            }
            AbstractC0967c1.m3817l("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    /* renamed from: l */
    public static float[] m4656l() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    /* renamed from: m */
    public static FloatBuffer m4657m(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    /* renamed from: n */
    public static EGLSurface m4658n(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i11, int i12) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i11, 12374, i12, 12344}, 0);
        m4650f("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* renamed from: o */
    public static Map m4659o(DynamicRange dynamicRange, Map map) {
        Object c1173f;
        InputFormat inputFormat;
        HashMap map2 = new HashMap();
        InputFormat[] inputFormatArrValues = InputFormat.values();
        int length = inputFormatArrValues.length;
        for (int i11 = 0; i11 < length; i11++) {
            InputFormat inputFormat2 = inputFormatArrValues[i11];
            InterfaceC19335z interfaceC19335z = (InterfaceC19335z) map.get(inputFormat2);
            if (interfaceC19335z != null) {
                c1173f = new C1173f(dynamicRange, interfaceC19335z);
            } else if (inputFormat2 == InputFormat.YUV || inputFormat2 == (inputFormat = InputFormat.DEFAULT)) {
                c1173f = new C1173f(dynamicRange, inputFormat2);
            } else {
                AbstractC1614i.m7171j(inputFormat2 == InputFormat.UNKNOWN, "Unhandled input format: " + inputFormat2);
                if (dynamicRange.m3522d()) {
                    c1173f = new C1171d();
                } else {
                    InterfaceC19335z interfaceC19335z2 = (InterfaceC19335z) map.get(inputFormat);
                    c1173f = interfaceC19335z2 != null ? new C1173f(dynamicRange, interfaceC19335z2) : new C1173f(dynamicRange, inputFormat);
                }
            }
            Objects.toString(inputFormat2);
            c1173f.toString();
            map2.put(inputFormat2, c1173f);
        }
        return map2;
    }

    /* renamed from: p */
    public static int m4660p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m4651g("glGenTextures");
        int i11 = iArr[0];
        GLES20.glBindTexture(36197, i11);
        m4651g("glBindTexture " + i11);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m4651g("glTexParameter");
        return i11;
    }

    /* renamed from: q */
    public static EGLSurface m4661q(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        m4650f("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    /* renamed from: r */
    public static void m4662r(int i11) {
        GLES20.glDeleteFramebuffers(1, new int[]{i11}, 0);
        m4651g("glDeleteFramebuffers");
    }

    /* renamed from: s */
    public static void m4663s(int i11) {
        GLES20.glDeleteTextures(1, new int[]{i11}, 0);
        m4651g("glDeleteTextures");
    }

    /* renamed from: t */
    public static int m4664t() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        m4651g("glGenFramebuffers");
        return iArr[0];
    }

    /* renamed from: u */
    public static int m4665u() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m4651g("glGenTextures");
        return iArr[0];
    }

    /* renamed from: v */
    public static String m4666v(InterfaceC19335z interfaceC19335z) {
        try {
            String strMo4671a = interfaceC19335z.mo4671a("sTexture", "vTextureCoord");
            if (strMo4671a != null && strMo4671a.contains("vTextureCoord") && strMo4671a.contains("sTexture")) {
                return strMo4671a;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th2);
        }
    }

    /* renamed from: w */
    public static String m4667w() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return "0.0";
        }
        return ((String) AbstractC1614i.m7168g(matcher.group(1))) + "." + ((String) AbstractC1614i.m7168g(matcher.group(2)));
    }

    /* renamed from: x */
    public static Size m4668x(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return new Size(m4670z(eGLDisplay, eGLSurface, 12375), m4670z(eGLDisplay, eGLSurface, 12374));
    }

    /* renamed from: y */
    public static int m4669y(int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        m4651g("glCreateShader type=" + i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        AbstractC0967c1.m3817l("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i11 + StringUtils.PROCESS_POSTFIX_DELIMITER + GLES20.glGetShaderInfoLog(iGlCreateShader));
    }

    /* renamed from: z */
    public static int m4670z(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i11) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i11, iArr, 0);
        return iArr[0];
    }
}
