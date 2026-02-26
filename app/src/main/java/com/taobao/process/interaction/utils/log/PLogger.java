package com.taobao.process.interaction.utils.log;

import com.taobao.process.interaction.api.ILogger;
import com.taobao.process.interaction.common.PRProxy;

/* loaded from: classes.dex */
public class PLogger {
    /* renamed from: d */
    public static void m46642d(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).mo46637d(str, str2);
    }

    /* renamed from: e */
    public static void m46644e(String str, String str2, Throwable th2) {
        ((ILogger) PRProxy.get(ILogger.class)).mo46639e(str, str2, th2);
    }

    /* renamed from: w */
    public static void m46645w(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).mo46640w(str, str2);
    }

    /* renamed from: e */
    public static void m46643e(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).mo46638e(str, str2);
    }
}
