package androidx.camera.core.impl.utils;

import android.view.Surface;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public abstract class SurfaceUtil {

    /* renamed from: androidx.camera.core.impl.utils.SurfaceUtil$a */
    public static class C1093a {

        /* renamed from: a */
        public int f3854a = 0;

        /* renamed from: b */
        public int f3855b = 0;

        /* renamed from: c */
        public int f3856c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    /* renamed from: a */
    public static C1093a m4304a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        C1093a c1093a = new C1093a();
        c1093a.f3854a = iArrNativeGetSurfaceInfo[0];
        c1093a.f3855b = iArrNativeGetSurfaceInfo[1];
        c1093a.f3856c = iArrNativeGetSurfaceInfo[2];
        return c1093a;
    }

    private static native int[] nativeGetSurfaceInfo(@Nullable Surface surface);
}
