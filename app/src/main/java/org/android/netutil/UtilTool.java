package org.android.netutil;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class UtilTool {
    private static final String HARMONY_OS = "harmony";
    static final String TAG = "tnetsdk.UtilTool";
    private static String harmonyVersion = null;
    private static int isHarmonyOs = -1;

    public static Context getDefaultAppContext() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
            return (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getHarmonyVersion() {
        String str;
        String str2 = harmonyVersion;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        harmonyVersion = str;
        return str;
    }

    public static String getProcessName() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isHarmonyOS() throws ClassNotFoundException {
        int iEquals;
        if (isHarmonyOs == -1) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                iEquals = HARMONY_OS.equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
            } catch (Exception unused) {
                iEquals = 0;
            }
            isHarmonyOs = iEquals;
        }
        return isHarmonyOs == 1;
    }
}
