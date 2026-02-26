package p538r;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.taobao.windvane.WindvaneException;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.packageapp.jsbridge.WVZCache;
import android.taobao.windvane.packageapp.jsbridge.ZCacheDev;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.zcache.ZCacheParams;
import com.taobao.zcache.ZCacheSDK;
import com.taobao.zcache.config.ZCacheAdapterManager;
import com.uc.crashsdk.JNIBridge;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p142d0.C13871d;
import p173e0.C14104b;
import p173e0.C14105c;
import p202f.AbstractC14325g;
import p202f.C14319a;
import p202f.C14328j;
import p235g0.AbstractC14671l;
import p538r.C20570g;
import p595s.C21324a;
import p595s.C21325b;
import p595s.C21326c;
import p595s.C21327d;
import p595s.C21328e;
import p610t.C21653a;
import p610t.C21655c;
import p631u.C21965a;
import p631u.C21966b;
import p662v.C22309a;
import p662v.C22311c;
import p662v.C22312d;
import p692w.C22604c;
import p692w.C22605d;
import p692w.C22606e;
import p764y.C23082f;
import p764y.C23084h;
import p799z.InterfaceC23283a;

/* renamed from: r.d */
/* loaded from: classes.dex */
public class C20567d implements InterfaceC23283a {

    /* renamed from: c */
    public static C20567d f60580c = null;
    public static boolean isInit = false;

    /* renamed from: b */
    public Application f60582b;

    /* renamed from: a */
    public String f60581a = "PackageApp-PackageAppManager";
    public long pkgInitTime = 0;

