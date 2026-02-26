package com.aliexpress.app;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.webkit.WebView;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import androidx.view.C2149g0;
import androidx.webkit.C2875a;
import androidx.webkit.InterfaceC2876b;
import androidx.webkit.WebViewCompat;
import androidx.work.C2922a;
import androidx.work.InterfaceC2929h;
import cg.C3682a;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.aliexpress.aer.core.analytics.C4771c0;
import com.aliexpress.aer.core.analytics.C4827r;
import com.aliexpress.aer.core.analytics.C4834y;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.core.cookie.C4858h;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.core.mixer.feature.domain.AbstractC5110b;
import com.aliexpress.aer.core.mixer.p074ab.domain.MixerABUseCase;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.core.utils.C5293e;
import com.aliexpress.aer.module.push.analytics.presentation.C7052d;
import com.aliexpress.app.adjust.AdjustTracker;
import com.aliexpress.app.init.AerNetworkInit;
import com.aliexpress.app.init.C7716h;
import com.aliexpress.app.init.C7717i;
import com.aliexpress.app.init.C7730t;
import com.aliexpress.app.init.tasks.C7733a0;
import com.aliexpress.app.init.tasks.C7738d;
import com.aliexpress.app.init.tasks.C7743f0;
import com.aliexpress.app.tasks.C7825a;
import com.aliexpress.app.tasks.C7826a0;
import com.aliexpress.app.tasks.C7827b;
import com.aliexpress.app.tasks.C7828b0;
import com.aliexpress.app.tasks.C7829c;
import com.aliexpress.app.tasks.C7830c0;
import com.aliexpress.app.tasks.C7831d;
import com.aliexpress.app.tasks.C7832e;
import com.aliexpress.app.tasks.C7833f;
import com.aliexpress.app.tasks.C7834g;
import com.aliexpress.app.tasks.C7835h;
import com.aliexpress.app.tasks.C7836i;
import com.aliexpress.app.tasks.C7839l;
import com.aliexpress.app.tasks.C7840m;
import com.aliexpress.app.tasks.C7841n;
import com.aliexpress.app.tasks.C7842o;
import com.aliexpress.app.tasks.C7843p;
import com.aliexpress.app.tasks.C7844q;
import com.aliexpress.app.tasks.C7846s;
import com.aliexpress.app.tasks.C7847t;
import com.aliexpress.app.tasks.C7848u;
import com.aliexpress.app.tasks.C7849v;
import com.aliexpress.app.tasks.C7850w;
import com.aliexpress.app.tasks.C7852y;
import com.aliexpress.app.tasks.C7853z;
import com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask;
import com.aliexpress.app.tasks.MobileDataSendingInitializeTask;
import com.aliexpress.common.util.AbstractC7865g;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.C8174c;
import com.aliexpress.service.utils.AbstractC8183b;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import com.aliexpress.service.utils.AbstractC8194m;
import com.google.firebase.C12096f;
import com.yandex.mapkit.MapKitFactory;
import id0.C15376b;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import jp.C17531a;
import kh.C17768a;
import mp.AbstractC19201a;
import p035b7.AbstractC3313d;
import p035b7.C3314e;
import p163dq.C14074a;
import p196eq.C14286a;
import p307ip.C16853f;
import p364kf.C17759a;
import p374ku.C18778c;
import p374ku.InterfaceC18781f;
import p599s3.C21406a;
import p607sp.AbstractC21585b;
import p670v7.C22424e;
import p745xh.C22991a;
import p790yq.AbstractC23254a;
import p811zc.C23389d;
import p824zq.AbstractC23435a;
import pd0.AbstractC20154c;
import pd0.C20158g;
import pd0.InterfaceC20157f;
import pd0.InterfaceC20163l;
import rd0.C20763c;
import ru.aliexpress.buyer.core.p566ug.affiliate.C20885c;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.StartTimeContentProvider;
import ru.mail.libverify.api.AbstractC21064g;
import s20.C21385a;
import s30.C21415i;
import ss.AbstractC21591c;

/* loaded from: classes.dex */
public class AEApp extends BaseInitApplication implements BaseApplication.InterfaceC8159c, C2922a.c, InterfaceC20157f {

    /* renamed from: n */
    public static AEApp f23718n;

    /* renamed from: l */
    public List f23720l = new ArrayList();

