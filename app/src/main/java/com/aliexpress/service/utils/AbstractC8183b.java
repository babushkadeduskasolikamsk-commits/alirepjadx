package com.aliexpress.service.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;

/* renamed from: com.aliexpress.service.utils.b */
/* loaded from: classes4.dex */
public abstract class AbstractC8183b {
    /* renamed from: a */
    public static String m30848a(Context context) {
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m30849b(Context context) {
        return context.getPackageName();
    }
}
