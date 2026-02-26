package t30;

import android.util.Log;

/* renamed from: t30.g */
/* loaded from: classes.dex */
public class C21734g {

    /* renamed from: c */
    public static final C21734g f64152c = new C21734g("FirebaseCrashlytics");

    /* renamed from: a */
    public final String f64153a;

    /* renamed from: b */
    public int f64154b = 4;

    public C21734g(String str) {
        this.f64153a = str;
    }

    /* renamed from: f */
    public static C21734g m69545f() {
        return f64152c;
    }

    /* renamed from: a */
    public final boolean m69546a(int i11) {
        return this.f64154b <= i11 || Log.isLoggable(this.f64153a, i11);
    }

    /* renamed from: b */
    public void m69547b(String str) {
        m69548c(str, null);
    }

    /* renamed from: c */
    public void m69548c(String str, Throwable th2) {
        m69546a(3);
    }

    /* renamed from: d */
    public void m69549d(String str) {
        m69550e(str, null);
    }

    /* renamed from: e */
    public void m69550e(String str, Throwable th2) {
        if (m69546a(6)) {
            Log.e(this.f64153a, str, th2);
        }
    }

    /* renamed from: g */
    public void m69551g(String str) {
        m69552h(str, null);
    }

    /* renamed from: h */
    public void m69552h(String str, Throwable th2) {
        m69546a(4);
    }

    /* renamed from: i */
    public void m69553i(String str) {
        m69554j(str, null);
    }

    /* renamed from: j */
    public void m69554j(String str, Throwable th2) {
        m69546a(2);
    }

    /* renamed from: k */
    public void m69555k(String str) {
        m69556l(str, null);
    }

    /* renamed from: l */
    public void m69556l(String str, Throwable th2) {
        m69546a(5);
    }
}