    /* renamed from: m */
    public final C20158g f23721m = new C20158g();

    /* renamed from: k */
    public long f23719k = SystemClock.elapsedRealtime();

    /* renamed from: com.aliexpress.app.AEApp$a */
    public class C7668a extends BroadcastReceiver {
        public C7668a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C7940a c7940a = C7940a.f24493a;
            if (c7940a.mo29931b().m29914i() || c7940a.mo29931b().m29915j()) {
                EventCenter.m30729a().m30733e(EventBean.build(EventType.build("APP_SETTING_CHANGE", 500)));
            }
        }
    }

    /* renamed from: com.aliexpress.app.AEApp$b */
    public class C7669b implements InterfaceC2929h {
        public C7669b() {
        }

        @Override // androidx.work.InterfaceC2929h
        public void handleException(Throwable th2) {
            C21415i.m68740b().m68743e(th2);
        }
    }

    /* renamed from: com.aliexpress.app.AEApp$c */
    public static class C7670c extends AbstractC20154c {
        @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            super.onActivityCreated(activity, bundle);
            if (bundle == null) {
                C8174c.m30782d(activity);
            }
        }

        public C7670c() {
        }
    }

    /* renamed from: com.aliexpress.app.AEApp$d */
    public static class C7671d extends AbstractC20154c {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            super.onActivityCreated(activity, bundle);
            if (bundle == null && (activity instanceof InterfaceC1545s)) {
                ((InterfaceC1545s) activity).mo1130M(new InterfaceC1607b() { // from class: com.aliexpress.app.b
                    @Override // androidx.core.util.InterfaceC1607b
                    public final void accept(Object obj) {
                        C8174c.m30790l((Intent) obj);
                    }
                });
            }
        }

        public C7671d() {
        }
    }

    public AEApp() {
        AbstractC21585b.m69234a("30172683", "30172683", "AliexpressRuBuyer");
    }

    @Override // com.aliexpress.module.launcher.BaseInitApplication
    /* renamed from: E */
    public void mo29093E() {
        C16853f c16853f = C16853f.f49251a;
        c16853f.m55792g(this, this.f23719k);
        AbstractC8160a.m30720e(this);
        super.mo29093E();
        C21385a.m68666a(this);
        f23718n = this;
        c16853f.m55789d();
    }

    @Override // com.aliexpress.module.launcher.BaseInitApplication
    /* renamed from: F */
    public void mo29094F() {
        super.mo29094F();
        AbstractC21011s.m67327a().mo67293b("complete_app_init", "application", new ArrayList(), SystemClock.elapsedRealtime() - this.f23719k);
    }

    @Override // com.aliexpress.module.launcher.BaseInitApplication
    /* renamed from: G */
    public void mo29095G() {
        if (this.f24625h) {
            C7717i.m29170a(this);
            AerNetworkInit.m29141a(this);
            C4827r.m20169a(this);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f23719k;
        m29103P();
        AbstractC19201a.m61507a();
        TaskExecutor taskExecutor = new TaskExecutor(C17759a.m57847j());
        if (this.f24624g) {
            StartTimeContentProvider.INSTANCE.m67261a(this.f23719k);
            taskExecutor.m29121f(new C7847t(jElapsedRealtime));
        }
        taskExecutor.m29121f(new C7828b0());
        taskExecutor.m29121f(new C7830c0(this));
        taskExecutor.m29121f(new C7836i());
        taskExecutor.m29121f(new C7850w(this));
        taskExecutor.m29121f(new C7852y(this));
        taskExecutor.m29121f(new C7843p(this));
        taskExecutor.m29121f(new C7846s(this));
        taskExecutor.m29121f(new C7835h());
        taskExecutor.m29121f(new C7842o(this));
        taskExecutor.m29121f(new C7839l(this));
        taskExecutor.m29121f(new C7826a0());
        taskExecutor.m29121f(new C7825a(this));
        taskExecutor.m29121f(new C7831d(this));
        taskExecutor.m29121f(new C7832e(this));
        if (this.f24624g) {
            taskExecutor.m29121f(new C7849v());
            taskExecutor.m29121f(new C7841n(this));
            taskExecutor.m29121f(new C7840m(this));
        }
        taskExecutor.m29121f(new C7844q());
        taskExecutor.m29121f(new C7833f());
        taskExecutor.m29121f(new MobileDataSendingInitializeTask(this));
        taskExecutor.m29121f(new C7827b(this));
        taskExecutor.m29121f(new C7848u(this));
        taskExecutor.m29121f(new MixerTemplatePreloaderInitializeTask(this));
        taskExecutor.m29121f(new C7853z());
        taskExecutor.m29121f(new C7834g(this));
        taskExecutor.m29121f(new C7829c());
        taskExecutor.m29118c();
        if (this.f24624g) {
            m29108U();
        }
        AdjustTracker.m29135n(this);
        m29105R();
        C4858h.f17350a.m20255b();
        C17531a.m57273a();
        if (this.f24624g) {
            AbstractC7768j.m29251e(this);
            MixerABUseCase.m20469c();
            AbstractC5110b.m20934a().m20932c();
        }
        C14286a.m50428c().m50431b(this);
        AbstractC8190i.m30867e(AEApp.class.getSimpleName(), "====AEApp OnCreate Start====", new Object[0]);
        MapKitFactory.setApiKey("96b1464f-0c31-4291-96fe-e078a7459199");
        if (C5291c.m21522e().m21498c()) {
            C7733a0.f23814f.m29216b(this);
        }
        m29104Q();
        m29109V();
        AbstractC7768j.m29259m();
        C5293e.m21547a();
        AbstractC7768j.m29255i();
        AbstractC7768j.m29253g();
        if (this.f24624g) {
            AbstractC7768j.m29257k();
            C4855e.f17346a.m20250g().m20230k(null);
        }
        if (C17759a.m57840f()) {
            m29110W();
        }
        AbstractC8190i.m30867e(AEApp.class.getSimpleName(), "====AEApp OnCreate End====", new Object[0]);
    }

    /* renamed from: I */
    public void m29096I() {
        this.f23720l.add(new C17768a());
    }

    /* renamed from: J */
    public InterfaceC18781f m29097J() {
        return AbstractC23435a.m74175a();
    }

    /* renamed from: K */
    public IAppConfig m29098K() {
        C18778c c18778cM60428a = C18778c.m60427g().m60428a();
        AbstractC3313d.m14994b().m15769k(c18778cM60428a.mo30727e());
        return c18778cM60428a;
    }

    /* renamed from: L */
    public List m29099L() {
        return this.f23720l;
    }

    /* renamed from: M */
    public final String m29100M(String str) {
        String[] strArrSplit;
        if (!AbstractC8194m.m30886g(str) || !str.startsWith("web")) {
            return str;
        }
        String strM30848a = AbstractC8183b.m30848a(this);
        if (!AbstractC8194m.m30886g(strM30848a) || (strArrSplit = strM30848a.split(StringUtils.PROCESS_POSTFIX_DELIMITER)) == null || strArrSplit.length <= 1) {
            return str;
        }
        return strArrSplit[1] + "_" + str;
    }

    /* renamed from: N */
    public EnvConfig m29101N() {
        return EnvConfig.ONLINE;
    }

    /* renamed from: O */
    public C3314e.b m29102O() {
        return new C7769k();
    }

    /* renamed from: P */
    public void m29103P() {
        C12096f.m43490s(this);
        C22991a.f68269m.m72877L();
    }

    /* renamed from: Q */
    public final void m29104Q() {
        AbstractC21064g.m67483h(this);
    }

    /* renamed from: R */
    public final void m29105R() {
        m29107T();
        m29111X();
    }

    @Override // pd0.InterfaceC20157f
    /* renamed from: S */
    public void mo29106S(InterfaceC20163l interfaceC20163l) {
        this.f23721m.mo29106S(interfaceC20163l);
    }

    /* renamed from: T */
    public final void m29107T() {
        String strM30877d;
        if (Build.VERSION.SDK_INT < 28 || this.f24624g || (strM30877d = AbstractC8192k.m30877d(this)) == null) {
            return;
        }
        try {
            WebView.setDataDirectorySuffix(strM30877d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: U */
    public void m29108U() {
        m30690A(this);
        registerActivityLifecycleCallbacks(new C7670c());
        registerActivityLifecycleCallbacks(new C7671d());
        AppStartCallbacks appStartCallbacks = new AppStartCallbacks();
        registerActivityLifecycleCallbacks(appStartCallbacks);
        C2149g0.m10339l().mo1133U1().mo10257a(appStartCallbacks);
        C2149g0.m10339l().mo1133U1().mo10257a(AbstractC4750c.m19865a().m19816f());
        registerActivityLifecycleCallbacks(new C15376b());
        registerActivityLifecycleCallbacks(new C3682a());
        registerActivityLifecycleCallbacks(new C20763c());
        registerActivityLifecycleCallbacks(new C20885c());
        registerActivityLifecycleCallbacks(new C7052d());
        registerActivityLifecycleCallbacks(new C4834y());
        registerActivityLifecycleCallbacks(new C4771c0());
    }

    /* renamed from: V */
    public final void m29109V() {
        C21406a.m68717b(AbstractC8160a.m30717b()).m68719c(new C7668a(), new IntentFilter("country_changed_broadcast_event"));
    }

    /* renamed from: W */
    public final void m29110W() {
        C23389d.f69684a.m74025h().m19182b();
    }

    /* renamed from: X */
    public final void m29111X() {
        if (this.f24624g) {
            final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            WebViewCompat.m13565k(this, new C2875a.b(executorServiceNewSingleThreadExecutor).m13570a(), new WebViewCompat.InterfaceC2874c() { // from class: com.aliexpress.app.a
                @Override // androidx.webkit.WebViewCompat.InterfaceC2874c
                /* renamed from: a */
                public final void mo13566a(InterfaceC2876b interfaceC2876b) {
                    executorServiceNewSingleThreadExecutor.shutdown();
                }
            });
        }
    }

    @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8159c
    /* renamed from: a */
    public void mo29112a(Application application) {
        AbstractC8190i.m30867e(BaseInitApplication.f24623j, "onApplicationEnterBackground", new Object[0]);
        C14074a.m49734c().flush();
        AbstractC7865g.m29449c();
        AbstractC23254a.m73618b(false);
        C4093a.m17195n().m17210u();
        C7730t.f23807a.m29196g(this);
    }

    @Override // com.aliexpress.module.launcher.BaseInitApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        C4886a.m20335d(context, new C7716h());
        super.attachBaseContext(context);
        if (this.f24625h) {
            m29103P();
            new C7738d().mo29207d(this, null);
            new C7743f0().mo29207d(this, null);
            m29104Q();
            C7733a0.f23814f.m29216b(this);
        }
    }

    @Override // androidx.work.C2922a.c
    /* renamed from: b */
    public C2922a mo13754b() {
        return new C2922a.b().m13752b("ru.aliexpress.buyer").m13753c(new C7669b()).m13751a();
    }

    @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8159c
    /* renamed from: c */
    public void mo29113c(Application application) {
        AbstractC8190i.m30867e(BaseInitApplication.f24623j, "onApplicationEnterForeground", new Object[0]);
        AbstractC21591c.m69251a();
        C7730t.f23807a.m29194e(this);
        MixerABUseCase.m20470d(5000L);
        AbstractC5110b.m20934a().m20933d(5000L);
        C4855e.f17346a.m20250g().m20230k(null);
    }

    @Override // pd0.InterfaceC20157f
    /* renamed from: f0 */
    public void mo29114f0(InterfaceC20163l interfaceC20163l) {
        this.f23721m.mo29114f0(interfaceC20163l);
    }

    @Override // com.aliexpress.service.app.BaseCompatApplication, android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i11) {
        return new SharedPreferencesC7822p(super.getSharedPreferences(str, i11));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        try {
            C22424e.m71564s().m71567C();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        super.onTrimMemory(i11);
        onLowMemory();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i11, SQLiteDatabase.CursorFactory cursorFactory) {
        try {
            return super.openOrCreateDatabase(m29100M(str), i11, cursorFactory);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    @Override // com.aliexpress.service.app.BaseCompatApplication, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        this.f23721m.m64608b(intent);
        super.startActivity(intent);
        this.f23721m.m64607a(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i11, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        try {
            return super.openOrCreateDatabase(m29100M(str), i11, cursorFactory, databaseErrorHandler);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    @Override // com.aliexpress.service.app.BaseCompatApplication, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        this.f23721m.m64608b(intent);
        super.startActivity(intent, bundle);
        this.f23721m.m64607a(intent);
    }
}
