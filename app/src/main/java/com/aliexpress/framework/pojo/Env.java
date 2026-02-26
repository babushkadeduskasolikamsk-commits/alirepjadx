package com.aliexpress.framework.pojo;

import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.framework.manager.shipTo.C7940a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import p607sp.AbstractC21585b;
import p682vp.C22568b;

/* loaded from: classes.dex */
public class Env implements Serializable {
    private static final String G11N_COUNTRY = "g11n:country";
    private static final String G11N_CURRENCY = "g11n:currency";
    private static final String G11N_LOCALE = "g11n:locale";
    private static final String UA_BROWSER = "ua:browser";
    private static final String UA_DEVICE = "ua:device";
    private static final String UA_PLATFORM = "ua:platform";
    private Map<String, String> valMap = new HashMap();
    private String zone;

    public static String findLocale() {
        String strM20334a = C4886a.m20334a();
        if (strM20334a != null && strM20334a.contains("_")) {
            strM20334a = strM20334a.split("_")[0];
        }
        return Locale.getLocale(strM20334a);
    }

    public static String findLocaleWrapped() {
        return C4886a.m20334a();
    }

    public static String findStandardLocale() {
        String strM20334a = C4886a.m20334a();
        if (strM20334a != null && strM20334a.contains("_")) {
            strM20334a = strM20334a.split("_")[0];
        }
        return Locale.getStandardLocale(strM20334a);
    }

    public static Env getEnv() {
        Env env = new Env();
        env.putEnvParams(G11N_LOCALE, findLocaleWrapped());
        env.putEnvParams(G11N_CURRENCY, C22568b.f67111a.mo71947b());
        env.putEnvParams(G11N_COUNTRY, C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        env.putEnvParams(UA_BROWSER, "aliapp");
        if (AbstractC21585b.c.m69241e()) {
            env.putEnvParams(UA_DEVICE, "pad");
        } else {
            env.putEnvParams(UA_DEVICE, "phone");
        }
        env.putEnvParams(UA_PLATFORM, ConstantDeviceInfo.APP_PLATFORM);
        return env;
    }

    public static String getEnvStr(boolean z11) {
        Env env = new Env();
        env.putEnvParams(G11N_LOCALE, findLocaleWrapped());
        env.putEnvParams(G11N_CURRENCY, C22568b.f67111a.mo71947b());
        env.putEnvParams(G11N_COUNTRY, C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        env.putEnvParams(UA_BROWSER, "aliapp");
        if (z11 && AbstractC21585b.c.m69241e()) {
            env.putEnvParams(UA_DEVICE, "pad");
        } else {
            env.putEnvParams(UA_DEVICE, "phone");
        }
        env.putEnvParams(UA_PLATFORM, ConstantDeviceInfo.APP_PLATFORM);
        return JSON.toJSONString(env);
    }

    public Map<String, String> getValMap() {
        return this.valMap;
    }

    public String getZone() {
        return this.zone;
    }

    public void putEnvParams(String str, String str2) {
        Map<String, String> map = this.valMap;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public void setValMap(Map<String, String> map) {
        this.valMap = map;
    }

    public void setZone(String str) {
        this.zone = str;
    }
}
