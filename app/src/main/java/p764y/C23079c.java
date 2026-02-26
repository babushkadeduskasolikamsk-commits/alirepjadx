package p764y;

import android.taobao.windvane.config.WVConfigUpdateCallback;
import p235g0.AbstractC14671l;
import p502q.C20327n;
import p502q.InterfaceC20316c;
import p538r.C20572i;
import p631u.C21966b;
import p692w.C22605d;
import p692w.C22606e;

/* renamed from: y.c */
/* loaded from: classes3.dex */
public class C23079c {

    /* renamed from: a */
    public static String f68450a = "ConfigDataUtils";

    /* renamed from: b */
    public static String f68451b = "||";

    /* renamed from: c */
    public static String f68452c = "|";

    /* renamed from: y.c$a */
    public class a {
        public String json;
        public String systemtime = "0";

        /* renamed from: tk */
        public String f68454tk;

        public a() {
        }
    }

    public static a parseConfig(String str, boolean z11, boolean z12) {
        if (str == null) {
            return null;
        }
        a aVar = new C23079c().new a();
        int iLastIndexOf = str.lastIndexOf(f68451b);
        if (iLastIndexOf <= 0) {
            if (z11) {
                return null;
            }
            aVar.json = str;
            return aVar;
        }
        aVar.json = str.substring(0, iLastIndexOf);
        String strSubstring = str.substring(iLastIndexOf + 2);
        int iIndexOf = strSubstring.indexOf(f68452c);
        if (iIndexOf <= 0) {
            if (z11) {
                return null;
            }
            aVar.systemtime = strSubstring;
            return aVar;
        }
        aVar.systemtime = strSubstring.substring(0, iIndexOf);
        String strSubstring2 = strSubstring.substring(iIndexOf + 1);
        aVar.f68454tk = strSubstring2;
        if (!z11 || C23083g.validConfigFile(aVar.json, strSubstring2)) {
            return aVar;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51739u(f68450a, "parseConfig:SecurityUtils validConfigFile fail ");
        }
        if (!z12) {
            C21966b.error(C22605d.ERR_CHECK_CONFIG_APPS, "");
        }
        return null;
    }

    public static C22606e parseGlobalConfig(String str) {
        try {
            C22606e string2GlobalConfig = C23084h.parseString2GlobalConfig(str);
            string2GlobalConfig.setZcacheResConfig(C23084h.parseZcacheConfig(C20572i.getInstance().readZcacheConfig(false)));
            return string2GlobalConfig;
        } catch (Throwable th2) {
            InterfaceC20316c configMonitor = C20327n.getConfigMonitor();
            if (configMonitor != null) {
                configMonitor.didOccurUpdateConfigError("package", WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR.ordinal(), th2.getMessage());
            }
            AbstractC14671l.m51722d(f68450a, "parseGlobalConfig Exception:" + th2.getMessage());
            return null;
        }
    }
}
