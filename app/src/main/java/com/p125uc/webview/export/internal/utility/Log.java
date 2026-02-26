package com.p125uc.webview.export.internal.utility;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public class Log {
    private Log() {
    }

    /* renamed from: d */
    public static void m47241d(String str, String str2) {
        m47242d(str, str2, null);
    }

    /* renamed from: e */
    public static void m47243e(String str, String str2) {
        m47244e(str, str2, null);
    }

    public static boolean enableUCLogger() {
        return com.p125uc.webview.export.cyclone.Log.enabled();
    }

    public static void flushCachedLogs(StringBuffer stringBuffer) {
        com.p125uc.webview.export.cyclone.Log.flushCachedLogs(stringBuffer);
    }

    /* renamed from: i */
    public static void m47245i(String str, String str2) {
        m47246i(str, str2, null);
    }

    public static void setPrintLog(boolean z11, Object[] objArr) {
        if (objArr == null || objArr.length != 5) {
            return;
        }
        Boolean bool = (Boolean) objArr[1];
        com.p125uc.webview.export.cyclone.Log.setup(z11, bool != null ? bool.booleanValue() : false, (ValueCallback) objArr[2]);
    }

    /* renamed from: w */
    public static void m47247w(String str, String str2) {
        m47248w(str, str2, null);
    }

    /* renamed from: d */
    public static void m47242d(String str, String str2, Throwable th2) {
        com.p125uc.webview.export.cyclone.Log.m46910d(str, str2, th2);
    }

    /* renamed from: e */
    public static void m47244e(String str, String str2, Throwable th2) {
        com.p125uc.webview.export.cyclone.Log.m46912e(str, str2, th2);
    }

    /* renamed from: i */
    public static void m47246i(String str, String str2, Throwable th2) {
        com.p125uc.webview.export.cyclone.Log.m46914i(str, str2, th2);
    }

    /* renamed from: w */
    public static void m47248w(String str, String str2, Throwable th2) {
        com.p125uc.webview.export.cyclone.Log.m46916w(str, str2, th2);
    }
}
