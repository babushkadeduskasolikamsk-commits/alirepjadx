package p172e;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;

/* renamed from: e.a */
/* loaded from: classes.dex */
public abstract class AbstractC14100a {
    /* renamed from: a */
    public static String m49805a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return CookieManager.getInstance().getCookie(str);
    }

    /* renamed from: b */
    public static void m49806b(Context context) {
        CookieSyncManager.createInstance(context);
    }

    /* renamed from: c */
    public static void m49807c(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        if (!CookieManager.getInstance().acceptCookie()) {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        CookieManager.getInstance().setCookie(str, str2);
    }
}
