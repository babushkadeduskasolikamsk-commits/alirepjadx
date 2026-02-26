package p043bu;

import android.app.Application;
import android.os.Looper;
import android.os.Process;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.extra.jsbridge.AbstractC0317b;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.api.WVAPI;
import android.taobao.windvane.jsbridge.api.WVCamera;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.windvane.plugin.AEWVDevelopTool;
import com.aliexpress.module.windvane.plugin.AliCommHybridPlugin;
import com.aliexpress.module.windvane.plugin.AlipayPlugin;
import com.aliexpress.module.windvane.plugin.WVNativePlugin;
import com.aliexpress.module.windvane.plugin.WVSelfPickUpPlugin;
import com.aliexpress.module.windvane.plugin.WVUserTrack;
import com.aliexpress.module.windvane.plugin.WebAppInterface;
import com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin;
import com.aliexpress.module.windvane.plugin.audio.AEAudio;
import com.aliexpress.module.windvane.plugin.featuretoggle.FeatureTogglePlugin;
import com.aliexpress.module.windvane.plugin.mtop.AELaunchStorePlugin;
import com.aliexpress.module.windvane.plugin.mtop.AeMtopWvPlugin;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.mtop.statplugin.MtopStatPlugin;
import cu.C13844a;
import p142d0.C13871d;
import p172e.AbstractC14101b;
import p202f.C14321c;
import p202f.C14323e;
import p502q.C20321h;
import p538r.C20565b;
import p538r.C20567d;
import p538r.C20570g;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21585b;

/* renamed from: bu.b */
/* loaded from: classes.dex */
public abstract class AbstractC3454b {

    /* renamed from: a */
    public static String f12054a = "WindVaneSdk";

    /* renamed from: bu.b$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Application f12055a;

        /* renamed from: b */
        public final /* synthetic */ EnvConfig f12056b;

        public a(Application application, EnvConfig envConfig) {
            this.f12055a = application;
            this.f12056b = envConfig;
        }

        @Override // java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-8);
            AbstractC3454b.m15348b(this.f12055a, this.f12056b);
        }
    }

    /* renamed from: bu.b$b */
    public class b implements WVCamera.ICameraI18nInfo {
        @Override // android.taobao.windvane.jsbridge.api.WVCamera.ICameraI18nInfo
        public String getCancelI18n() {
            return AbstractC8160a.m30717b().getString(AbstractC3453a.f12051a);
        }

        @Override // android.taobao.windvane.jsbridge.api.WVCamera.ICameraI18nInfo
        public String getChooseAlbumI18n() {
            return AbstractC8160a.m30717b().getString(AbstractC3453a.f12052b);
        }

        @Override // android.taobao.windvane.jsbridge.api.WVCamera.ICameraI18nInfo
        public String getTakePictureI18n() {
            return AbstractC8160a.m30717b().getString(AbstractC3453a.f12053c);
        }
    }

    /* renamed from: b */
    public static void m15348b(Application application, EnvConfig envConfig) {
        String str;
        try {
            AbstractC14101b.m49813f(false);
            EnvEnum envEnum = EnvEnum.ONLINE;
            String str2 = AbstractC21585b.a.f63931a;
            if (envConfig != EnvConfig.ONLINE && envConfig == EnvConfig.TEST) {
                envEnum = EnvEnum.DAILY;
                str = AbstractC21585b.a.f63932b;
            } else {
                str = AbstractC21585b.a.f63931a;
            }
            AbstractC14101b.m49814g(envEnum);
            C14323e c14323e = new C14323e();
            c14323e.f42324e = str;
            c14323e.f42320a = AbstractC20679a.m66169c(application);
            c14323e.f42326g = "AliexpressAndroid";
            c14323e.f42327h = AbstractC8182a.m30839r(application);
            c14323e.f42338s = true;
            c14323e.f42336q = false;
            c14323e.f42340u = true;
            c14323e.f42329j = new C14321c(str, "gY/N3RlImWuG6/+0RqfXiwwZwkHoc5ENlRDfKksQqLUu/Sf6om/N8F2t1RbJ5Wj1WFY8PL3gmVacMNY2dWV6NA==");
            AbstractC14101b.m49808a(application, c14323e);
            WVAPI.setup();
            try {
                C20321h.init();
            } catch (Exception e11) {
                AbstractC8190i.m30865c(f12054a, "" + e11, new Object[0]);
            }
            C20570g.registerWvPackageAppConfig(new C20565b());
            C20567d.getInstance().init(application, true);
            AbstractC0317b.m1008a();
            WVPluginManager.registerPlugin("AECommonPlugin", (Class<? extends WVApiPlugin>) AliCommHybridPlugin.class, true);
            WVPluginManager.registerPlugin(WVUserTrack.PLUGINNAME, (Class<? extends WVApiPlugin>) WVUserTrack.class, true);
            WVPluginManager.registerPlugin("WVDevelopTool", (Class<? extends WVApiPlugin>) AEWVDevelopTool.class, true);
            WVPluginManager.registerPlugin("WVNative", (Class<? extends WVApiPlugin>) WVNativePlugin.class, true);
            WVPluginManager.registerPlugin("AlipayPlugin", (Class<? extends WVApiPlugin>) AlipayPlugin.class, true);
            WVPluginManager.registerPlugin("WVSelfPickUpPlugin", (Class<? extends WVApiPlugin>) WVSelfPickUpPlugin.class, true);
            m15350d();
            WVPluginManager.registerPlugin("WebAppInterface", (Class<? extends WVApiPlugin>) WebAppInterface.class, true);
            WVPluginManager.registerPlugin("AEAudio", (Class<? extends WVApiPlugin>) AEAudio.class, true);
            WVPluginManager.registerPlugin("FeatureTogglePlugin", (Class<? extends WVApiPlugin>) FeatureTogglePlugin.class, true);
            WVPluginManager.registerPlugin("LaunchStorePlugin", (Class<? extends WVApiPlugin>) AELaunchStorePlugin.class, true);
            MtopStatPlugin.register();
            AeMtopWvPlugin.register();
            AERNetworkWVPlugin.register();
            MtopStatPlugin.register();
            AeMtopWvPlugin.register();
            AERNetworkWVPlugin.register();
            if (AbstractC21585b.c.m69241e()) {
                C13871d.m49175c().m49177b(new C13844a(), C13871d.f41220e);
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("", th2, new Object[0]);
        }
    }

    /* renamed from: c */
    public static void m15349c(Application application, EnvConfig envConfig) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            m15348b(application, envConfig);
            return;
        }
        Thread thread = new Thread(new a(application, envConfig));
        thread.setName("thread_wv");
        thread.setPriority(10);
        thread.start();
    }

    /* renamed from: d */
    public static void m15350d() {
        WVCamera.setCameraI18nInfo(new b());
    }
}
