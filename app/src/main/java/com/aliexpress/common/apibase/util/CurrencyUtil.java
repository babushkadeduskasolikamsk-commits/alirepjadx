package com.aliexpress.common.apibase.util;

import android.net.Uri;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import p682vp.C22568b;

/* loaded from: classes4.dex */
public class CurrencyUtil {
    public static String getHtmlUrlForCurrency(String str) {
        String strSubstring;
        String host;
        StringBuffer stringBuffer = new StringBuffer();
        if (!AbstractC8194m.m30885f(str)) {
            Uri uri = Uri.parse(str);
            if (uri != null && (host = uri.getHost()) != null && ("gw.api.alibaba.com".equals(host) || "intl.alipay.com".equals(host) || "iopen.alipay.com".equals(host) || "ilogin.alipay.com".equals(host))) {
                return str;
            }
            int iIndexOf = str.indexOf("#");
            if (iIndexOf > 0) {
                strSubstring = str.substring(iIndexOf);
                str = str.substring(0, iIndexOf);
            } else {
                strSubstring = "";
            }
            stringBuffer.append(str);
            if (stringBuffer.indexOf("_currency=") == -1 || stringBuffer.indexOf("_lang=") == -1 || stringBuffer.indexOf("fromApp") == -1) {
                if (str.indexOf(WVUtils.URL_DATA_CHAR) == -1) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                } else if (!stringBuffer.toString().endsWith("&")) {
                    stringBuffer.append("&");
                }
                if (stringBuffer.indexOf("_currency=") == -1) {
                    stringBuffer.append("_currency=");
                    stringBuffer.append(C22568b.f67111a.mo71947b());
                }
                if (stringBuffer.indexOf("_lang=") == -1) {
                    if (!stringBuffer.toString().endsWith("&")) {
                        stringBuffer.append("&");
                    }
                    stringBuffer.append("_lang=");
                    stringBuffer.append(C4886a.m20334a());
                }
                if (stringBuffer.indexOf("fromApp=true") == -1) {
                    if (!stringBuffer.toString().endsWith("&")) {
                        stringBuffer.append("&");
                    }
                    stringBuffer.append("fromApp=true");
                }
            }
            stringBuffer.append(strSubstring);
        }
        AbstractC8190i.m30867e("HtmlUrl", stringBuffer.toString(), new Object[0]);
        return stringBuffer.toString();
    }
}
