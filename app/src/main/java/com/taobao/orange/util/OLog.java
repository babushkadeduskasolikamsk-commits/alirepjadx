package com.taobao.orange.util;

import android.util.Log;
import com.taobao.tlog.adapter.AdapterForTLog;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes.dex */
public class OLog {
    private static final String PRE_TAG = "NOrange.";
    public static volatile boolean isUseTlog = false;

    public static class Level {

        /* renamed from: D */
        public static final int f38553D = 1;

        /* renamed from: E */
        public static final int f38554E = 4;

        /* renamed from: I */
        public static final int f38555I = 2;

        /* renamed from: L */
        public static final int f38556L = 5;

        /* renamed from: V */
        public static final int f38557V = 0;

        /* renamed from: W */
        public static final int f38558W = 3;

        public static int valueOf(String str) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'D') {
                return 1;
            }
            if (cCharAt == 'E') {
                return 4;
            }
            if (cCharAt == 'I') {
                return 2;
            }
            if (cCharAt != 'V') {
                return cCharAt != 'W' ? 5 : 3;
            }
            return 0;
        }
    }

    static {
        try {
            int i11 = AdapterForTLog.f38574a;
            isUseTlog = true;
        } catch (ClassNotFoundException unused) {
            isUseTlog = false;
        }
    }

    private static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        if (objArr != null) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                sb2.append(formatKv(objArr[i11], objArr[i12]));
                i11 += 2;
            }
            if (i11 == objArr.length - 1) {
                sb2.append(" ");
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    private static String buildLogTag(String str) {
        return PRE_TAG + str;
    }

    /* renamed from: d */
    public static void m46630d(String str, String str2, Object... objArr) {
        if (isPrintLog(1)) {
            if (isUseTlog) {
                AdapterForTLog.logd(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    /* renamed from: e */
    public static void m46632e(String str, String str2, Object... objArr) {
        if (isPrintLog(4)) {
            if (isUseTlog) {
                AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                Log.e(buildLogTag(str), buildLogMsg(str2, objArr));
            }
        }
    }

    private static String formatKv(Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (obj2 == null) {
            obj2 = "";
        }
        sb2.append(obj2);
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m46633i(String str, String str2, Object... objArr) {
        if (isPrintLog(2)) {
            if (isUseTlog) {
                AdapterForTLog.logi(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static boolean isPrintLog(int i11) {
        return !isUseTlog || i11 >= Level.valueOf(AdapterForTLog.getLogLevel());
    }

    @Deprecated
    public static void setPrintLog(boolean z11) {
    }

    @Deprecated
    public static void setUseTlog(boolean z11) {
    }

    /* renamed from: v */
    public static void m46634v(String str, String str2, Object... objArr) {
        if (isPrintLog(0)) {
            if (isUseTlog) {
                AdapterForTLog.logv(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    /* renamed from: w */
    public static void m46636w(String str, String str2, Object... objArr) {
        if (isPrintLog(3)) {
            if (isUseTlog) {
                AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    /* renamed from: e */
    public static void m46631e(String str, String str2, Throwable th2, Object... objArr) {
        if (isPrintLog(4)) {
            if (isUseTlog) {
                AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr), th2);
            } else {
                Log.e(buildLogTag(str), buildLogMsg(str2, objArr), th2);
            }
        }
    }

    /* renamed from: w */
    public static void m46635w(String str, String str2, Throwable th2, Object... objArr) {
        if (isPrintLog(3)) {
            if (isUseTlog) {
                AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr), th2);
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }
}
