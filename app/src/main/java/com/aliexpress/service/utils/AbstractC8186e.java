package com.aliexpress.service.utils;

import android.webkit.CookieManager;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;

/* renamed from: com.aliexpress.service.utils.e */
/* loaded from: classes4.dex */
public abstract class AbstractC8186e {

    /* renamed from: a */
    public static final String f25215a = "e";

    /* renamed from: a */
    public static void m30854a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m30855b();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AbstractC8190i.m30867e(f25215a, "clearAliexpressCookies success need " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms", new Object[0]);
    }

    /* renamed from: b */
    public static void m30855b() {
        try {
            CookieManager.getInstance().removeAllCookies(null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static boolean m30856c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM30857d = m30857d(".aliexpress.com");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AbstractC8190i.m30867e(f25215a, "hasAliexpressLoginCookies flag: " + zM30857d + " need: " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms", new Object[0]);
        return zM30857d;
    }

    /* renamed from: d */
    public static boolean m30857d(String str) {
        String cookie;
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null && (cookie = cookieManager.getCookie(str)) != null && !"".equals(cookie)) {
            String[] strArrSplit = cookie.split(FixedSizeBlockingDeque.SEPERATOR_1);
            int length = strArrSplit.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                String strTrim = strArrSplit[i11].trim();
                if (!strTrim.startsWith("xman_us_t")) {
                    i11++;
                } else if (strTrim.contains("sign=y")) {
                    return true;
                }
            }
        }
        return false;
    }
}
