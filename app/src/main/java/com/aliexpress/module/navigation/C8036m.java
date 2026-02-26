package com.aliexpress.module.navigation;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.module.navigation.service.pojo.DispatcherResult;
import com.aliexpress.module.navigation.service.pojo.UrlOrangeConvertRule;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mr.AbstractC19203a;
import nr.C19505a;
import nr.InterfaceC19507c;
import p426n7.AbstractC19397a;

/* renamed from: com.aliexpress.module.navigation.m */
/* loaded from: classes.dex */
public class C8036m {

    /* renamed from: a */
    public static String f24774a = "UrlConverter";

    /* renamed from: b */
    public static C8036m f24775b;

    /* renamed from: c */
    public static DispatcherResult f24776c;

    /* renamed from: com.aliexpress.module.navigation.m$a */
    public class a implements InterfaceC19507c {
        public a() {
        }

        @Override // nr.InterfaceC19507c
        public void onConfigUpdate(String str) {
            C8036m.this.m30222h(str);
        }
    }

    /* renamed from: g */
    public static C8036m m30215g() {
        if (f24775b == null) {
            synchronized (C8036m.class) {
                try {
                    if (f24775b == null) {
                        f24775b = new C8036m();
                    }
                } finally {
                }
            }
        }
        return f24775b;
    }

