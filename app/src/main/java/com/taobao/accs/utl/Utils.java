package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.common.Constants;
import com.taobao.accs.update.ACCSClassLoader;

/* loaded from: classes.dex */
public class Utils {
    public static final String SP_AGOO_BIND_FILE_NAME = "AGOO_BIND";
    private static final String TAG = "Utils";
    private static final byte[] mLock = new byte[0];
    private static int targetSdkVersion = -1;

    public static void clearAgooBindCache(Context context) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("AGOO_BIND", 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Exception e11) {
            ALog.m46594e(TAG, "clearAgooBindCache", e11, new Object[0]);
        }
    }

    public static void clearAllSharePreferences(Context context) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.commit();
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "clearAllSharePreferences", th2, new Object[0]);
        }
    }

    public static Bundle getMetaInfo(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            return null;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getMetaInfo", th2, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static int getMode(Context context) {
        ?? r42;
        try {
            try {
                synchronized (mLock) {
                    try {
                        return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getInt(Constants.SP_KEY_DEBUG_MODE, 0);
                    } catch (Throwable th2) {
                        th = th2;
                        r42 = 0;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            ALog.m46594e(TAG, "getMode", th, new Object[0]);
                            return r42;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r42 = context;
            }
        } catch (Throwable th5) {
            th = th5;
            r42 = 0;
        }
    }

    public static String getSpValue(Context context, String str, String str2) {
        String string = null;
        try {
            synchronized (mLock) {
                string = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getString(str, null);
            }
            ALog.m46596i(TAG, "getSpValue", "value", string);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            ALog.m46595e(TAG, "getSpValue use default!", new Object[0]);
            return str2;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getSpValue fail", th2, new Object[0]);
            return string;
        }
    }

    @Deprecated
    public static void initConfig() {
        try {
            Class<?> clsLoadClass = ACCSClassLoader.getInstance().getClassLoader().loadClass("com.taobao.accs.client.AccsConfig");
            clsLoadClass.getMethod("build", null).invoke(clsLoadClass, null);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "initConfig", th2, new Object[0]);
            th2.printStackTrace();
        }
    }

    public static boolean isMainProcess(Context context) {
        boolean zBooleanValue;
        try {
            Class<?> clsLoadClass = ACCSClassLoader.getInstance().getClassLoader().loadClass("com.taobao.accs.utl.UtilityImpl");
            zBooleanValue = ((Boolean) clsLoadClass.getMethod("isMainProcess", Context.class).invoke(clsLoadClass, context)).booleanValue();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "killservice", th2, new Object[0]);
            th2.printStackTrace();
            zBooleanValue = true;
        }
        ALog.m46596i(TAG, "isMainProcess", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public static boolean isTarget26(Context context) {
        if (context == null) {
            return false;
        }
        if (targetSdkVersion == -1) {
            targetSdkVersion = context.getApplicationInfo().targetSdkVersion;
        }
        if (targetSdkVersion < 26 || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        ALog.m46593d(TAG, "needStartForeground", new Object[0]);
        return true;
    }

    public static void killService(Context context) {
        try {
            Class<?> clsLoadClass = ACCSClassLoader.getInstance().getClassLoader().loadClass("com.taobao.accs.utl.UtilityImpl");
            clsLoadClass.getMethod("killService", Context.class).invoke(clsLoadClass, context);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "killService", th2, new Object[0]);
        }
    }

    public static void setAgooAppkey(Context context, String str) {
        try {
            Class<?> clsLoadClass = ACCSClassLoader.getInstance().getClassLoader().loadClass("org.android.agoo.common.Config");
            clsLoadClass.getMethod("setAgooAppKey", Context.class, String.class).invoke(clsLoadClass, context, str);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "setAgooAppkey", th2, new Object[0]);
            th2.printStackTrace();
        }
    }

    public static void setMode(Context context, int i11) {
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putInt(Constants.SP_KEY_DEBUG_MODE, i11);
                editorEdit.commit();
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "setMode", th2, new Object[0]);
        }
    }

    public static void setSpValue(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            ALog.m46595e(TAG, "setSpValue null", new Object[0]);
            return;
        }
        try {
            synchronized (mLock) {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
            }
            ALog.m46596i(TAG, "setSpValue", ExperimentGroupDO.COLUMN_KEY, str, "value", str2);
        } catch (Exception e11) {
            ALog.m46594e(TAG, "setSpValue fail", e11, new Object[0]);
        }
    }
}
