package org.android.spdy;

import android.content.Context;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import dalvik.system.BaseDexClassLoader;

/* loaded from: classes3.dex */
public class SoInstallMgrSdk {
    private static final String QUIC_SO_NAME = "xquic";
    private static final String TAG = "tnetsdk.SoInstallMgrSdk";
    private static final String TNET_SO_NAME = "tnet-4.0.0";

    public static boolean loadTnetSo() {
        try {
            System.loadLibrary(TNET_SO_NAME);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public static boolean pluginLoadQuicSo(Context context) {
        if (context == null) {
            return false;
        }
        try {
            String strFindLibrary = ((BaseDexClassLoader) context.getClassLoader()).findLibrary(QUIC_SO_NAME);
            boolean zPluginLoadQuicSo = strFindLibrary != null ? SpdyAgent.pluginLoadQuicSo(strFindLibrary) : false;
            spduLog.Tloge(TAG, null, "[pluginLoadQuicSo] ", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zPluginLoadQuicSo), "soPath", strFindLibrary);
            return zPluginLoadQuicSo;
        } catch (Exception e11) {
            spduLog.Tloge(TAG, null, "[pluginLoadQuicSo] error", e11);
            return false;
        }
    }
}
