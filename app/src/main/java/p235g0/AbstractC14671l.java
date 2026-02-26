package p235g0;

import android.taobao.windvane.util.log.ILog;
import java.util.HashMap;
import java.util.Map;
import p253h0.C14984a;

/* renamed from: g0.l */
/* loaded from: classes.dex */
public abstract class AbstractC14671l {

    /* renamed from: a */
    public static boolean f43546a = false;

    /* renamed from: b */
    public static Map f43547b = new HashMap();

    /* renamed from: c */
    public static ILog f43548c;

    static {
        m51730l(new C14984a());
        for (ILog.LogLevelEnum logLevelEnum : ILog.LogLevelEnum.values()) {
            f43547b.put(logLevelEnum.getLogLevelName(), Integer.valueOf(logLevelEnum.getLogLevel()));
        }
        f43548c = new C14984a();
    }

    /* renamed from: a */
    public static void m51719a(String str, String str2) {
        ILog iLog;
        if (!m51732n() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1087d("WindVane." + str, str2);
    }

    /* renamed from: b */
    public static void m51720b(String str, String str2, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!m51732n() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1085b("WindVane." + str, m51725g(str2, objArr), th2);
    }

    /* renamed from: c */
    public static void m51721c(String str, String str2, Object... objArr) {
        ILog iLog;
        if (!m51732n() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1087d("WindVane." + str, m51725g(str2, objArr));
    }

    /* renamed from: d */
    public static void m51722d(String str, String str2) {
        ILog iLog;
        if (!m51733o() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1089e("WindVane." + str, str2);
    }

    /* renamed from: e */
    public static void m51723e(String str, String str2, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!m51733o() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1090e("WindVane." + str, m51725g(str2, objArr), th2);
    }

    /* renamed from: f */
    public static void m51724f(String str, String str2, Object... objArr) {
        ILog iLog;
        if (!m51733o() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1089e("WindVane." + str, m51725g(str2, objArr));
    }

    /* renamed from: g */
    public static String m51725g(String str, Object[] objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    /* renamed from: h */
    public static boolean m51726h() {
        return f43548c != null && f43546a;
    }

    /* renamed from: i */
    public static void m51727i(String str, String str2) {
        ILog iLog;
        if (!m51734p() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1093i("WindVane." + str, str2);
    }

    /* renamed from: j */
    public static void m51728j(String str, String str2, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!m51734p() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1092f("WindVane." + str, m51725g(str2, objArr), th2);
    }

    /* renamed from: k */
    public static void m51729k(String str, String str2, Object... objArr) {
        ILog iLog;
        if (!m51734p() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1093i("WindVane." + str, m51725g(str2, objArr));
    }

    /* renamed from: l */
    public static void m51730l(ILog iLog) {
        if (AbstractC14664e.m51691b()) {
            m51739u("TaoLog", "Ignore set log impl on debug mode");
        } else {
            f43548c = iLog;
        }
    }

    /* renamed from: m */
    public static void m51731m(boolean z11) {
        f43546a = z11;
    }

    /* renamed from: n */
    public static boolean m51732n() {
        return m51726h() && f43548c.mo1091e(ILog.LogLevelEnum.DEBUG.getLogLevel());
    }

    /* renamed from: o */
    public static boolean m51733o() {
        return m51726h() && f43548c.mo1091e(ILog.LogLevelEnum.ERROR.getLogLevel());
    }

    /* renamed from: p */
    public static boolean m51734p() {
        return m51726h() && f43548c.mo1091e(ILog.LogLevelEnum.INFO.getLogLevel());
    }

    /* renamed from: q */
    public static boolean m51735q() {
        return m51726h() && f43548c.mo1091e(ILog.LogLevelEnum.VERBOSE.getLogLevel());
    }

    /* renamed from: r */
    public static boolean m51736r() {
        return m51726h() && f43548c.mo1091e(ILog.LogLevelEnum.WARNING.getLogLevel());
    }

    /* renamed from: s */
    public static void m51737s(String str, String str2) {
        ILog iLog;
        if (!m51735q() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1084a("WindVane." + str, str2);
    }

    /* renamed from: t */
    public static void m51738t(String str, String str2, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!m51735q() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1088d("WindVane." + str, m51725g(str2, objArr), th2);
    }

    /* renamed from: u */
    public static void m51739u(String str, String str2) {
        ILog iLog;
        if (!m51736r() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1094w("WindVane." + str, str2);
    }

    /* renamed from: v */
    public static void m51740v(String str, String str2, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!m51736r() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1086c("WindVane." + str, m51725g(str2, objArr), th2);
    }

    /* renamed from: w */
    public static void m51741w(String str, String str2, Object... objArr) {
        ILog iLog;
        if (!m51736r() || (iLog = f43548c) == null) {
            return;
        }
        iLog.mo1094w("WindVane." + str, m51725g(str2, objArr));
    }
}
