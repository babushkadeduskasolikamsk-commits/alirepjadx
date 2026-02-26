package android.taobao.windvane.config;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Looper;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p173e0.C14105c;
import p202f.AbstractC14325g;
import p202f.AbstractC14326h;
import p202f.C14319a;
import p202f.C14324f;
import p202f.C14328j;
import p202f.InterfaceC14320b;
import p234g.C14658b;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.InterfaceC17370c;
import p502q.C20327n;
import p502q.InterfaceC20316c;
import p538r.C20570g;
import p692w.C22604c;

/* loaded from: classes.dex */
public class WVConfigManager {

    /* renamed from: f */
    public static long f734f = 0;

    /* renamed from: g */
    public static long f735g = 300000;

    /* renamed from: h */
    public static long f736h = 300000;

    /* renamed from: i */
    public static boolean f737i = AbstractC14664e.m51694e();

    /* renamed from: j */
    public static volatile WVConfigManager f738j = null;

    /* renamed from: c */
    public ConcurrentHashMap f741c;

    /* renamed from: a */
    public String f739a = "https://wvcfg.alicdn.com/";

    /* renamed from: b */
    public int f740b = 0;

    /* renamed from: e */
    public boolean f743e = true;

    /* renamed from: d */
    public ConcurrentHashMap f742d = new ConcurrentHashMap();

    public enum WVConfigUpdateFromType {
        WVConfigUpdateFromTypeCustom,
        WVConfigUpdateFromTypeActive,
        WVConfigUpdateFromTypeFinish,
        WVConfigUpdateFromTypePush,
        WVConfigUpdateFromTypeLaunch,
        WVConfigUpdateFromTypeAppActive,
        WVConfigUpdateFromTypeLocaleChange,
        WVConfigUpdateFromZCache3_0
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$a */
    public class C0295a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ long f744a;

        /* renamed from: b */
        public final /* synthetic */ WVConfigUpdateFromType f745b;

