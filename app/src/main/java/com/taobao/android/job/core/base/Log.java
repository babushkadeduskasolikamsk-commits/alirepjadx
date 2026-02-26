package com.taobao.android.job.core.base;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;

/* loaded from: classes.dex */
public class Log {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    private Log() {
    }

    /* renamed from: d */
    public static void m46611d(String str, String str2) {
        debug(str, str2, new Object[0]);
    }

    private static void debug(String str, String str2, Object... objArr) {
        formatLogWithStack(str2, objArr);
        getThrowableToLog(objArr);
    }

    /* renamed from: e */
    public static void m46619e(String str, String str2, Object... objArr) {
        String log = formatLog(str2, objArr);
        Throwable throwableToLog = getThrowableToLog(objArr);
        if (throwableToLog != null) {
            android.util.Log.e(str, log, throwableToLog);
        } else {
            android.util.Log.e(str, log);
        }
    }

    private static String formatLog(String str, Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(Locale.US, str, objArr);
    }

    private static String formatLogWithStack(String str, Object... objArr) {
        return "[" + getCallOrigin() + "] " + formatLog(str, objArr);
    }

    private static String getCallOrigin() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Log.class.getName();
        int i11 = 0;
        while (true) {
            if (i11 >= stackTrace.length) {
                break;
            }
            if (stackTrace[i11].getClassName().equals(name)) {
                i11 += 4;
                break;
            }
            i11++;
        }
        return stackTrace[i11].getFileName() + StringUtils.PROCESS_POSTFIX_DELIMITER + stackTrace[i11].getLineNumber();
    }

    private static Throwable getThrowableToLog(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    /* renamed from: i */
    public static void m46620i(String str, String str2, Object... objArr) {
        formatLog(str2, objArr);
        getThrowableToLog(objArr);
    }

    public static boolean isLoggable(String str, int i11) {
        return android.util.Log.isLoggable(str, i11);
    }

    /* renamed from: v */
    public static void m46621v(String str, String str2) {
        verbose(str, str2, new Object[0]);
    }

    private static void verbose(String str, String str2, Object... objArr) {
        if (isLoggable(str, 2)) {
            formatLogWithStack(str2, objArr);
            getThrowableToLog(objArr);
        }
    }

    /* renamed from: w */
    public static void m46629w(String str, String str2, Object... objArr) {
        formatLog(str2, objArr);
        getThrowableToLog(objArr);
    }

    public static void wtf(String str, String str2, Object... objArr) {
        String log = formatLog(str2, objArr);
        Throwable throwableToLog = getThrowableToLog(objArr);
        if (throwableToLog != null) {
            android.util.Log.wtf(str, log, throwableToLog);
        } else {
            android.util.Log.wtf(str, log);
        }
    }

    /* renamed from: d */
    public static void m46612d(String str, String str2, Object obj) {
        debug(str, str2, obj);
    }

    /* renamed from: v */
    public static void m46622v(String str, String str2, Object obj) {
        verbose(str, str2, obj);
    }

    /* renamed from: d */
    public static void m46613d(String str, String str2, Object obj, Object obj2) {
        debug(str, str2, obj, obj2);
    }

    /* renamed from: v */
    public static void m46623v(String str, String str2, Object obj, Object obj2) {
        verbose(str, str2, obj, obj2);
    }

    /* renamed from: d */
    public static void m46614d(String str, String str2, Object obj, Object obj2, Object obj3) {
        debug(str, str2, obj, obj2, obj3);
    }

    /* renamed from: v */
    public static void m46624v(String str, String str2, Object obj, Object obj2, Object obj3) {
        verbose(str, str2, obj, obj2, obj3);
    }

    /* renamed from: d */
    public static void m46615d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        debug(str, str2, obj, obj2, obj3, obj4);
    }

    /* renamed from: v */
    public static void m46625v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        verbose(str, str2, obj, obj2, obj3, obj4);
    }

    /* renamed from: d */
    public static void m46616d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        debug(str, str2, obj, obj2, obj3, obj4, obj5);
    }

    /* renamed from: v */
    public static void m46626v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        verbose(str, str2, obj, obj2, obj3, obj4, obj5);
    }

    /* renamed from: d */
    public static void m46617d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        debug(str, str2, obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* renamed from: v */
    public static void m46627v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        verbose(str, str2, obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* renamed from: d */
    public static void m46618d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        debug(str, str2, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    /* renamed from: v */
    public static void m46628v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        verbose(str, str2, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }
}
