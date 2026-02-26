package d00;

import android.util.Log;

/* renamed from: d00.g */
/* loaded from: classes5.dex */
public final class C13892g {

    /* renamed from: a */
    public final String f41303a;

    /* renamed from: b */
    public final String f41304b;

    public C13892g(String str) {
        this(str, null);
    }

    /* renamed from: a */
    public boolean m49282a(int i11) {
        return Log.isLoggable(this.f41303a, i11);
    }

    /* renamed from: b */
    public void m49283b(String str, String str2) {
        if (m49282a(3)) {
            m49290i(str2);
        }
    }

    /* renamed from: c */
    public void m49284c(String str, String str2) {
        if (m49282a(6)) {
            Log.e(str, m49290i(str2));
        }
    }

    /* renamed from: d */
    public void m49285d(String str, String str2, Throwable th2) {
        if (m49282a(6)) {
            Log.e(str, m49290i(str2), th2);
        }
    }

    /* renamed from: e */
    public void m49286e(String str, String str2) {
        if (m49282a(4)) {
            m49290i(str2);
        }
    }

    /* renamed from: f */
    public void m49287f(String str, String str2) {
        if (m49282a(2)) {
            m49290i(str2);
        }
    }

    /* renamed from: g */
    public void m49288g(String str, String str2) {
        if (m49282a(5)) {
            m49290i(str2);
        }
    }

    /* renamed from: h */
    public void m49289h(String str, String str2, Throwable th2) {
        if (m49282a(5)) {
            m49290i(str2);
        }
    }

    /* renamed from: i */
    public final String m49290i(String str) {
        String str2 = this.f41304b;
        return str2 == null ? str : str2.concat(str);
    }

    public C13892g(String str, String str2) {
        AbstractC13910m.m49336m(str, "log tag cannot be null");
        AbstractC13910m.m49326c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f41303a = str;
        this.f41304b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
