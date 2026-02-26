package com.p129ut.mini;

import android.app.Application;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.InterfaceC4241b;
import com.p129ut.mini.anti_cheat.AntiCheatTracker;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.p129ut.mini.crashhandler.UTMiniCrashHandler;
import com.p129ut.mini.exposure.TrackerManager;
import com.p129ut.mini.extend.TLogExtend;
import com.p129ut.mini.extend.UTExtendSwitch;
import com.p129ut.mini.extend.WindvaneExtend;
import com.p129ut.mini.internal.RealtimeDebugSwitch;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p129ut.mini.module.UTOperationStack;
import com.p129ut.mini.module.appstatus.UTAppBackgroundTimeoutDetector;
import com.p129ut.mini.module.appstatus.UTAppStatusRegHelper;
import com.p129ut.mini.module.plugin.UTPlugin;
import com.p129ut.mini.module.plugin.UTPluginMgr;
import com.p129ut.mini.module.process.AbsMultiProcessAdapter;
import com.p129ut.mini.module.process.MultiProcessManager;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17471u;
import p326j9.AbstractC17472v;
import p359k9.C17707a;
import p773y8.C23153a;
import p808z8.C23356g;
import p808z8.C23366q;

/* loaded from: classes.dex */
public class UTAnalytics {
    private static final String TAG = "UTAnalytics";

    /* renamed from: a */
    public static final /* synthetic */ int f39587a = 0;
    private UTTracker mDefaultTracker;
    private static UTAnalytics s_instance = new UTAnalytics();
    private static volatile boolean mInit = false;
    private static volatile boolean mInit4app = false;
    private static boolean mIsMainProcess = true;
    private Map<String, UTTracker> mTrackerMap = new HashMap();
    private HashMap<String, UTTracker> mAppkeyTrackMap = new HashMap<>();

    private UTAnalytics() {
    }

    private boolean checkInit() {
        if (!AnalyticsMgr.f14324g) {
            AbstractC17461k.m57063t("Please call setAppApplicationInstance() before call other method", new Object[0]);
        }
        return AnalyticsMgr.f14324g;
    }

    private Runnable createTransferLogTask(final Map<String, String> map) {
        return new Runnable() { // from class: com.ut.mini.UTAnalytics.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalyticsMgr.f14319b.mo17827W0(map);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public static UTAnalytics getInstance() {
        return s_instance;
    }

    private void initialize(Application application, IUTApplication iUTApplication, boolean z11) {
        setAppVersion(iUTApplication.getUTAppVersion());
        setChannel(iUTApplication.getUTChannel());
        if (iUTApplication.isAliyunOsSystem()) {
            getInstance().setToAliyunOsPlatform();
        }
        if (iUTApplication.isUTCrashHandlerDisable()) {
            UTMiniCrashHandler.getInstance().turnOff();
        } else {
            UTMiniCrashHandler.getInstance().turnOn(application.getApplicationContext());
            if (iUTApplication.getUTCrashCraughtListener() != null) {
                UTMiniCrashHandler.getInstance().setCrashCaughtListener(iUTApplication.getUTCrashCraughtListener());
            }
        }
        if (iUTApplication.isUTLogEnable()) {
            turnOnDebug();
        }
        if (!mInit || z11) {
            setRequestAuthentication(iUTApplication.getUTRequestAuthInstance());
        }
        mIsMainProcess = AbstractC17449a.m56996h(application.getApplicationContext());
        if (mInit) {
            return;
        }
        if (mIsMainProcess) {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            if (multiProcessAdapter != null) {
                try {
                    multiProcessAdapter.registerActivityLifecycleCallbacks();
                } catch (Exception e11) {
                    UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
                    e11.printStackTrace();
                }
            } else {
                UTAppStatusRegHelper.registeActivityLifecycleCallbacks(application);
            }
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppBackgroundTimeoutDetector.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTMI1010_2001Event.getInstance());
            UTAppStatusRegHelper.registerAppStatusCallbacks(new RealtimeDebugSwitch());
            UTAppStatusRegHelper.registerAppStatusCallbacks(UTAppLaunch.getInstance());
            AntiCheatTracker.getInstance().init(application);
            TrackerManager.getInstance().init(application);
        }
        if (mIsMainProcess) {
            RepeatExposurePageMgr.getInstance().init();
        }
    }

    private void setAppVersion(String str) {
        AnalyticsMgr.m17767K(str);
    }

