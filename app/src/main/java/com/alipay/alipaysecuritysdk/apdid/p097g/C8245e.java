package com.alipay.alipaysecuritysdk.apdid.p097g;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8240a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.g.e */
/* loaded from: classes.dex */
public final class C8245e {

    /* renamed from: a */
    private static String f25360a = "";

    /* renamed from: b */
    private static String f25361b = "";

    /* renamed from: c */
    private static String f25362c = "";

    /* renamed from: d */
    private static String f25363d = "";

    /* renamed from: e */
    private static String f25364e = "";

    /* renamed from: f */
    private static Map<String, String> f25365f = new HashMap();

    /* renamed from: a */
    public static synchronized void m30999a() {
        Iterator<String> it = f25365f.keySet().iterator();
        while (it.hasNext()) {
            f25365f.get(it.next());
        }
    }

    /* renamed from: b */
    public static synchronized String m31003b() {
        return f25360a;
    }

    /* renamed from: c */
    public static synchronized String m31005c() {
        return f25361b;
    }

    /* renamed from: d */
    public static synchronized String m31007d() {
        return f25363d;
    }

    /* renamed from: e */
    public static synchronized String m31009e() {
        return f25364e;
    }

    /* renamed from: f */
    public static synchronized C8240a m31011f() {
        return new C8240a(f25360a, f25361b, f25362c, f25363d, f25364e);
    }

    /* renamed from: g */
    public static void m31013g() {
        f25365f.clear();
        f25360a = "";
        f25361b = "";
        f25363d = "";
        f25364e = "";
        f25362c = "";
    }

    /* renamed from: b */
    public static void m31004b(String str) {
        f25360a = str;
    }

    /* renamed from: c */
    public static void m31006c(String str) {
        f25361b = str;
    }

    /* renamed from: d */
    public static void m31008d(String str) {
        f25362c = str;
    }

    /* renamed from: e */
    public static void m31010e(String str) {
        f25363d = str;
    }

    /* renamed from: f */
    public static void m31012f(String str) {
        f25364e = str;
    }

    /* renamed from: a */
    public static synchronized boolean m31002a(Context context, String str) {
        long j11 = 86400000;
        try {
            long jM30981a = C8244d.m30981a(context);
            if (jM30981a >= 0) {
                j11 = jM30981a;
            }
        } catch (Throwable unused) {
        }
        try {
            if (Math.abs(System.currentTimeMillis() - C8244d.m30997g(context, str)) < j11) {
                return true;
            }
        } finally {
            return false;
        }
        return false;
    }

    /* renamed from: a */
    public static synchronized String m30998a(String str) {
        String str2 = "apdidTokenCache" + str;
        if (f25365f.containsKey(str2)) {
            String str3 = f25365f.get(str2);
            if (C8267e.m31133d(str3)) {
                return str3;
            }
        }
        return "";
    }

    /* renamed from: a */
    public static synchronized void m31001a(String str, String str2) {
        try {
            String str3 = "apdidTokenCache" + str;
            if (f25365f.containsKey(str3)) {
                f25365f.remove(str3);
            }
            f25365f.put(str3, str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized void m31000a(C8240a c8240a) {
        if (c8240a != null) {
            try {
                f25360a = c8240a.f25349a;
                f25361b = c8240a.f25350b;
                f25363d = c8240a.f25352d;
                f25364e = c8240a.f25353e;
                f25362c = c8240a.f25351c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m30999a();
    }
}
