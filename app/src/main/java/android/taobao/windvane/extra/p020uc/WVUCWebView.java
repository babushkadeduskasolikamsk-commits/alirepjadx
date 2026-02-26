package android.taobao.windvane.extra.p020uc;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.AbstractC0272a;
import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.C0302b;
import android.taobao.windvane.extra.jsbridge.WVUCBase;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVAppEvent;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.webview.WindVaneError;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.Toast;
import androidx.annotation.Keep;
import com.adjust.sdk.AdjustConfig;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.p125uc.webview.export.CDParamKeys;
import com.p125uc.webview.export.ServiceWorkerController;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebResourceRequest;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.WebViewClient;
import com.p125uc.webview.export.extension.SettingKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.extension.UCSettings;
import com.p125uc.webview.export.internal.setup.UCMRunningInfo;
import com.p125uc.webview.export.internal.setup.UCSetupTask;
import com.p125uc.webview.export.utility.SetupTask;
import com.taobao.orange.OrangeConfig;
import com.taobao.p123uc.UCSoSettings;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import com.taobao.weaver.prefetch.WMLPrefetch;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p142d0.C13871d;
import p172e.AbstractC14102c;
import p173e0.C14105c;
import p202f.AbstractC14329k;
import p202f.C14319a;
import p202f.C14322d;
import p202f.C14324f;
import p202f.C14327i;
import p202f.C14330l;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14666g;
import p235g0.AbstractC14667h;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14672m;
import p235g0.AbstractC14673n;
import p284i0.C15233a;
import p314j.C17367a;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.AbstractC17368a;
import p317j0.AbstractC17371d;
import p317j0.AbstractC17372e;
import p317j0.C17375h;
import p317j0.InterfaceC17370c;
import p349k.C17617a;
import p403m.InterfaceC19007a;
import p443o.C19529a;
import p479p.C19996b;
import p502q.C20314a;
import p502q.C20315b;
import p502q.C20327n;

@Keep
/* loaded from: classes.dex */
public class WVUCWebView extends WebView implements Handler.Callback, InterfaceC17370c {
    private static final String STATIC_WEBVIEW_URL = "about:blank?static";
    private static final String TAG = "WVUCWebView";
    public static final String WINDVANE = "windvane";
    public static String bizId = "windvane";
    private static AbstractC17368a coreEventCallback = null;
    private static int fromType = 70;
    public static boolean isStop = false;
    private static boolean needDownLoad = false;
    private static boolean openUCDebug = false;
    private static Pattern pattern;
    private static WVUCWebView sStaticUCWebView;
    private C0340a aliRequestAdapter;
    public String bizCode;
    protected Context context;
    private String currentUrl;
    private String dataOnActive;

    /* renamed from: dx */
    float f827dx;

    /* renamed from: dy */
    float f828dy;
    protected WVPluginEntryManager entryManager;
    private boolean flag4commit;
    StringBuilder injectJs;
    private boolean isLive;
    private boolean isRealDestroyed;
    boolean isUser;
    private C19996b jsPatchListener;
    private boolean longPressSaveImage;
    SparseArray<MotionEvent> mEventSparseArray;
    private Hashtable<String, Hashtable<String, String>> mH5MonitorCache;
    protected Handler mHandler;
    private String mImageUrl;
    private boolean mIsCoreDestroy;
    private boolean mIsStaticWebView;
    private View.OnLongClickListener mLongClickListener;
    public long mPageStart;
    private C15233a mPopupController;
    private String[] mPopupMenuTags;
    private int mWvNativeCallbackId;
    private long onErrorTime;
    private InterfaceC19007a performanceDelegate;
    private View.OnClickListener popupClickListener;
    protected boolean supportDownload;
    private String ucParam;
    protected C0352m webChromeClient;
    protected C0353n webViewClient;
    private C19529a wvSecurityFilter;
    private C17375h wvUIModel;
    private static final AtomicBoolean sCoreInitialized = new AtomicBoolean(false);
    private static final AtomicBoolean shouldUCLibInit = new AtomicBoolean(false);
    public static boolean INNER = false;
    public static String UC_CORE_URL = "";
    private static String UC_PLAYER_URL = UCSoSettings.getInstance().UC_PLAYER_URL;
    private static boolean mUseAliNetwork = true;
    private static boolean mUseSystemWebView = false;
    private static boolean mDegradeAliNetwork = false;
    private static boolean evaluateJavascriptSupported = true;
    private static boolean isSWInit = false;

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$a */
    /* loaded from: classes3.dex */
    public class ViewOnClickListenerC0319a implements View.OnClickListener {