    private void setChannel(final String str) {
        AnalyticsMgr.m17768L(str);
        try {
            AnalyticsMgr.f14321d.m17804a(new Runnable() { // from class: com.ut.mini.UTAnalytics.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC17471u.m57092b(C23153a.m73312c().m73314b(), "channel", str);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void setDisableWindvane(boolean z11) {
        UTExtendSwitch.bWindvaneExtend = !z11;
    }

    private void setRequestAuthentication(IUTRequestAuthentication iUTRequestAuthentication) {
        String appkey;
        boolean zIsEncode;
        String authcode;
        boolean z11 = false;
        AbstractC17461k.m57056m(TAG, "[setRequestAuthentication] start...", C17707a.m57663b().m57664a(), Boolean.valueOf(AnalyticsMgr.f14324g));
        if (iUTRequestAuthentication == null) {
            throw new NullPointerException("签名不能为空!");
        }
        if (iUTRequestAuthentication instanceof UTSecurityThridRequestAuthentication) {
            UTSecurityThridRequestAuthentication uTSecurityThridRequestAuthentication = (UTSecurityThridRequestAuthentication) iUTRequestAuthentication;
            appkey = uTSecurityThridRequestAuthentication.getAppkey();
            authcode = uTSecurityThridRequestAuthentication.getAuthcode();
            zIsEncode = false;
            z11 = true;
        } else {
            if (!(iUTRequestAuthentication instanceof UTBaseRequestAuthentication)) {
                throw new IllegalArgumentException("此签名方式暂不支持!请使用 UTSecuritySDKRequestAuthentication 或 UTBaseRequestAuthentication 设置签名!");
            }
            UTBaseRequestAuthentication uTBaseRequestAuthentication = (UTBaseRequestAuthentication) iUTRequestAuthentication;
            appkey = uTBaseRequestAuthentication.getAppkey();
            String appSecret = uTBaseRequestAuthentication.getAppSecret();
            zIsEncode = uTBaseRequestAuthentication.isEncode();
            authcode = appSecret;
        }
        C23153a.m73312c().m73320i(appkey);
        AnalyticsMgr.m17770N(z11, zIsEncode, appkey, authcode);
    }

    private void setSessionTimeoutAfcId() {
        try {
            if (TextUtils.isEmpty(getDefaultTracker().getGlobalProperty("_afc_id"))) {
                return;
            }
            getDefaultTracker().setGlobalProperty("_afc_id", "afc_launch^" + C23153a.m73312c().m73314b().getPackageName() + "^1012_Initiactive^" + UUID.randomUUID().toString() + "_" + System.currentTimeMillis());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void turnOffCrashHandler() {
        UTMiniCrashHandler.getInstance().turnOff();
    }

    private void turnOnDebug() {
        AnalyticsMgr.m17773Q();
    }

    public void dispatchLocalHits() {
        if (checkInit()) {
            AnalyticsMgr.f14321d.m17804a(new Runnable() { // from class: com.ut.mini.UTAnalytics.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f14319b.mo17811E();
                    } catch (RemoteException e11) {
                        e11.printStackTrace();
                    }
                }
            });
        }
    }

    public synchronized UTTracker getDefaultTracker() throws IllegalAccessException, InstantiationException {
        if (TextUtils.isEmpty(C23153a.m73312c().m73313a())) {
            Log.e(TAG, "getDefaultTracker error,must call setRequestAuthentication method first");
            try {
                throw new RuntimeException("getDefaultTracker error,must call setRequestAuthentication method first");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (this.mDefaultTracker == null) {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            UTTracker uTTrackerNewInstance = null;
            Class subProcessUTTrackerClass = multiProcessAdapter != null ? multiProcessAdapter.isUiSubProcess() ? multiProcessAdapter.getSubProcessUTTrackerClass() : UTTracker.class : null;
            if (subProcessUTTrackerClass == null) {
                subProcessUTTrackerClass = UTTracker.class;
            }
            try {
                uTTrackerNewInstance = subProcessUTTrackerClass.newInstance();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            if (uTTrackerNewInstance == null) {
                this.mDefaultTracker = new UTTracker();
            } else {
                this.mDefaultTracker = uTTrackerNewInstance;
            }
        }
        return this.mDefaultTracker;
    }

    public String getOperationHistory(int i11, String str) {
        return UTOperationStack.getInstance().getOperationHistory(i11, str);
    }

    public synchronized UTTracker getTracker(String str) {
        if (AbstractC17472v.m57098f(str)) {
            throw new IllegalArgumentException("TrackId is null");
        }
        if (this.mTrackerMap.containsKey(str)) {
            return this.mTrackerMap.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.setTrackId(str);
        this.mTrackerMap.put(str, uTTracker);
        return uTTracker;
    }

    public synchronized UTTracker getTrackerByAppkey(String str) {
        if (AbstractC17472v.m57098f(str)) {
            throw new IllegalArgumentException("appkey is null");
        }
        if (this.mAppkeyTrackMap.containsKey(str)) {
            return this.mAppkeyTrackMap.get(str);
        }
        UTTracker uTTracker = new UTTracker();
        uTTracker.setAppKey(str);
        this.mAppkeyTrackMap.put(str, uTTracker);
        return uTTracker;
    }

    public boolean isInit() {
        return mInit;
    }

    public void registerPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().registerPlugin(uTPlugin);
    }

    public void registerWindvane() {
        WindvaneExtend.registerWindvane(mInit);
    }

    @Deprecated
    public void saveCacheDataToLocal() {
        if (checkInit()) {
            AnalyticsMgr.f14321d.m17804a(new Runnable() { // from class: com.ut.mini.UTAnalytics.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalyticsMgr.f14319b.mo17843m1();
                    } catch (RemoteException e11) {
                        e11.printStackTrace();
                    }
                }
            });
        }
    }

    public String selfCheck(String str) {
        if (!checkInit()) {
            return "local not init";
        }
        InterfaceC4241b interfaceC4241b = AnalyticsMgr.f14319b;
        if (interfaceC4241b == null) {
            return "not bind remote service，waitting 10 second";
        }
        try {
            return interfaceC4241b.mo17832d0(str);
        } catch (RemoteException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public void sessionTimeout() {
        C23366q.m73978e().m73984g();
        setSessionTimeoutAfcId();
        AnalyticsMgr.m17771O(new HashMap());
        AnalyticsMgr.m17766J();
    }

    public synchronized void setAppApplicationInstance(Application application, IUTApplication iUTApplication) {
        try {
        } finally {
        }
        if (mInit4app) {
            return;
        }
        if (application == null || iUTApplication == null || application.getBaseContext() == null) {
            throw new IllegalArgumentException("application and callback must not be null");
        }
        C23153a.m73312c().m73321j(application.getBaseContext());
        UTAppLaunch.checkFirstLaunch(application);
        C23356g.m73929d().m73932e();
        TLogExtend.registerTLog();
        AnalyticsMgr.m17763G(application);
        initialize(application, iUTApplication, true);
        registerWindvane();
        mInit = true;
        mInit4app = true;
        UTSystemLaunch.sendBootTime(application);
    }

    public synchronized void setAppApplicationInstance4sdk(Application application, IUTApplication iUTApplication) {
        try {
        } finally {
        }
        if (mInit) {
            return;
        }
        if (application == null || iUTApplication == null || application.getBaseContext() == null) {
            throw new IllegalArgumentException("application and callback must not be null");
        }
        C23153a.m73312c().m73321j(application.getBaseContext());
        UTAppLaunch.checkFirstLaunch(application);
        C23356g.m73929d().m73932e();
        TLogExtend.registerTLog();
        AnalyticsMgr.m17763G(application);
        initialize(application, iUTApplication, false);
        registerWindvane();
        mInit = true;
        UTSystemLaunch.sendBootTime(application);
    }

    public void setToAliyunOsPlatform() {
        C23153a.m73312c().m73323l();
    }

    public void transferLog(Map<String, String> map) {
        if (checkInit()) {
            AnalyticsMgr.f14321d.m17804a(createTransferLogTask(map));
        }
    }

    public void turnOffAutoPageTrack() {
        UTPageHitHelper.getInstance().turnOffAutoPageTrack();
    }

    public void turnOffRealTimeDebug() {
        AnalyticsMgr.m17772P();
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        AnalyticsMgr.m17774R(map);
    }

    public void unregisterPlugin(UTPlugin uTPlugin) {
        UTPluginMgr.getInstance().unregisterPlugin(uTPlugin);
    }

    public void updateSessionProperties(Map<String, String> map) {
        AnalyticsMgr.m17775S(map);
    }

    @Deprecated
    public void updateUserAccount(String str, String str2) {
        if (AbstractC17461k.m57057n()) {
            throw new Exception("this interface is Deprecated，please call UTAnalytics.getInstance().updateUserAccount(String aUsernick, String aUserid,String openid)");
        }
        updateUserAccount(str, str2, null);
    }

    public void userRegister(String str) {
        if (AbstractC17472v.m57098f(str)) {
            throw new IllegalArgumentException("Usernick can not be null or empty!");
        }
        getDefaultTracker().send(new UTOriginalCustomHitBuilder("UT", 1006, str, null, null, null).build());
    }

    public void updateUserAccount(String str, String str2, String str3) {
        AnalyticsMgr.m17776T(str, str2, str3);
        if (AbstractC17472v.m57098f(str)) {
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1007, str, str2, null, null);
        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
        getInstance().getDefaultTracker().send(uTOriginalCustomHitBuilder.build());
    }
}
