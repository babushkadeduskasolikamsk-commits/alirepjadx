package mtopsdk.mtop.intf;

import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import nb0.C19418a;
import p241g6.InterfaceC14758b;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.mtop.intf.c */
/* loaded from: classes3.dex */
public abstract class AbstractC19226c {

    /* renamed from: a */
    public static final Map f56160a = new HashMap();

    /* renamed from: a */
    public static C19418a m61644a(String str) {
        C19418a c19418a;
        if (!AbstractC23171c.m73458e(str)) {
            str = "INNER";
        }
        Map map = Mtop.f56127k;
        Mtop mtop = (Mtop) map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = (Mtop) map.get(str);
                    if (mtop == null) {
                        Map map2 = f56160a;
                        C19418a c19418a2 = (C19418a) map2.get(str);
                        if (c19418a2 == null) {
                            synchronized (AbstractC19226c.class) {
                                c19418a = (C19418a) map2.get(str);
                                if (c19418a == null) {
                                    c19418a = new C19418a(str);
                                    map2.put(str, c19418a);
                                }
                            }
                            c19418a2 = c19418a;
                        }
                        return c19418a2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                } finally {
                }
            }
        }
        return mtop.m61607h();
    }

    /* renamed from: b */
    public static void m61645b(String str, int i11, int i12) {
        C19418a c19418aM61644a = m61644a(str);
        c19418aM61644a.f56981f = i11;
        c19418aM61644a.f56982g = i12;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.MtopSetting", c19418aM61644a.f56976a + " [setAppKeyIndex] onlineAppKeyIndex=" + i11 + ",dailyAppkeyIndex=" + i12);
        }
    }

    /* renamed from: c */
    public static void m61646c(String str, String str2) {
        C19418a c19418aM61644a = m61644a(str);
        c19418aM61644a.f56989n = str2;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.MtopSetting", c19418aM61644a.f56976a + " [setAppVersion] appVersion=" + str2);
        }
    }

    /* renamed from: d */
    public static void m61647d(String str, InterfaceC14758b interfaceC14758b) {
        if (interfaceC14758b != null) {
            C19418a c19418aM61644a = m61644a(str);
            c19418aM61644a.f56997v = interfaceC14758b;
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.MtopSetting", c19418aM61644a.f56976a + " [setCacheImpl] set CacheImpl succeed.cacheImpl=" + interfaceC14758b);
            }
        }
    }

    /* renamed from: e */
    public static void m61648e(String str, String str2, boolean z11) {
        C19418a c19418aM61644a;
        if (str2 != null) {
            c19418aM61644a = m61644a(str);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.MtopSetting", c19418aM61644a.f56976a + "[setEnableProperty] set enableProperty succeed.property=" + str2 + ",enable=" + z11);
            }
            str2.getClass();
            switch (str2) {
                case "ENABLE_NOTIFY_SESSION_RET":
                    c19418aM61644a.f56964A = z11;
                    break;
                case "ENABLE_HEADER_URL_ENCODE":
                    c19418aM61644a.f56966C = z11;
                    break;
                case "ENABLE_NEW_DEVICE_ID":
                    c19418aM61644a.f56965B = z11;
                    break;
            }
        }
    }

    /* renamed from: f */
    public static void m61649f(String str, String str2, String str3, String str4) {
        C19418a c19418aM61644a = m61644a(str);
        if (AbstractC23171c.m73458e(str2)) {
            c19418aM61644a.f56975L.m62236b(EnvModeEnum.ONLINE, str2);
        }
        if (AbstractC23171c.m73458e(str3)) {
            c19418aM61644a.f56975L.m62236b(EnvModeEnum.PREPARE, str3);
        }
        if (AbstractC23171c.m73458e(str4)) {
            c19418aM61644a.f56975L.m62236b(EnvModeEnum.TEST, str4);
        }
    }
}
