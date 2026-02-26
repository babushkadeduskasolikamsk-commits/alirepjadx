package com.p125uc.webview.export.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.InitCallback;
import com.p125uc.webview.export.extension.NotAvailableUCListener;
import com.p125uc.webview.export.extension.SettingKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.extension.UCSettings;
import com.p125uc.webview.export.internal.android.C13118b;
import com.p125uc.webview.export.internal.android.C13122f;
import com.p125uc.webview.export.internal.android.C13133q;
import com.p125uc.webview.export.internal.android.C13137u;
import com.p125uc.webview.export.internal.android.CookieManagerAndroid;
import com.p125uc.webview.export.internal.android.WebViewAndroid;
import com.p125uc.webview.export.internal.interfaces.CommonDef;
import com.p125uc.webview.export.internal.interfaces.ICookieManager;
import com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions;
import com.p125uc.webview.export.internal.interfaces.IGlobalSettings;
import com.p125uc.webview.export.internal.interfaces.IMimeTypeMap;
import com.p125uc.webview.export.internal.interfaces.IPreloadManager;
import com.p125uc.webview.export.internal.interfaces.IServiceWorkerController;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebStorage;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.p126cd.C13141a;
import com.p125uc.webview.export.internal.p127uc.C13230b;
import com.p125uc.webview.export.internal.p127uc.CoreFactory;
import com.p125uc.webview.export.internal.p127uc.p128wa.C13234a;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.setup.C13175ba;
import com.p125uc.webview.export.internal.setup.C13194bt;
import com.p125uc.webview.export.internal.setup.UCMRunningInfo;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.setup.UCSetupTask;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import com.p125uc.webview.export.utility.SetupTask;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes5.dex */
public final class SDKFactory {

    /* renamed from: a */
    public static NotAvailableUCListener f38977a = null;

    /* renamed from: b */
    public static ValueCallback<Pair<String, HashMap<String, String>>> f38978b = null;

    /* renamed from: g */
    public static String f38983g = null;

    @Reflection
    public static final int getCoreType = 10020;

    @Reflection
    public static final int getGlobalSettings = 10022;

    @Reflection
    public static final int handlePerformanceTests = 10030;

    /* renamed from: i */
    public static InitCallback f38985i = null;

    @Reflection
    public static final int isInited = 10010;

    @Reflection
    public static final int setBrowserFlag = 10009;

    @Reflection
    public static final int setCoreType = 10021;

    @Reflection
    public static final int setPreloadManager = 10059;

    @Reflection
    public static final int setWebViewFactory = 10008;

    /* renamed from: t */
    public static SetupTask f38996t;

    /* renamed from: c */
    public static ClassLoader f38979c = SDKFactory.class.getClassLoader();

    /* renamed from: d */
    public static UCMobileWebKit f38980d = null;

    /* renamed from: e */
    public static Context f38981e = null;

    /* renamed from: x */
    private static int f39000x = 0;

    /* renamed from: f */
    public static boolean f38982f = false;

    /* renamed from: y */
    private static IGlobalSettings f39001y = null;

    /* renamed from: z */
    private static IPreloadManager f39002z = null;

    /* renamed from: A */
    private static AbstractWebViewFactory f38971A = new C13112a(0);

    /* renamed from: h */
    public static int f38984h = 0;

    /* renamed from: j */
    public static boolean f38986j = false;

    /* renamed from: k */
    public static boolean f38987k = false;

    /* renamed from: l */
    public static ValueCallback<String> f38988l = null;

    /* renamed from: m */
    public static ValueCallback<String> f38989m = null;

    /* renamed from: n */
    public static ValueCallback<UCSetupException> f38990n = null;

    /* renamed from: o */
    public static long f38991o = 0;

    /* renamed from: p */
    public static Map<String, Integer> f38992p = new HashMap();

    /* renamed from: q */
    public static long f38993q = System.currentTimeMillis();

    /* renamed from: r */
    public static long f38994r = SystemClock.currentThreadTimeMillis();

    /* renamed from: B */
    private static boolean f38972B = true;

    /* renamed from: C */
    private static boolean f38973C = true;

    /* renamed from: D */
    private static final Object f38974D = new Object();

    /* renamed from: s */
    public static String f38995s = null;

    /* renamed from: E */
    private static boolean f38975E = false;

    /* renamed from: u */
    static boolean f38997u = false;

    /* renamed from: v */
    static boolean f38998v = false;