        public C0295a(long j11, WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f744a = j11;
            this.f745b = wVConfigUpdateFromType;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            AbstractC14671l.m51719a("WVConfigManager", "update entry failed! : " + str);
            if (C20327n.getConfigMonitor() != null) {
                C20327n.getConfigMonitor().didOccurUpdateConfigError("entry-NoNetwork", WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR.ordinal(), str);
            }
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            int i12;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f744a;
            if (c0306d == null) {
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                C14658b c14658b = new C14658b();
                JSONObject jSONObject = c14658b.m51661a(str).f43529a ? c14658b.f43530b : null;
                if (C20327n.getPackageMonitorInterface() != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Map mapM989c = c0306d.m989c();
                    if (mapM989c != null) {
                        String str2 = (String) mapM989c.get("Age");
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) mapM989c.get("age");
                        }
                        String str3 = (String) mapM989c.get("Date");
                        if (TextUtils.isEmpty(str3)) {
                            str3 = (String) mapM989c.get("date");
                        }
                        long jLongValue = !TextUtils.isEmpty(str2) ? Long.valueOf(str2).longValue() * 1000 : 0L;
                        if (!TextUtils.isEmpty(str3)) {
                            jLongValue += AbstractC14660a.m51670g(str3);
                        }
                        if (jLongValue != 0) {
                            long j11 = jCurrentTimeMillis2 - jLongValue;
                            AbstractC14671l.m51727i("WVConfigManager", "updateDiffTime by config : " + j11);
                            C20327n.getPackageMonitorInterface().uploadDiffTimeTime(j11);
                        }
                    }
                }
                boolean zM50544c = C14328j.m50542a().m50544c();
                WVConfigUpdateFromType wVConfigUpdateFromType = this.f745b;
                if (zM50544c) {
                    wVConfigUpdateFromType = WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange;
                    C20570g.getWvPackageAppConfig().requestFullConfigNextTime();
                }
                if (jSONObject != null && WVConfigManager.this.f741c != null) {
                    Enumeration enumerationKeys = WVConfigManager.this.f741c.keys();
                    while (enumerationKeys.hasMoreElements()) {
                        String str4 = (String) enumerationKeys.nextElement();
                        WVConfigManager.this.m942j(str4, jSONObject.optString(str4, "0"), null, wVConfigUpdateFromType);
                    }
                    if (C20327n.getConfigMonitor() != null) {
                        C20327n.getConfigMonitor().didOccurUpdateConfigSuccess("entry");
                    }
                }
                C13871d.m49175c().m49178d(7001);
                i12 = 1;
            } catch (Exception e11) {
                if (C20327n.getConfigMonitor() != null) {
                    C20327n.getConfigMonitor().didOccurUpdateConfigError("entry", WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR.ordinal(), "update entry error : " + e11.getMessage());
                }
                AbstractC14671l.m51719a("WVConfigManager", "updateImmediately failed!");
                i12 = 0;
            }
            if (C20327n.getConfigMonitor() != null) {
                C20327n.getConfigMonitor().didUpdateConfig("entry", this.f745b.ordinal(), jCurrentTimeMillis, i12, WVConfigManager.this.f741c.size());
            }
        }
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$b */
    public class RunnableC0296b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateFromType f747a;

        public RunnableC0296b(WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f747a = wVConfigUpdateFromType;
        }

        @Override // java.lang.Runnable
        public void run() {
            WVConfigManager.this.m952u(this.f747a);
        }
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$c */
    /* loaded from: classes3.dex */
    public class RunnableC0297c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f749a;

        /* renamed from: b */
        public final /* synthetic */ String f750b;

        /* renamed from: c */
        public final /* synthetic */ String f751c;

        /* renamed from: d */
        public final /* synthetic */ WVConfigUpdateFromType f752d;

        public RunnableC0297c(String str, String str2, String str3, WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f749a = str;
            this.f750b = str2;
            this.f751c = str3;
            this.f752d = wVConfigUpdateFromType;
        }

        @Override // java.lang.Runnable
        public void run() {
            WVConfigManager.this.m942j(this.f749a, this.f750b, this.f751c, this.f752d);
        }
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$d */
    public class C0298d implements WVConfigUpdateCallback {

        /* renamed from: a */
        public final /* synthetic */ AbstractC14325g f754a;

        /* renamed from: b */
        public final /* synthetic */ String f755b;

        /* renamed from: c */
        public final /* synthetic */ String f756c;

        /* renamed from: d */
        public final /* synthetic */ long f757d;

        /* renamed from: e */
        public final /* synthetic */ WVConfigUpdateFromType f758e;

        public C0298d(AbstractC14325g abstractC14325g, String str, String str2, long j11, WVConfigUpdateFromType wVConfigUpdateFromType) {
            this.f754a = abstractC14325g;
            this.f755b = str;
            this.f756c = str2;
            this.f757d = j11;
            this.f758e = wVConfigUpdateFromType;
        }

        @Override // android.taobao.windvane.config.WVConfigUpdateCallback
        /* renamed from: a */
        public void mo953a(String str, String str2) {
            InterfaceC20316c configMonitor = C20327n.getConfigMonitor();
            if (configMonitor != null) {
                configMonitor.didOccurUpdateConfigError(this.f755b, 7, str + StringUtils.PROCESS_POSTFIX_DELIMITER + str2);
            }
        }

        @Override // android.taobao.windvane.config.WVConfigUpdateCallback
        /* renamed from: b */
        public void mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS config_update_status, int i11) {
            this.f754a.setUpdateStatus(false);
            WVConfigManager.m938g(WVConfigManager.this);
            if (WVConfigManager.this.f740b >= WVConfigManager.this.f741c.size()) {
                WVConfigManager.this.f740b = 0;
                C13871d.m49175c().m49178d(6002);
            }
            if (this.f755b.equals("common") || this.f755b.equals(ExperimentCognationPO.TYPE_DOMAIN) || this.f755b.equals("monitor") || !"3".equals(C14319a.f42266x)) {
                boolean zEquals = WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS.equals(config_update_status);
                InterfaceC20316c configMonitor = C20327n.getConfigMonitor();
                if (zEquals) {
                    AbstractC14661b.m51683m("wv_main_config", this.f755b, this.f756c);
                    if (configMonitor != null) {
                        configMonitor.didOccurUpdateConfigSuccess(this.f755b);
                    }
                } else if (configMonitor != null && !config_update_status.equals(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR)) {
                    configMonitor.didOccurUpdateConfigError(this.f755b, config_update_status.ordinal(), this.f755b + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f756c + StringUtils.PROCESS_POSTFIX_DELIMITER + config_update_status);
                }
                if (configMonitor != null) {
                    C20327n.getConfigMonitor().didUpdateConfig(this.f755b, this.f758e.ordinal(), System.currentTimeMillis() - this.f757d, zEquals ? 1 : 0, i11);
                }
            }
            AbstractC14671l.m51727i("WVConfigManager", "isUpdateSuccess " + this.f755b + " : " + config_update_status);
        }
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$e */
    public static /* synthetic */ class C0299e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f760a;

        static {
            int[] iArr = new int[EnvEnum.values().length];
            f760a = iArr;
            try {
                iArr[EnvEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f760a[EnvEnum.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f760a[EnvEnum.DAILY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: android.taobao.windvane.config.WVConfigManager$f */
    public static class C0300f implements InterfaceC13869b {
        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            InterfaceC17370c interfaceC17370c;
            if (i11 != 3002 && i11 != 1002) {
                return null;
            }
            if (WVConfigManager.f737i && c13868a != null && (interfaceC17370c = c13868a.f41215a) != null && (interfaceC17370c._getContext() instanceof Activity) && !c13868a.f41215a._getContext().getClass().getSimpleName().equals("MainActivity3")) {
                WVConfigManager.f737i = false;
            }
            if (i11 == 3002) {
                WVConfigManager.f738j.m949r(WVConfigUpdateFromType.WVConfigUpdateFromTypeActive);
                return null;
            }
            WVConfigManager.f738j.m949r(WVConfigUpdateFromType.WVConfigUpdateFromTypeFinish);
            return null;
        }
    }

    public WVConfigManager() {
        this.f741c = null;
        this.f741c = new ConcurrentHashMap();
        C13871d.m49175c().m49176a(new C0300f());
    }

    /* renamed from: g */
    public static /* synthetic */ int m938g(WVConfigManager wVConfigManager) {
        int i11 = wVConfigManager.f740b + 1;
        wVConfigManager.f740b = i11;
        return i11;
    }

    /* renamed from: m */
    public static WVConfigManager m939m() {
        if (f738j == null) {
            synchronized (WVConfigManager.class) {
                try {
                    if (f738j == null) {
                        f738j = new WVConfigManager();
                    }
                } finally {
                }
            }
        }
        return f738j;
    }

    /* renamed from: h */
    public boolean m940h(WVConfigUpdateFromType wVConfigUpdateFromType) {
        int i11 = 0;
        if ("3".equals(C14319a.f42266x) && wVConfigUpdateFromType != WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z11 = wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeAppActive || wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange || jCurrentTimeMillis - f734f > f735g;
        if (z11 && AbstractC14326h.m50535a()) {
            f734f = jCurrentTimeMillis;
        }
        if (AbstractC14326h.m50535a()) {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(Calendar.getInstance().getTime());
            String strM51680j = AbstractC14661b.m51680j("wv_main_config", "package_uploadData", "0");
            AbstractC14671l.m51719a("WVConfigManager.updateConfig ==> ", "uploadDate = " + strM51680j);
            if (!str.equals(strM51680j) && C0301a.f761b.f42376i.length != 0) {
                StringBuilder sb2 = new StringBuilder();
                Map<String, C22604c> appsTable = C20570g.getWvPackageAppConfig().getGlobalConfig().getAppsTable();
                while (true) {
                    C14324f c14324f = C0301a.f761b;
                    String[] strArr = c14324f.f42376i;
                    if (i11 >= strArr.length) {
                        break;
                    }
                    C22604c c22604c = appsTable.get(strArr[i11]);
                    if (c22604c != null && c22604c.isAppInstalled()) {
                        sb2.append(c22604c.name);
                        sb2.append("-");
                        sb2.append(c22604c.installedSeq);
                        if (i11 != c14324f.f42376i.length - 1) {
                            sb2.append(",");
                        }
                    }
                    i11++;
                }
                if (C20327n.getPackageMonitorInterface() != null) {
                    C20327n.getPackageMonitorInterface().commitZCacheDiurnalOverview(sb2.toString());
                }
                AbstractC14661b.m51683m("wv_main_config", "package_uploadData", str);
            }
        }
        return z11;
    }

    /* renamed from: i */
    public String m941i() {
        int i11 = C0299e.f760a[C14319a.f42264v.ordinal()];
        return i11 != 2 ? i11 != 3 ? "https://wvcfg.alicdn.com" : "https://h5.waptest.taobao.com" : "http://h5.wapa.taobao.com";
    }

    /* renamed from: j */
    public final void m942j(String str, String str2, String str3, WVConfigUpdateFromType wVConfigUpdateFromType) {
        boolean zM50538d;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (!"3".equals(C14319a.f42266x) || wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0) {
            if (TextUtils.isEmpty(str3)) {
                try {
                    zM50538d = AbstractC14326h.m50538d(str2, str);
                } catch (Exception unused) {
                    zM50538d = false;
                }
            } else {
                zM50538d = true;
            }
            if ("3".equals(C14319a.f42266x)) {
                zM50538d = true;
            }
            AbstractC14671l.m51727i("WVConfigManager", "update key=[" + str + "],needUpdate=[" + zM50538d + "]");
            if (wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange) {
                zM50538d = true;
            }
            if (zM50538d) {
                AbstractC14325g abstractC14325g = (AbstractC14325g) this.f741c.get(str);
                if (abstractC14325g != null) {
                    if (abstractC14325g.getUpdateStatus() && System.currentTimeMillis() - f734f < f735g) {
                        return;
                    }
                    abstractC14325g.setUpdateStatus(true);
                    abstractC14325g.setSnapshotN(str2);
                    abstractC14325g.update(str3, new C0298d(abstractC14325g, str, str2, System.currentTimeMillis(), wVConfigUpdateFromType));
                }
            } else {
                this.f740b++;
            }
            if (this.f740b >= this.f741c.size()) {
                this.f740b = 0;
                C13871d.m49175c().m49178d(6002);
            }
        }
    }

    /* renamed from: k */
    public String m943k(String str, String str2, String str3, String str4) {
        String str5 = C14328j.m50542a().f42404a;
        StringBuilder sb2 = new StringBuilder();
        if ("https://wvcfg.alicdn.com/".equals(this.f739a)) {
            sb2.append(m941i());
        } else {
            sb2.append(this.f739a);
        }
        sb2.append("/bizcache/5/windvane/");
        sb2.append(str);
        sb2.append("/");
        sb2.append(str2);
        sb2.append("-");
        sb2.append(str4);
        sb2.append("/");
        sb2.append(C14319a.m50505e().m50507a());
        sb2.append("-");
        sb2.append(AbstractC14326h.m50536b());
        if (str5 != null) {
            sb2.append("-");
            sb2.append(str5);
        }
        sb2.append("/");
        if (str3 == null) {
            str3 = "a";
            String strM51680j = AbstractC14661b.m51680j("wv_main_config", "abt", "a");
            char cCharAt = strM51680j.charAt(0);
            if ('a' <= cCharAt && cCharAt <= 'c') {
                str3 = strM51680j;
            }
        }
        sb2.append(str3);
        sb2.append("/settings.json");
        AbstractC14671l.m51739u("CONFIG_URL", sb2.toString());
        return sb2.toString();
    }

    /* renamed from: l */
    public HashMap m944l() throws NumberFormatException {
        HashMap map = new HashMap();
        ConcurrentHashMap concurrentHashMap = this.f741c;
        if (concurrentHashMap != null) {
            Enumeration enumerationKeys = concurrentHashMap.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str = (String) enumerationKeys.nextElement();
                String strM51680j = AbstractC14661b.m51680j("wv_main_config", str, "0");
                if (!strM51680j.contains(".")) {
                    long j11 = Long.parseLong(strM51680j);
                    if (j11 == 0) {
                        strM51680j = "NO VERSION";
                    } else if (j11 == LongCompanionObject.MAX_VALUE) {
                        strM51680j = "CUSTOM VERION";
                    }
                }
                map.put(str, strM51680j);
            }
        }
        return map;
    }

    /* renamed from: n */
    public void m945n(String str, InterfaceC14320b interfaceC14320b) {
        this.f742d.put(str, interfaceC14320b);
    }

    /* renamed from: o */
    public void m946o(String str, AbstractC14325g abstractC14325g) {
        this.f741c.put(str, abstractC14325g);
    }

    /* renamed from: p */
    public void m947p() {
        ConcurrentHashMap concurrentHashMap = this.f741c;
        if (concurrentHashMap != null) {
            Enumeration enumerationKeys = concurrentHashMap.keys();
            while (enumerationKeys.hasMoreElements()) {
                AbstractC14661b.m51683m("wv_main_config", (String) enumerationKeys.nextElement(), "0");
            }
        }
        f734f = 0L;
    }

    /* renamed from: q */
    public void m948q(long j11) {
        f736h = j11;
    }

    /* renamed from: r */
    public void m949r(WVConfigUpdateFromType wVConfigUpdateFromType) {
        boolean z11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = 0;
        if ("2".equals(C14319a.f42266x)) {
            z11 = wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeAppActive || wVConfigUpdateFromType == WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange || jCurrentTimeMillis - f734f > f735g;
            if (z11) {
                AbstractC14671l.m51727i("ZCache", "update config zcache 2.0");
            }
        } else {
            if (wVConfigUpdateFromType != WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0) {
                AbstractC14671l.m51727i("ZCache", "skip update config, updateType=[" + wVConfigUpdateFromType.name() + "]");
                return;
            }
            AbstractC14671l.m51727i("ZCache", "update config zcache 3.0");
            z11 = true;
        }
        if (z11 && AbstractC14326h.m50535a()) {
            f734f = jCurrentTimeMillis;
            if (f737i) {
                f735g = 30000L;
            } else {
                f735g = f736h;
            }
            AbstractC14671l.m51727i("WVConfigManager", "updateInterval=[" + f735g + "]");
            AsyncTask.execute(new RunnableC0296b(wVConfigUpdateFromType));
        }
        if (AbstractC14326h.m50535a()) {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(Calendar.getInstance().getTime());
            String strM51680j = AbstractC14661b.m51680j("wv_main_config", "package_uploadData", "0");
            AbstractC14671l.m51719a("WVConfigManager.updateConfig ==> ", "uploadDate = " + strM51680j);
            if (str.equals(strM51680j) || C0301a.f761b.f42376i.length == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            Map<String, C22604c> appsTable = C20570g.getWvPackageAppConfig().getGlobalConfig().getAppsTable();
            while (true) {
                C14324f c14324f = C0301a.f761b;
                String[] strArr = c14324f.f42376i;
                if (i11 >= strArr.length) {
                    break;
                }
                C22604c c22604c = appsTable.get(strArr[i11]);
                if (c22604c != null && c22604c.isAppInstalled()) {
                    sb2.append(c22604c.name);
                    sb2.append("-");
                    sb2.append(c22604c.installedSeq);
                    if (i11 != c14324f.f42376i.length - 1) {
                        sb2.append(",");
                    }
                }
                i11++;
            }
            if (C20327n.getPackageMonitorInterface() != null) {
                C20327n.getPackageMonitorInterface().commitZCacheDiurnalOverview(sb2.toString());
            }
            AbstractC14661b.m51683m("wv_main_config", "package_uploadData", str);
        }
    }

    /* renamed from: s */
    public void m950s(String str, String str2, String str3, WVConfigUpdateFromType wVConfigUpdateFromType) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            C14105c.m49823d().m49824a(new RunnableC0297c(str, str2, str3, wVConfigUpdateFromType));
        } else {
            m942j(str, str2, str3, wVConfigUpdateFromType);
        }
    }

    /* renamed from: t */
    public void m951t(String str, String str2) {
        InterfaceC14320b interfaceC14320b = (InterfaceC14320b) this.f742d.get(str);
        if (interfaceC14320b != null) {
            interfaceC14320b.mo50523a(str2);
        }
    }

    /* renamed from: u */
    public final void m952u(WVConfigUpdateFromType wVConfigUpdateFromType) {
        if (this.f743e && AbstractC14326h.m50535a()) {
            C0303a.m971d().m974c(m943k("0", "0", AbstractC14326h.m50537c(), "0"), new C0295a(System.currentTimeMillis(), wVConfigUpdateFromType));
        }
    }
}
