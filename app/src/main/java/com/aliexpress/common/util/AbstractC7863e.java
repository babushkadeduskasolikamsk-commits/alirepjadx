package com.aliexpress.common.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.p125uc.webview.export.extension.UCCore;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.HashMap;

/* renamed from: com.aliexpress.common.util.e */
/* loaded from: classes.dex */
public abstract class AbstractC7863e {
    /* renamed from: a */
    public static String m29439a(String str) {
        try {
            return new URL(str).getPath();
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m29440b(String str) {
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static HashMap m29441c(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith("http://m.aliexpress.com/item")) {
            return m29443e(str);
        }
        try {
            HashMap map = new HashMap();
            map.put("productId", str.substring(str.lastIndexOf("/") + 1, str.indexOf(".html")));
            map.putAll(m29443e(str));
            return map;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: d */
    public static HashMap m29442d(String str) {
        if (!AbstractC8194m.m30885f(str) && str.contains("&amp;")) {
            str = str.replace("&amp;", "&");
        }
        return m29441c(str);
    }

    /* renamed from: e */
    public static HashMap m29443e(String str) {
        if (str.contains(WVUtils.URL_DATA_CHAR)) {
            String[] strArrSplit = str.substring(str.indexOf(WVUtils.URL_DATA_CHAR) + 1, str.length()).split("&");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            HashMap map = new HashMap(strArrSplit.length);
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=", 2);
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return map;
        }
        String[] strArrSplit3 = str.split("&");
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        HashMap map2 = new HashMap(strArrSplit3.length);
        for (String str3 : strArrSplit3) {
            String[] strArrSplit4 = str3.split("=");
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                map2.put(strArrSplit4[0], strArrSplit4[1]);
            }
        }
        return map2;
    }

    /* renamed from: f */
    public static Bundle m29444f(String str) throws UnsupportedEncodingException {
        if (!str.contains(WVUtils.URL_DATA_CHAR)) {
            String[] strArrSplit = str.split("&");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            Bundle bundle = new Bundle(strArrSplit.length);
            for (String str2 : strArrSplit) {
                String[] strArrSplit2 = str2.split("=", 2);
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    bundle.putString(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return bundle;
        }
        String[] strArrSplit3 = str.substring(str.indexOf(WVUtils.URL_DATA_CHAR) + 1, str.length()).split("&");
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        Bundle bundle2 = new Bundle(strArrSplit3.length);
        for (String str3 : strArrSplit3) {
            String[] strArrSplit4 = str3.split("=", 2);
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                String strDecode = strArrSplit4[0];
                String strDecode2 = strArrSplit4[1];
                try {
                    strDecode = URLDecoder.decode(strDecode, Constants.ENCODING);
                    strDecode2 = URLDecoder.decode(strDecode2, Constants.ENCODING);
                } catch (UnsupportedEncodingException unused) {
                }
                bundle2.putString(strDecode, strDecode2);
            }
        }
        return bundle2;
    }

    /* renamed from: g */
    public static void m29445g(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + str));
        intent.addFlags(268435456);
        intent.addFlags(UCCore.VERIFY_POLICY_QUICK);
        intent.addFlags(8388608);
        activity.startActivity(intent);
    }
}