    /* renamed from: a */
    public void m30216a(DispatcherResult dispatcherResult) {
        if (dispatcherResult != null) {
            try {
                m30217b(dispatcherResult);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public void m30217b(DispatcherResult dispatcherResult) {
        if (m30221f() == null || m30221f().dispatcherRules == null || dispatcherResult == null || dispatcherResult.dispatcherRules == null) {
            return;
        }
        m30221f().dispatcherRules.addAll(dispatcherResult.dispatcherRules);
    }

    /* renamed from: c */
    public String m30218c(String str) {
        return m30219d(str, null);
    }

    /* renamed from: d */
    public String m30219d(String str, String str2) throws NumberFormatException, UnsupportedEncodingException {
        String strM30223i;
        HashMap mapM29441c;
        String str3;
        String str4 = str;
        String str5 = str2;
        try {
            DispatcherResult dispatcherResultM30221f = m30221f();
            if (dispatcherResultM30221f != null) {
                int i11 = 0;
                while (i11 < dispatcherResultM30221f.dispatcherRules.size()) {
                    DispatcherResult.DispatcherRule dispatcherRule = dispatcherResultM30221f.dispatcherRules.get(i11);
                    if (dispatcherRule.matchType.equals("equal")) {
                        if (str4.equals(dispatcherRule.url)) {
                            return dispatcherRule.alias;
                        }
                    } else if (dispatcherRule.matchType.equals("regexp") && (str5 == null || (str3 = dispatcherRule.url) == null || str3.startsWith(str5))) {
                        try {
                            Matcher matcher = Pattern.compile(dispatcherRule.url).matcher(str4);
                            if (matcher.find()) {
                                StringBuilder sb2 = new StringBuilder(dispatcherRule.alias);
                                if (dispatcherRule.alias.contains(WVUtils.URL_DATA_CHAR)) {
                                    sb2.append("&");
                                } else {
                                    sb2.append('?');
                                }
                                HashMap<String, String> map = dispatcherRule.regexpParamRule;
                                if (map != null && !map.keySet().isEmpty()) {
                                    for (String str6 : dispatcherRule.regexpParamRule.keySet()) {
                                        int i12 = Integer.parseInt(str6);
                                        String strGroup = matcher.group(i12);
                                        if (i12 == 0) {
                                            try {
                                                strGroup = URLEncoder.encode(strGroup, OConstant.UTF_8);
                                            } catch (Exception e11) {
                                                AbstractC8190i.m30866d(f24774a, e11, new Object[0]);
                                            }
                                        }
                                        sb2.append(dispatcherRule.regexpParamRule.get(str6));
                                        sb2.append("=");
                                        sb2.append(strGroup);
                                        sb2.append("&");
                                    }
                                }
                                if (dispatcherRule.urlParamRule != null && (mapM29441c = AbstractC7863e.m29441c(str)) != null && !mapM29441c.keySet().isEmpty()) {
                                    if (sb2.toString().contains(WVUtils.URL_DATA_CHAR)) {
                                        sb2.append("&");
                                    } else {
                                        sb2.append(WVUtils.URL_DATA_CHAR);
                                    }
                                    for (String str7 : mapM29441c.keySet()) {
                                        if (!TextUtils.isEmpty((CharSequence) mapM29441c.get(str7))) {
                                            sb2.append(dispatcherRule.urlParamRule.get(str7));
                                            sb2.append("=");
                                            sb2.append((String) mapM29441c.get(str7));
                                            sb2.append("&");
                                        }
                                    }
                                }
                                HashMap mapM29441c2 = AbstractC7863e.m29441c(str);
                                if (mapM29441c2 != null && !mapM29441c2.keySet().isEmpty()) {
                                    for (String str8 : mapM29441c2.keySet()) {
                                        if (!TextUtils.isEmpty((CharSequence) mapM29441c2.get(str8))) {
                                            sb2.append(str8);
                                            sb2.append("=");
                                            sb2.append((String) mapM29441c2.get(str8));
                                            sb2.append("&");
                                        }
                                    }
                                }
                                HashMap<String, String> map2 = dispatcherRule.fixedParamRule;
                                if (map2 != null && !map2.keySet().isEmpty()) {
                                    for (String str9 : dispatcherRule.fixedParamRule.keySet()) {
                                        sb2.append(str9);
                                        sb2.append("=");
                                        sb2.append(dispatcherRule.fixedParamRule.get(str9));
                                        sb2.append("&");
                                    }
                                }
                                return sb2.toString();
                            }
                            continue;
                        } catch (Exception e12) {
                            AbstractC8190i.m30866d("", e12, new Object[0]);
                        }
                    }
                    i11++;
                    str4 = str;
                    str5 = str2;
                }
            }
            strM30223i = m30223i(str);
        } catch (Exception e13) {
            AbstractC8190i.m30866d(f24774a, e13, new Object[0]);
        }
        return !TextUtils.isEmpty(strM30223i) ? strM30223i : "";
    }

    /* renamed from: e */
    public void m30220e() {
        m30222h(C19505a.m62525c("url_converter_rule", new a()));
    }

    /* renamed from: f */
    public synchronized DispatcherResult m30221f() {
        DispatcherResult dispatcherResult = f24776c;
        if (dispatcherResult != null) {
            return dispatcherResult;
        }
        try {
            f24776c = (DispatcherResult) AbstractC19397a.m62158b(AbstractC8182a.m30831j(AbstractC8160a.m30717b(), AbstractC8034k.f24768a), DispatcherResult.class);
        } catch (Exception e11) {
            AbstractC19203a.m61508a("DISPATCHER_MODULE", "url_convert_rule", e11);
            AbstractC8190i.m30866d(f24774a, e11, new Object[0]);
        }
        return f24776c;
    }

    /* renamed from: h */
    public void m30222h(String str) {
        UrlOrangeConvertRule urlOrangeConvertRule;
        if (str != null) {
            try {
                urlOrangeConvertRule = (UrlOrangeConvertRule) AbstractC19397a.m62158b(str, UrlOrangeConvertRule.class);
            } catch (Exception e11) {
                AbstractC8190i.m30865c(f24774a, e11.toString(), new Object[0]);
                urlOrangeConvertRule = null;
            }
            if (urlOrangeConvertRule != null) {
                m30224j(urlOrangeConvertRule.remove_convert_url);
                m30216a(urlOrangeConvertRule.add_convert_url);
            }
        }
    }

    /* renamed from: i */
    public String m30223i(String str) {
        HashMap mapM29441c;
        if (!str.toLowerCase().startsWith(OConstant.HTTP) || !str.contains(WVUtils.URL_DATA_CHAR) || !str.contains("ssoLogin") || (mapM29441c = AbstractC7863e.m29441c(str)) == null || mapM29441c.keySet().isEmpty()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer("aecmd://native/goto/url");
        stringBuffer.append(WVUtils.URL_DATA_CHAR);
        String strReplace = str.replace("ssoLogin", "yyy");
        try {
            stringBuffer.append("url=");
            stringBuffer.append(URLEncoder.encode(strReplace, OConstant.UTF_8));
            stringBuffer.append("&");
        } catch (UnsupportedEncodingException e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        for (String str2 : mapM29441c.keySet()) {
            if (!TextUtils.isEmpty((CharSequence) mapM29441c.get(str2))) {
                stringBuffer.append(str2);
                stringBuffer.append("=");
                stringBuffer.append((String) mapM29441c.get(str2));
                stringBuffer.append("&");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public void m30224j(ArrayList arrayList) {
        if (arrayList != null) {
            try {
                m30225k(arrayList);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: k */
    public void m30225k(List list) {
        DispatcherResult dispatcherResultM30221f = m30221f();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < dispatcherResultM30221f.dispatcherRules.size(); i11++) {
            DispatcherResult.DispatcherRule dispatcherRule = dispatcherResultM30221f.dispatcherRules.get(i11);
            if (!list.contains(dispatcherRule.url)) {
                arrayList.add(dispatcherRule);
            }
        }
        dispatcherResultM30221f.dispatcherRules = arrayList;
    }
}
