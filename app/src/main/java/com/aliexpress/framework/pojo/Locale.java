package com.aliexpress.framework.pojo;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Locale {
    private static final String DEFAULT_Locale = "en_US";
    private static Map<String, String> localeMap = new HashMap(19);
    private static Map<String, String> standardLocaleMap = new HashMap(18);

    static {
        localeMap.put("en", "en_US");
        localeMap.put("ru", MailingAddress.TARGET_LANG_RU);
        localeMap.put("pt", "pt_BR");
        localeMap.put("fr", "fr_FR");
        localeMap.put("es", "es_ES");
        localeMap.put("id", "in_ID");
        localeMap.put("it", "it_IT");
        localeMap.put("ar", "ar_MA");
        localeMap.put("de", "de_DE");
        localeMap.put("nl", "nl_NL");
        localeMap.put("ja", "ja_JP");
        localeMap.put("ko", "ko_KR");
        localeMap.put("th", "th_TH");
        localeMap.put("vi", "vi_VN");
        localeMap.put("iw", "iw_IL");
        localeMap.put("tr", "tr_TR");
        localeMap.put("pl", "pl_PL");
        localeMap.put("he", "iw_IL");
        localeMap.put("uk", "uk_UA");
        standardLocaleMap.put("en", "en_US");
        standardLocaleMap.put("ru", MailingAddress.TARGET_LANG_RU);
        standardLocaleMap.put("pt", "pt_PT");
        standardLocaleMap.put("es", "es_ES");
        standardLocaleMap.put("id", "in_ID");
        standardLocaleMap.put("tr", "tr_TR");
        standardLocaleMap.put("fr", "fr_FR");
        standardLocaleMap.put("de", "de_DE");
        standardLocaleMap.put("it", "it_IT");
        standardLocaleMap.put("th", "th_TH");
        standardLocaleMap.put("he", "he_IL");
        standardLocaleMap.put("ja", "ja_JP");
        standardLocaleMap.put("ko", "ko_KR");
        standardLocaleMap.put("pl", "pl_PL");
        standardLocaleMap.put("nl", "nl_NL");
        standardLocaleMap.put("ar", "ar_SA");
        standardLocaleMap.put("vi", "vi_VN");
        standardLocaleMap.put("uk", "uk_UA");
    }

    @NonNull
    public static String getLocale(String str) {
        return (str != null && localeMap.containsKey(str)) ? localeMap.get(str) : "en_US";
    }

    @NonNull
    public static String getStandardLocale(String str) {
        return (str != null && standardLocaleMap.containsKey(str)) ? standardLocaleMap.get(str) : "en_US";
    }
}
