package com.alibaba.wireless.security.framework.utils;

import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public class FLOG {

    /* renamed from: a */
    private static String f16472a = "SGTIME";

    /* renamed from: b */
    private static boolean f16473b = false;

    /* renamed from: d */
    public static void m19078d(String str) {
    }

    /* renamed from: e */
    public static void m19079e(String str) {
    }

    public static String get_currentFuncName() {
        if (f16473b) {
            return Thread.currentThread().getStackTrace()[3].getMethodName();
        }
        return null;
    }

    public static long get_currentTime() {
        if (f16473b) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: i */
    public static void m19080i(String str) {
    }

    public static void printTimeCost(String str, String str2, String str3, long j11) {
        if (f16473b) {
            Log.e(f16472a, "[" + Process.myPid() + "][" + Process.myTid() + "][" + str + "][JAVA][" + str2 + "] cost = " + (System.currentTimeMillis() - j11) + " ms [" + str3 + "]");
        }
    }

    /* renamed from: w */
    public static void m19081w(String str) {
    }

    /* renamed from: w */
    public static void m19082w(String str, Throwable th2) {
    }
}