    /* renamed from: r.d$a */
    public class a extends AbstractC14325g {
        public a() {
        }

        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            if (!TextUtils.equals("3", C14319a.f42266x) || C21327d.getInstance().useOldConfig()) {
                C20567d.this.updatePackageAppConfig(wVConfigUpdateCallback, str, getSnapshotN());
            }
        }
    }

    /* renamed from: r.d$b */
    public class b extends AbstractC14325g {
        public b() {
        }

        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) throws Throwable {
            if (!TextUtils.equals("3", C14319a.f42266x) || C21327d.getInstance().useOldConfig()) {
                C20568e.getInstance().updatePrefixesInfos(str, wVConfigUpdateCallback, getSnapshotN());
            }
        }
    }

    /* renamed from: r.d$c */
    public class c extends AbstractC14325g {
        public c() {
        }

        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            if (!TextUtils.equals("3", C14319a.f42266x) || C21327d.getInstance().useOldConfig()) {
                C20564a.getInstance().updateCustomConfig(wVConfigUpdateCallback, str, getSnapshotN());
            }
        }
    }

    /* renamed from: r.d$d */
    /* loaded from: classes3.dex */
    public class d implements C21655c.b {
        public d() {
        }

        @Override // p610t.C21655c.b
        public void onUninstall(List<String> list) {
            C20567d.this.m65764c(list);
        }
    }

    /* renamed from: r.d$e */
    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            boolean zPreloadZipInstall = C22312d.preloadZipInstall(C21324a.getPreunzipPackageName());
            WVConfigManager.m939m().m947p();
            AbstractC14671l.m51727i(C20567d.this.f60581a, "PackageAppforDebug 预制包解压:" + zPreloadZipInstall);
        }
    }

    /* renamed from: r.d$f */
    /* loaded from: classes3.dex */
    public class f implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f60588a;

        public f(WVConfigUpdateCallback wVConfigUpdateCallback) {
            this.f60588a = wVConfigUpdateCallback;
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(C22606e c22606e) {
            if (!"3".equals(C21327d.getInstance().getzType())) {
                C22312d.startUpdateApps(c22606e);
            }
            if (this.f60588a != null) {
                if (c22606e == null || c22606e.getAppsTable() == null) {
                    this.f60588a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
                } else {
                    this.f60588a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, c22606e.getAppsTable().size());
                }
            }
        }
    }

    /* renamed from: r.d$g */
    /* loaded from: classes3.dex */
    public class g implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f60590a;

        public g(WVConfigUpdateCallback wVConfigUpdateCallback) {
            this.f60590a = wVConfigUpdateCallback;
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(WindvaneException windvaneException) {
            C21966b.error(windvaneException.getErrorCode(), windvaneException.getMessage());
            WVConfigUpdateCallback wVConfigUpdateCallback = this.f60590a;
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
            }
        }
    }

    /* renamed from: r.d$h */
    /* loaded from: classes3.dex */
    public class h implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f60592a;

        public h(List list) {
            this.f60592a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
            try {
                Iterator<Map.Entry<String, C22604c>> it = locGlobalConfig.getAppsTable().entrySet().iterator();
                while (it.hasNext()) {
                    C22604c value = it.next().getValue();
                    if (!value.isInstantApp) {
                        if (C0301a.f761b.f42386s) {
                            if (this.f60592a.contains(value.name)) {
                                if (value.status == C23082f.ZIP_REMOVED) {
                                    value.status = C23082f.ZIP_NEWEST;
                                    AbstractC14671l.m51727i(C20567d.this.f60581a, "ZipApp 恢复App : " + value.name);
                                }
                            } else if (value.status == C23082f.ZIP_NEWEST) {
                                value.status = C23082f.ZIP_REMOVED;
                                AbstractC14671l.m51727i(C20567d.this.f60581a, "ZipApp 淘汰App : " + value.name);
                            }
                        } else if (!value.isOptional && value.status == C23082f.ZIP_REMOVED) {
                            value.status = C23082f.ZIP_NEWEST;
                        }
                    }
                }
            } catch (Throwable th2) {
                AbstractC14671l.m51722d(C20567d.this.f60581a, "try clear up zipapp failed : " + th2.getMessage());
            }
            try {
                for (Map.Entry<String, C21653a> entry : C21655c.getInstance().getInfoMap().entrySet()) {
                    String key = entry.getKey();
                    C21653a value2 = entry.getValue();
                    if (value2.needReinstall) {
                        locGlobalConfig.getAppInfo(key).installedSeq = 0L;
                        locGlobalConfig.getAppInfo(key).installedVersion = "0.0";
                    }
                    value2.needReinstall = false;
                    value2.failCount = 0;
                }
            } catch (Exception e11) {
                AbstractC14671l.m51722d(C20567d.this.f60581a, "try Reinstall zipapp by clearUp failed : " + e11.getMessage());
            }
            C21655c.getInstance().saveInfoSnippetToDisk();
            C22309a.saveGlobalConfigToloc(locGlobalConfig);
        }
    }

    public static C20567d getInstance() {
        if (f60580c == null) {
            synchronized (C20567d.class) {
                f60580c = new C20567d();
            }
        }
        return f60580c;
    }

    /* renamed from: c */
    public final void m65764c(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C14105c.m49823d().m49824a(new h(list));
    }

    @Override // p799z.InterfaceC23283a
    public void callback(String str, String str2, Map<String, String> map, int i11, Object obj) {
        C22604c c22604c = (C22604c) obj;
        c22604c.status = C23082f.ZIP_NEWEST;
        if (TextUtils.isEmpty(str2)) {
            AbstractC14671l.m51722d(this.f60581a, "PackageAppforDebug download[" + str + "] fail: destFile is null");
        } else {
            try {
                JNIBridge.nativeAddHeaderInfo("wv_zip_origin_url", str);
            } catch (Throwable unused) {
            }
            try {
                AbstractC14671l.m51727i("WVThread", "current thread = [" + Thread.currentThread().getName() + FixedSizeBlockingDeque.SEPERATOR_1 + Thread.currentThread().getId() + "]");
                m65765d(c22604c, str2, i11 == 4);
                try {
                    JNIBridge.nativeAddHeaderInfo("wv_zip_origin_url", "");
                } catch (Throwable unused2) {
                }
            } catch (Throwable th2) {
                C21965a.error(c22604c, C22605d.ERR_SYSTEM, "ErrorMsg = ERR_SYSTEM : " + th2.getMessage());
                AbstractC14671l.m51722d(this.f60581a, "PackageAppforDebug call Throwable" + th2.getMessage());
            }
            z = true;
        }
        if (c22604c.isInstantApp) {
            return;
        }
        ZipAppDownloaderQueue.getInstance().updateFinshCount(z);
        ZipAppDownloaderQueue.getInstance().updateState();
    }

    /* renamed from: d */
    public final void m65765d(C22604c c22604c, String str, boolean z11) {
        int iInstall;
        C21965a.download(c22604c.getNameandVersion());
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(this.f60581a, "PackageAppforDebug 开始安装【" + c22604c.name + "|" + c22604c.f67218v + "】");
        }
        try {
            iInstall = C22311c.getInstance().install(c22604c, str, z11, true);
        } catch (Exception e11) {
            C21965a.error(c22604c, C22605d.ERR_SYSTEM, "ErrorMsg = ERR_SYSTEM : " + e11.getMessage());
            iInstall = -1;
        }
        if (iInstall == C22605d.SECCUSS) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(this.f60581a, "PackageAppforDebug 开始升级/安装【" + c22604c.name + "】成功");
            }
            c22604c.status = C23082f.ZIP_NEWEST;
            c22604c.installedSeq = c22604c.f67216s;
            c22604c.installedVersion = c22604c.f67218v;
            int i11 = c22604c.tempPriority;
            if (i11 != 0) {
                c22604c.f67215f = (c22604c.f67215f | 15) & i11;
                c22604c.tempPriority = 0;
            }
            C22309a.updateGlobalConfig(c22604c, null, false);
            C21965a.success(c22604c);
            if (c22604c.isInstantApp) {
                C13871d.m49175c().m49181g(6008, c22604c.name, Long.valueOf(c22604c.installedSeq), Boolean.valueOf(c22604c.isPreViewApp));
            } else {
                C13871d.m49175c().m49180f(6008, c22604c.name, Long.valueOf(c22604c.installedSeq), Boolean.valueOf(c22604c.isPreViewApp));
            }
            if (C22309a.getLocGlobalConfig().isAllAppUpdated()) {
                if (AbstractC14671l.m51726h()) {
                    String globalConfig = C20572i.getInstance().readGlobalConfig(false);
                    AbstractC14671l.m51719a(this.f60581a, "PackageAppforDebug 所有更新升级/安装 成功+总控配置:【" + globalConfig + "】");
                }
                C13871d.m49175c().m49178d(6001);
                try {
                    C14104b.m49817a().m49819c();
                } catch (Exception unused) {
                }
            }
            C21324a.notifyPackageUpdateFinish(c22604c.name);
        } else {
            c22604c.status = iInstall;
        }
        C20572i.getInstance().clearTmpDir(c22604c.name, true);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(this.f60581a, "PackageAppforDebug 清理临时目录【" + c22604c.name + "】");
        }
    }

    public void init(Context context, boolean z11) throws IOException {
        init(context, z11, true);
    }

    public void setPackageZipPrefixAdapter(C20570g.a aVar) {
        C20570g.m65768a(aVar);
    }

    public void updatePackageAppConfig(WVConfigUpdateCallback wVConfigUpdateCallback, String str, String str2) {
        if (isInit) {
            if (C0301a.f761b.f42371d != 2) {
                if (wVConfigUpdateCallback != null) {
                    wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UPDATE_DISABLED, 0);
                }
            } else if (C20570g.getWvPackageAppConfig() != null) {
                C20570g.getWvPackageAppConfig().updateGlobalConfig(true, new f(wVConfigUpdateCallback), new g(wVConfigUpdateCallback), str2, str);
            }
        }
    }

    public void init(Context context, boolean z11, boolean z12) throws IOException {
        if (isInit) {
            return;
        }
        C13871d.m49175c().m49177b(new C21325b(), C13871d.f41220e);
        this.pkgInitTime = System.currentTimeMillis();
        this.f60582b = (Application) context.getApplicationContext();
        WVPluginManager.registerPlugin("ZCache", (Class<? extends WVApiPlugin>) WVZCache.class);
        C22311c.getInstance().init();
        C14328j.m50542a().m50543b();
        boolean z13 = true;
        isInit = true;
        WVConfigManager.m939m().m946o("package", new a());
        WVConfigManager.m939m().m946o("prefixes", new b());
        WVConfigManager.m939m().m946o("customs", new c());
        C21327d.getInstance().init(context);
        C14319a.f42266x = C21327d.getInstance().getzType();
        try {
            ZCacheAdapterManager.getInstance().setUpdateImpl(new C21326c());
        } catch (Throwable unused) {
        }
        if (!"3".equals(C14319a.f42266x)) {
            AbstractC14671l.m51727i("ZCache", "use ZCache 2.0");
            C21655c.getInstance().init();
            C21655c.getInstance().registerUninstallListener(new d());
            if (C23084h.isNeedPreInstall(this.f60582b)) {
                e eVar = new e();
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    C14105c.m49823d().m49824a(eVar);
                    return;
                } else {
                    eVar.run();
                    return;
                }
            }
            return;
        }
        if (z12) {
            AbstractC14671l.m51727i("ZCache", "use ZCache 3.0");
            if (C21327d.getInstance().useOldConfig()) {
                AbstractC14671l.m51727i("ZCache", "use old AWP config");
                C21328e c21328e = new C21328e();
                C13871d.m49175c().m49177b(c21328e, C13871d.f41220e);
                ZCacheAdapterManager.getInstance().setRequest(c21328e);
            } else {
                AbstractC14671l.m51727i("ZCache", "use new AWP config");
                WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
                z13 = false;
            }
            ZCacheParams zCacheParams = new ZCacheParams();
            zCacheParams.appKey = C14319a.m50505e().m50507a();
            zCacheParams.appVersion = C14319a.m50505e().m50509c();
            zCacheParams.context = C14319a.f42267y;
            zCacheParams.env = C14319a.f42264v.getKey();
            zCacheParams.useOldPlatform = z13;
            if (!TextUtils.isEmpty(C14328j.m50542a().f42404a)) {
                zCacheParams.locale = C14328j.m50542a().f42404a;
            }
            ZCacheSDK.init(zCacheParams);
            WVPluginManager.registerPlugin("ZCacheDev", (Class<? extends WVApiPlugin>) ZCacheDev.class);
        }
    }
}
