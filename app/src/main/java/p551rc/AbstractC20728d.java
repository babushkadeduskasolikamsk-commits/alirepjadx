package p551rc;

import android.text.TextUtils;
import android.util.Log;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.orange.BuildConfig;
import com.taobao.tlog.adapter.AdapterForTLog;
import mc.C19089b;

/* renamed from: rc.d */
/* loaded from: classes4.dex */
public abstract class AbstractC20728d {

    /* renamed from: a */
    public static boolean f61298a = true;

    /* renamed from: b */
    public static Boolean f61299b;

    /* renamed from: a */
    public static String m66343a(String str) {
        return "UTABTest." + str;
    }

    /* renamed from: b */
    public static synchronized boolean m66344b() {
        Boolean bool = f61299b;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf((C19089b.m61191i().m61193b().getApplicationInfo().flags & 2) != 0);
            f61299b = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m66345c() {
        return C19089b.m61191i().m61207q() || m66344b();
    }

    /* renamed from: d */
    public static boolean m66346d() {
        if (m66345c()) {
            return true;
        }
        String logLevel = AdapterForTLog.getLogLevel("UTABTest");
        return (TextUtils.equals("L", logLevel) || TextUtils.equals("V", logLevel)) ? false : true;
    }

    /* renamed from: e */
    public static void m66347e(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.equals(str, "V")) {
            if (m66345c()) {
                m66343a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid() && f61298a) {
                    AdapterForTLog.logv(m66343a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "D")) {
            if (m66345c()) {
                m66343a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid() && f61298a) {
                    AdapterForTLog.logd(m66343a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "I")) {
            if (m66345c()) {
                m66343a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid() && f61298a) {
                    AdapterForTLog.logi(m66343a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "W")) {
            if (m66345c()) {
                m66343a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid() && f61298a) {
                    AdapterForTLog.logw(m66343a(str2), str3, th2);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "E")) {
            if (m66345c()) {
                Log.e(m66343a(str2), str3, th2);
            } else if (AdapterForTLog.isValid() && f61298a) {
                AdapterForTLog.loge(m66343a(str2), str3, th2);
            }
        }
    }

    /* renamed from: f */
    public static void m66348f(String str, String str2) {
        m66347e("D", str, str2, null);
    }

    /* renamed from: g */
    public static void m66349g(String str, String str2) {
        m66347e("D", str, str2, null);
        m66359q(BuildConfig.BUILD_TYPE, "base", str, str2, null);
    }

    /* renamed from: h */
    public static void m66350h(String str, String str2) {
        m66347e("E", str, str2, null);
    }

    /* renamed from: i */
    public static void m66351i(String str, String str2, Throwable th2) {
        m66347e("E", str, str2, th2);
    }

    /* renamed from: j */
    public static void m66352j(String str, String str2) {
        m66347e("E", str, str2, null);
        m66359q("error", "base", str, str2, null);
    }

    /* renamed from: k */
    public static void m66353k(String str, String str2, Throwable th2) {
        m66347e("E", str, str2, th2);
        m66359q("error", "base", str, str2, th2);
    }

    /* renamed from: l */
    public static void m66354l(String str, String str2) {
        m66347e("W", str, str2, null);
        m66359q(BuildConfig.BUILD_TYPE, IWaStat.KEY_VERIFY_RESULT, str, str2, null);
    }

    /* renamed from: m */
    public static void m66355m(String str, String str2) {
        m66347e("W", str, str2, null);
    }

    /* renamed from: n */
    public static void m66356n(String str, String str2, Throwable th2) {
        m66347e("W", str, str2, th2);
    }

    /* renamed from: o */
    public static void m66357o(String str, String str2) {
        m66347e("W", str, str2, null);
        m66359q("warn", "base", str, str2, null);
    }

    /* renamed from: p */
    public static void m66358p(String str, String str2, Throwable th2) {
        m66347e("W", str, str2, th2);
        m66359q("warn", "base", str, str2, th2);
    }

    /* renamed from: q */
    public static void m66359q(String str, String str2, String str3, String str4, Throwable th2) {
        if (th2 == null) {
            C19089b.m61191i().m61200j().mo69026f(str, str2, str3, str4);
            return;
        }
        C19089b.m61191i().m61200j().mo69026f(str, str2, str3, str4 + "\n" + Log.getStackTraceString(th2));
    }

    /* renamed from: r */
    public static void m66360r(boolean z11) {
        f61298a = z11;
    }
}
