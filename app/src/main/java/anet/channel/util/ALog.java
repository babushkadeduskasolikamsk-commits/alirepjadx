package anet.channel.util;

import android.text.TextUtils;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes.dex */
public class ALog {

    /* renamed from: a */
    public static C3058b f11168a;

    /* renamed from: b */
    public static volatile InterfaceC3057a f11169b;

    /* renamed from: c */
    public static Object f11170c;

    /* renamed from: d */
    public static boolean f11171d;

    /* renamed from: e */
    public static boolean f11172e;

    /* renamed from: anet.channel.util.ALog$a */
    public interface InterfaceC3057a {
        /* renamed from: a */
        boolean mo14366a(int i11);

        /* renamed from: c */
        void mo14367c(String str, String str2, Throwable th2);

        /* renamed from: d */
        void mo14368d(String str, String str2);

        /* renamed from: e */
        void mo14369e(String str, String str2);

        /* renamed from: e */
        void mo14370e(String str, String str2, Throwable th2);

        /* renamed from: i */
        void mo14371i(String str, String str2);

        boolean isValid();

        /* renamed from: w */
        void mo14372w(String str, String str2);
    }

    /* renamed from: anet.channel.util.ALog$b */
    public static class C3058b implements InterfaceC3057a {

        /* renamed from: a */
        public int f11173a = 1;

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: a */
        public boolean mo14366a(int i11) {
            return i11 >= this.f11173a;
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: c */
        public void mo14367c(String str, String str2, Throwable th2) {
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: d */
        public void mo14368d(String str, String str2) {
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: e */
        public void mo14369e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: i */
        public void mo14371i(String str, String str2) {
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        public boolean isValid() {
            return true;
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: w */
        public void mo14372w(String str, String str2) {
        }

        @Override // anet.channel.util.ALog.InterfaceC3057a
        /* renamed from: e */
        public void mo14370e(String str, String str2, Throwable th2) {
            Log.e(str, str2, th2);
        }
    }

    static {
        C3058b c3058b = new C3058b();
        f11168a = c3058b;
        f11169b = c3058b;
        f11170c = "|";
        f11171d = true;
        f11172e = true;
    }

    /* renamed from: a */
    public static String m14355a(String str, String str2, Object... objArr) {
        if (str == null && str2 == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(64);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(f11170c);
            sb2.append("[seq:");
            sb2.append(str2);
            sb2.append("]");
        }
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        if (objArr != null) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                Object obj = objArr[i11];
                if (obj == null) {
                    obj = "";
                }
                sb2.append(obj);
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                Object obj2 = objArr[i12];
                if (obj2 == null) {
                    obj2 = "";
                }
                sb2.append(obj2);
                i11 += 2;
            }
            if (i11 < objArr.length) {
                sb2.append(" ");
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m14356b(String str) {
        return str;
    }

    /* renamed from: c */
    public static void m14357c(String str, String str2, String str3, Object... objArr) {
        if (!m14361g(1) || f11169b == null) {
            return;
        }
        f11169b.mo14368d(m14356b(str), m14355a(str2, str3, objArr));
    }

    /* renamed from: d */
    public static void m14358d(String str, String str2, String str3, Throwable th2, Object... objArr) {
        if (!m14361g(4) || f11169b == null) {
            return;
        }
        f11169b.mo14370e(m14356b(str), m14355a(str2, str3, objArr), th2);
    }

    /* renamed from: e */
    public static void m14359e(String str, String str2, String str3, Object... objArr) {
        if (!m14361g(4) || f11169b == null) {
            return;
        }
        f11169b.mo14369e(m14356b(str), m14355a(str2, str3, objArr));
    }

    /* renamed from: f */
    public static void m14360f(String str, String str2, String str3, Object... objArr) {
        if (!m14361g(2) || f11169b == null) {
            return;
        }
        f11169b.mo14371i(m14356b(str), m14355a(str2, str3, objArr));
    }

    /* renamed from: g */
    public static boolean m14361g(int i11) {
        if (f11171d && f11169b != null) {
            return f11169b.mo14366a(i11);
        }
        return false;
    }

    /* renamed from: h */
    public static void m14362h(InterfaceC3057a interfaceC3057a) {
        if (interfaceC3057a == null) {
            return;
        }
        if ((f11172e || !interfaceC3057a.getClass().getSimpleName().toLowerCase().contains("tlog")) && interfaceC3057a.isValid()) {
            f11169b = interfaceC3057a;
        }
    }

    /* renamed from: i */
    public static void m14363i(boolean z11) {
        f11171d = z11;
    }

    /* renamed from: j */
    public static void m14364j(String str, String str2, String str3, Throwable th2, Object... objArr) {
        if (!m14361g(3) || f11169b == null) {
            return;
        }
        f11169b.mo14367c(m14356b(str), m14355a(str2, str3, objArr), th2);
    }

    /* renamed from: k */
    public static void m14365k(String str, String str2, String str3, Object... objArr) {
        if (!m14361g(3) || f11169b == null) {
            return;
        }
        f11169b.mo14372w(m14356b(str), m14355a(str2, str3, objArr));
    }

    @Deprecated
    public static void setUseTlog(boolean z11) {
        if (z11) {
            f11172e = true;
        } else {
            f11172e = false;
            f11169b = f11168a;
        }
    }
}
