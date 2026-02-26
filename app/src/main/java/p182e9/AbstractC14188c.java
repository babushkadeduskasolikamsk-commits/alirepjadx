package p182e9;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.alibaba.analytics.BinderC4240a;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogConstant;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import java.util.Map;
import p055c9.AbstractC3631b;
import p055c9.C3632c;
import p182e9.AbstractC14187b;
import p212f9.AbstractC14458c;
import p262h9.C15069d;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17454d;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17463m;
import p326j9.AbstractC17467q;
import p326j9.AbstractC17472v;
import p326j9.AbstractC17476z;
import p359k9.C17707a;
import p773y8.AbstractC23154b;
import p773y8.C23156d;
import p808z8.C23364o;

/* renamed from: e9.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14188c {

    /* renamed from: a */
    public static volatile String f41933a;

    /* renamed from: b */
    public static volatile String f41934b;

    /* renamed from: a */
    public static String m50170a(String str, String str2, String str3, String str4, String str5, Map map, String str6, String str7) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put(LogField.PAGE.toString(), str);
        }
        map2.put(LogField.EVENTID.toString(), str2);
        if (!TextUtils.isEmpty(str3)) {
            map2.put(LogField.ARG1.toString(), str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(LogField.ARG2.toString(), str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map2.put(LogField.ARG3.toString(), str5);
        }
        if (!TextUtils.isEmpty(str7)) {
            map2.put(LogField.RECORD_TIMESTAMP.toString(), str7);
        }
        if (!TextUtils.isEmpty(str6)) {
            map2.put(LogField.RESERVE3.toString(), str6);
        }
        return m50171b(map2);
    }

    /* renamed from: b */
    public static String m50171b(Map map) {
        String strM15787b;
        String strM15786a;
        if (map != null && map.size() > 0) {
            Context contextM73373k = C23156d.m73331o().m73373k();
            if (contextM73373k == null && BinderC4240a.m17805B2() != null) {
                contextM73373k = BinderC4240a.m17805B2().getApplicationContext();
            }
            if (contextM73373k == null) {
                return null;
            }
            C3632c c3632cM15782c = AbstractC3631b.m15782c(contextM73373k);
            if (c3632cM15782c != null) {
                strM15786a = c3632cM15782c.m15786a();
                strM15787b = c3632cM15782c.m15787b();
            } else {
                strM15787b = null;
                strM15786a = null;
            }
            if (strM15786a != null && strM15787b != null) {
                LogField logField = LogField.IMEI;
                if (map.get(logField.toString()) == null) {
                    LogField logField2 = LogField.IMSI;
                    if (map.get(logField2.toString()) == null) {
                        map.put(logField.toString(), strM15786a);
                        map.put(logField2.toString(), strM15787b);
                    }
                }
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73333B())) {
                map.put(LogField.USERNICK.toString(), C23156d.m73331o().m73333B());
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73384q())) {
                map.put(LogField.LL_USERNICK.toString(), C23156d.m73331o().m73384q());
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73332A())) {
                map.put(LogField.USERID.toString(), C23156d.m73331o().m73332A());
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73386r())) {
                map.put(LogField.LL_USERID.toString(), C23156d.m73331o().m73386r());
            }
            LogField logField3 = LogField.SDKVERSION;
            if (!map.containsKey(logField3.toString())) {
                map.put(logField3.toString(), C17707a.m57663b().m57664a());
            }
            LogField logField4 = LogField.APPKEY;
            if (!map.containsKey(logField4.toString())) {
                map.put(logField4.toString(), C23156d.m73331o().m73367h());
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73369i())) {
                map.put(LogField.CHANNEL.toString(), C23156d.m73331o().m73369i());
            }
            if (!AbstractC17472v.m57098f(C23156d.m73331o().m73365g())) {
                map.put(LogField.APPVERSION.toString(), C23156d.m73331o().m73365g());
            }
            LogField logField5 = LogField.RECORD_TIMESTAMP;
            if (map.containsKey(logField5.toString())) {
                String str = (String) map.get(logField5.toString());
                map.put(logField5.toString(), "" + C14193h.m50201j().m50204i(str));
            } else {
                map.put(logField5.toString(), "" + C14193h.m50201j().m50203h());
            }
            LogField logField6 = LogField.START_SESSION_TIMESTAMP;
            if (!map.containsKey(logField6.toString())) {
                map.put(logField6.toString(), "" + C14192g.m50190a().m50191b());
            }
            LogField logField7 = LogField.SDKTYPE;
            if (!map.containsKey(logField7.toString())) {
                map.put(logField7.toString(), AbstractC23154b.m73324a());
            }
            map.put(LogField.RESERVE5.toString(), AbstractC14191f.m50188b(contextM73373k));
            Map mapM57112b = AbstractC17476z.m57112b(contextM73373k);
            if (mapM57112b != null) {
                m50180k(map, mapM57112b);
                if (map.containsKey(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString())) {
                    map.put(LogField.OS.toString(), "y");
                }
                String str2 = (String) map.get(LogField.RESERVES.toString());
                StringBuilder sb2 = !AbstractC17472v.m57098f(str2) ? new StringBuilder(str2) : new StringBuilder(100);
                if (!AbstractC17454d.m57028a()) {
                    if (AbstractC17472v.m57098f(f41934b)) {
                        try {
                            if (contextM73373k.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0) {
                                f41934b = AbstractC14458c.m50909i(contextM73373k);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (f41934b != null) {
                        if (sb2.length() > 0) {
                            sb2.append(",_mac=");
                            sb2.append(f41934b);
                        } else {
                            sb2.append("_mac=");
                            sb2.append(f41934b);
                        }
                        map.remove("_mac");
                    }
                    if (f41933a == null) {
                        String strM50176g = m50176g(contextM73373k);
                        if (strM50176g == null) {
                            f41933a = "";
                        } else {
                            f41933a = strM50176g;
                        }
                    }
                    if (!AbstractC17472v.m57098f(f41933a)) {
                        if (sb2.length() > 0) {
                            sb2.append(",_bssid=");
                            sb2.append(f41933a);
                        } else {
                            sb2.append("_bssid=");
                            sb2.append(f41933a);
                        }
                    }
                    String strM57078c = AbstractC17467q.m57078c(contextM73373k);
                    if (!TextUtils.isEmpty(strM57078c)) {
                        if (sb2.length() > 0) {
                            sb2.append(",_ie=");
                            sb2.append(strM57078c);
                        } else {
                            sb2.append("_ie=");
                            sb2.append(strM57078c);
                        }
                    }
                    String strM57080e = AbstractC17467q.m57080e(contextM73373k);
                    if (!TextUtils.isEmpty(strM57080e)) {
                        if (sb2.length() > 0) {
                            sb2.append(",_is=");
                            sb2.append(strM57080e);
                        } else {
                            sb2.append("_is=");
                            sb2.append(strM57080e);
                        }
                    }
                }
                if (AbstractC14458c.m50914n(contextM73373k)) {
                    if (sb2.length() > 0) {
                        sb2.append(",_spt5g=1");
                    } else {
                        sb2.append("_spt5g=1");
                    }
                } else if (sb2.length() > 0) {
                    sb2.append(",_spt5g=0");
                } else {
                    sb2.append("_spt5g=0");
                }
                AbstractC14187b.b bVarM50163a = AbstractC14187b.m50163a();
                if (bVarM50163a != null) {
                    if (!bVarM50163a.m50166b()) {
                        if (sb2.length() > 0) {
                            sb2.append(",_glat=0");
                        } else {
                            sb2.append("_glat=0");
                        }
                        String strM50165a = bVarM50163a.m50165a();
                        if (!TextUtils.isEmpty(strM50165a)) {
                            if (sb2.length() > 0) {
                                sb2.append(",gps_adid=");
                                sb2.append(strM50165a);
                            } else {
                                sb2.append("gps_adid=");
                                sb2.append(strM50165a);
                            }
                        }
                    } else if (sb2.length() > 0) {
                        sb2.append(",_glat=1");
                    } else {
                        sb2.append("_glat=1");
                    }
                }
                UTMCLogFields uTMCLogFields = UTMCLogFields.DEVICE_ID;
                String str3 = (String) map.get(uTMCLogFields.toString());
                if (str3 != null) {
                    if (sb2.length() > 0) {
                        sb2.append(",_did=");
                        sb2.append(str3);
                    } else {
                        sb2.append("_did=");
                        sb2.append(str3);
                    }
                    map.remove(uTMCLogFields.toString());
                }
                String strM50183a = AbstractC14189d.m50183a(contextM73373k);
                if (strM50183a != null) {
                    LogField logField8 = LogField.UTDID;
                    if (map.containsKey(logField8.toString()) && strM50183a.equals(map.get(logField8.toString()))) {
                        strM50183a = "utdid";
                    }
                    if (sb2.length() > 0) {
                        sb2.append(",_umid=");
                        sb2.append(strM50183a);
                    } else {
                        sb2.append("_umid=");
                        sb2.append(strM50183a);
                    }
                }
                if (C23156d.m73331o().m73338G()) {
                    String strM73391u = C23156d.m73331o().m73391u();
                    if (!TextUtils.isEmpty(strM73391u)) {
                        if (sb2.length() > 0) {
                            sb2.append(",_buildid=");
                            sb2.append(strM73391u);
                        } else {
                            sb2.append("_buildid=");
                            sb2.append(strM73391u);
                        }
                    }
                }
                if (sb2.length() > 0) {
                    sb2.append(",_timeAdjust=");
                    sb2.append(C14193h.m50201j().m50202g() ? "1" : "0");
                } else {
                    sb2.append("_timeAdjust=");
                    sb2.append(C14193h.m50201j().m50202g() ? "1" : "0");
                }
                String str4 = (String) map.get(LogField.APPKEY.toString());
                String strM73367h = C23156d.m73331o().m73367h();
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(strM73367h) && !strM73367h.equalsIgnoreCase(str4)) {
                    if (sb2.length() > 0) {
                        sb2.append(",_mak=");
                        sb2.append(strM73367h);
                    } else {
                        sb2.append("_mak=");
                        sb2.append(strM73367h);
                    }
                }
                String str5 = AbstractC17476z.m57115e(C23156d.m73331o().m73373k()) ? "1" : "0";
                if (sb2.length() > 0) {
                    sb2.append(",_pad=");
                    sb2.append(str5);
                } else {
                    sb2.append("_pad=");
                    sb2.append(str5);
                }
                String strM56991c = AbstractC17449a.m56991c(contextM73373k);
                if (!TextUtils.isEmpty(strM56991c)) {
                    if (sb2.length() > 0) {
                        sb2.append(",_channel2=");
                        sb2.append(strM56991c);
                    } else {
                        sb2.append("_channel2=");
                        sb2.append(strM56991c);
                    }
                }
                String strM73390t = C23156d.m73331o().m73390t();
                if (!AbstractC17472v.m57098f(strM73390t)) {
                    if (sb2.length() > 0) {
                        sb2.append(",_openid=");
                        sb2.append(strM73390t);
                    } else {
                        sb2.append("_openid=");
                        sb2.append(strM73390t);
                    }
                }
                String str6 = (String) map.get(LogConstant.UTPVID_T);
                if (!TextUtils.isEmpty(str6)) {
                    if (sb2.length() > 0) {
                        sb2.append(",_t=");
                        sb2.append(str6);
                    } else {
                        sb2.append("_t=");
                        sb2.append(str6);
                    }
                    map.remove(LogConstant.UTPVID_T);
                }
                Map mapM73394x = C23156d.m73331o().m73394x();
                if (mapM73394x != null && mapM73394x.size() > 0) {
                    String strM57094b = AbstractC17472v.m57094b(mapM73394x);
                    if (!AbstractC17472v.m57098f(strM57094b)) {
                        if (sb2.length() > 0) {
                            sb2.append(",");
                            sb2.append(strM57094b);
                        } else {
                            sb2.append(strM57094b);
                        }
                    }
                }
                map.put(LogField.RESERVES.toString(), sb2.toString());
                return m50172c(map);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m50172c(Map map) {
        boolean z11;
        String string;
        LogField logField;
        Map mapM50162c = AbstractC14186a.m50162c(map);
        boolean z12 = true;
        boolean z13 = m50182m(mapM50162c, LogField.ARG3.toString()) || (m50182m(mapM50162c, LogField.ARG2.toString()) || m50182m(mapM50162c, LogField.ARG1.toString()));
        StringBuffer stringBuffer = new StringBuffer();
        LogField[] logFieldArrValues = LogField.values();
        int length = logFieldArrValues.length;
        int i11 = 0;
        while (true) {
            String strM57095c = null;
            if (i11 >= length || (logField = logFieldArrValues[i11]) == LogField.ARGS) {
                break;
            }
            if (mapM50162c.containsKey(logField.toString())) {
                strM57095c = AbstractC17472v.m57095c(mapM50162c.get(logField.toString()));
                mapM50162c.remove(logField.toString());
            }
            stringBuffer.append(m50173d(strM57095c));
            stringBuffer.append("||");
            i11++;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        LogField logField2 = LogField.ARGS;
        if (mapM50162c.containsKey(logField2.toString())) {
            stringBuffer2.append(m50173d(AbstractC17472v.m57095c(mapM50162c.get(logField2.toString()))));
            mapM50162c.remove(logField2.toString());
            z11 = false;
        } else {
            z11 = true;
        }
        for (String str : mapM50162c.keySet()) {
            String strM57095c2 = mapM50162c.containsKey(str) ? AbstractC17472v.m57095c(mapM50162c.get(str)) : null;
            if (z11) {
                if ("StackTrace".equals(str)) {
                    stringBuffer2.append("StackTrace=====>");
                    stringBuffer2.append(strM57095c2);
                } else {
                    stringBuffer2.append(m50173d(str));
                    stringBuffer2.append("=");
                    stringBuffer2.append(strM57095c2);
                }
                z11 = false;
            } else if ("StackTrace".equals(str)) {
                stringBuffer2.append(",");
                stringBuffer2.append("StackTrace=====>");
                stringBuffer2.append(strM57095c2);
            } else {
                stringBuffer2.append(",");
                stringBuffer2.append(m50173d(str));
                stringBuffer2.append("=");
                stringBuffer2.append(strM57095c2);
            }
        }
        int length2 = stringBuffer2.length();
        if (length2 < 1) {
            string = "-";
        } else if (length2 > 40960) {
            if (!m50179j((String) map.get(LogField.EVENTID.toString()))) {
                AbstractC17461k.m57052i("LogAssemble", "truncLog field", LogField.ARGS.toString(), "length", Integer.valueOf(length2));
                string = stringBuffer2.substring(0, 40960);
            } else if (length2 > 409600) {
                AbstractC17461k.m57052i("LogAssemble", "truncLog field", LogField.ARGS.toString(), "length", Integer.valueOf(length2));
                string = stringBuffer2.substring(0, 409600);
            } else {
                string = stringBuffer2.toString();
                z12 = z13;
            }
            z13 = z12;
        } else {
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        if (z13) {
            m50181l(string2);
        }
        return string2;
    }

    /* renamed from: d */
    public static String m50173d(String str) {
        return AbstractC17472v.m57098f(str) ? "-" : str;
    }

    /* renamed from: e */
    public static void m50174e(String str, Map map, Map map2) {
        if (map.containsKey(str) || map2.get(str) == null) {
            return;
        }
        map.put(str, map2.get(str));
    }

    /* renamed from: f */
    public static Map m50175f(String str) {
        if (AbstractC17472v.m57098f(str)) {
            return null;
        }
        HashMap map = new HashMap();
        String[] strArrM50177h = m50177h(str, 34);
        if (strArrM50177h != null && strArrM50177h.length > 0) {
            int i11 = 0;
            for (LogField logField : LogField.values()) {
                if (i11 < strArrM50177h.length && strArrM50177h[i11] != null) {
                    map.put(logField.toString(), strArrM50177h[i11]);
                }
                i11++;
            }
        }
        return map;
    }

    /* renamed from: g */
    public static String m50176g(Context context) {
        try {
            return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getBSSID();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String[] m50177h(String str, int i11) {
        int i12;
        String[] strArr = new String[i11];
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i12 = i11 - 1;
            if (i13 >= i12) {
                break;
            }
            int iIndexOf = str.indexOf("||", i14);
            if (iIndexOf == -1) {
                strArr[i13] = str.substring(i14);
                break;
            }
            strArr[i13] = str.substring(i14, iIndexOf);
            i14 = iIndexOf + 2;
            i13++;
        }
        strArr[i12] = str.substring(i14);
        return strArr;
    }

    /* renamed from: i */
    public static String m50178i(String str) {
        return (TextUtils.isEmpty(str) || str.length() <= 1024) ? str : str.substring(0, 1024);
    }

    /* renamed from: j */
    public static boolean m50179j(String str) {
        return "65501".equalsIgnoreCase(str) || "65502".equalsIgnoreCase(str) || "65503".equalsIgnoreCase(str);
    }

    /* renamed from: k */
    public static void m50180k(Map map, Map map2) {
        LogField logField = LogField.BRAND;
        map.put(logField.toString(), map2.get(logField.toString()));
        LogField logField2 = LogField.DEVICE_MODEL;
        map.put(logField2.toString(), map2.get(logField2.toString()));
        LogField logField3 = LogField.RESOLUTION;
        map.put(logField3.toString(), map2.get(logField3.toString()));
        LogField logField4 = LogField.OS;
        map.put(logField4.toString(), map2.get(logField4.toString()));
        LogField logField5 = LogField.OSVERSION;
        map.put(logField5.toString(), map2.get(logField5.toString()));
        LogField logField6 = LogField.UTDID;
        map.put(logField6.toString(), map2.get(logField6.toString()));
        m50174e(LogField.IMEI.toString(), map, map2);
        m50174e(LogField.IMSI.toString(), map, map2);
        m50174e(LogField.APPVERSION.toString(), map, map2);
        m50174e(UTMCLogFields.DEVICE_ID.toString(), map, map2);
        m50174e(LogField.LANGUAGE.toString(), map, map2);
        m50174e(LogField.ACCESS.toString(), map, map2);
        m50174e(LogField.ACCESS_SUBTYPE.toString(), map, map2);
        m50174e(LogField.CARRIER.toString(), map, map2);
    }

    /* renamed from: l */
    public static void m50181l(String str) {
        if (!C23364o.m73964e().m73966f(UTMini.EVENTID_AGOO, "TRUNC_LOG")) {
            AbstractC17461k.m57049f("sendTruncLogEvent", "TRUNC_LOG is discarded!");
            return;
        }
        Map mapM50175f = m50175f(str);
        if (mapM50175f == null) {
            return;
        }
        String str2 = (String) mapM50175f.get(LogField.PAGE.toString());
        String str3 = (String) mapM50175f.get(LogField.EVENTID.toString());
        String str4 = (String) mapM50175f.get(LogField.ARG1.toString());
        String str5 = (String) mapM50175f.get(LogField.ARG2.toString());
        String str6 = (String) mapM50175f.get(LogField.ARG3.toString());
        String str7 = (String) mapM50175f.get(LogField.ARGS.toString());
        String str8 = (String) mapM50175f.get(LogField.RESERVE3.toString());
        HashMap map = new HashMap();
        map.put("PN", str2);
        map.put("EID", str3);
        map.put("A1", m50178i(str4));
        map.put("A2", m50178i(str5));
        map.put("A3", m50178i(str6));
        map.put("AS", m50178i(str7));
        map.put("R3", str8);
        C15069d.m52635o().m52636f(new Log("UT_ANALYTICS", "19999", "TRUNC_LOG", "", "", AbstractC17463m.m57069c(map)));
    }

    /* renamed from: m */
    public static boolean m50182m(Map map, String str) {
        String str2 = (String) map.get(str);
        if (TextUtils.isEmpty(str2) || str2.length() <= 40960) {
            return false;
        }
        AbstractC17461k.m57052i("LogAssemble truncLog", "field", str, "length", Integer.valueOf(str2.length()));
        map.put(str, str2.substring(0, 40960));
        return true;
    }
}
