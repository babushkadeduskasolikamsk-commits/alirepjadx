package com.taobao.tao.log;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class TLog {
    private static String getExceptionMsg(String str, Throwable th2) {
        if (th2 == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        String message = th2.getMessage();
        String name = th2.getClass().getName();
        sb2.append("\t");
        sb2.append(str + "\t");
        sb2.append(name);
        sb2.append("  ");
        sb2.append(message);
        sb2.append("\r\n");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (message == null || message.length() == 0) {
            return null;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= stackTrace.length) {
                break;
            }
            if (sb2.length() >= 30720) {
                sb2.append("...");
                sb2.append(String.format("\tTotal count %d. Ignore by overflow\r\n", Integer.valueOf(stackTrace.length)));
                break;
            }
            sb2.append("\tat  ");
            sb2.append(stackTrace[i11]);
            sb2.append("\r\n");
            i11++;
        }
        return sb2.toString();
    }

    private static void log(LogLevel logLevel, String str, String str2, String str3, String str4, String str5, String str6) {
        TLogNative.dispatch(logLevel.getIndex(), str, str2, str3, str4, str5, str6);
        if (TLogInitializer.getInstance().getOnTrackTLogListener() != null) {
            try {
                TLogInitializer.getInstance().getOnTrackTLogListener().onTrackTLog(logLevel, str, str2, str6);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public static void logd(String str, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (TLogInitializer.getInstance().isDebugable()) {
            toLogcat("d", str, str2, str3);
        }
        log(LogLevel.D, str, str2, str3);
    }

    public static void loge(String str, String str2, String str3) {
        if (TLogInitializer.getInstance().isDebugable()) {
            if (TextUtils.isEmpty(str)) {
                Log.e(str2, str3 != null ? str3 : "");
            } else {
                Log.e(str + "." + str2, str3 != null ? str3 : "");
            }
        }
        log(LogLevel.E, str, str2, str3);
    }

    public static void logi(String str, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (TLogInitializer.getInstance().isDebugable()) {
            toLogcat("i", str, str2, str3);
        }
        log(LogLevel.I, str, str2, str3);
    }

    public static void logv(String str, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (TLogInitializer.getInstance().isDebugable()) {
            toLogcat(MtopJSBridge.MtopJSParam.f38572V, str, str2, str3);
        }
        log(LogLevel.V, str, str2, str3);
    }

    public static void logw(String str, String str2, String str3) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (TLogInitializer.getInstance().isDebugable()) {
            toLogcat("w", str, str2, str3);
        }
        log(LogLevel.W, str, str2, str3);
    }

    private static void toLogcat(String str, String str2, String str3, String str4) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = Log.class.getMethod(str, String.class, String.class);
            if (TextUtils.isEmpty(str2)) {
                if (str4 == null) {
                    str4 = "";
                }
                method.invoke(null, str3, str4);
                return;
            }
            String str5 = str2 + "." + str3;
            if (str4 == null) {
                str4 = "";
            }
            method.invoke(null, str5, str4);
        } catch (Exception unused) {
        }
    }

    public static void traceLog(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        log(LogLevel.F, "", "Trace", "T", str, str2, "NULL == log");
    }

    @Deprecated
    public static void logd(String str, String str2) {
        logd("", str, str2);
    }

    @Deprecated
    public static void logi(String str, String str2) {
        logi("", str, str2);
    }

    @Deprecated
    public static void logv(String str, String str2) {
        logv("", str, str2);
    }

    @Deprecated
    public static void logw(String str, String str2) {
        logw("", str, str2);
    }

    private static void log(LogLevel logLevel, String str, String str2, String str3) {
        log(logLevel, str, str2, "C", "", "", str3);
    }

    @Deprecated
    public static void logd(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logd("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logd("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logi(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logi("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logi("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logv(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logv("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logv("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void logw(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                logw("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            logw("", str, sb2.toString());
        }
    }

    @Deprecated
    public static void loge(String str, String str2) {
        loge("", str, str2);
    }

    @Deprecated
    public static void loge(String str, String... strArr) {
        if (strArr != null) {
            if (strArr.length == 1) {
                loge("", str, strArr[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : strArr) {
                sb2.append(str2);
                sb2.append(" ");
            }
            loge("", str, sb2.toString());
        }
    }

    public static void logw(String str, String str2, Throwable th2) {
        String exceptionMsg;
        if (th2 == null) {
            exceptionMsg = str2 + "******* NULL == e *******";
        } else {
            exceptionMsg = getExceptionMsg(str2, th2);
        }
        logw("", str, exceptionMsg);
    }

    public static void loge(String str, String str2, Throwable th2) {
        String exceptionMsg;
        if (th2 == null) {
            exceptionMsg = str2 + "******* NULL == e *******";
        } else {
            exceptionMsg = getExceptionMsg(str2, th2);
        }
        loge("", str, exceptionMsg);
    }
}
