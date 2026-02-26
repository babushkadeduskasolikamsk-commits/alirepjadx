package p326j9;

import android.text.TextUtils;
import android.util.Log;
import java.util.Map;

/* renamed from: j9.k */
/* loaded from: classes.dex */
public abstract class AbstractC17461k {

    /* renamed from: a */
    public static String f50510a = "Analytics";

    /* renamed from: b */
    public static boolean f50511b = false;

    /* renamed from: c */
    public static InterfaceC17458h f50512c;

    /* renamed from: a */
    public static String m57044a(String str, Map map) {
        if (str == null && map == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        int i11 = 0;
        sb2.append(String.format("[%s] ", str));
        if (map != null) {
            int size = map.size();
            for (Map.Entry entry : map.entrySet()) {
                sb2.append(((String) entry.getKey()) + " : " + ((String) entry.getValue()));
                i11++;
                if (i11 < size) {
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m57045b(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        int i11 = 0;
        sb2.append(String.format("[%s] ", str));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(m57053j(objArr[i11], objArr[i12]));
                if (i12 < length - 1) {
                    sb2.append(",");
                }
                i11 += 2;
            }
            if (i11 == objArr.length - 1) {
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m57046c() {
        String strSubstring;
        String methodName;
        if (!f50511b) {
            return f50510a;
        }
        StackTraceElement stackTraceElementM57054k = m57054k();
        strSubstring = "";
        if (stackTraceElementM57054k != null) {
            String className = stackTraceElementM57054k.getClassName();
            strSubstring = TextUtils.isEmpty(className) ? "" : className.substring(className.lastIndexOf(46) + 1);
            methodName = stackTraceElementM57054k.getMethodName();
        } else {
            methodName = "";
        }
        return "Analytics." + strSubstring + "." + methodName;
    }

    /* renamed from: d */
    public static void m57047d() {
        if (m57059p(4)) {
            f50512c.logd(m57046c(), m57045b(null, new Object[0]));
        } else if (m57058o()) {
            m57046c();
            m57045b(null, new Object[0]);
        }
    }

    /* renamed from: e */
    public static void m57048e(String str, Map map) {
        if (m57059p(4)) {
            f50512c.logd(m57046c(), m57044a(str, map));
        } else if (m57058o()) {
            m57046c();
            m57044a(str, map);
        }
    }

    /* renamed from: f */
    public static void m57049f(String str, Object... objArr) {
        if (m57059p(4)) {
            f50512c.logd(m57046c(), m57045b(str, objArr));
        } else if (m57058o()) {
            m57046c();
            m57045b(str, objArr);
        }
    }

    /* renamed from: g */
    public static void m57050g() {
        if (m57059p(1)) {
            f50512c.loge(m57046c(), m57045b(null, new Object[0]));
        } else if (m57058o()) {
            Log.e(m57046c(), m57045b(null, new Object[0]));
        }
    }

    /* renamed from: h */
    public static void m57051h(String str, Throwable th2, Object... objArr) {
        if (m57059p(1)) {
            f50512c.loge(m57046c(), m57045b(str, objArr), th2);
        } else if (m57058o()) {
            Log.e(m57046c(), m57045b(str, objArr), th2);
        }
    }

    /* renamed from: i */
    public static void m57052i(String str, Object... objArr) {
        if (m57059p(1)) {
            f50512c.loge(m57046c(), m57045b(str, objArr));
        } else if (m57058o()) {
            Log.e(m57046c(), m57045b(str, objArr));
        }
    }

    /* renamed from: j */
    public static String m57053j(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }

    /* renamed from: k */
    public static StackTraceElement m57054k() {
        if (!f50511b) {
            return null;
        }
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(AbstractC17461k.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: l */
    public static void m57055l() {
        if (m57059p(3)) {
            f50512c.logi(m57046c(), m57045b(null, new Object[0]));
        } else if (m57058o()) {
            m57046c();
            m57045b(null, new Object[0]);
        }
    }

    /* renamed from: m */
    public static void m57056m(String str, Object... objArr) {
        if (m57059p(3)) {
            f50512c.logi(m57046c(), m57045b(str, objArr));
        } else if (m57058o()) {
            m57046c();
            m57045b(str, objArr);
        }
    }

    /* renamed from: n */
    public static boolean m57057n() {
        return f50511b;
    }

    /* renamed from: o */
    public static boolean m57058o() {
        return f50511b;
    }

    /* renamed from: p */
    public static boolean m57059p(int i11) {
        InterfaceC17458h interfaceC17458h = f50512c;
        return interfaceC17458h != null && interfaceC17458h.isValid() && i11 < f50512c.getLogLevel();
    }

    /* renamed from: q */
    public static void m57060q(boolean z11) {
        f50511b = z11;
    }

    /* renamed from: r */
    public static void m57061r(InterfaceC17458h interfaceC17458h) {
        f50512c = interfaceC17458h;
    }

    /* renamed from: s */
    public static void m57062s(String str, Throwable th2, Object... objArr) {
        if (m57059p(2)) {
            f50512c.logw(m57046c(), m57045b(str, objArr), th2);
        } else if (m57058o()) {
            m57046c();
            m57045b(str, objArr);
        }
    }

    /* renamed from: t */
    public static void m57063t(String str, Object... objArr) {
        if (m57059p(2)) {
            f50512c.logw(m57046c(), m57045b(str, objArr));
        } else if (m57058o()) {
            m57046c();
            m57045b(str, objArr);
        }
    }
}
