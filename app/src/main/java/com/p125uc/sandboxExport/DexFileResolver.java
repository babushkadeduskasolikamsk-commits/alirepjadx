package com.p125uc.sandboxExport;

import android.os.Build;

@Api
/* loaded from: classes5.dex */
public class DexFileResolver {

    /* renamed from: a */
    private static boolean f38725a = false;

    public static Object loadDexByFd(int i11) {
        if (!f38725a) {
            System.loadLibrary("servicedexloader");
            f38725a = true;
        }
        return Build.VERSION.SDK_INT < 23 ? Long.valueOf(nativeLoadDexByFdOnL(i11)) : nativeLoadDexByFdOnLAbove(i11);
    }

    private static native long nativeLoadDexByFdOnL(int i11);

    private static native Object nativeLoadDexByFdOnLAbove(int i11);
}
