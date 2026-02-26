package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.UCAsyncTask;
import com.p125uc.webview.export.internal.setup.UCSubSetupTask;
import com.p125uc.webview.export.internal.utility.C13250b;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13261m;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.utility.SetupTask;
import java.io.File;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.o */
/* loaded from: classes5.dex */
public class C13216o extends SetupTask {

    /* renamed from: a */
    private static C13216o f39329a;

    /* renamed from: b */
    private static Stack<UCSetupTask> f39330b = new Stack<>();

    /* renamed from: c */
    private AbstractC13213l f39331c;

    /* renamed from: d */
    private AbstractC13213l f39332d;

    /* renamed from: e */
    private AbstractC13213l f39333e;

    /* renamed from: f */
    private AbstractC13213l f39334f;

    /* renamed from: g */
    private Context f39335g;

    /* renamed from: h */
    private UCElapseTime f39336h;

    /* renamed from: i */
    private UCSetupException f39337i;

    /* renamed from: j */
    private UCSetupTask f39338j;

    /* renamed from: k */
    private ValueCallback<AbstractC13213l> f39339k;

    /* renamed from: l */
    private ValueCallback<AbstractC13213l> f39340l;

    /* renamed from: m */
    private List<AbstractC13171ax> f39341m;

    /* renamed from: n */
    private boolean f39342n = false;

    /* renamed from: o */
    private final ValueCallback<AbstractC13213l> f39343o = new C13217p(this);

    /* renamed from: p */
    private final ValueCallback<AbstractC13213l> f39344p = new C13222u(this);

    /* renamed from: q */
    private final ValueCallback<AbstractC13213l> f39345q = new C13223v(this);

    /* renamed from: r */
    private final ValueCallback<AbstractC13213l> f39346r = new C13224w(this);

    /* renamed from: s */
    private final ValueCallback<AbstractC13213l> f39347s = new C13151ad(this);

    /* renamed from: t */
    private Object f39348t = new Object();

    /* renamed from: u */
    private C13176bb f39349u = null;

