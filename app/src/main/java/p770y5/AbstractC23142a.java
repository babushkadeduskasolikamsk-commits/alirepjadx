package p770y5;

import android.content.Context;
import android.webkit.CookieManager;
import anet.channel.util.ALog;
import anetwork.channel.http.NetworkSdkSetting;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: y5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23142a {

    /* renamed from: a */
    public static volatile boolean f68617a = false;

    /* renamed from: b */
    public static CookieManager f68618b = null;

    /* renamed from: c */
    public static boolean f68619c = true;

    /* renamed from: a */
    public static boolean m73295a() {
        if (!f68617a && NetworkSdkSetting.getContext() != null) {
            m73299e(NetworkSdkSetting.getContext());
        }
        return f68617a;
    }

    /* renamed from: b */
    public static synchronized String m73296b(String str) {
        String cookie = null;
        if (!m73295a() || !f68619c) {
            return null;
        }
        try {
            cookie = f68618b.getCookie(str);
        } catch (Throwable th2) {
            ALog.m14358d("anet.CookieManager", "get cookie failed. url=" + str, null, th2, new Object[0]);
        }
        return cookie;
    }

    /* renamed from: c */
    public static synchronized void m73297c(String str, String str2) {
        if (m73295a() && f68619c) {
            try {
                f68618b.setCookie(str, str2);
                f68618b.flush();
            } catch (Throwable th2) {
                ALog.m14358d("anet.CookieManager", "set cookie failed.", null, th2, "url", str, "cookies", str2);
            }
        }
    }

    /* renamed from: d */
    public static void m73298d(String str, Map map) {
        if (str == null || map == null) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                if (str2 != null && (str2.equalsIgnoreCase("Set-Cookie") || str2.equalsIgnoreCase("Set-Cookie2"))) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        m73297c(str, (String) it.next());
                    }
                }
            }
        } catch (Exception e11) {
            ALog.m14358d("anet.CookieManager", "set cookie failed", null, e11, "url", str, "\nheaders", map);
        }
    }

    /* renamed from: e */
    public static synchronized void m73299e(Context context) {
        if (f68617a) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CookieManager cookieManager = CookieManager.getInstance();
            f68618b = cookieManager;
            cookieManager.setAcceptCookie(true);
            ALog.m14359e("anet.CookieManager", "CookieManager setup.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th2) {
            f68619c = false;
            ALog.m14358d("anet.CookieManager", "Cookie Manager setup failed!!!", null, th2, new Object[0]);
        }
        f68617a = true;
    }
}
