package com.p125uc.sandboxExport.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import java.lang.ref.WeakReference;

/* renamed from: com.uc.sandboxExport.helper.f */
/* loaded from: classes5.dex */
public final class C13076f {

    /* renamed from: a */
    private static WeakReference<Context> f38786a = null;

    /* renamed from: b */
    private static String f38787b = "sandbox.Utils";

    /* renamed from: a */
    public static void m46843a(Context context) {
        Context applicationContext;
        if (context != null) {
            WeakReference<Context> weakReference = f38786a;
            if (weakReference == null || weakReference.get() == null) {
                try {
                    applicationContext = context.getApplicationContext();
                } catch (Throwable unused) {
                    applicationContext = null;
                }
                if (applicationContext != null) {
                    context = applicationContext;
                }
                f38786a = new WeakReference<>(context);
            }
        }
    }

    /* renamed from: b */
    public static void m46847b(String str, String str2) {
        Context contextM46841a = m46841a();
        if (contextM46841a == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextM46841a.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable th2) {
            C13073c.m46837b(f38787b, "SharedPreferences.putString(%s, %s) failure", str, str2, th2);
        }
    }

    /* renamed from: a */
    public static Context m46841a() {
        WeakReference<Context> weakReference = f38786a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public static String m46842a(String str, String str2) {
        Context contextM46841a = m46841a();
        if (contextM46841a == null) {
            return str2;
        }
        try {
            return contextM46841a.getSharedPreferences("u4app_core", 0).getString(str, str2);
        } catch (Throwable th2) {
            C13073c.m46837b(f38787b, "SharedPreferences.getString(%s) failure", str, th2);
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m46848b() {
        String str = Build.VERSION.CODENAME;
        return (str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z') || Build.VERSION.SDK_INT >= 29;
    }

    /* renamed from: b */
    public static String m46846b(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Throwable unused) {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m46845a(String str) {
        Context contextM46841a = m46841a();
        if (contextM46841a == null) {
            return false;
        }
        try {
            return contextM46841a.getSharedPreferences("u4app_core", 0).getBoolean(str, false);
        } catch (Throwable th2) {
            C13073c.m46837b(f38787b, "SharedPreferences.getBoolean(%s) failure", str, th2);
            return false;
        }
    }

    /* renamed from: a */
    public static void m46844a(String str, boolean z11) {
        Context contextM46841a = m46841a();
        if (contextM46841a == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = contextM46841a.getSharedPreferences("u4app_core", 0).edit();
            editorEdit.putBoolean(str, z11);
            editorEdit.apply();
        } catch (Throwable th2) {
            C13073c.m46837b(f38787b, "SharedPreferences.putInt(%s, %b) failure", str, Boolean.valueOf(z11), th2);
        }
    }
}