    /* renamed from: w */
    static boolean f38999w = false;

    /* renamed from: F */
    private static boolean f38976F = false;

    /* renamed from: com.uc.webview.export.internal.SDKFactory$a */
    public static class C13112a extends AbstractWebViewFactory {
        private C13112a() {
        }

        @Override // com.p125uc.webview.export.internal.AbstractWebViewFactory
        public final IWebView createWebView(Context context, AttributeSet attributeSet, WebView webView, boolean z11, int[] iArr) {
            if (SDKFactory.f38981e == null) {
                SDKFactory.f38981e = context.getApplicationContext();
            }
            SDKFactory.m46947g(context);
            int i11 = CommonDef.sOnCreateWindowType;
            int iIntValue = (i11 == 1 || z11) ? 2 : i11 == 2 ? CoreFactory.getCoreType().intValue() : SDKFactory.f39000x;
            Log.m47241d("SDKFactory", String.format("createWebView(forceUsSystem=%b, sOnCreateWindowType=%d)=%d", Boolean.valueOf(z11), Integer.valueOf(CommonDef.sOnCreateWindowType), Integer.valueOf(iIntValue)));
            iArr[0] = iIntValue;
            return iIntValue == 2 ? new WebViewAndroid(context, attributeSet, webView) : CoreFactory.createWebView(context, attributeSet);
        }

        public /* synthetic */ C13112a(byte b11) {
            this();
        }
    }

    /* renamed from: com.uc.webview.export.internal.SDKFactory$b */
    public static class HandlerC13113b extends Handler {

        /* renamed from: a */
        private static final ConcurrentLinkedQueue<Runnable> f39003a = new ConcurrentLinkedQueue<>();

        /* renamed from: b */
        private static UCSetupException f39004b = null;

        /* renamed from: c */
        private static final Runnable f39005c = new RunnableC13140c();

        private HandlerC13113b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            NotAvailableUCListener notAvailableUCListener;
            if (message.what == 0 && (notAvailableUCListener = SDKFactory.f38977a) != null) {
                notAvailableUCListener.onNotAvailableUC(message.arg1);
                SDKFactory.f38977a = null;
            }
        }

