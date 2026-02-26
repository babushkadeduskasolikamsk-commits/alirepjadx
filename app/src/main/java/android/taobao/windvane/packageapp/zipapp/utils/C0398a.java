package android.taobao.windvane.packageapp.zipapp.utils;

import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.packageapp.jsbridge.WVZCache;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.taobao.windvane.packageapp.zipapp.utils.InstantPerformanceData;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcachecorewrapper.IZCacheCore;
import com.taobao.zcachecorewrapper.model.AppInfo;
import com.taobao.zcachecorewrapper.model.Error;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13872e;
import p173e0.C14105c;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p502q.C20327n;
import p538r.C20567d;
import p538r.C20569f;
import p538r.C20572i;
import p595s.C21327d;
import p610t.C21655c;
import p662v.C22309a;
import p662v.C22311c;
import p662v.C22314f;
import p692w.C22603b;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23082f;
import p799z.C23286d;

/* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a */
/* loaded from: classes3.dex */
public class C0398a {

    /* renamed from: b */
    public static C0398a f1056b;

    /* renamed from: c */
    public static BlockingQueue f1057c = new LinkedBlockingDeque();

    /* renamed from: a */
    public d f1058a;

    /* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a$a */
    public class a implements IZCacheCore.AppInfoCallback {

        /* renamed from: a */
        public final /* synthetic */ InstantPerformanceData f1059a;

        /* renamed from: b */
        public final /* synthetic */ String f1060b;

        public a(InstantPerformanceData instantPerformanceData, e eVar, String str) {
            this.f1059a = instantPerformanceData;
            this.f1060b = str;
        }

        public void onReceive(AppInfo appInfo, Error error) {
            this.f1059a.t_endTime = System.currentTimeMillis();
            if (appInfo == null) {
                InstantPerformanceData instantPerformanceData = this.f1059a;
                instantPerformanceData.isSuccess = false;
                StringBuilder sb2 = new StringBuilder();
                InstantPerformanceData.LoadType loadType = InstantPerformanceData.LoadType.LOAD_OTHER_ERROR;
                sb2.append(loadType.getCode());
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(loadType.getMsg());
                sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb2.append(error.errMsg);
                instantPerformanceData.msg = sb2.toString();
                String.valueOf(error.errCode);
                String str = error.errMsg;
                throw null;
            }
            long j11 = appInfo.downloadDuration;
            C22603b c22603b = new C22603b();
            if (TextUtils.isEmpty(appInfo.rootPath)) {
                InstantPerformanceData instantPerformanceData2 = this.f1059a;
                StringBuilder sb3 = new StringBuilder();
                InstantPerformanceData.LoadType loadType2 = InstantPerformanceData.LoadType.LOAD_FOR_FILE_NOT_FOUND;
                sb3.append(loadType2.getCode());
                sb3.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb3.append(loadType2.getMsg());
                instantPerformanceData2.msg = sb3.toString();
                loadType2.getCode();
                loadType2.getMsg();
                throw null;
            }
            this.f1059a.isSuccess = true;
            c22603b.setRootDir(new File(appInfo.rootPath));
            if (appInfo.isAppInstalled) {
                InstantPerformanceData instantPerformanceData3 = this.f1059a;
                StringBuilder sb4 = new StringBuilder();
                InstantPerformanceData.LoadType loadType3 = InstantPerformanceData.LoadType.LOAD_LOCAL;
                sb4.append(loadType3.getCode());
                sb4.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb4.append(loadType3.getMsg());
                instantPerformanceData3.msg = sb4.toString();
                c22603b.setStorage(loadType3.getMsg());
                throw null;
            }
            InstantPerformanceData instantPerformanceData4 = this.f1059a;
            StringBuilder sb5 = new StringBuilder();
            InstantPerformanceData.LoadType loadType4 = InstantPerformanceData.LoadType.LOAD_NORMAL;
            sb5.append(loadType4.getCode());
            sb5.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb5.append(loadType4.getMsg());
            instantPerformanceData4.msg = sb5.toString();
            c22603b.setStorage(loadType4.getMsg());
            throw null;
        }
    }

