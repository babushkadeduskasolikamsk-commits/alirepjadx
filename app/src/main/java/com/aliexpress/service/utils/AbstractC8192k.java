package com.aliexpress.service.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import java.util.List;

/* renamed from: com.aliexpress.service.utils.k */
/* loaded from: classes.dex */
public abstract class AbstractC8192k {

    /* renamed from: a */
    public static volatile String f25222a;

    /* renamed from: c */
    public static volatile Boolean f25224c;

    /* renamed from: b */
    public static final Object f25223b = new Object();

    /* renamed from: d */
    public static final Object f25225d = new Object();

    /* renamed from: a */
    public static boolean m30874a(Context context) {
        if (f25224c != null) {
            return f25224c.booleanValue();
        }
        synchronized (f25225d) {
            try {
                if (f25224c != null) {
                    return f25224c.booleanValue();
                }
                String strM30877d = m30877d(context);
                if (strM30877d == null) {
                    return false;
                }
                f25224c = Boolean.valueOf(strM30877d.equals(context.getApplicationInfo().processName));
                return f25224c.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static boolean m30875b() {
        Looper mainLooper = Looper.getMainLooper();
        return mainLooper != null && mainLooper.getThread() == Thread.currentThread();
    }

    /* renamed from: c */
    public static boolean m30876c(Context context) {
        String strM30877d = m30877d(context);
        if (strM30877d != null) {
            return strM30877d.endsWith(":push");
        }
        return false;
    }

    /* renamed from: d */
    public static String m30877d(Context context) {
        if (f25222a != null) {
            return f25222a;
        }
        synchronized (f25223b) {
            try {
                if (f25222a != null) {
                    return f25222a;
                }
                String strM30878e = m30878e(context);
                f25222a = strM30878e;
                return strM30878e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public static String m30878e(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
