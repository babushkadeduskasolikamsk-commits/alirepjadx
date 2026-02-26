package org.android.spdy;

import android.util.Log;
import anet.channel.util.ALog;
import uc0.AbstractC22204c;

/* loaded from: classes3.dex */
public class spduLog {
    private static int defaultLogLevel = 0;
    private static volatile boolean isValid = false;

    /* loaded from: classes6.dex */
    public static class Level {

        /* renamed from: D */
        public static final int f58637D = 1;

        /* renamed from: E */
        public static final int f58638E = 4;

        /* renamed from: F */
        public static final int f58639F = 5;

        /* renamed from: I */
        public static final int f58640I = 2;

        /* renamed from: V */
        public static final int f58641V = 0;

        /* renamed from: W */
        public static final int f58642W = 3;
    }

    static {
        try {
            ALog.C3058b c3058b = ALog.f11168a;
            isValid = true;
        } catch (ClassNotFoundException unused) {
            isValid = false;
        }
        defaultLogLevel = 4;
    }

    public static void Logd(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Thread.currentThread().getId();
    }

    public static void Loge(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Log.e(str, Thread.currentThread().getId() + " - " + str2);
    }

    public static void Logi(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Thread.currentThread().getId();
    }

    public static void Tloge(String str, String str2, String str3, Object... objArr) {
        logAdapter(4, str, str2, str3, objArr);
    }

    /* renamed from: d */
    private static void m64117d(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m14357c(str, str2, str3, objArr);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    private static void m64118e(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m14359e(str, str2, str3, objArr);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: i */
    private static void m64119i(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.m14360f(str, str2, str3, objArr);
            }
        } catch (Exception unused) {
        }
    }

    public static void logAdapter(int i11, String str, String str2, String str3, Object... objArr) {
        if (!AbstractC22204c.m70766J() || i11 < defaultLogLevel) {
            return;
        }
        if (i11 == 1) {
            m64117d(str, str3 + "|", str2, objArr);
            return;
        }
        if (i11 == 2) {
            m64119i(str, str3 + "|", str2, objArr);
            return;
        }
        if (i11 != 4) {
            return;
        }
        m64118e(str, str3 + "|", str2, objArr);
    }

    public static void Logd(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Logd(str, str2 + String.valueOf(obj));
        }
    }

    public static void Loge(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Loge(str, str2 + obj);
        }
    }

    public static void Logi(String str, String str2, long j11) {
        if (SpdyAgent.enableDebug) {
            Logi(str, str2 + String.valueOf(j11));
        }
    }

    public static void Logi(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Logi(str, str2 + obj);
        }
    }
}
