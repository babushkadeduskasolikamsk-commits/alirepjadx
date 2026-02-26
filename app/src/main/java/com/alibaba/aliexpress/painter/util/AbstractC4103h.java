package com.alibaba.aliexpress.painter.util;

import android.util.Log;

/* renamed from: com.alibaba.aliexpress.painter.util.h */
/* loaded from: classes4.dex */
public abstract class AbstractC4103h {

    /* renamed from: a */
    public static boolean f14032a = false;

    /* renamed from: a */
    public static void m17323a(String str, String str2, Object... objArr) {
    }

    /* renamed from: b */
    public static void m17324b(String str, String str2, Throwable th2, Object... objArr) {
        if (f14032a) {
            Log.e(str, str2, th2);
        }
    }

    /* renamed from: c */
    public static void m17325c(String str, Throwable th2, Object... objArr) {
        if (f14032a) {
            Log.e(str, str, th2);
        }
    }
}
