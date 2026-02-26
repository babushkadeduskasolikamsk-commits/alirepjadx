package p172e;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.taobao.windvane.cache.C0288a;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.C0302b;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.extra.p020uc.WVWebPushService;
import android.text.TextUtils;
import android.webkit.WebView;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import p202f.AbstractC14325g;
import p202f.AbstractC14329k;
import p202f.C14319a;
import p202f.C14323e;
import p202f.C14327i;
import p202f.C14330l;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p418n.AbstractC19261b;
import p502q.C20315b;
import p538r.C20570g;

/* renamed from: e.b */
/* loaded from: classes.dex */
public abstract class AbstractC14101b {

    /* renamed from: a */
    public static boolean f41677a = false;

    /* renamed from: e.b$a */
    public static class a extends AbstractC14325g {
        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            C0302b.m962c().m966f(wVConfigUpdateCallback, str, getSnapshotN());
        }
    }

    /* renamed from: e.b$b */
    public static class b extends AbstractC14325g {
        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            C0301a.m956b().m960f(wVConfigUpdateCallback, str, getSnapshotN());
        }
    }

    /* renamed from: a */
    public static void m49808a(Context context, C14323e c14323e) throws Throwable {
        m49809b(context, null, 0, c14323e);
    }

    /* renamed from: b */
    public static void m49809b(Context context, String str, int i11, C14323e c14323e) throws Throwable {
        m49810c(context, str, c14323e);
    }

    /* renamed from: c */
    public static void m49810c(Context context, String str, C14323e c14323e) throws Throwable {
        if (f41677a) {
            AbstractC14671l.m51727i("WindVaneSDK", "WindVaneSDK has already initialized");
            return;
        }
        AbstractC14671l.m51727i("WindVaneSDK", "WindVaneSDK init");
        if (context == null) {
            throw new NullPointerException("init error, context is null");
        }
        Application application = (Application) (context instanceof Application ? context : context.getApplicationContext());
        C14319a.f42267y = application;
        if (application == null) {
            throw new IllegalArgumentException("init error, context should be Application or its subclass");
        }
        if (AbstractC14664e.m51691b()) {
            AbstractC14671l.m51731m(true);
        }
        if (TextUtils.isEmpty(str)) {
            str = "caches";
        }
        C0288a.m914c().m917d(context, str, 0);
        AbstractC14100a.m49806b(context);
        AssetManager assets = C14319a.f42267y.getResources().getAssets();
        try {
            File fileM61825e = AbstractC19261b.m61825e(C14319a.f42267y, "windvane/ucsdk");
            File[] fileArrListFiles = fileM61825e.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                AbstractC19261b.m61830j(assets.open("uclibs.zip"), fileM61825e.getAbsolutePath());
            }
            c14323e.f42331l = fileM61825e.getAbsolutePath();
            AbstractC14671l.m51727i("WindVaneSDK", "UC init by uclibs");
        } catch (IOException unused) {
        }
        C14319a.m50505e().m50515k(c14323e);
        AbstractC14661b.m51681k();
        C20315b.init();
        m49811d();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String strM51665b = AbstractC14660a.m51665b(context);
                if (!TextUtils.isEmpty(strM51665b) && !TextUtils.equals(strM51665b, C14319a.f42267y.getPackageName())) {
                    String[] strArrSplit = strM51665b.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    if (strArrSplit.length == 2) {
                        WebView.setDataDirectorySuffix("wv_multi_" + strArrSplit[1]);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            AbstractC14671l.m51727i("WindVaneSDK", "trying to init uc core");
            String str2 = WVUCWebView.WINDVANE;
            if (!c14323e.f42334o) {
                int i11 = WVWebPushService.f843a;
                Method declaredMethod = WVWebPushService.class.getDeclaredMethod("getInstance", Context.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(WVWebPushService.class, context);
            }
        } catch (Throwable th2) {
            AbstractC14671l.m51740v("WindVaneSDK", "failed to load WVUCWebView", th2, new Object[0]);
        }
        f41677a = true;
    }

    /* renamed from: d */
    public static void m49811d() {
        C14330l.m50553f();
        C0302b.m962c().m964d();
        C0301a.m956b().m957c();
        WVConfigManager.m939m().m946o(ExperimentCognationPO.TYPE_DOMAIN, new a());
        WVConfigManager.m939m().m946o("common", new b());
        C14327i.m50539b().m50540c();
        WVConfigManager.m939m().m945n("cookie_black_list", C14327i.m50539b());
    }

    /* renamed from: e */
    public static boolean m49812e(String str) {
        return AbstractC14329k.m50549d(str);
    }

    /* renamed from: f */
    public static void m49813f(boolean z11) {
        AbstractC14671l.m51731m(z11);
    }

    /* renamed from: g */
    public static void m49814g(EnvEnum envEnum) {
        if (envEnum != null) {
            try {
                AbstractC14671l.m51727i("wv_evn", "setEnvMode : " + envEnum.getValue());
                C14319a.f42264v = envEnum;
                if (AbstractC14661b.m51676f("wv_evn", "evn_value") == envEnum.getKey()) {
                    return;
                }
                WVConfigManager.m939m().m947p();
                if (C20570g.getWvPackageAppConfig() != null) {
                    C20570g.getWvPackageAppConfig().getGlobalConfig().reset();
                }
                AbstractC14661b.m51682l("wv_evn", "evn_value", envEnum.getKey());
                WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeActive);
            } catch (Throwable unused) {
            }
        }
    }
}