    private C13216o() {
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC13213l m47134f(C13216o c13216o) {
        c13216o.f39331c = null;
        return null;
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC13213l m47138i(C13216o c13216o) {
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_CREATE_DELAY_SEARE_CORE_FILE_TASK_PV);
        AbstractC13213l abstractC13213lM47117a = c13216o.m47117a(new C13165ar(), "ShareCoreSearchCoreFileTask");
        abstractC13213lM47117a.setParent(UCSetupTask.getRoot());
        return abstractC13213lM47117a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        AbstractC13213l abstractC13213lM47126b;
        AbstractC13213l abstractC13213lM47118a;
        AbstractC13213l abstractC13213lM47126b2;
        AbstractC13213l abstractC13213lM47118a2;
        C13233b.m47169a(5);
        this.f39336h = new UCElapseTime();
        ((SetupTask) setup(UCCore.OPTION_UCM_ZIP_DIR, (Object) null)).setup(UCCore.OPTION_USE_SDK_SETUP, (Object) Boolean.TRUE);
        setupGlobalOnce();
        onEvent(UCCore.EVENT_STAT, (ValueCallback) new C13219r(this, getCallback(UCCore.EVENT_STAT)));
        callbackStat(new Pair<>(IWaStat.SETUP_START, null));
        if (C13264p.m47405b(C13264p.m47379a(this.mOptions, UCCore.OPTION_USE_SYSTEM_WEBVIEW))) {
            f39330b.push(null);
        }
        C13233b.m47169a(287);
        this.f39335g = (Context) getOption(UCCore.OPTION_CONTEXT);
        this.f39340l = new UCAsyncTask.C13144a();
        this.f39339k = new UCSubSetupTask.C13146a();
        C13153af.m47018a(this.mOptions);
        if (!C13264p.m47405b(C13264p.m47379a(this.mOptions, UCCore.OPTION_USE_SYSTEM_WEBVIEW))) {
            Log.m47245i("SdkSetupTask", "force to use system webview");
            m47126b((AbstractC13213l) new C13175ba()).start();
        } else if (C13264p.m47392a(this.mOptions)) {
            Log.m47245i("SdkSetupTask", "isThickSDK");
            C13233b.m47169a(314);
            String str = (String) this.mOptions.get(UCCore.OPTION_UCM_KRL_DIR);
            String str2 = (String) this.mOptions.get(UCCore.OPTION_SO_FILE_PATH);
            String str3 = (String) this.mOptions.get(UCCore.OPTION_RES_FILE_PATH);
            String str4 = (String) this.mOptions.get(UCCore.OPTION_UCM_ZIP_FILE);
            String str5 = C13264p.m47395a(str) ? str2 : str;
            if (C13261m.m47359b(this.f39335g, this.mOptions)) {
                String str6 = C13261m.m47340a().soDirPath;
                C13233b.m47169a(509);
                abstractC13213lM47126b2 = m47117a(m47141b(), str6);
                C13233b.m47169a(510);
                abstractC13213lM47126b2.setUCM(C13261m.m47340a());
                C13233b.m47171a(500, "1");
            } else if (!C13264p.m47395a(str5)) {
                abstractC13213lM47126b2 = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) m47117a(new C13176bb(), C13157aj.m47030a(str5)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) str2)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) str3)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) str);
            } else if (C13264p.m47395a(str4)) {
                abstractC13213lM47126b2 = null;
            } else {
                abstractC13213lM47126b2 = (AbstractC13213l) m47117a(new C13174b(), str4).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) str4);
                if (C13264p.m47393a((Boolean) this.mOptions.get(UCCore.OPTION_FIRST_USE_SYSTEM_WEBVIEW))) {
                    Log.m47245i("SdkSetupTask", "first use system webview for unzip in thick");
                    this.f39334f = abstractC13213lM47126b2;
                    abstractC13213lM47126b2 = m47126b((AbstractC13213l) new C13175ba());
                }
            }
            if (C13261m.m47352a(this.f39335g, this.mOptions) && (abstractC13213lM47118a2 = m47118a(abstractC13213lM47126b2, true)) != null) {
                abstractC13213lM47126b2 = abstractC13213lM47118a2;
            }
            C13233b.m47169a(315);
            if (abstractC13213lM47126b2 != null) {
                C13233b.m47169a(291);
                abstractC13213lM47126b2.start();
            } else {
                if (this.f39331c == null) {
                    throw new UCSetupException(3017, "At least 1 of OPTION_SO_FILE_PATH |OPTION_UCM_KRL_DIR |OPTION_UCM_UPD_URL  should be given.");
                }
                C13233b.m47169a(291);
                m47117a(new C13176bb(), "").start();
            }
            SDKFactory.m46936c("Thick SDK");
        } else {
            C13233b.m47169a(288);
            C13233b.m47169a(141);
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_NEW_DEF_TASK);
            String str7 = (String) this.mOptions.get(UCCore.OPTION_DEX_FILE_PATH);
            if (C13261m.m47359b(this.f39335g, this.mOptions)) {
                abstractC13213lM47126b = m47117a((AbstractC13213l) new C13182bh().setUCM(C13261m.m47340a()), (String) C13261m.m47340a().coreImplModule.second);
                C13233b.m47171a(500, "1");
            } else if (C13264p.m47395a(str7)) {
                String str8 = (String) this.mOptions.get(UCCore.OPTION_UCM_ZIP_FILE);
                if (C13264p.m47395a(str8)) {
                    String str9 = (String) this.mOptions.get(UCCore.OPTION_UCM_LIB_DIR);
                    if (C13264p.m47395a(str9)) {
                        String str10 = (String) this.mOptions.get(UCCore.OPTION_UCM_KRL_DIR);
                        if (C13264p.m47395a(str10)) {
                            String str11 = (String) this.mOptions.get(UCCore.OPTION_UCM_CFG_FILE);
                            abstractC13213lM47126b = !C13264p.m47395a(str11) ? (AbstractC13213l) m47117a(new C13182bh(), str11).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) str11) : null;
                        } else {
                            abstractC13213lM47126b = (AbstractC13213l) m47117a(new C13182bh(), str10).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) str10);
                        }
                    } else {
                        this.mOptions.get(UCCore.OPTION_FORBID_GEN_REPAIR_DIR);
                        abstractC13213lM47126b = (AbstractC13213l) m47117a(new C13182bh(), str9).setup(UCCore.OPTION_UCM_LIB_DIR, (Object) str9);
                    }
                } else {
                    abstractC13213lM47126b = (AbstractC13213l) m47117a(new C13174b(), str8).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) str8);
                    if (C13264p.m47393a((Boolean) this.mOptions.get(UCCore.OPTION_FIRST_USE_SYSTEM_WEBVIEW))) {
                        Log.m47245i("SdkSetupTask", "first use system webview for unzip");
                        this.f39334f = abstractC13213lM47126b;
                        abstractC13213lM47126b = m47126b((AbstractC13213l) new C13175ba());
                    }
                }
            } else {
                abstractC13213lM47126b = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) m47117a(new C13182bh(), str7).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) str7)).setup(UCCore.OPTION_SO_FILE_PATH, getOption(UCCore.OPTION_SO_FILE_PATH))).setup(UCCore.OPTION_RES_FILE_PATH, getOption(UCCore.OPTION_RES_FILE_PATH));
            }
            if (C13261m.m47352a(this.f39335g, this.mOptions) && (abstractC13213lM47118a = m47118a(abstractC13213lM47126b, C13264p.m47393a((Boolean) getOption(UCCore.OPTION_SKIP_OLD_KERNEL)))) != null) {
                abstractC13213lM47126b = abstractC13213lM47118a;
            }
            C13233b.m47169a(142);
            AbstractC13213l abstractC13213lM47133e = CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE.equals(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY)) ? m47133e() : null;
            Log.m47241d("SdkSetupTask", "mUpdateTask: " + this.f39331c + " shareCoreTask: " + abstractC13213lM47133e);
            C13233b.m47169a(289);
            if (abstractC13213lM47126b != null) {
                if (this.f39331c != null && abstractC13213lM47133e != null) {
                    m47123a(abstractC13213lM47133e);
                    f39330b.push(abstractC13213lM47133e);
                }
                C13233b.m47169a(290);
                abstractC13213lM47126b.start();
            } else if (this.f39331c != null) {
                C13233b.m47169a(290);
                m47117a(new C13182bh(), "").start();
            } else {
                if (abstractC13213lM47133e == null) {
                    throw new UCSetupException(3017, "At least 1 of OPTION_DEX_FILE_PATH|OPTION_UCM_LIB_DIR|OPTION_UCM_KRL_DIR|OPTION_UCM_CFG_FILE|OPTION_UCM_UPD_URL and CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY should be given.");
                }
                m47123a(abstractC13213lM47133e);
                C13233b.m47169a(290);
                abstractC13213lM47133e.start();
            }
        }
        C13233b.m47169a(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public AbstractC13213l m47133e() {
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_NEW_SC_TASK);
        return (AbstractC13213l) m47117a(new C13164aq(), "ShareCoreSdcardSetupTask").setup(UCCore.OPTION_SHARE_CORE_SETUP_TASK_FLAG, (Object) Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m47135f() {
        try {
            if (UCSetupTask.getTotalLoadedUCM().coreType != 2) {
                C13250b.m47273c();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            SDKFactory.m46936c(SDKFactory.m46923a(UCSetupTask.getTotalLoadedUCM().ucmPackageInfo, (String) getOption(UCCore.OPTION_LOAD_POLICY)));
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            C13258j.m47317a((String) getOption(UCCore.OPTION_LOAD_SHARE_CORE_HOST));
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public AbstractC13213l m47126b(AbstractC13213l abstractC13213l) {
        ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) abstractC13213l.setParent(this)).setOptions(this.mOptions)).onEvent(UCCore.LEGACY_EVENT_SETUP, (ValueCallback) this.f39340l)).onEvent("load", (ValueCallback) this.f39340l)).onEvent(UCCore.LEGACY_EVENT_INIT, (ValueCallback) this.f39340l)).onEvent(UCCore.LEGACY_EVENT_SWITCH, (ValueCallback) this.f39340l)).onEvent(UCCore.EVENT_STAT, (ValueCallback) this.f39339k)).onEvent("success", (ValueCallback) this.f39343o)).onEvent(UCCore.EVENT_EXCEPTION, (ValueCallback) this.f39344p);
        return abstractC13213l;
    }

    /* renamed from: a */
    public static synchronized C13216o m47120a() {
        try {
            if (f39329a == null) {
                C13233b.m47169a(327);
                f39329a = new C13216o();
                C13233b.m47169a(331);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f39329a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private AbstractC13213l m47117a(AbstractC13213l abstractC13213l, String str) {
        ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) m47126b(abstractC13213l).setup(UCCore.OPTION_DEX_FILE_PATH, (Object) null)).setup(UCCore.OPTION_SO_FILE_PATH, (Object) null)).setup(UCCore.OPTION_RES_FILE_PATH, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) null)).setup(UCCore.OPTION_UCM_LIB_DIR, (Object) null)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) null)).setup(UCCore.OPTION_UCM_CFG_FILE, (Object) null);
        if (!C13264p.m47395a(str)) {
            C13157aj setupCrashImprover = abstractC13213l.getSetupCrashImprover(getContext(), str);
            ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) abstractC13213l.onEvent("start", (ValueCallback) setupCrashImprover.f39172b)).onEvent(UCCore.EVENT_DIE, (ValueCallback) setupCrashImprover.f39173c)).onEvent("crash_none", (ValueCallback) null)).onEvent("crash_seen", (ValueCallback) null)).onEvent("crash_repeat", (ValueCallback) this.f39345q);
        }
        return abstractC13213l;
    }

    /* renamed from: b */
    public final C13176bb m47141b() {
        if (this.f39349u == null) {
            synchronized (this.f39348t) {
                try {
                    if (this.f39349u == null) {
                        this.f39349u = new C13176bb();
                    }
                } finally {
                }
            }
        }
        return this.f39349u;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03cb A[Catch: all -> 0x03d3, TryCatch #10 {all -> 0x03d3, blocks: (B:157:0x03c1, B:159:0x03cb, B:165:0x03d6, B:167:0x03e0, B:171:0x03ee, B:173:0x03fd), top: B:248:0x03c1, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e0 A[Catch: all -> 0x03d3, TryCatch #10 {all -> 0x03d3, blocks: (B:157:0x03c1, B:159:0x03cb, B:165:0x03d6, B:167:0x03e0, B:171:0x03ee, B:173:0x03fd), top: B:248:0x03c1, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03fd A[Catch: all -> 0x03d3, TRY_LEAVE, TryCatch #10 {all -> 0x03d3, blocks: (B:157:0x03c1, B:159:0x03cb, B:165:0x03d6, B:167:0x03e0, B:171:0x03ee, B:173:0x03fd), top: B:248:0x03c1, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x047e A[Catch: all -> 0x04a5, TRY_LEAVE, TryCatch #3 {all -> 0x04a5, blocks: (B:180:0x047a, B:182:0x047e), top: B:236:0x047a, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04b3 A[Catch: all -> 0x04df, TRY_LEAVE, TryCatch #19 {all -> 0x04df, blocks: (B:190:0x04af, B:192:0x04b3), top: B:265:0x04af, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04f1 A[Catch: all -> 0x0503, TryCatch #2 {all -> 0x0503, blocks: (B:197:0x04e5, B:199:0x04f1, B:201:0x04f5), top: B:234:0x04e5, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0513 A[Catch: all -> 0x051a, TRY_LEAVE, TryCatch #14 {all -> 0x051a, blocks: (B:209:0x050f, B:211:0x0513), top: B:256:0x050f, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x052a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0180 A[Catch: all -> 0x00ed, TryCatch #8 {all -> 0x00ed, blocks: (B:25:0x00a6, B:27:0x00b0, B:29:0x00de, B:32:0x00e5, B:33:0x00ec, B:36:0x00f0, B:38:0x00f7, B:40:0x0117, B:43:0x011e, B:44:0x0125, B:45:0x0126, B:47:0x0134, B:49:0x0154, B:52:0x015b, B:53:0x0162, B:54:0x0163, B:59:0x0180, B:60:0x018a, B:56:0x0171), top: B:245:0x00a6, outer: #16 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m47128b(com.p125uc.webview.export.internal.setup.C13216o r28, com.p125uc.webview.export.internal.setup.UCMRunningInfo r29) {
        /*
            Method dump skipped, instructions count: 1359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13216o.m47128b(com.uc.webview.export.internal.setup.o, com.uc.webview.export.internal.setup.UCMRunningInfo):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m47140a(String str, Callable<Boolean> callable) {
        AbstractC13213l abstractC13213l = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) new C13199by().setParent(UCSetupTask.getRoot())).setOptions(this.mOptions)).setup(UCCore.OPTION_UCM_ZIP_DIR, (Object) null)).setup(UCCore.OPTION_UCM_ZIP_FILE, (Object) null);
        Boolean bool = Boolean.TRUE;
        AbstractC13213l abstractC13213l2 = (AbstractC13213l) ((AbstractC13213l) abstractC13213l.setup(UCCore.OPTION_USE_SDK_SETUP, (Object) bool)).setup(UCCore.OPTION_CHECK_MULTI_CORE, (Object) bool);
        Object c13146a = this.f39339k;
        if (c13146a == null) {
            c13146a = new UCSubSetupTask.C13146a();
        }
        AbstractC13213l abstractC13213l3 = (AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) abstractC13213l2.onEvent(UCCore.EVENT_STAT, (ValueCallback) c13146a)).onEvent(UCCore.LEGACY_EVENT_SWITCH, (ValueCallback) this.f39347s)).onEvent(UCCore.EVENT_DOWNLOAD_EXCEPTION, (ValueCallback) new C13150ac(this))).onEvent(UCCore.EVENT_DOWNLOAD_FILE_DELETE, (ValueCallback) new C13149ab(this, str))).onEvent(UCCore.EVENT_UPDATE_PROGRESS, (ValueCallback) new C13148aa(this));
        this.f39332d = abstractC13213l3;
        this.f39331c = abstractC13213l3;
        if (callable != null) {
            abstractC13213l3.setup(UCCore.OPTION_DOWNLOAD_CHECKER, (Object) callable);
        }
        if (!C13264p.m47395a(str)) {
            this.f39331c.setup(UCCore.OPTION_UCM_UPD_URL, (Object) str);
        }
        if (CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE.equals(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY))) {
            this.f39331c.onEvent(UCCore.EVENT_UPDATE_SHARE_CORE, (ValueCallback) this.f39346r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private AbstractC13213l m47118a(AbstractC13213l abstractC13213l, boolean z11) {
        String str = (String) getOption(UCCore.OPTION_UCM_UPD_URL);
        if (C13264p.m47395a(str)) {
            return null;
        }
        m47140a((String) getOption(UCCore.OPTION_UCM_UPD_URL), (Callable<Boolean>) null);
        try {
            File fileM47376a = C13264p.m47376a(this.f39335g, "updates");
            if (fileM47376a.list().length > 0) {
                if (z11) {
                    String sourceHash = UCCyclone.getSourceHash(str);
                    String[] list = fileM47376a.list();
                    Log.m47241d("SdkSetupTask", "hashcode: " + sourceHash + " list: " + list);
                    for (String str2 : list) {
                        if (!str2.equals(sourceHash)) {
                        }
                    }
                    return null;
                }
                IWaStat.WaStat.stat(IWaStat.SHARE_CORE_NEW_UPD_TASK);
                this.f39342n = true;
                if (abstractC13213l != null) {
                    f39330b.push(abstractC13213l);
                }
                String absolutePath = fileM47376a.getAbsolutePath();
                if (z11 || fileM47376a.list().length > 1) {
                    absolutePath = new File(fileM47376a, UCCyclone.getSourceHash(str)).getAbsolutePath();
                }
                return (AbstractC13213l) ((AbstractC13213l) m47117a(C13264p.m47420f() ? new C13176bb() : new C13182bh(), absolutePath).setup(UCCore.OPTION_CHECK_DECOMPRESS_FINISH, (Object) Boolean.TRUE)).setup(UCCore.OPTION_UCM_KRL_DIR, (Object) absolutePath);
            }
        } catch (Exception e11) {
            Log.m47241d("SdkSetupTask", "UCMPackageInfo.getUpdateRoot exception: " + e11);
        }
        return null;
    }

    /* renamed from: a */
    private void m47123a(AbstractC13213l abstractC13213l) {
        IWaStat.WaStat.stat(IWaStat.SHARE_CORE_FAULT_TOLERANCE_TASK);
        AbstractC13213l abstractC13213lM47117a = (C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_KRL_DIR)) && C13264p.m47395a(UCCore.getParam(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_BAK_ZIP_FPATH))) ? null : m47117a(new C13163ap(), "ShareCoreFaultToleranceTask");
        if (abstractC13213lM47117a != null) {
            f39330b.push(abstractC13213lM47117a);
            abstractC13213l.onEvent(UCCore.EVENT_DELAY_SEARCH_CORE_FILE, (ValueCallback) new C13227z(this));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m47124a(C13216o c13216o, UCMRunningInfo uCMRunningInfo) {
        c13216o.setLoadedUCM(uCMRunningInfo);
        c13216o.setTotalLoadedUCM(uCMRunningInfo);
        SDKFactory.f38984h = uCMRunningInfo.loadType;
        Log.m47241d("SdkSetupTask", "initLoadUcm sLoadType: " + SDKFactory.f38984h + ", isShareCore:" + uCMRunningInfo.isShareCore);
        if (uCMRunningInfo.isShareCore) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_SDCARD_SETUP_SUCCESS);
        }
        if (uCMRunningInfo.isOldExtraKernel) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_OLD_KERNAL_SETUP_SUCCESS);
        }
        if (uCMRunningInfo.isFirstTimeOdex) {
            IWaStat.WaStat.stat(IWaStat.SHARE_CORE_FIRST_KERNAL_SETUP_SUCCESS);
        }
    }
}
