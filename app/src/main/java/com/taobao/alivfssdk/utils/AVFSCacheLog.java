package com.taobao.alivfssdk.utils;

import android.util.Log;
import java.text.SimpleDateFormat;

/* loaded from: classes5.dex */
public class AVFSCacheLog {
    private static SimpleDateFormat sDateFormat;

    public static String bytesIntoHumanReadable(long j11) {
        if (j11 >= 0 && j11 < 1024) {
            return j11 + " B";
        }
        if (j11 >= 1024 && j11 < 1048576) {
            return (j11 / 1024) + " KB";
        }
        if (j11 >= 1048576 && j11 < 1073741824) {
            return (j11 / 1048576) + " MB";
        }
        if (j11 >= 1073741824 && j11 < 1099511627776L) {
            return (j11 / 1073741824) + " GB";
        }
        if (j11 >= 1099511627776L) {
            return (j11 / 1099511627776L) + " TB";
        }
        return j11 + " Bytes";
    }

    private static String concat(Object[] objArr) {
        String str = "";
        for (Object obj : objArr) {
            str = str + obj + " ";
        }
        return str;
    }

    /* renamed from: d */
    public static int m46600d(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    public static String dateString(long j11) {
        return "";
    }

    /* renamed from: e */
    public static int m46602e(String str, Throwable th2, Object... objArr) {
        return Log.e(str, concat(objArr), th2);
    }

    public static String getStackTraceString(Throwable th2) {
        return "";
    }

    /* renamed from: i */
    public static int m46605i(String str, Object... objArr) {
        return Log.i(str, concat(objArr));
    }

    public static boolean isLoggable(String str, int i11) {
        return Log.isLoggable(str, i11);
    }

    public static int println(int i11, String str, Object... objArr) {
        return 0;
    }

    /* renamed from: v */
    public static int m46606v(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    /* renamed from: w */
    public static int m46610w(String str, Object... objArr) {
        return Log.w(str, concat(objArr));
    }

    public static int wtf(String str, Throwable th2) {
        return Log.wtf(str, th2);
    }

    /* renamed from: d */
    public static int m46601d(String str, Object... objArr) {
        return 0;
    }

    /* renamed from: i */
    public static int m46604i(String str, Throwable th2, Object... objArr) {
        return Log.i(str, concat(objArr), th2);
    }

    /* renamed from: v */
    public static int m46607v(String str, Object... objArr) {
        return 0;
    }

    /* renamed from: w */
    public static int m46609w(String str, Throwable th2, Object... objArr) {
        return Log.w(str, concat(objArr), th2);
    }

    public static int wtf(String str, Throwable th2, Object... objArr) {
        return Log.wtf(str, concat(objArr), th2);
    }

    /* renamed from: e */
    public static int m46603e(String str, Object... objArr) {
        return Log.e(str, concat(objArr));
    }

    /* renamed from: w */
    public static int m46608w(String str, Throwable th2) {
        return Log.w(str, th2);
    }

    public static int wtf(String str, Object... objArr) {
        return Log.wtf(str, concat(objArr));
    }
}
