package com.p125uc.webview.export.utility;

import android.opengl.GLES10;
import com.adjust.sdk.Constants;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.utility.Log;
import java.util.Formatter;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

@Interface
/* loaded from: classes5.dex */
public class Utils {

    /* renamed from: a */
    private static ThreadLocal<Formatter> f39585a = new C13273a();

    private Utils() {
    }

    public static boolean checkSupportSamplerExternalOES() {
        String strGlGetString;
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLContext eGLContextEglGetCurrentContext = egl10.eglGetCurrentContext();
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (eGLContextEglGetCurrentContext == eGLContext) {
                EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
                int[] iArr = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12339, 1, 12352, 4, 12344}, eGLConfigArr, 1, iArr);
                if (iArr[0] != 1) {
                    Log.m47243e("Utils", "eglChooseConfig failed");
                    return false;
                }
                EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344});
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                if (eGLSurface == eGLSurfaceEglCreatePbufferSurface) {
                    Log.m47243e("Utils", "eglCreatePbufferSurface failed");
                    return false;
                }
                EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], eGLContext, new int[]{12440, 2, 12344});
                egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                strGlGetString = GLES10.glGetString(7939);
                String strGlGetString2 = GLES10.glGetString(7936);
                String strGlGetString3 = GLES10.glGetString(7937);
                if (strGlGetString2 != null && strGlGetString2.toLowerCase().contains(Constants.REFERRER_API_GOOGLE) && strGlGetString3 != null && strGlGetString3.toLowerCase().contains("emulator")) {
                    return true;
                }
                egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContext);
                egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                egl10.eglTerminate(eGLDisplayEglGetDisplay);
            } else {
                strGlGetString = GLES10.glGetString(7939);
            }
            if (strGlGetString != null && strGlGetString.contains("GL_OES_EGL_image_external")) {
                return true;
            }
            Log.m47245i("Utils", "don't support GL_OES_EGL_image_external");
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public static void setCoreType(int i11) {
        SDKFactory.m46944f(i11);
    }

    public static void setProxyAddress(String str) {
        IGlobalSettings iGlobalSettingsM46943f = SDKFactory.m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setStringValue("FoxyServerAddr", str);
            iGlobalSettingsM46943f.setStringValue("WifiFoxyServerAddr", str);
        }
    }

    public static void setWaPrintLogEnable(boolean z11) {
        IWaStat.WaStat.setPrintLogEnable(z11);
    }

    public static void setWaUploadInterval(int i11) {
        IWaStat.WaStat.setUploadInterval(i11);
    }

    public static String timeFormat(int i11) {
        int i12 = i11 / 1000;
        int i13 = i12 % 60;
        int i14 = (i12 / 60) % 60;
        int i15 = i12 / 3600;
        Formatter formatter = f39585a.get();
        if (i15 != 0) {
            formatter.format("%d:%02d:%02d", Integer.valueOf(i15), Integer.valueOf(i14), Integer.valueOf(i13));
        } else {
            formatter.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i13));
        }
        return formatter.toString();
    }
}
