package com.taobao.accs.antibrush;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.utl.ALog;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public class CookieMgr {
    public static final String KEY_SEC = "sec";
    public static final String TAG = "CookieMgr";
    private static volatile boolean isSetup = false;
    public static CookieManager webkitCookMgr;

    private static boolean checkSetup() {
        Context context;
        if (!isSetup && (context = GlobalClientInfo.mContext) != null) {
            setup(context);
        }
        return isSetup;
    }

    public static synchronized String getCookieSec(String str) {
        String str2 = null;
        if (!checkSetup()) {
            ALog.m46595e(TAG, "cookieMgr not setup", new Object[0]);
            return null;
        }
        try {
            str2 = parse(webkitCookMgr.getCookie(str));
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "get cookie failed. url=" + str, th2, new Object[0]);
        }
        return str2;
    }

    public static String parse(String str) {
        String strStripOffSurroundingQuote = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, FixedSizeBlockingDeque.SEPERATOR_1);
        do {
            try {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Invalid cookie name-value pair");
                }
                String strTrim = strNextToken.substring(0, iIndexOf).trim();
                String strTrim2 = strNextToken.substring(iIndexOf + 1).trim();
                if (KEY_SEC.equals(strTrim)) {
                    strStripOffSurroundingQuote = stripOffSurroundingQuote(strTrim2);
                }
            } catch (Throwable th2) {
                ALog.m46594e(TAG, "parse", th2, new Object[0]);
                return strStripOffSurroundingQuote;
            }
        } while (stringTokenizer.hasMoreTokens());
        return strStripOffSurroundingQuote;
    }

    public static synchronized void setup(Context context) {
        try {
        } finally {
        }
        if (!GlobalConfig.enableCookie) {
            ALog.m46596i(TAG, "disable cookie", new Object[0]);
        } else {
            if (isSetup) {
                return;
            }
            CookieManager cookieManager = CookieManager.getInstance();
            webkitCookMgr = cookieManager;
            cookieManager.setAcceptCookie(true);
            isSetup = true;
        }
    }

    private static String stripOffSurroundingQuote(String str) {
        return (str == null || str.length() <= 2 || str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') ? (str == null || str.length() <= 2 || str.charAt(0) != '\'' || str.charAt(str.length() - 1) != '\'') ? str : str.substring(1, str.length() - 1) : str.substring(1, str.length() - 1);
    }
}