        /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$a$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                WVUCWebView.this.mHandler.sendEmptyMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_ENCRYPT_KEY_FAILED);
            }
        }

        /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$a$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context context = WVUCWebView.this.context;
                if (context == null) {
                    return;
                }
                AbstractC14666g.m51702f(context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
            }
        }

        public ViewOnClickListenerC0319a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                try {
                    AbstractC3127a.m14571b(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).m14582h(new b()).m14581g(new a()).m14578d();
                } catch (Exception unused) {
                }
            }
            if (WVUCWebView.this.mPopupController != null) {
                WVUCWebView.this.mPopupController.m53096f();
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$b */
    /* loaded from: classes3.dex */
    public class C0320b implements UCExtension.InjectJSProvider {
        public C0320b() {
        }

        @Override // com.uc.webview.export.extension.UCExtension.InjectJSProvider
        public String getJS(int i11) {
            return WVUCWebView.this.injectJs.toString();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$c */
    /* loaded from: classes3.dex */
    public class C0321c implements ValueCallback {
        public C0321c(InterfaceC0337s interfaceC0337s) {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$d */
    /* loaded from: classes3.dex */
    public static class C0322d implements ValueCallback {
        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Object[] objArr) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            stringBuffer.append(objArr[1]);
            stringBuffer.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            stringBuffer.append(objArr[2]);
            stringBuffer.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            stringBuffer.append(objArr[5]);
            String string = stringBuffer.toString();
            if (objArr[6] != null) {
                if (MtopJSBridge.MtopJSParam.f38572V.equals(objArr[3])) {
                    AbstractC14671l.m51738t((String) objArr[4], string, (Throwable) objArr[6], new Object[0]);
                    return;
                }
                if ("d".equals(objArr[3])) {
                    AbstractC14671l.m51720b((String) objArr[4], string, (Throwable) objArr[6], new Object[0]);
                    return;
                }
                if ("i".equals(objArr[3])) {
                    AbstractC14671l.m51728j((String) objArr[4], string, (Throwable) objArr[6], new Object[0]);
                    return;
                } else if ("w".equals(objArr[3])) {
                    AbstractC14671l.m51740v((String) objArr[4], string, (Throwable) objArr[6], new Object[0]);
                    return;
                } else {
                    if ("e".equals(objArr[3])) {
                        AbstractC14671l.m51723e((String) objArr[4], string, (Throwable) objArr[6], new Object[0]);
                        return;
                    }
                    return;
                }
            }
            if (MtopJSBridge.MtopJSParam.f38572V.equals(objArr[3])) {
                AbstractC14671l.m51737s((String) objArr[4], string);
                return;
            }
            if ("d".equals(objArr[3])) {
                AbstractC14671l.m51719a((String) objArr[4], string);
                return;
            }
            if ("i".equals(objArr[3])) {
                AbstractC14671l.m51727i((String) objArr[4], string);
            } else if ("w".equals(objArr[3])) {
                AbstractC14671l.m51739u((String) objArr[4], string);
            } else if ("e".equals(objArr[3])) {
                AbstractC14671l.m51722d((String) objArr[4], string);
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$e */
    /* loaded from: classes3.dex */
    public static class C0323e implements ValueCallback {
        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(SetupTask setupTask) {
            UCMRunningInfo totalLoadedUCM = UCSetupTask.getTotalLoadedUCM();
            if (totalLoadedUCM == null || totalLoadedUCM.ucmPackageInfo == null) {
                return;
            }
            WVUCWebView.saveUCCoeDexDirPath(totalLoadedUCM.ucmPackageInfo.dataDir);
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$f */
    /* loaded from: classes3.dex */
    public static class RunnableC0324f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f834a;

        public RunnableC0324f(Context context) {
            this.f834a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            WVUCWebView.createStaticWebViewOnMainThread(this.f834a);
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$g */
    /* loaded from: classes3.dex */
    public static class RunnableC0325g implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            WVUCWebView.destroyStaticWebViewOnMainThread();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$h */
    /* loaded from: classes3.dex */
    public class ViewOnLongClickListenerC0326h implements View.OnLongClickListener {
        public ViewOnLongClickListenerC0326h() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            try {
                WebView.HitTestResult hitTestResult = WVUCWebView.this.getHitTestResult();
                if (hitTestResult == null || !WVUCWebView.this.longPressSaveImage) {
                    return false;
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(WVUCWebView.TAG, "Long click on WebView, " + hitTestResult.getExtra());
                }
                if (hitTestResult.getType() != 8 && hitTestResult.getType() != 5) {
                    return false;
                }
                WVUCWebView.this.mImageUrl = hitTestResult.getExtra();
                WVUCWebView wVUCWebView = WVUCWebView.this;
                wVUCWebView.mPopupController = new C15233a(wVUCWebView.context, wVUCWebView, wVUCWebView.mPopupMenuTags, WVUCWebView.this.popupClickListener);
                WVUCWebView.this.mPopupController.m53099i();
                return true;
            } catch (Exception e11) {
                AbstractC14671l.m51722d(WVUCWebView.TAG, "getHitTestResult error:" + e11.getMessage());
                return false;
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$i */
    /* loaded from: classes3.dex */
    public class RunnableC0327i implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f836a;

        public RunnableC0327i(View view) {
            this.f836a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f836a.requestLayout();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$j */
    /* loaded from: classes3.dex */
    public class RunnableC0328j implements Runnable {
        public RunnableC0328j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WVUCWebView.super.coreDestroy();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$k */
    /* loaded from: classes3.dex */
    public class RunnableC0329k implements Runnable {
        public RunnableC0329k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WVUCWebView.super.coreDestroy();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$l */
    /* loaded from: classes3.dex */
    public static final class C0330l implements ValueCallback {

        /* renamed from: a */
        public long f840a;

        public C0330l(long j11) {
            this.f840a = j11;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(SetupTask setupTask) {
            Application application = C14319a.f42267y;
            if (application == null) {
                return;
            }
            WVUCWebView.onUCMCoreSwitched(application, this.f840a);
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$m */
    /* loaded from: classes3.dex */
    public static final class C0331m implements UCCore.Callable {

        /* renamed from: a */
        public Context f841a;

        public C0331m(Context context) {
            this.f841a = context.getApplicationContext();
        }

        @Override // com.uc.webview.export.extension.UCCore.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call(Bundle bundle) throws IOException {
            AbstractC14671l.m51719a(WVUCWebView.TAG, "decompress parameters:" + bundle);
            C0344e c0344e = new C0344e(this.f841a.getCacheDir() + "/.taobaoDec7zSo.lock");
            try {
                try {
                    c0344e.m1039b();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f841a.getDir("h5container", 0);
                    if (WVUCWebView.isMainProcess()) {
                        AbstractC14671l.m51719a(WVUCWebView.TAG, "init on main process, mark uc not init!");
                    }
                    boolean zExtractWebCoreLibraryIfNeeded = UCCore.extractWebCoreLibraryIfNeeded(this.f841a, bundle.getString("zipFilePath"), bundle.getString("zipFileType"), bundle.getString("decDirPath"), bundle.getBoolean("deleteAfterExtract"));
                    AbstractC14671l.m51719a(WVUCWebView.TAG, "taobaoDec7zSo elapse " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    Boolean boolValueOf = Boolean.valueOf(zExtractWebCoreLibraryIfNeeded);
                    c0344e.m1040c();
                    return boolValueOf;
                } catch (Exception e11) {
                    AbstractC14671l.m51723e(WVUCWebView.TAG, "catch exception ", e11, new Object[0]);
                    throw e11;
                }
            } catch (Throwable th2) {
                c0344e.m1040c();
                throw th2;
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$n */
    /* loaded from: classes3.dex */
    public static final class C0332n implements ValueCallback {
        public C0332n() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(SetupTask setupTask) {
            WVUCWebView.shouldUCLibInit.set(false);
            WVUCWebView.sCoreInitialized.set(false);
            try {
                if (setupTask.getException() != null) {
                    StringWriter stringWriter = new StringWriter();
                    setupTask.getException().printStackTrace(new PrintWriter(stringWriter));
                    AbstractC14671l.m51722d("UCCore", "UC ExceptionValueCallback : " + stringWriter.toString());
                }
                C17367a.m56545b().m56546a();
            } catch (Throwable th2) {
                AbstractC14671l.m51722d(WVUCWebView.TAG, "UC ExceptionValueCallback Throwable : " + th2.getMessage());
            }
        }

        public /* synthetic */ C0332n(ViewOnClickListenerC0319a viewOnClickListenerC0319a) {
            this();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$o */
    /* loaded from: classes3.dex */
    public static final class C0333o implements UCCore.Callable {
        public C0333o() {
        }

        @Override // com.uc.webview.export.extension.UCCore.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call(String str) {
            AbstractC14671l.m51727i(WVUCWebView.TAG, "version callable value:" + str);
            return Boolean.FALSE;
        }

        public /* synthetic */ C0333o(ViewOnClickListenerC0319a viewOnClickListenerC0319a) {
            this();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$p */
    /* loaded from: classes3.dex */
    public static class C0334p implements ValueCallback {
        public C0334p() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Bundle bundle) {
            AbstractC14671l.m51727i(WVUCWebView.TAG, "on init start:[" + bundle + "]");
            if (bundle != null) {
                UCCore.BUSINESS_INIT_BY_OLD_CORE_DEX_DIR.equals(bundle.getString(UCCore.OPTION_BUSINESS_INIT_TYPE));
            }
        }

        public /* synthetic */ C0334p(ViewOnClickListenerC0319a viewOnClickListenerC0319a) {
            this();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$q */
    /* loaded from: classes3.dex */
    public static final class C0335q implements ValueCallback {

        /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$q$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                WVUCWebView.access$1600();
                if (C0347h.m1057a().f908a != null) {
                    Iterator it = C0347h.m1057a().f908a.iterator();
                    if (it.hasNext()) {
                        AbstractC0272a.m854a(it.next());
                        throw null;
                    }
                }
                C13871d.m49175c().m49178d(3017);
                if (C17367a.m56545b().m56547c() || WebView.getCoreType() != 3) {
                    if (WebView.getCoreType() == 2) {
                        C17367a.m56545b().m56548d(false);
                        return;
                    }
                    return;
                }
                C13871d.m49175c().m49178d(3016);
                AbstractC14671l.m51727i(WVUCWebView.TAG, "UCSDK onUCMCoreSwitched: " + WebView.getCoreType());
                C17367a.m56545b().m56548d(true);
                if (C0347h.m1057a().f908a != null) {
                    Iterator it2 = C0347h.m1057a().f908a.iterator();
                    if (it2.hasNext()) {
                        AbstractC0272a.m854a(it2.next());
                        throw null;
                    }
                }
                if (C14319a.m50505e().m50519o() || WVUCWebView.isSWInit) {
                    return;
                }
                WVUCWebView.checkSW();
            }
        }

        public C0335q() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(SetupTask setupTask) {
            C14105c.m49823d().m49824a(new a());
        }

        public /* synthetic */ C0335q(ViewOnClickListenerC0319a viewOnClickListenerC0319a) {
            this();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$r */
    /* loaded from: classes3.dex */
    public static class C0336r implements ValueCallback {
        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            AbstractC14671l.m51727i(WVUCWebView.TAG, "support : " + C17367a.m56545b().m56547c() + " UC SDK Callback : " + str);
            try {
                C20315b.commitEvent(C20315b.EVENTID_PA_UCSDK, String.valueOf(C17367a.m56545b().m56547c()), String.valueOf(WVUCWebView.getUseTaobaoNetwork()), str);
            } catch (Throwable th2) {
                AbstractC14671l.m51722d(WVUCWebView.TAG, "UC commitEvent failed : " + th2.getMessage());
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVUCWebView$s */
    /* loaded from: classes3.dex */
    public interface InterfaceC0337s {
    }

    static {
        AbstractC14671l.m51719a(TAG, "static init uc core");
        if (!C14319a.m50505e().m50516l()) {
            initUCCore();
        }
        needDownLoad = false;
    }

    public WVUCWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, isUseSystemWebView(context));
        this.bizCode = "";
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new ViewOnClickListenerC0319a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
        init();
    }

    public static /* synthetic */ AbstractC17368a access$1600() {
        return null;
    }

    private static boolean checkOldCoreVersion(String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkSW() {
        try {
            AbstractC14671l.m51719a(TAG, "start to set ServiceWorker client");
            ServiceWorkerController serviceWorkerController = ServiceWorkerController.getInstance();
            if (serviceWorkerController != null) {
                serviceWorkerController.setServiceWorkerClient(new C0350k());
            }
            isSWInit = true;
        } catch (Throwable unused) {
            isSWInit = false;
            AbstractC14671l.m51739u(TAG, "failed to set ServiceWorker client");
        }
    }

    public static void createStaticWebViewIfNeeded(Context context) {
        if (isWebViewMultiProcessEnabled()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0324f(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createStaticWebViewOnMainThread(Context context) {
        AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "createStaticWebViewOnMainThread");
        if (sStaticUCWebView == null) {
            WVUCWebView wVUCWebView = new WVUCWebView(context.getApplicationContext(), true);
            sStaticUCWebView = wVUCWebView;
            wVUCWebView.loadUrl(STATIC_WEBVIEW_URL);
        }
    }

    public static void destroyStaticWebViewIfNeeded() {
        if (isWebViewMultiProcessEnabled()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0325g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void destroyStaticWebViewOnMainThread() {
        AbstractC14671l.m51727i(AdjustConfig.ENVIRONMENT_SANDBOX, "destroyStaticWebViewOnMainThread");
        WVUCWebView wVUCWebView = sStaticUCWebView;
        if (wVUCWebView != null) {
            wVUCWebView.destroy();
            sStaticUCWebView = null;
        }
    }

    private static String getBusinessDecompressRootDir(Context context) {
        return UCCore.getExtractRootDirPath(context);
    }

    private static String getCore7zDecompressDir(Context context, String str) {
        return UCCore.getExtractDirPath(context, str);
    }

    public static boolean getDegradeAliNetwork() {
        return mDegradeAliNetwork;
    }

    public static int getFromType() {
        fromType = 70;
        if (C17367a.m56545b().m56547c()) {
            fromType = getUseTaobaoNetwork() ? 6 : 5;
        } else if (!mUseSystemWebView) {
            fromType = 71;
        }
        return fromType;
    }

    private static String getMultiProcessPrivateDataDirectorySuffix() {
        if (isMainProcess()) {
            return "0";
        }
        String strSubstring = AbstractC14660a.m51665b(C14319a.f42267y).substring(C14319a.f42267y.getPackageName().length() + 1);
        if (strSubstring == null || strSubstring.length() <= 0) {
            throw new RuntimeException(String.format("%s getMultiProcessPrivateDataDirectorySuffix failure!Subprocess name: %s illegal.", TAG, AbstractC14660a.m51665b(C14319a.f42267y)));
        }
        return strSubstring;
    }

    private static String getOld7zDecompressPath(Context context) {
        String strM51679i = AbstractC14661b.m51679i("WindVane", "UC_PATH");
        AbstractC14671l.m51727i(TAG, "get dex path:[" + strM51679i + "]");
        return strM51679i;
    }

    @Deprecated
    public static boolean getUCSDKSupport() {
        return C17367a.m56545b().m56547c();
    }

    public static boolean getUseTaobaoNetwork() {
        return C17367a.m56545b().m56547c() && mUseAliNetwork;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void init() {
        if (!sCoreInitialized.get()) {
            Log.e(TAG, "uc compensation initialization");
            initUCCore();
        }
        if (C20327n.getWvMonitorInterface() != null) {
            C20327n.getWvMonitorInterface().WebViewWrapType(this.context.getClass().getSimpleName());
        }
        this.mIsCoreDestroy = false;
        AbstractC14671l.m51727i(TAG, "uc webview init ");
        setContentDescription(TAG);
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        if (C14319a.m50505e().m50519o() && !isSWInit) {
            checkSW();
        }
        if (WebView.getCoreType() == 3 && AbstractC14664e.m51691b()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        this.isLive = true;
        C0301a.m956b();
        C14324f c14324f = C0301a.f761b;
        setUseTaobaoNetwork(!mDegradeAliNetwork && c14324f.f42380m > Math.random());
        AbstractC14671l.m51719a(TAG, "Webview init setUseTaobaoNetwork =" + getUseTaobaoNetwork());
        try {
            C0301a.m956b();
            if (!TextUtils.isEmpty(c14324f.f42383p)) {
                pattern = Pattern.compile(c14324f.f42383p);
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, "Pattern complile Exception" + e11.getMessage());
        }
        AbstractC17371d.m56549a(this.context);
        WebSettings settings = getSettings();
        if (getCurrentViewCoreType() == 2 && settings != null) {
            settings.setMixedContentMode(0);
        }
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setDatabasePath(this.context.getApplicationInfo().dataDir + "/localstorage");
        settings.setGeolocationEnabled(true);
        String strM50508b = C14319a.m50505e().m50508b();
        String strM50509c = C14319a.m50505e().m50509c();
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(strM50508b) && !TextUtils.isEmpty(strM50509c)) {
                userAgentString = userAgentString + " AliApp(" + strM50508b + "/" + strM50509c + ")";
            }
            if (!userAgentString.contains("UCBS/") && getCurrentViewCoreType() == 3) {
                userAgentString = userAgentString + " UCBS/2.11.1.1";
            }
            if (!userAgentString.contains("TTID/") && !TextUtils.isEmpty(C14319a.m50505e().m50511g())) {
                userAgentString = userAgentString + " TTID/" + C14319a.m50505e().m50511g();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        UCCore.setGlobalOption(UCCore.ADAPTER_BUILD_VERSOPM, strM50509c);
        settings.setTextZoom(WebSettings.TextSize.NORMAL.value);
        if (mUseAliNetwork && getUCExtension() != null) {
            getUCExtension().getUCSettings();
            UCSettings.setGlobalIntValue(SettingKeys.UCCookieType, 1);
        }
        if (getCurrentViewCoreType() == 1 || getCurrentViewCoreType() == 3) {
            AbstractC14671l.m51719a(TAG, "init  CurrentViewCoreType()= " + getCurrentViewCoreType());
            C17367a.m56545b().m56548d(true);
            if (mUseAliNetwork) {
                C0340a c0340a = new C0340a(this.context.getApplicationContext(), bizId);
                this.aliRequestAdapter = c0340a;
                UCCore.setThirdNetwork(c0340a, new C0341b());
            }
            C14324f c14324f2 = C0301a.f761b;
            if (c14324f2.f42366Z) {
                UCCore.setNetLogger(new C0345f());
            }
            UCSettings.setGlobalBoolValue(SettingKeys.EnableCustomErrPage, true);
            UCSettings.updateBussinessInfo(1, 1, "u4_focus_auto_popup_input_list", c14324f2.f42387t.f42317i);
            UCSettings.updateBussinessInfo(1, 1, "crwp_embed_surface_embed_view_enable_list", c14324f2.f42387t.f42318j);
            UCSettings.updateBussinessInfo(1, 1, "crwp_embed_view_reattach_list", "map");
            UCSettings.updateBussinessInfo(1, 1, "PageTimerCountLimit", c14324f2.f42387t.f42319k);
            setPageCacheCapacity(5);
            new C17617a().m57476d(C14319a.m50505e().m50513i());
            try {
                String str = C14327i.m50539b().f42401b;
                if (!TextUtils.isEmpty(str)) {
                    AbstractC14671l.m51727i(TAG, "set cookie black list = " + str + " to uc");
                    UCSettings.setGlobalStringValue("CookiesBlacklistForJs", str);
                }
            } catch (Throwable unused) {
            }
            C20314a.commitSuccess(C20314a.MONITOR_POINT_WEB_CORE_TYPE, null);
        } else {
            C20314a.commitFail(C20314a.MONITOR_POINT_WEB_CORE_TYPE, WebView.getCoreType(), "", "");
        }
        UCCore.setStatDataCallback(new C0336r());
        setWebViewClient(new C0353n(this.context));
        setWebChromeClient(new C0352m(this.context));
        UCExtension uCExtension = getUCExtension();
        if (uCExtension != null) {
            uCExtension.setClient(new C0349j(this));
        }
        this.wvUIModel = new C17375h(this.context, this);
        WVJsBridge.getInstance().init();
        this.entryManager = new WVPluginEntryManager(this.context, this);
        WVAppEvent wVAppEvent = new WVAppEvent();
        wVAppEvent.initialize(this.context, this);
        addJsObject("AppEvent", wVAppEvent);
        WVPluginManager.registerPlugin("WVUCBase", (Class<? extends WVApiPlugin>) WVUCBase.class);
        this.wvSecurityFilter = new C19529a();
        C13871d.m49175c().m49177b(this.wvSecurityFilter, C13871d.f41220e);
        this.jsPatchListener = new C19996b(this);
        C13871d.m49175c().m49177b(this.jsPatchListener, C13871d.f41222g);
        View.OnLongClickListener viewOnLongClickListenerC0326h = new ViewOnLongClickListenerC0326h();
        this.mLongClickListener = viewOnLongClickListenerC0326h;
        setOnLongClickListener(viewOnLongClickListenerC0326h);
        if (C20327n.getPackageMonitorInterface() != null) {
            C20327n.getPerformanceMonitor().didWebViewInitAtTime(System.currentTimeMillis());
        }
        if (AbstractC17371d.m56550b()) {
            try {
                setLayerType(1, null);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        try {
            CookieManager.getInstance().setAcceptCookie(true);
        } catch (Throwable unused2) {
        }
        setAcceptThirdPartyCookies();
        addJavascriptInterface(new WVBridgeEngine(this), "__windvane__");
        injectJsEarly(WVBridgeEngine.WINDVANE_CORE_JS);
    }

    @Keep
    @Deprecated
    public static void initUCCore() {
        initUCCore(C14319a.f42267y);
    }

    @Deprecated
    public static boolean initUCLIb(Context context) {
        if (shouldUCLibInit.get()) {
            if (context == null) {
                return false;
            }
            return initUCLIb(C14319a.m50505e().m50514j(), context.getApplicationContext());
        }
        RuntimeException runtimeException = new RuntimeException("init uclib outer");
        runtimeException.fillInStackTrace();
        AbstractC14671l.m51722d(TAG, runtimeException.getStackTrace()[0].toString() + "\n" + runtimeException.getStackTrace()[1].toString() + "\n" + runtimeException.getStackTrace()[2].toString());
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean initUCLibBy7Z(java.lang.String[] r13, android.content.Context r14, java.lang.Object[] r15) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.extra.p020uc.WVUCWebView.initUCLibBy7Z(java.lang.String[], android.content.Context, java.lang.Object[]):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMainProcess() {
        boolean zM51668e = AbstractC14660a.m51668e(C14319a.f42267y);
        AbstractC14671l.m51727i(TAG, "是否在主进程:" + zM51668e);
        return zM51668e;
    }

    public static boolean isNeedCookie(String str) {
        Matcher matcher;
        try {
            Pattern pattern2 = pattern;
            if (pattern2 != null && (matcher = pattern2.matcher(str)) != null) {
                if (matcher.matches()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, "Pattern complile Exception" + e11.getMessage());
            return true;
        }
    }

    public static boolean isNeedDownLoad() {
        return needDownLoad;
    }

    private static boolean isUseSystemWebView(Context context) {
        boolean z11 = mUseSystemWebView;
        if (!z11) {
            try {
                String config = OrangeConfig.getInstance().getConfig("WindVane", "useSysWebViewBizList", "");
                if (!TextUtils.isEmpty(config)) {
                    String[] strArrSplit = config.split(FixedSizeBlockingDeque.SEPERATOR_1);
                    String name = context.getClass().getName();
                    for (String str : strArrSplit) {
                        if (name.equals(str)) {
                            z11 = true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z11;
    }

    public static boolean isWebViewMultiProcessEnabled() {
        return C0301a.f761b.f42359S > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onUCMCoreSwitched(Context context, long j11) {
        AbstractC14671l.m51727i(TAG, "UCSDK init onUCMCoreSwitched: " + WebView.getCoreType());
        if (C17367a.m56545b().m56547c() || WebView.getCoreType() != 3) {
            return;
        }
        AbstractC14671l.m51727i(TAG, "CorePreparedCallback   isUCSDKSupport = true");
        C17367a.m56545b().m56548d(true);
        if (C0347h.m1057a().f908a != null) {
            Iterator it = C0347h.m1057a().f908a.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
        }
        new C17617a().m57476d(C14319a.m50505e().m50513i());
        C20327n.getWvMonitorInterface().commitCoreInitTime(System.currentTimeMillis() - j11, String.valueOf(C0301a.f761b.f42357Q));
        C13871d.m49175c().m49178d(3016);
        if (!C14319a.m50505e().m50519o() && !isSWInit) {
            checkSW();
        }
        if (mUseAliNetwork) {
            UCCore.setThirdNetwork(new C0340a(context.getApplicationContext(), bizId), new C0341b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveUCCoeDexDirPath(String str) {
        AbstractC14671l.m51727i(TAG, "save dex path:[" + str + "]");
        AbstractC14661b.m51683m("WindVane", "UC_PATH", str);
    }

    private void setAcceptThirdPartyCookies() {
        if (WebView.getCoreType() == 1 || WebView.getCoreType() == 3) {
            return;
        }
        try {
            View view = getView();
            if (view == null || !(view instanceof android.webkit.WebView)) {
                return;
            }
            CookieManager.getInstance().setAcceptThirdPartyCookies((android.webkit.WebView) view, true);
        } catch (Throwable unused) {
        }
    }

    public static void setBizCode(String str) {
        bizId = str;
    }

    public static void setDegradeAliNetwork(boolean z11) {
        mDegradeAliNetwork = z11;
    }

    public static void setUcCoreUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UC_CORE_URL = str;
    }

    public static void setUseSystemWebView(boolean z11) {
        mUseSystemWebView = z11;
        fromType = 70;
    }

    public static void setUseTaobaoNetwork(boolean z11) {
        mUseAliNetwork = z11;
    }

    private static void setupUCParam(String str) {
        C14324f c14324f = C0301a.f761b;
        C14322d c14322d = c14324f.f42387t;
        if (!c14324f.f42388u || c14322d == null || (!C14322d.m50527e() && !C14322d.m50529g())) {
            AbstractC14671l.m51739u(TAG, "not taobao, or shared core disabled by config, or uc param is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (C14322d.m50527e() && TextUtils.isEmpty(c14322d.f42311c) && !AbstractC14667h.m51710d()) {
                c14322d.f42311c = CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE;
                c14322d.f42316h = "1";
            }
            if (!TextUtils.isEmpty(c14322d.f42316h)) {
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_HOST_UPD_SETUP_TASK_WAIT_MILIS, c14322d.f42316h);
            }
            if (C14322d.m50527e() && c14322d.m50534k()) {
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH, c14322d.f42309a);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_HOST_COPY_SDCARD, c14322d.f42312d);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_HOST_PUSH_UCM_VERSIONS, c14322d.f42310b);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_HOST_UPDATE_STILL, c14322d.f42315g);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_HOST_COMPRESSED_CORE_FILE_PATH, str);
                }
            }
            if (c14322d.m50533j()) {
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_COMMONALITY_TARGET_FPATH, c14322d.f42309a);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_UCM_VERSIONS, c14322d.f42313e);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_LOAD_POLICY, c14322d.f42311c);
                jSONObject.put(CDParamKeys.CD_KEY_SHARE_CORE_CLIENT_SPECIAL_HOST_PKG_NAME_LIST, c14322d.f42314f);
            }
            String str2 = "JSON_CMD" + jSONObject.toString();
            AbstractC14671l.m51719a(TAG, str2);
            UCCore.setParam(str2);
        } catch (Throwable th2) {
            AbstractC14671l.m51740v(TAG, "failed to setup uc param", th2, new Object[0]);
        }
    }

    private void tryPrcacheDocument(String str) {
        if (C14330l.m50553f().m50562d(str) && this.webViewClient != null) {
            WebResourceResponse webResourceResponseShouldInterceptRequest = this.webViewClient.shouldInterceptRequest(this, new WebResourceRequest(str, new HashMap()));
            if (webResourceResponseShouldInterceptRequest == null) {
                C14330l.m50553f().m50561a(str);
                return;
            }
            HashMap map = new HashMap();
            map.put(str, webResourceResponseShouldInterceptRequest);
            HashMap map2 = new HashMap();
            map2.put("maxAge", "10");
            map2.put("ignoreQuery", "0");
            UCCore.precacheResources(map, map2);
        }
    }

    private static String ucCore7ZFilePath(Context context) {
        String strM50512h = C14319a.m50505e().m50512h();
        if (!TextUtils.isEmpty(strM50512h) && new File(strM50512h).exists()) {
            return strM50512h;
        }
        return context.getApplicationInfo().nativeLibraryDir + "/libkernelu4_7z_uc.so";
    }

    public void OnScrollChanged(int i11, int i12, int i13, int i14) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onScrollChanged(i11, i12, i13, i14);
        }
        try {
            super.onScrollChanged(i11, i12, i13, i14);
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    @Override // p317j0.InterfaceC17370c
    public Context _getContext() {
        Context context = getCoreView().getContext();
        return context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    @Override // p317j0.InterfaceC17370c
    @TargetApi(19)
    public boolean _post(Runnable runnable) {
        if (isAttachedToWindow() || Build.VERSION.SDK_INT >= 24) {
            return post(runnable);
        }
        AbstractC14671l.m51719a(TAG, " wait webview attach to window");
        InterfaceC17370c.f50316j0.add(runnable);
        return true;
    }

    @Override // com.p125uc.webview.export.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if ("accessibility".equals(str) || "accessibilityTraversal".equals(str)) {
            return;
        }
        super.addJavascriptInterface(obj, str);
    }

    @Override // p317j0.InterfaceC17370c
    public void addJsObject(String str, Object obj) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.addEntry(str, obj);
        }
    }

    public boolean back() {
        if (!canGoBack()) {
            return false;
        }
        goBack();
        return true;
    }

    @Override // com.p125uc.webview.export.WebView
    public boolean canGoBack() {
        if (C13871d.m49175c().m49178d(3004).f41218a) {
            return false;
        }
        return super.canGoBack();
    }

    @Override // p317j0.InterfaceC17370c
    public void clearCache() {
        super.clearCache(true);
    }

    public void clearH5MonitorData() {
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public boolean containsH5MonitorData(String str) {
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable == null) {
            return false;
        }
        return hashtable.containsKey(str);
    }

    @Override // com.p125uc.webview.export.WebView, com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreDestroy() {
        try {
            if (this.mIsCoreDestroy) {
                return;
            }
            this.mIsCoreDestroy = true;
            AbstractC14671l.m51722d(TAG, "call core destroy");
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getApplicationWindowToken(), 0);
            }
            super.setWebViewClient(null);
            super.setWebChromeClient(null);
            this.webViewClient = null;
            this.webChromeClient = null;
            this.context = null;
            WVJsBridge.getInstance().tryToRunTailBridges();
            this.entryManager.onDestroy();
            setOnLongClickListener(null);
            this.mLongClickListener = null;
            C13871d.m49175c().m49178d(3003);
            C13871d.m49175c().m49182h(this.wvSecurityFilter);
            C13871d.m49175c().m49182h(this.jsPatchListener);
            removeAllViews();
            ConcurrentHashMap concurrentHashMap = InterfaceC17370c.f50315i0;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            this.isLive = false;
            if (getParent() == null || !(getParent() instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) getParent()).removeView(this);
        } catch (Throwable th2) {
            AbstractC14671l.m51727i(TAG, "WVUCWebView::coreDestroy Exception:" + th2.getMessage());
        }
    }

    @Override // com.p125uc.webview.export.WebView, com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (action == 0) {
            this.f827dx = motionEvent.getX();
            this.f828dy = motionEvent.getY();
            if (!this.isUser) {
                this.mEventSparseArray.put(pointerId, MotionEvent.obtain(motionEvent));
                return true;
            }
        } else if (action == 2) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.f828dy) > 5.0f) {
                return true;
            }
        } else if (action == 1) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.f828dy) > 5.0f) {
                this.isUser = true;
                return true;
            }
            MotionEvent motionEvent2 = this.mEventSparseArray.get(pointerId);
            if (motionEvent2 != null) {
                super.coreDispatchTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.mEventSparseArray.remove(pointerId);
            }
        }
        return super.coreDispatchTouchEvent(motionEvent);
    }

    @Override // com.p125uc.webview.export.WebView, com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreOnScrollChanged(int i11, int i12, int i13, int i14) {
        OnScrollChanged(i11, i12, i13, i14);
        super.coreOnScrollChanged(i11, i12, i13, i14);
    }

    @Override // com.p125uc.webview.export.WebView
    public void destroy() {
        if (isDestroied()) {
            return;
        }
        try {
            if (WebView.getCoreType() != 2) {
                super.coreDestroy();
                super.destroy();
            } else {
                getSettings().setJavaScriptEnabled(false);
                new Handler().postDelayed(new RunnableC0329k(), 50L);
            }
        } catch (Throwable unused) {
        }
        this.isRealDestroyed = true;
    }

    @Override // p317j0.InterfaceC17370c
    public void evaluateJavascript(String str) {
        evaluateJavascript(str, null);
    }

    public void fireEvent(String str) {
        getWVCallBackContext().fireEvent(str, "{}");
    }

    @Override // com.p125uc.webview.export.WebView
    public int getContentHeight() {
        return (int) (super.getContentHeight() * super.getScale());
    }

    public Context getCurrentContext() {
        return this.context;
    }

    public String getCurrentUrl() {
        String url;
        try {
            url = super.getUrl();
        } catch (Exception unused) {
            AbstractC14671l.m51739u(TAG, "WebView had destroyed,forbid to be called getUrl. currentUrl : " + this.currentUrl);
            url = null;
        }
        if (url == null) {
            AbstractC14671l.m51737s(TAG, "getUrl by currentUrl: " + this.currentUrl);
            return this.currentUrl;
        }
        AbstractC14671l.m51737s(TAG, "getUrl by webview: " + url);
        return url;
    }

    @Override // p317j0.InterfaceC17370c
    public String getDataOnActive() {
        return this.dataOnActive;
    }

    public String getH5MonitorData(String str, String str2) {
        Hashtable<String, String> hashtable;
        Hashtable<String, Hashtable<String, String>> hashtable2 = this.mH5MonitorCache;
        if (hashtable2 == null || (hashtable = hashtable2.get(str)) == null) {
            return null;
        }
        return hashtable.get(str2);
    }

    public JSONObject getH5MonitorDatas() throws JSONException {
        if (this.mH5MonitorCache == null) {
            return new JSONObject();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.mH5MonitorCache.keySet().iterator();
        while (it.hasNext()) {
            Hashtable<String, String> hashtable = this.mH5MonitorCache.get(it.next());
            JSONObject jSONObject = new JSONObject();
            Enumeration<String> enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String strNextElement = enumerationKeys.nextElement();
                jSONObject.put(strNextElement, hashtable.get(strNextElement));
            }
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("resources", jSONArray);
        return jSONObject2;
    }

    @Override // p317j0.InterfaceC17370c
    public Object getJsObject(String str) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager == null) {
            return null;
        }
        return wVPluginEntryManager.getEntry(str);
    }

    public InterfaceC19007a getPerformanceDelegate() {
        return null;
    }

    @Override // com.p125uc.webview.export.WebView, p317j0.InterfaceC17370c
    public String getUrl() {
        return getCurrentUrl();
    }

    @Override // p317j0.InterfaceC17370c
    public String getUserAgentString() {
        return getSettings().getUserAgentString();
    }

    @Override // p317j0.InterfaceC17370c
    public View getView() {
        return super.getCoreView();
    }

    public WVCallBackContext getWVCallBackContext() {
        return new WVCallBackContext(this);
    }

    public C17375h getWvUIModel() {
        return this.wvUIModel;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 400:
                C17375h c17375h = this.wvUIModel;
                if (c17375h.m56556d() & (c17375h != null)) {
                    this.wvUIModel.m56562j();
                    this.wvUIModel.m56563k(1);
                }
                return true;
            case 401:
                C17375h c17375h2 = this.wvUIModel;
                if (c17375h2.m56556d() & (c17375h2 != null)) {
                    this.wvUIModel.m56555c();
                    this.wvUIModel.m56558f();
                }
                if (this.onErrorTime != 0 && System.currentTimeMillis() - this.onErrorTime > DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS) {
                    this.wvUIModel.m56554b();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY /* 402 */:
                this.wvUIModel.m56557e();
                this.onErrorTime = System.currentTimeMillis();
                C17375h c17375h3 = this.wvUIModel;
                if (c17375h3.m56556d() & (c17375h3 != null)) {
                    this.wvUIModel.m56555c();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED /* 403 */:
                C17375h c17375h4 = this.wvUIModel;
                if (c17375h4.m56556d() & (c17375h4 != null)) {
                    this.wvUIModel.m56555c();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED /* 404 */:
                try {
                    Toast.makeText(this.context, AbstractC14664e.m51692c() ? "图片保存到相册成功" : "Success to save picture", 1).show();
                } catch (Exception e11) {
                    AbstractC14671l.m51722d(TAG, "NOTIFY_SAVE_IMAGE_SUCCESS fail " + e11.getMessage());
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_ENCRYPT_KEY_FAILED /* 405 */:
                try {
                    Toast.makeText(this.context, AbstractC14664e.m51692c() ? "图片保存到相册失败" : "Failed to save picture", 1).show();
                } catch (Exception e12) {
                    AbstractC14671l.m51722d(TAG, "NOTIFY_SAVE_IMAGE_FAIL fail " + e12.getMessage());
                }
                return true;
            default:
                return false;
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void hideLoadingView() {
        C17375h c17375h = this.wvUIModel;
        if (c17375h != null) {
            c17375h.m56555c();
        }
    }

    public void injectJsEarly(String str) {
        if (str.startsWith("javascript:")) {
            str = str.replace("javascript:", "");
        }
        StringBuilder sb2 = this.injectJs;
        sb2.append(str);
        sb2.append(";\n");
        if (getUCExtension() != null) {
            getUCExtension().setInjectJSProvider(new C0320b(), 1);
        }
    }

    public void insertH5MonitorData(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mH5MonitorCache == null) {
            this.mH5MonitorCache = new Hashtable<>();
        }
        Hashtable<String, String> hashtable = this.mH5MonitorCache.get(str);
        if (hashtable == null) {
            hashtable = new Hashtable<>();
            this.mH5MonitorCache.put(str, hashtable);
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        hashtable.put(str2, str3);
    }

    public boolean isLive() {
        return this.isLive;
    }

    public void isPageEmpty(InterfaceC0337s interfaceC0337s) {
        evaluateJavascript("(function(d){var filteredTagNames={'IFRAME':1,'STYLE':1,'HTML':1,'BODY':1,'HEAD':1,'SCRIPT':1,'TITLE':1};if(d.body){for(var nodes=d.body.childNodes,i=0;i<nodes.length;i++){var node=nodes[i];if(node!=undefined){if(node.nodeType==1&&filteredTagNames[node.tagName]!=1&&node.style.display!='none'){return'0'}else if(node.nodeType==3&&node.nodeValue.trim().length>0){return'0'}}}}return'1'}(document))", new C0321c(interfaceC0337s));
    }

    public boolean isStaticWebView() {
        return this.mIsStaticWebView;
    }

    @Override // com.p125uc.webview.export.WebView, p317j0.InterfaceC17370c
    public void loadUrl(String str) {
        if (str == null) {
            return;
        }
        boolean zM51750f = AbstractC14673n.m51750f(str);
        if (zM51750f && AbstractC14329k.m50547b(str)) {
            String strM963b = C0302b.m962c().m963b();
            if (TextUtils.isEmpty(strM963b)) {
                HashMap map = new HashMap(2);
                map.put("cause", "GET_ACCESS_FORBIDDEN");
                map.put("url", str);
                onMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
                return;
            }
            try {
                super.loadUrl(strM963b);
                return;
            } catch (Exception e11) {
                AbstractC14671l.m51722d(TAG, e11.getMessage());
                return;
            }
        }
        if (zM51750f) {
            try {
                HashMap map2 = new HashMap();
                map2.put("userAgent", getUserAgentString());
                String strPrefetchData = WMLPrefetch.getInstance().prefetchData(str, map2);
                if (!TextUtils.isEmpty(strPrefetchData)) {
                    str = strPrefetchData;
                }
            } catch (Throwable th2) {
                AbstractC14671l.m51722d(TAG, "failed to call prefetch: " + th2.getMessage());
                th2.getStackTrace();
            }
        }
        AbstractC17372e.m56551a();
        if (zM51750f && WebView.getCoreType() == 3) {
            tryPrcacheDocument(str);
        }
        try {
            C0346g.m1045h().m1055k(this, str);
            AbstractC14671l.m51727i(TAG, "loadUrl : " + str);
            super.loadUrl(str);
        } catch (Exception e12) {
            AbstractC14671l.m51722d(TAG, e12.getMessage());
        }
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 15 && this.webChromeClient.f924c != null) {
            this.webChromeClient.f924c.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i12, intent));
            this.webChromeClient.f924c = null;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.p125uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AbstractC14671l.m51719a(TAG, " webview attach to window, and execute remain task");
        Iterator it = InterfaceC17370c.f50316j0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        InterfaceC17370c.f50316j0.clear();
        super.onAttachedToWindow();
    }

    @Override // com.p125uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0346g.m1045h().m1056l(this);
        List list = InterfaceC17370c.f50316j0;
        if (list.size() != 0) {
            list.clear();
        }
        if (!this.mIsCoreDestroy || this.isRealDestroyed) {
            return;
        }
        AbstractC14671l.m51727i(TAG, "destroy real core");
        try {
            if (WebView.getCoreType() != 2) {
                super.coreDestroy();
                super.destroy();
            } else {
                getSettings().setJavaScriptEnabled(false);
                new Handler().postDelayed(new RunnableC0328j(), 50L);
            }
        } catch (Throwable unused) {
        }
        this.isRealDestroyed = true;
    }

    public void onLowMemory() {
    }

    public void onMessage(int i11, Object obj) {
        if (this.mHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.obj = obj;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    @Override // com.p125uc.webview.export.WebView
    @TargetApi(11)
    public void onPause() {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onPause();
        }
        super.onPause();
        C13871d.m49175c().m49178d(3001);
    }

    @Override // com.p125uc.webview.export.WebView
    @TargetApi(11)
    public void onResume() {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onResume();
        }
        try {
            super.onResume();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C13871d.m49175c().m49179e(3002, this, getUrl(), new Object[0]);
        this.isLive = true;
    }

    @Override // com.p125uc.webview.export.WebView, android.view.View
    public void onWindowVisibilityChanged(int i11) {
        Window window;
        if (i11 == 0) {
            Context context = getContext();
            if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null) {
                View decorView = window.getDecorView();
                decorView.postDelayed(new RunnableC0327i(decorView), 100L);
            }
        }
        super.onWindowVisibilityChanged(i11);
    }

    @Override // com.p125uc.webview.export.WebView
    public void postUrl(String str, byte[] bArr) {
        if (str == null) {
            return;
        }
        if (!AbstractC14673n.m51750f(str) || !AbstractC14329k.m50547b(str)) {
            AbstractC17372e.m56551a();
            try {
                C0346g.m1045h().m1055k(this, str);
                AbstractC14671l.m51727i(TAG, "postUrl : " + str);
                super.postUrl(str, bArr);
                return;
            } catch (Exception e11) {
                AbstractC14671l.m51722d(TAG, e11.getMessage());
                return;
            }
        }
        String strM963b = C0302b.m962c().m963b();
        if (TextUtils.isEmpty(strM963b)) {
            HashMap map = new HashMap(2);
            map.put("cause", "POST_ACCESS_FORBIDDEN");
            map.put("url", str);
            onMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
            return;
        }
        try {
            loadUrl(strM963b);
        } catch (Exception e12) {
            AbstractC14671l.m51722d(TAG, e12.getMessage());
        }
    }

    public void refresh() {
        reload();
    }

    @Override // com.p125uc.webview.export.WebView
    public void reload() {
        try {
            HashMap map = new HashMap();
            map.put("userAgent", getUserAgentString());
            WMLPrefetch.getInstance().prefetchData(getCurrentUrl(), map);
        } catch (Throwable th2) {
            AbstractC14671l.m51722d(TAG, "failed to call prefetch: " + th2.getMessage());
            th2.printStackTrace();
        }
        super.reload();
    }

    public void script2NativeCallback(String str, ValueCallback<String> valueCallback) {
        int i11 = this.mWvNativeCallbackId + 1;
        this.mWvNativeCallbackId = i11;
        AbstractC14672m.m51744c(String.valueOf(i11), valueCallback);
        loadUrl("javascript:console.log('wvNativeCallback/" + i11 + "/'+function(){var s = " + str + "; return (typeof s === 'object' ? JSON.stringify(s) : typeof s === 'string' ? '\"' + s + '\"' : s);}())");
    }

    public void setCurrentUrl(String str, String str2) {
        this.currentUrl = str;
        AbstractC14671l.m51737s(TAG, "setCurrentUrl: " + str + " state : " + str2);
    }

    @Override // p317j0.InterfaceC17370c
    public void setDataOnActive(String str) {
        this.dataOnActive = str;
    }

    public void setOnErrorTime(long j11) {
        this.onErrorTime = j11;
    }

    public void setPageCacheCapacity(int i11) {
        if (getUCExtension() != null) {
            getUCExtension().getUCSettings();
            UCSettings.setGlobalIntValue("CachePageNumber", i11);
        }
    }

    public void setSupportDownload(boolean z11) {
        this.supportDownload = z11;
    }

    public void setUserAgentString(String str) {
        getSettings().setUserAgentString(str);
    }

    @Override // com.p125uc.webview.export.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (!(webChromeClient instanceof C0352m)) {
            throw new WindVaneError("Your WebChromeClient must be extended from WVUCWebChromeClient");
        }
        C0352m c0352m = (C0352m) webChromeClient;
        this.webChromeClient = c0352m;
        c0352m.f923b = this;
        super.setWebChromeClient(webChromeClient);
    }

    @Override // com.p125uc.webview.export.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (!(webViewClient instanceof C0353n)) {
            throw new WindVaneError("Your WebViewClient must be extended from WVUCWebViewClient");
        }
        this.webViewClient = (C0353n) webViewClient;
        super.setWebViewClient(webViewClient);
    }

    public void setWvUIModel(C17375h c17375h) {
        this.wvUIModel = c17375h;
    }

    @Override // p317j0.InterfaceC17370c
    public void showLoadingView() {
        C17375h c17375h = this.wvUIModel;
        if (c17375h != null) {
            c17375h.m56562j();
        }
    }

    @Override // com.p125uc.webview.export.WebView
    public void stopLoading() {
        isStop = true;
        super.stopLoading();
    }

    public static void initUCCore(Context context) {
        boolean zM1061c;
        if (C14319a.m50505e().m50514j() == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for uc key is null").printStackTrace();
            return;
        }
        if (C14319a.f42267y == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for context is nulll").printStackTrace();
            return;
        }
        AtomicBoolean atomicBoolean = sCoreInitialized;
        if (!atomicBoolean.compareAndSet(false, true)) {
            AbstractC14671l.m51719a(TAG, "uc core has been initialized");
            return;
        }
        try {
            zM1061c = AbstractC0351l.m1061c();
        } catch (Exception unused) {
        }
        if (!zM1061c && AbstractC0351l.m1064f("x86")) {
            AbstractC14671l.m51727i(TAG, "UCCore use x86 core");
            atomicBoolean.set(true);
            return;
        }
        if (AbstractC14664e.m51691b()) {
            if (TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, UCSoSettings.getInstance().UC_CORE_THICK) && C14319a.m50505e().m50520p()) {
                openUCDebug = true;
            }
            AbstractC14671l.m51727i(TAG, "use 3.0 debug core, use 64bit = [" + zM1061c + "]");
        } else {
            AbstractC14671l.m51727i(TAG, "use 3.0 release core, use 64bit = [" + zM1061c + "]");
        }
        try {
            shouldUCLibInit.set(true);
            AbstractC14671l.m51722d(TAG, "init uclib inner");
            C14319a c14319aM50505e = C14319a.m50505e();
            if (c14319aM50505e != null) {
                initUCLIb(c14319aM50505e.m50514j(), C14319a.f42267y);
            } else {
                initUCLIb(null, C14319a.f42267y);
            }
        } catch (Throwable unused2) {
            initUCLIb(C14319a.f42267y);
        }
    }

    @Override // com.p125uc.webview.export.WebView, p317j0.InterfaceC17370c
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        AbstractC14671l.m51719a(TAG, "evaluateJavascript : " + str);
        if (this.isLive) {
            if (str.length() > 10 && "javascript:".equals(str.substring(0, 11).toLowerCase())) {
                str = str.substring(11);
            }
            if (!evaluateJavascriptSupported && getCurrentViewCoreType() != 3) {
                if (valueCallback != null) {
                    script2NativeCallback(str, valueCallback);
                    return;
                }
                loadUrl("javascript:" + str);
                return;
            }
            try {
                super.evaluateJavascript(str, valueCallback);
            } catch (Exception unused) {
                if (getCurrentViewCoreType() != 3) {
                    evaluateJavascriptSupported = false;
                    evaluateJavascript(str, valueCallback);
                    C20314a.commitUCWebviewError("2", str, UCCore.EVENT_EXCEPTION);
                }
            } catch (NoSuchMethodError unused2) {
                if (getCurrentViewCoreType() != 3) {
                    evaluateJavascriptSupported = false;
                    evaluateJavascript(str, valueCallback);
                }
            }
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void fireEvent(String str, String str2) {
        getWVCallBackContext().fireEvent(str, str2);
    }

    private static boolean initUCLIb(String[] strArr, Context context) {
        AbstractC14671l.m51719a(TAG, "UCSDK initUCLib begin ");
        C14324f c14324f = C0301a.f761b;
        setUseSystemWebView(c14324f.f42382o);
        if (AbstractC14664e.m51691b()) {
            UCCore.setPrintLog(true);
        } else {
            UCCore.setPrintLog(false);
        }
        AbstractC14671l.m51719a(TAG, "UCSDK initUCLib UseSystemWebView " + mUseSystemWebView);
        if (C17367a.m56545b().m56547c()) {
            return true;
        }
        try {
            setUcCoreUrl(c14324f.f42384q);
            if (strArr == null && AbstractC14664e.m51694e()) {
                strArr = AbstractC14102c.f41679b;
            }
            Object[] objArr = {Boolean.TRUE, Boolean.FALSE, new C0322d(), "[all]", "[all]"};
            File file = new File(ucCore7ZFilePath(context));
            AbstractC14671l.m51727i(TAG, "uccore policy:[" + c14324f.f42357Q + "]");
            AbstractC14671l.m51727i(TAG, "sandbox:policy [" + c14324f.f42359S + "];timeout [" + c14324f.f42361U + "]]");
            if (!TextUtils.equals(AbstractC14660a.m51665b(context), context.getPackageName() + ":sandboxed_privilege_process0")) {
                if (!TextUtils.equals(AbstractC14660a.m51665b(context), context.getPackageName() + ":sandboxed_process0")) {
                    if (!TextUtils.equals(AbstractC14660a.m51665b(context), context.getPackageName() + ":gpu_process") && c14324f.f42357Q == 0 && file.exists()) {
                        AbstractC14671l.m51727i(TAG, "内置uc初始化");
                        return initUCLibBy7Z(strArr, context, objArr);
                    }
                }
            }
            return false;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, "UCCore init fail " + e11.getMessage());
            return false;
        }
    }

    @Deprecated
    public static void setCoreEventCallback(AbstractC17368a abstractC17368a) {
    }

    public void setPerformanceDelegate(InterfaceC19007a interfaceC19007a) {
    }

    public WVUCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, isUseSystemWebView(context));
        this.bizCode = "";
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new ViewOnClickListenerC0319a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
        init();
    }

    public WVUCWebView(Context context) {
        super(context, isUseSystemWebView(context));
        this.bizCode = "";
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new ViewOnClickListenerC0319a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
        init();
    }

    public WVUCWebView(Context context, boolean z11) {
        super(context, isUseSystemWebView(context));
        this.bizCode = "";
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new ViewOnClickListenerC0319a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context;
        this.mIsStaticWebView = z11;
        if (C20327n.getWvMonitorInterface() != null) {
            C20327n.getWvMonitorInterface().WebViewWrapType(context.getClass().getSimpleName());
        }
        if (z11) {
            setWebViewClient(new C0353n(context));
            setWebChromeClient(new C0352m(context));
            UCExtension uCExtension = getUCExtension();
            if (uCExtension != null) {
                uCExtension.setClient(new C0349j(this));
                return;
            }
            return;
        }
        init();
    }
}
