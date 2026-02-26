package hh0;

import java.util.Locale;

/* renamed from: hh0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC15131a {

    /* renamed from: a */
    public static volatile InterfaceC15132b f44780a;

    /* renamed from: a */
    public static boolean m52852a() {
        return f44780a != null;
    }

    /* renamed from: b */
    public static void m52853b(String str, String str2) {
        if (m52852a()) {
            f44780a.mo23291d(str, str2);
        }
    }

    /* renamed from: c */
    public static void m52854c(String str, String str2, Throwable th2) {
        if (m52852a()) {
            f44780a.mo23290b(str, str2, th2);
        }
    }

    /* renamed from: d */
    public static void m52855d(String str, String str2, Object... objArr) {
        if (m52852a()) {
            f44780a.mo23291d(str, String.format(Locale.US, str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m52856e(String str, Throwable th2, String str2, Object... objArr) {
        if (m52852a()) {
            f44780a.mo23290b(str, String.format(Locale.US, str2, objArr), th2);
        }
    }

    /* renamed from: f */
    public static void m52857f(String str, String str2) {
        if (m52852a()) {
            f44780a.mo23293e(str, str2);
        }
    }

    /* renamed from: g */
    public static void m52858g(String str, String str2, Throwable th2) {
        if (m52852a()) {
            f44780a.mo23294e(str, str2, th2);
        }
    }

    /* renamed from: h */
    public static void m52859h(String str, String str2, Object... objArr) {
        if (m52852a()) {
            f44780a.mo23293e(str, String.format(Locale.US, str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m52860i(String str, Throwable th2, String str2, Object... objArr) {
        if (m52852a()) {
            f44780a.mo23294e(str, String.format(Locale.US, str2, objArr), th2);
        }
    }

    /* renamed from: j */
    public static void m52861j(String str, String str2) {
        if (m52852a()) {
            f44780a.mo23289a(str, str2);
        }
    }

    /* renamed from: k */
    public static void m52862k(String str, String str2, Throwable th2) {
        if (m52852a()) {
            f44780a.mo23292d(str, str2, th2);
        }
    }

    /* renamed from: l */
    public static void m52863l(String str, String str2, Object... objArr) {
        if (m52852a()) {
            f44780a.mo23289a(str, String.format(Locale.US, str2, objArr));
        }
    }
}
