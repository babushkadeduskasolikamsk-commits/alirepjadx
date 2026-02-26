package com.p129ut.mini.exposure;

import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
class ExpLogger {
    static boolean enableLog = false;

    /* renamed from: d */
    public static void m47436d() {
        if (enableLog) {
            AbstractC17461k.m57047d();
        }
    }

    /* renamed from: e */
    public static void m47439e(String str, Object... objArr) {
        if (enableLog) {
            AbstractC17461k.m57052i(str, objArr);
        }
    }

    /* renamed from: w */
    public static void m47440w(String str, Object... objArr) {
        if (enableLog) {
            AbstractC17461k.m57063t(str, objArr);
        }
    }

    /* renamed from: d */
    public static void m47437d(String str, Object... objArr) {
        if (enableLog) {
            AbstractC17461k.m57049f(str, objArr);
        }
    }

    /* renamed from: e */
    public static void m47438e(String str, Throwable th2, Object... objArr) {
        if (enableLog) {
            AbstractC17461k.m57051h(str, th2, objArr);
        }
    }
}