        /* renamed from: a */
        public static void m46961a(Runnable runnable) {
            if (runnable != null) {
                f39003a.add(runnable);
                new HandlerC13113b(Looper.getMainLooper()).post(f39005c);
            }
            if (SDKFactory.m46956p()) {
                if (f39004b == null) {
                    f39005c.run();
                }
                UCSetupException uCSetupException = f39004b;
                if (uCSetupException != null) {
                    throw uCSetupException;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m46924a(Long l11) {
        f38991o |= l11.longValue();
    }

    /* renamed from: b */
    public static void m46930b(Long l11) {
        f38991o &= ~l11.longValue();
    }

    /* renamed from: c */
    public static Boolean m46933c(Long l11) {
        return Boolean.valueOf((f38991o & l11.longValue()) != 0);
    }

    /* renamed from: d */
    public static UCMobileWebKit m46938d() {
        if (m46940e() == 2) {
            return null;
        }
        return CoreFactory.getUCMobileWebKit();
    }

    /* renamed from: e */
    public static IMimeTypeMap m46941e(int i11) {
        m46948h();
        return i11 == 2 ? new C13122f() : CoreFactory.m47151e();
    }

    /* renamed from: f */
    public static void m46944f(int i11) {
        if (i11 != 0) {
            Log.m47246i("SDKFactory", "setCoreType: " + i11, i11 != 3 ? new Throwable() : null);
            f39000x = i11;
            m46946g();
        }
    }

    /* renamed from: g */
    public static void m46946g() {
        Object obj = f38974D;
        synchronized (obj) {
            try {
                obj.notifyAll();
            } catch (Exception e11) {
                Log.m47246i("SDKFactory", "releaseLock", e11);
            }
        }
    }

    /* renamed from: h */
    public static void m46948h() {
        SetupTask setupTask;
        InitCallback initCallback;
        if (f38999w && Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        if (m46931b() && HandlerC13113b.f39003a.isEmpty()) {
            return;
        }
        if (f38982f && !m46931b() && (initCallback = f38985i) != null) {
            initCallback.notInit();
        }
        if (f38982f && Build.IS_INTERNATIONAL_VERSION) {
            return;
        }
        if (!f38986j && (setupTask = f38996t) != null) {
            setupTask.start();
        }
        m46958r();
    }

    /* renamed from: i */
    public static Pair<Long, Long> m46949i() {
        if (m46940e() == 2) {
            return null;
        }
        UCMobileWebKit uCMobileWebKitM46938d = m46938d();
        try {
            return new Pair<>(Long.valueOf(uCMobileWebKitM46938d.getClass().getField("sTrafficSent").getLong(uCMobileWebKitM46938d)), Long.valueOf(uCMobileWebKitM46938d.getClass().getField("sTrafficReceived").getLong(uCMobileWebKitM46938d)));
        } catch (Throwable th2) {
            Log.m47242d("SDKFactory", "getTraffic", th2);
            return null;
        }
    }

    @Reflection
    public static Object invoke(int i11, Object... objArr) {
        if (i11 == 10010) {
            return Boolean.valueOf(m46931b());
        }
        switch (i11) {
            case getCoreType /* 10020 */:
                return Integer.valueOf(m46940e());
            case setCoreType /* 10021 */:
                m46944f(((Integer) objArr[0]).intValue());
                return null;
            case getGlobalSettings /* 10022 */:
                return m46943f();
            default:
                return null;
        }
    }

    /* renamed from: j */
    public static void m46950j() {
        IGlobalSettings iGlobalSettingsM46943f;
        boolean zBooleanValue = C13141a.m46972c("apollo").booleanValue();
        if (zBooleanValue) {
            m46930b((Long) 262144L);
        } else {
            m46924a((Long) 262144L);
        }
        if (!m46931b() || (iGlobalSettingsM46943f = m46943f()) == null) {
            return;
        }
        if (zBooleanValue) {
            iGlobalSettingsM46943f.setStringValue("sdk_apollo_forbid", "0");
        } else {
            Log.m47245i("ucmedia.SDKFactory", "sdk cd forbid apollo");
            iGlobalSettingsM46943f.setStringValue("sdk_apollo_forbid", "1");
        }
    }

    /* renamed from: k */
    public static void m46951k() {
        C13194bt c13194bt = C13153af.f39141c;
        if (c13194bt == null || c13194bt.coreImplModule == null) {
            return;
        }
        UCSettings.setGlobalStringValue(SettingKeys.CoreDexInfo, "dexPath:" + ((String) c13194bt.coreImplModule.first) + "&odexPath:" + ((String) c13194bt.coreImplModule.second) + "&soDirPath:" + c13194bt.soDirPath);
    }

    /* renamed from: l */
    public static boolean m46952l() {
        if (m46940e() == 2) {
            return true;
        }
        return CoreFactory.m47152f();
    }

    /* renamed from: m */
    public static void m46953m() {
        int i11 = f39000x;
        if (i11 == 2) {
            ReflectionUtil.invokeNoThrow("android.webkit.WebView", "enableSlowWholeDocumentDraw");
        } else if (i11 == 3) {
            ReflectionUtil.invokeNoThrow("com.uc.webkit.WebView", "enableSlowWholeDocumentDraw");
        }
    }

    /* renamed from: n */
    public static IPreloadManager m46954n() {
        Context context;
        IPreloadManager iPreloadManager = f39002z;
        if (iPreloadManager != null && (context = f38981e) != null) {
            iPreloadManager.setContext(context);
        }
        return f39002z;
    }

    /* renamed from: o */
    public static void m46955o() {
        IGlobalSettings iGlobalSettingsM46943f = m46943f();
        if (iGlobalSettingsM46943f != null) {
            iGlobalSettingsM46943f.setStringValue("apollo_str", "ap_cache3=0&ap_cache=0&ap_cache_preload=0&ap_enable_preload2=0&ap_enable_cache2=0");
        }
    }

    /* renamed from: p */
    public static /* synthetic */ boolean m46956p() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: r */
    private static void m46958r() {
        if (f38997u && Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        Integer num = (Integer) UCCore.getGlobalOption(UCCore.OPTION_WEBVIEW_POLICY);
        int iIntValue = num == null ? 1 : num.intValue();
        Integer num2 = (Integer) UCCore.getGlobalOption(UCCore.OPTION_WEBVIEW_POLICY_WAIT_MILLIS);
        int iIntValue2 = num2 == null ? 4000 : num2.intValue();
        UCElapseTime uCElapseTime = new UCElapseTime();
        while (true) {
            if (UCSetupTask.isSetupThread() && !m46931b()) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 3; i11 < stackTrace.length && i11 < 8; i11++) {
                    sb2.append(stackTrace[i11].toString().replace("com.uc.webview.export.", "").replaceAll("\\(.+\\)", ""));
                    sb2.append(",");
                }
                throw new UCSetupException(3013, sb2.toString());
            }
            HandlerC13113b.m46961a((Runnable) null);
            if (f38986j) {
                UCSetupTask.resumeAll();
            }
            if (f39000x != 0) {
                break;
            }
            Object obj = f38974D;
            synchronized (obj) {
                try {
                    obj.wait(200L);
                } catch (Exception e11) {
                    Log.m47246i("SDKFactory", "getLock", e11);
                }
            }
            if (uCElapseTime.getMilis() >= iIntValue2 && iIntValue != 1) {
                break;
            }
        }
        HandlerC13113b.m46961a((Runnable) null);
        synchronized (SDKFactory.class) {
            try {
                if (f39000x == 0) {
                    if (iIntValue == 2) {
                        m46944f(2);
                    } else if (iIntValue == 3) {
                        throw new UCSetupException(4009, String.format("Thread [%s] waitting for init is up to [%s] milis.", Thread.currentThread().getName(), String.valueOf(iIntValue2)));
                    }
                }
                Log.m47241d("SDKFactory", String.format(Locale.CHINA, "waitForInit(sWebViewPolicy=%d, sMaxWaitMillis=%d)=%d", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(f39000x)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static Boolean m46922a() {
        return Boolean.valueOf(f38987k);
    }

    /* renamed from: b */
    public static boolean m46931b() {
        return f39000x != 0;
    }

    /* renamed from: c */
    public static String m46934c() {
        if (m46931b()) {
            return m46940e() == 2 ? "System WebView" : f38983g;
        }
        throw new RuntimeException("UC WebView Sdk not inited.");
    }

    /* renamed from: a */
    public static IWebView m46920a(Context context, AttributeSet attributeSet, WebView webView, boolean z11, int[] iArr) {
        if (f38972B) {
            f38972B = false;
            C13233b.m47169a(540);
        }
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
        if (f38982f) {
            m46948h();
        }
        ValueCallback<Pair<String, HashMap<String, String>>> valueCallback = f38978b;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(new Pair<>(IWaStat.WV_NEW_BEFORE, null));
        }
        IWebView iWebViewCreateWebView = f38971A.createWebView(context, attributeSet, webView, z11, iArr);
        UCMRunningInfo totalLoadedUCM = UCSetupTask.getTotalLoadedUCM();
        if (totalLoadedUCM != null) {
            try {
                if (totalLoadedUCM.coreType != 2 && !f38976F) {
                    f38976F = true;
                    C13262n.m47368a(new RunnableC13139b(context));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        ValueCallback<Pair<String, HashMap<String, String>>> valueCallback2 = f38978b;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(new Pair<>(IWaStat.WV_NEW_AFTER, null));
        }
        IWaStat.WaStat.upload();
        if (f38973C) {
            f38973C = false;
            C13233b.m47169a(541);
        }
        return iWebViewCreateWebView;
    }

    /* renamed from: b */
    public static void m46929b(Context context) {
        try {
            File fileM46921a = m46921a(context);
            if (fileM46921a.exists()) {
                fileM46921a.delete();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static IGeolocationPermissions m46937d(int i11) {
        m46948h();
        if (i11 == 2) {
            return new C13118b();
        }
        return CoreFactory.m47149c();
    }

    /* renamed from: e */
    public static int m46940e() {
        m46948h();
        int i11 = f39000x;
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }

    /* renamed from: f */
    public static IGlobalSettings m46943f() {
        IGlobalSettings iGlobalSettings = f39001y;
        if (iGlobalSettings != null) {
            return iGlobalSettings;
        }
        if (m46940e() == 2) {
            return null;
        }
        IGlobalSettings iGlobalSettingsM47148b = CoreFactory.m47148b();
        f39001y = iGlobalSettingsM47148b;
        return iGlobalSettingsM47148b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ void m46947g(Context context) {
        if (f38998v && Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
        if (f38982f || m46931b()) {
            return;
        }
        synchronized (SDKFactory.class) {
            try {
                if (!f38986j) {
                    SetupTask setupTask = f38996t;
                    if (setupTask != null) {
                        setupTask.start();
                    } else {
                        Log.m47247w("SDKFactory", "initIfNeeded do not setup init");
                        ((AbstractC13213l) ((AbstractC13213l) ((AbstractC13213l) new C13175ba().setup(UCCore.OPTION_CONTEXT, (Object) context.getApplicationContext())).setup(UCCore.OPTION_HARDWARE_ACCELERATED, (Object) MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).setup(UCCore.OPTION_VIDEO_HARDWARE_ACCELERATED, (Object) "false")).start();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m46958r();
    }

    /* renamed from: d */
    public static String m46939d(Context context) {
        int i11 = f39000x;
        if (i11 == 2) {
            try {
                return (String) ReflectionUtil.invokeNoThrow("android.webkit.WebSettings", "getDefaultUserAgent", new Class[]{Context.class}, new Object[]{context});
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        if (i11 == 3) {
            try {
                return (String) ReflectionUtil.invokeNoThrow("com.uc.webkit.WebSettings", "getDefaultUserAgent", new Class[]{Context.class}, new Object[]{context});
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }
        return "";
    }

    /* renamed from: e */
    public static void m46942e(Context context) {
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
    }

    /* renamed from: b */
    public static ICookieManager m46928b(int i11) {
        m46948h();
        if (i11 == 2) {
            return new CookieManagerAndroid();
        }
        return CoreFactory.getCookieManager();
    }

    /* renamed from: c */
    public static IServiceWorkerController m46932c(int i11) {
        m46948h();
        if (i11 == 2) {
            return null;
        }
        return CoreFactory.getServiceWorkerController();
    }

    /* renamed from: c */
    public static void m46935c(Context context) {
        if (context == null) {
            return;
        }
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
        if (f38975E) {
            return;
        }
        C13234a.m47180a(context);
        f38975E = true;
    }

    /* renamed from: f */
    public static /* synthetic */ void m46945f(Context context) throws IOException {
        try {
            m46921a(context).createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static WebResourceResponse m46927b(String str) {
        if (m46940e() == 2) {
            return null;
        }
        return CoreFactory.m47147b(str);
    }

    /* renamed from: c */
    public static void m46936c(String str) {
        Log.m47241d("SDKFactory", "setCoreInfo " + str);
        f38983g = str;
    }

    /* renamed from: a */
    public static File m46921a(Context context) throws UCSetupException {
        File fileM47376a = C13264p.m47376a(context, Constants.KEY_FLAGS);
        String str = (String) UCCore.getGlobalOption(UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION);
        if (C13264p.m47395a(str)) {
            str = "0";
        }
        return new File(fileM47376a, UCCyclone.getSourceHash("flag_new_webview") + "_" + str);
    }

    /* renamed from: a */
    public static UCExtension m46917a(Context context, IWebView iWebView, int i11) {
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
        m46948h();
        if (i11 == 2) {
            return null;
        }
        return new UCExtension(iWebView);
    }

    /* renamed from: a */
    public static AbstractC13114a m46918a(int i11, Context context) {
        if (f38981e == null) {
            f38981e = context.getApplicationContext();
        }
        m46948h();
        if (i11 == 2) {
            return new C13137u();
        }
        return new C13230b(context);
    }

    /* renamed from: a */
    public static IWebStorage m46919a(int i11) {
        m46948h();
        if (i11 == 2) {
            return new C13133q();
        }
        return CoreFactory.m47150d();
    }

    /* renamed from: a */
    public static void m46925a(Runnable runnable) {
        HandlerC13113b.m46961a(runnable);
    }

    /* renamed from: a */
    public static void m46926a(String str) {
        if (m46940e() != 2) {
            CoreFactory.m47146a(str);
        }
    }

    /* renamed from: a */
    public static String m46923a(C13194bt c13194bt, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Type:");
        sb2.append(str);
        if (c13194bt.pkgName != null) {
            sb2.append("\nPackage Name:");
            sb2.append(c13194bt.pkgName);
        }
        sb2.append("\nSo files path:");
        sb2.append(c13194bt.soDirPath);
        sb2.append("\nDex files:");
        if (c13194bt.sdkShellModule != null) {
            sb2.append("\n");
            sb2.append((String) c13194bt.sdkShellModule.first);
        }
        if (c13194bt.coreImplModule != null) {
            sb2.append("\n");
            sb2.append((String) c13194bt.coreImplModule.first);
        }
        return sb2.toString();
    }
}