    /* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a$b */
    public class b extends AbstractC0304b {

        /* renamed from: a */
        public long f1062a = 0;

        /* renamed from: b */
        public final /* synthetic */ InstantPerformanceData f1063b;

        /* renamed from: c */
        public final /* synthetic */ String f1064c;

        /* renamed from: d */
        public final /* synthetic */ boolean f1065d;

        public b(e eVar, InstantPerformanceData instantPerformanceData, String str, boolean z11) {
            this.f1063b = instantPerformanceData;
            this.f1064c = str;
            this.f1065d = z11;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            WMLErrorCode wMLErrorCode = WMLErrorCode.ERROR_FETCH_APP_CONFIG;
            wMLErrorCode.code();
            wMLErrorCode.message();
            throw null;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onStart() {
            this.f1063b.task_wait = System.currentTimeMillis() - this.f1063b.d_startTime;
            this.f1062a = System.currentTimeMillis();
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (System.currentTimeMillis() - this.f1062a > 1000) {
                AbstractC14671l.m51722d("WMLAppManager", "warning for weak network");
                StringBuilder sb2 = new StringBuilder();
                InstantPerformanceData instantPerformanceData = this.f1063b;
                sb2.append(instantPerformanceData.msg);
                sb2.append(" WARNING: MAYBE_WEAK_NETWORK");
                instantPerformanceData.msg = sb2.toString();
            }
            AbstractC14671l.m51719a("WMLAppManager", "get app config by url: " + this.f1064c);
            byte[] bArrM988b = c0306d.m988b();
            if (bArrM988b == null) {
                AbstractC14671l.m51719a("WMLAppManager", "failed to fetch app config: " + this.f1064c);
                WMLErrorCode wMLErrorCode = WMLErrorCode.ERROR_FETCH_APP_CONFIG;
                wMLErrorCode.code();
                wMLErrorCode.message();
                throw null;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArrM988b, OConstant.UTF_8)).optJSONObject(this.f1064c);
                if (jSONObjectOptJSONObject == null) {
                    AbstractC14671l.m51719a("WMLAppManager", "empty ap config: " + this.f1064c);
                    WMLErrorCode wMLErrorCode2 = WMLErrorCode.ERROR_EMPTY_APP_CONFIG;
                    wMLErrorCode2.code();
                    wMLErrorCode2.message();
                    throw null;
                }
                String strOptString = jSONObjectOptJSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
                if (TextUtils.isEmpty(strOptString)) {
                    AbstractC14671l.m51719a("WMLAppManager", "invalid version: " + this.f1064c);
                    WMLErrorCode wMLErrorCode3 = WMLErrorCode.ERROR_INVALID_APP_VERSION;
                    wMLErrorCode3.code();
                    wMLErrorCode3.message();
                    throw null;
                }
                C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(this.f1064c);
                if (appInfo == null) {
                    appInfo = new C22604c();
                    appInfo.isOptional = this.f1065d;
                }
                appInfo.f67218v = strOptString;
                appInfo.name = this.f1064c;
                appInfo.status = C23082f.ZIP_NEWEST;
                appInfo.f67216s = jSONObjectOptJSONObject.optLong("s", 0L);
                appInfo.f67215f = jSONObjectOptJSONObject.optLong("f", 5L);
                appInfo.f67217t = jSONObjectOptJSONObject.optLong("t", 0L);
                appInfo.f67219z = jSONObjectOptJSONObject.optString("z", "");
                appInfo.installedSeq = 0L;
                appInfo.installedVersion = "0.0";
                C13871d.m49175c().m49183i(new c(appInfo, this.f1063b, null));
                C0398a.this.m1078d(appInfo, this.f1063b, null);
            } catch (Throwable th2) {
                th2.printStackTrace();
                WMLErrorCode wMLErrorCode4 = WMLErrorCode.ERROR_PARSE_APP_CONFIG;
                wMLErrorCode4.code();
                wMLErrorCode4.message();
                throw null;
            }
        }
    }

    /* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a$c */
    public static class c implements InterfaceC13872e {

        /* renamed from: a */
        public C22604c f1067a;

        /* renamed from: b */
        public InstantPerformanceData f1068b;

        public c(C22604c c22604c, InstantPerformanceData instantPerformanceData, e eVar) {
            this.f1067a = c22604c;
            this.f1068b = instantPerformanceData;
        }

        @Override // p142d0.InterfaceC13872e
        public C13870c onInstantEvent(int i11, C13868a c13868a, Object... objArr) {
            return null;
        }
    }

    /* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a$d */
    public class d implements Runnable {

        /* renamed from: a */
        public BlockingQueue f1069a;

        public d(BlockingQueue blockingQueue) {
            this.f1069a = blockingQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] bArrM988b;
            HashSet hashSet = new HashSet();
            while (true) {
                try {
                    synchronized (this.f1069a) {
                        try {
                            if (this.f1069a.peek() != null) {
                                String str = (String) this.f1069a.poll();
                                C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
                                if (appInfo == null || C20569f.isAvailable("", appInfo) != null) {
                                    C0306d c0306dM974c = C0303a.m971d().m974c(C0398a.this.m1080f(str), null);
                                    if (c0306dM974c.m991e() && (bArrM988b = c0306dM974c.m988b()) != null) {
                                        JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArrM988b, OConstant.UTF_8)).optJSONObject(str);
                                        if (jSONObjectOptJSONObject != null) {
                                            String strOptString = jSONObjectOptJSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
                                            if (!TextUtils.isEmpty(strOptString)) {
                                                C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
                                                C22604c appInfo2 = locGlobalConfig.getAppInfo(str);
                                                if (appInfo2 == null) {
                                                    appInfo2 = new C22604c();
                                                    appInfo2.isOptional = true;
                                                    locGlobalConfig.putAppInfo2Table(str, appInfo2);
                                                }
                                                appInfo2.f67218v = strOptString;
                                                appInfo2.name = str;
                                                appInfo2.status = C23082f.ZIP_NEWEST;
                                                appInfo2.f67216s = jSONObjectOptJSONObject.optLong("s", 0L);
                                                appInfo2.f67215f = jSONObjectOptJSONObject.optLong("f", 5L);
                                                appInfo2.f67217t = jSONObjectOptJSONObject.optLong("t", 0L);
                                                appInfo2.f67219z = jSONObjectOptJSONObject.optString("z", "");
                                                appInfo2.installedSeq = 0L;
                                                appInfo2.installedVersion = "0.0";
                                                hashSet.add(str);
                                            }
                                        }
                                    }
                                } else {
                                    AbstractC14671l.m51722d("WVZCache", "duplicate prefetch app: [" + str + "]");
                                }
                            } else {
                                WVZCache.doPrefetch(hashSet, false);
                                hashSet.clear();
                                this.f1069a.wait();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                } catch (InterruptedException unused) {
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    /* renamed from: android.taobao.windvane.packageapp.zipapp.utils.a$e */
    public interface e {
        /* renamed from: a */
        void m1081a(C22603b c22603b);

        void onError(String str, String str2);
    }

    public C0398a() {
        this.f1058a = null;
        this.f1058a = new d(f1057c);
        C14105c.m49823d().m49824a(this.f1058a);
    }

    public static C0398a getInstance() {
        if (f1056b == null) {
            synchronized (C0398a.class) {
                try {
                    if (f1056b == null) {
                        f1056b = new C0398a();
                    }
                } finally {
                }
            }
        }
        return f1056b;
    }

    /* renamed from: c */
    public final void m1077c(String str, InstantPerformanceData instantPerformanceData, e eVar, boolean z11) {
        instantPerformanceData.d_startTime = System.currentTimeMillis();
        instantPerformanceData.msg += "  remain:" + (((ThreadPoolExecutor) C14105c.m49823d().m49826c()).getCorePoolSize() - ((ThreadPoolExecutor) C14105c.m49823d().m49826c()).getActiveCount());
        C0303a.m971d().m973b(m1080f(str), new b(eVar, instantPerformanceData, str, z11), str);
    }

    public void closeApp(String str) {
        C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
        if (appInfo != null) {
            appInfo.isInUse = false;
            if (appInfo.isDamage) {
                C22311c.getInstance().unInstall(appInfo);
                AbstractC14671l.m51722d("WMLAppManager", "App has damaged, uninstall it: " + appInfo.name);
            }
        }
    }

    public void commitVisit(String str) {
        if (C22309a.getLocGlobalConfig().getAppInfo(str) != null) {
            C21655c.getInstance().updateAccessTimes(str, false);
        }
    }

    /* renamed from: d */
    public final void m1078d(C22604c c22604c, InstantPerformanceData instantPerformanceData, e eVar) {
        AbstractC14671l.m51719a("WMLAppManager", "start download app: " + c22604c.name);
        if (c22604c.getInfo() != ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
            c22604c.isInstantApp = true;
            C21655c.getInstance().updateAccessTimes(c22604c.name, false);
            ZipAppDownloaderQueue.getInstance().instantTaskName = c22604c.name;
            new C23286d(c22604c.getZipUrl(), C20567d.getInstance(), 4, c22604c).start();
            if (WVConfigManager.m939m().m940h(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive)) {
                return;
            }
            ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
            return;
        }
        WMLErrorCode wMLErrorCode = WMLErrorCode.ERROR_APP_DELETED;
        eVar.onError(wMLErrorCode.code(), wMLErrorCode.message());
        long jCurrentTimeMillis = System.currentTimeMillis();
        instantPerformanceData.t_endTime = jCurrentTimeMillis;
        instantPerformanceData.d_endTime = jCurrentTimeMillis;
        instantPerformanceData.isSuccess = false;
        instantPerformanceData.msg = wMLErrorCode.code() + StringUtils.PROCESS_POSTFIX_DELIMITER + wMLErrorCode.message();
        if (C20327n.getPackageMonitorInterface() != null) {
            C20327n.getPackageMonitorInterface().commitZCacheDownLoadTime(instantPerformanceData.appName, instantPerformanceData.task_wait, instantPerformanceData.d_endTime - instantPerformanceData.d_startTime, instantPerformanceData.t_endTime - instantPerformanceData.t_startTime, instantPerformanceData.msg, instantPerformanceData.isSuccess);
        }
    }

    public void deleteApp(String str) {
        C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
        if (appInfo != null) {
            m1079e(appInfo);
            AbstractC14671l.m51722d("WMLAppManager", "delete app: " + appInfo.name);
        }
    }

    /* renamed from: e */
    public final void m1079e(C22604c c22604c) {
        if (c22604c != null) {
            c22604c.isInUse = false;
            c22604c.f67215f |= 4096;
            C22311c.getInstance().unInstall(c22604c);
            C22309a.getLocGlobalConfig().getAppInfo(c22604c.name);
        }
    }

    /* renamed from: f */
    public final String m1080f(String str) {
        return WVConfigManager.m939m().m941i() + "/app/" + str + "/config/app.json";
    }

    public boolean isApp(String str) {
        return C22314f.getInstance().isAvailableApp(str);
    }

    public void loadApp(String str, e eVar) {
        C21327d.getInstance().triggerZCacheConfig();
        InstantPerformanceData instantPerformanceData = new InstantPerformanceData();
        instantPerformanceData.t_startTime = System.currentTimeMillis();
        instantPerformanceData.appName = str;
        if ("3".equals(C14319a.f42266x)) {
            instantPerformanceData.type = "3";
            ZCacheManager.instance().getAppPath(str, new a(instantPerformanceData, eVar, str));
            return;
        }
        if (!C20567d.isInit) {
            AbstractC14671l.m51727i("ZCache", "ZCache is not init");
            WMLErrorCode wMLErrorCode = WMLErrorCode.ERROR_ZCACHE_NOT_INIT;
            eVar.onError(wMLErrorCode.code(), wMLErrorCode.message());
            return;
        }
        AbstractC14671l.m51727i("ZCache", "miniApp:[" + str + "] use zCache 2.0");
        instantPerformanceData.type = "2";
        C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
        C21655c.getInstance().addInfoIfNeed(appInfo);
        if (appInfo == null) {
            AbstractC14671l.m51719a("WMLAppManager", "ZipAppInfo not found: " + str);
            StringBuilder sb2 = new StringBuilder();
            InstantPerformanceData.LoadType loadType = InstantPerformanceData.LoadType.LOAD_NORMAL;
            sb2.append(loadType.getCode());
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(loadType.getMsg());
            instantPerformanceData.msg = sb2.toString();
            m1077c(str, instantPerformanceData, eVar, true);
            return;
        }
        AbstractC14671l.m51719a("WMLAppManager", "found ZipAppInfo: " + str);
        if (C20569f.isAvailable("", appInfo) != null) {
            AbstractC14671l.m51719a("WMLAppManager", "bad resource [" + str + "]");
            StringBuilder sb3 = new StringBuilder();
            InstantPerformanceData.LoadType loadType2 = InstantPerformanceData.LoadType.LOAD_BAD_RESOURCE;
            sb3.append(loadType2.getCode());
            sb3.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb3.append(loadType2.getMsg());
            instantPerformanceData.msg = sb3.toString();
            m1077c(str, instantPerformanceData, eVar, false);
            return;
        }
        AbstractC14671l.m51719a("WMLAppManager", "app already installed: " + str);
        C21655c.getInstance().updateAccessTimes(appInfo.name, false);
        File file = new File(C20572i.getInstance().getZipResAbsolutePath(appInfo, "", false));
        if (!C22311c.validInstallZipPackage(appInfo, true, false)) {
            AbstractC14671l.m51719a("WMLAppManager", "app [" + str + "] error validity");
            StringBuilder sb4 = new StringBuilder();
            InstantPerformanceData.LoadType loadType3 = InstantPerformanceData.LoadType.LOAD_ERROR_VALIDITY;
            sb4.append(loadType3.getCode());
            sb4.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb4.append(loadType3.getMsg());
            instantPerformanceData.msg = sb4.toString();
            m1077c(str, instantPerformanceData, eVar, false);
            file.delete();
            return;
        }
        if (!file.exists()) {
            AbstractC14671l.m51719a("WMLAppManager", "file not existed: " + str);
            m1079e(appInfo);
            StringBuilder sb5 = new StringBuilder();
            InstantPerformanceData.LoadType loadType4 = InstantPerformanceData.LoadType.LOAD_FOR_FILE_NOT_FOUND;
            sb5.append(loadType4.getCode());
            sb5.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb5.append(loadType4.getMsg());
            instantPerformanceData.msg = sb5.toString();
            m1077c(str, instantPerformanceData, eVar, false);
            return;
        }
        AbstractC14671l.m51719a("WMLAppManager", "file loaded by zcache: " + str);
        appInfo.isInUse = true;
        C22603b c22603b = new C22603b();
        c22603b.setRootDir(file);
        InstantPerformanceData.LoadType loadType5 = InstantPerformanceData.LoadType.LOAD_LOCAL;
        c22603b.setStorage(loadType5.getMsg());
        eVar.m1081a(c22603b);
        instantPerformanceData.t_endTime = System.currentTimeMillis();
        instantPerformanceData.msg = loadType5.getCode() + StringUtils.PROCESS_POSTFIX_DELIMITER + loadType5.getMsg();
        instantPerformanceData.isSuccess = true;
        if (C20327n.getPackageMonitorInterface() != null) {
            C20327n.getPackageMonitorInterface().commitZCacheDownLoadTime(instantPerformanceData.appName, instantPerformanceData.task_wait, instantPerformanceData.d_endTime - instantPerformanceData.d_startTime, instantPerformanceData.t_endTime - instantPerformanceData.t_startTime, instantPerformanceData.msg, instantPerformanceData.isSuccess);
        }
    }

    public void prefetchApps(Set<String> set) {
        if ("3".equals(C14319a.f42266x)) {
            return;
        }
        synchronized (f1057c) {
            try {
                if (f1057c.size() == 0) {
                    f1057c.addAll(set);
                    f1057c.notify();
                } else {
                    f1057c.addAll(set);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setDamage(String str, boolean z11) {
        C22604c appInfo = C22309a.getLocGlobalConfig().getAppInfo(str);
        if (appInfo != null) {
            appInfo.isDamage = z11;
        }
    }
}
