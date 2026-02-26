package com.p125uc.webview.export.cyclone;

import android.annotation.SuppressLint;
import android.os.Build;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dalvik.system.DexClassLoader;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;

@Constant
/* loaded from: classes5.dex */
public class UCLoader extends DexClassLoader {
    private static final boolean ENABLE_SPEEDUP_LOAD = true;
    private static final String TAG = "UCLoader";
    private static int sToken = UCLogger.createToken(MtopJSBridge.MtopJSParam.f38572V, TAG);

    public UCLoader(String str, String str2, String str3, ClassLoader classLoader) {
        super(doCheckOdexFile(str, str2, true), str2, str3, classLoader);
        doCheckOdexFile(str, str2, false);
    }

    private static String doCheckOdexFile(String str, String str2, boolean z11) {
        if (Build.VERSION.SDK_INT == 21) {
            for (String str3 : str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                File fileOptimizedFileFor = UCCyclone.optimizedFileFor(str3, str2);
                if (fileOptimizedFileFor.exists()) {
                    File file = new File(str2, UCCyclone.getDecompressFileHash(fileOptimizedFileFor));
                    if (!file.exists()) {
                        if (z11) {
                            try {
                                fileOptimizedFileFor.delete();
                                UCLogger.print(sToken, "File [" + fileOptimizedFileFor + "] deleted.", new Throwable[0]);
                            } catch (Throwable th2) {
                                UCLogger.print(sToken, "File [" + fileOptimizedFileFor + "] delete but exception.", th2);
                            }
                        } else {
                            try {
                                file.createNewFile();
                                UCLogger.print(sToken, "File [" + file + "] created.", new Throwable[0]);
                            } catch (Throwable th3) {
                                UCLogger.print(sToken, "File [" + file + "] create but exception.", th3);
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    @SuppressLint({"NewApi"})
    public Class<?> findClass(String str) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass;
        synchronized (UCLoader.class) {
            try {
                clsFindLoadedClass = super.findClass(str);
            } catch (ClassNotFoundException unused) {
                clsFindLoadedClass = null;
            }
            if (clsFindLoadedClass == null) {
                clsFindLoadedClass = findLoadedClass(str);
            }
            if (clsFindLoadedClass != null) {
                return clsFindLoadedClass;
            }
            return getParent().loadClass(str);
        }
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z11) throws ClassNotFoundException {
        Class<?> clsFindClass;
        synchronized (UCLoader.class) {
            try {
                if (str.startsWith("com.uc.") || str.startsWith("org.chromium.")) {
                    Class<?> clsFindLoadedClass = findLoadedClass(str);
                    clsFindClass = clsFindLoadedClass == null ? findClass(str) : clsFindLoadedClass;
                } else {
                    clsFindClass = super.loadClass(str, z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return clsFindClass;
    }
}
