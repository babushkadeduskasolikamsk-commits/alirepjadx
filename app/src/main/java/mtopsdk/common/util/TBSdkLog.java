package mtopsdk.common.util;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.log.LogAdapter;
import p315j$.util.Objects;

/* loaded from: classes3.dex */
public abstract class TBSdkLog {

    /* renamed from: a */
    public static boolean f56035a = true;

    /* renamed from: b */
    public static boolean f56036b = true;

    /* renamed from: c */
    public static LogEnable f56037c = LogEnable.DebugEnable;

    /* renamed from: d */
    public static Map f56038d = new HashMap(5);

    /* renamed from: e */
    public static volatile LogAdapter f56039e = null;

    public enum LogEnable {
        VerboseEnable("V"),
        DebugEnable("D"),
        InfoEnable("I"),
        WarnEnable("W"),
        ErrorEnable("E"),
        NoneEnable("L");

        private String logEnable;

        LogEnable(String str) {
            this.logEnable = str;
        }

        public String getLogEnable() {
            return this.logEnable;
        }
    }

    static {
        for (LogEnable logEnable : LogEnable.values()) {
            f56038d.put(logEnable.getLogEnable(), logEnable);
        }
    }

    /* renamed from: a */
    public static String m61543a(String str, String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append("[seq:");
            sb2.append(str);
            sb2.append("]|");
        }
        if (strArr != null) {
            for (int i11 = 0; i11 < strArr.length; i11++) {
                sb2.append(strArr[i11]);
                if (i11 < strArr.length - 1) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static void m61544b(String str, String str2) {
        m61545c(str, null, str2);
    }

    /* renamed from: c */
    public static void m61545c(String str, String str2, String str3) {
        if (m61552j(LogEnable.DebugEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    m61543a(str2, str3);
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(2, str, m61543a(str2, str3), null);
                }
            }
        }
    }

    /* renamed from: d */
    public static void m61546d(String str, String str2) {
        m61547e(str, null, str2);
    }

    /* renamed from: e */
    public static void m61547e(String str, String str2, String str3) {
        if (m61552j(LogEnable.ErrorEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    Log.e(str, m61543a(str2, str3));
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(16, str, m61543a(str2, str3), null);
                }
            }
        }
    }

    /* renamed from: f */
    public static void m61548f(String str, String str2, String str3, Throwable th2) {
        if (m61552j(LogEnable.ErrorEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    Log.e(str, m61543a(str2, str3), th2);
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(16, str, m61543a(str2, str3), th2);
                }
            }
        }
    }

    /* renamed from: g */
    public static void m61549g(String str, String str2, Throwable th2) {
        m61548f(str, null, str2, th2);
    }

    /* renamed from: h */
    public static void m61550h(String str, String str2) {
        m61551i(str, null, str2);
    }

    /* renamed from: i */
    public static void m61551i(String str, String str2, String str3) {
        if (m61552j(LogEnable.InfoEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    m61543a(str2, str3);
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(4, str, m61543a(str2, str3), null);
                }
            }
        }
    }

    /* renamed from: j */
    public static boolean m61552j(LogEnable logEnable) {
        LogAdapter logAdapter;
        LogEnable logEnable2;
        if (f56036b && (logAdapter = f56039e) != null && (logEnable2 = (LogEnable) f56038d.get(logAdapter.getLogLevel())) != null && f56037c.ordinal() != logEnable2.ordinal()) {
            m61556n(logEnable2);
        }
        return logEnable.ordinal() >= f56037c.ordinal();
    }

    /* renamed from: k */
    public static boolean m61553k() {
        return f56035a;
    }

    /* renamed from: l */
    public static void m61554l(String str, String str2) {
        try {
            if (f56039e != null) {
                f56039e.mo61542b(str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: m */
    public static void m61555m(LogAdapter logAdapter) {
        if (logAdapter != null) {
            try {
                f56039e = logAdapter;
            } catch (Throwable unused) {
                Log.e("mtopsdk.TBSdkLog", "setLogAdapter error");
            }
        }
        if (f56039e == null) {
            Log.e("mtopsdk.TBSdkLog", "Invalid log adapter is provided");
        }
        Objects.toString(logAdapter);
    }

    /* renamed from: n */
    public static void m61556n(LogEnable logEnable) {
        if (logEnable != null) {
            f56037c = logEnable;
            logEnable.toString();
        }
    }

    /* renamed from: o */
    public static void m61557o(boolean z11) {
        f56035a = z11;
    }

    /* renamed from: p */
    public static void m61558p(boolean z11) {
        f56036b = z11;
    }

    /* renamed from: q */
    public static void m61559q(String str, String str2) {
        m61560r(str, null, str2);
    }

    /* renamed from: r */
    public static void m61560r(String str, String str2, String str3) {
        if (m61552j(LogEnable.WarnEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    m61543a(str2, str3);
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(8, str, m61543a(str2, str3), null);
                }
            }
        }
    }

    /* renamed from: s */
    public static void m61561s(String str, String str2, String str3, Throwable th2) {
        if (m61552j(LogEnable.WarnEnable)) {
            if (!f56036b) {
                if (f56035a) {
                    m61543a(str2, str3);
                }
            } else {
                LogAdapter logAdapter = f56039e;
                if (logAdapter != null) {
                    logAdapter.mo61541a(8, str, m61543a(str2, str3), th2);
                }
            }
        }
    }

    /* renamed from: t */
    public static void m61562t(String str, String str2, Throwable th2) {
        m61561s(str, null, str2, th2);
    }
}
