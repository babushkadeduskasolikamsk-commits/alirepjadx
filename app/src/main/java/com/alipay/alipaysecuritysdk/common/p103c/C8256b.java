package com.alipay.alipaysecuritysdk.common.p103c;

import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;

/* renamed from: com.alipay.alipaysecuritysdk.common.c.b */
/* loaded from: classes.dex */
public class C8256b {

    /* renamed from: a */
    public static a f25394a;

    /* renamed from: com.alipay.alipaysecuritysdk.common.c.b$a */
    /* loaded from: classes4.dex */
    public interface a {
        void print(String str, String str2);
    }

    /* renamed from: a */
    public static void m31037a(String str, String str2) {
        m31036a(1, str, str2, true);
    }

    /* renamed from: b */
    public static void m31040b(String str, String str2) {
        m31036a(2, str, str2, false);
    }

    /* renamed from: a */
    public static void m31039a(String str, Throwable th2) {
        m31036a(2, str, th2.getMessage(), false);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            m31036a(2, str, "\t" + stackTraceElement.toString(), false);
        }
    }

    /* renamed from: a */
    public static void m31038a(String str, String str2, Throwable th2) {
        m31036a(2, str, str2, false);
        m31036a(2, str, th2.getMessage(), true);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            m31036a(2, str, "\t" + stackTraceElement.toString(), false);
        }
    }

    /* renamed from: a */
    private static String m31035a() {
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int length = stackTrace.length - 1;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (length <= 0) {
                break;
            }
            if (stackTrace[length - 1].getClassName().contains(C8256b.class.getName())) {
                sb2.append("(");
                sb2.append(stackTrace[length].getFileName());
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(stackTrace[length].getLineNumber());
                sb2.append(")");
                sb2.append(stackTrace[length].getMethodName());
                break;
            }
            length--;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m31036a(int i11, String str, String str2, boolean z11) {
        if (str2 == null) {
            return;
        }
        a aVar = f25394a;
        if (aVar != null) {
            aVar.print(str, str2);
        }
        if (z11) {
            for (String str3 : str2.split("\n")) {
                ArrayList<String> arrayList = new ArrayList();
                if (str3.length() < 10000) {
                    arrayList.add(str3);
                } else {
                    int i12 = 0;
                    while (i12 < str3.length()) {
                        int length = i12 + 10000;
                        if (length >= str3.length()) {
                            length = str3.length();
                        }
                        arrayList.add(str3.substring(i12, length));
                        i12 = length;
                    }
                }
                for (String str4 : arrayList) {
                    if (i11 == 0) {
                        String.format("%-60s %s", m31035a(), str4);
                    } else if (i11 == 1) {
                        String.format("%-60s %s", m31035a(), str4);
                    } else if (i11 != 2) {
                        String.format("%-60s %s", m31035a(), str4);
                    } else {
                        Log.e(str, String.format("%-60s %s", m31035a(), str4));
                    }
                }
            }
        }
    }
}
