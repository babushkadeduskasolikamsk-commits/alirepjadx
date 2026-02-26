package android.taobao.windvane.webview;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.config.C0302b;
import android.taobao.windvane.jsbridge.WVAppEvent;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p028b0.AbstractC3127a;
import p142d0.C13871d;
import p202f.AbstractC14329k;
import p202f.C14319a;
import p203f0.AbstractC14332b;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14666g;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14672m;
import p235g0.AbstractC14673n;
import p284i0.C15233a;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.AbstractC17371d;
import p317j0.AbstractC17372e;
import p317j0.AbstractC17374g;
import p317j0.C17375h;
import p317j0.C17376i;
import p317j0.C17377j;
import p317j0.InterfaceC17370c;
import p443o.C19529a;
import p479p.C19996b;
import p502q.C20327n;

/* loaded from: classes3.dex */
public class WVWebView extends WebView implements Handler.Callback, InterfaceC17370c {

    /* renamed from: C */
    public static boolean f1081C = true;

    /* renamed from: A */
    public boolean f1082A;

    /* renamed from: B */
    public SparseArray f1083B;

    /* renamed from: a */
    public String f1084a;

    /* renamed from: b */
    public int f1085b;

    /* renamed from: c */
    public boolean f1086c;

    /* renamed from: d */
    public Context f1087d;

    /* renamed from: e */
    public Handler f1088e;

    /* renamed from: f */
    public C17377j f1089f;

    /* renamed from: g */
    public C17376i f1090g;

    /* renamed from: h */
    public boolean f1091h;

    /* renamed from: i */
    public C17375h f1092i;

    /* renamed from: j */
    public boolean f1093j;

    /* renamed from: k */
    public boolean f1094k;

    /* renamed from: l */
    public boolean f1095l;

    /* renamed from: m */
    public String f1096m;

    /* renamed from: n */
    public String f1097n;

    /* renamed from: o */
    public final String f1098o;

    /* renamed from: p */
    public WVPluginEntryManager f1099p;

    /* renamed from: q */
    public C19529a f1100q;

    /* renamed from: r */
    public C19996b f1101r;

    /* renamed from: s */
    public View.OnLongClickListener f1102s;

    /* renamed from: t */
    public long f1103t;

    /* renamed from: u */
    public C15233a f1104u;

    /* renamed from: v */
    public String[] f1105v;

    /* renamed from: w */
    public String f1106w;

    /* renamed from: x */
    public View.OnClickListener f1107x;

    /* renamed from: y */
    public float f1108y;

    /* renamed from: z */
    public float f1109z;

    /* renamed from: android.taobao.windvane.webview.WVWebView$a */
    public class ViewOnLongClickListenerC0401a implements View.OnLongClickListener {
        public ViewOnLongClickListenerC0401a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            WebView.HitTestResult hitTestResult;
            try {
                hitTestResult = WVWebView.this.getHitTestResult();
            } catch (Exception unused) {
                hitTestResult = null;
            }
            if (hitTestResult == null || !WVWebView.this.f1086c) {
                return false;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVWebView", "Long click on WebView, " + hitTestResult.getExtra());
            }
            if (hitTestResult.getType() != 8 && hitTestResult.getType() != 5) {
                return false;
            }
            WVWebView.this.f1106w = hitTestResult.getExtra();
            WVWebView wVWebView = WVWebView.this;
            wVWebView.f1104u = new C15233a(wVWebView.f1087d, wVWebView, wVWebView.f1105v, WVWebView.this.f1107x);
            WVWebView.this.f1104u.m53099i();
            return true;
        }
    }

    /* renamed from: android.taobao.windvane.webview.WVWebView$b */
    public class ViewOnClickListenerC0402b implements View.OnClickListener {

        /* renamed from: android.taobao.windvane.webview.WVWebView$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                WVWebView.this.f1088e.sendEmptyMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_ENCRYPT_KEY_FAILED);
            }
        }

        /* renamed from: android.taobao.windvane.webview.WVWebView$b$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC14666g.m51702f(WVWebView.this.f1087d.getApplicationContext(), WVWebView.this.f1106w, WVWebView.this.f1088e);
            }
        }

        public ViewOnClickListenerC0402b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WVWebView.this.f1105v != null && WVWebView.this.f1105v.length > 0 && WVWebView.this.f1105v[0].equals(view.getTag())) {
                try {
                    AbstractC3127a.m14571b(WVWebView.this.f1087d, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).m14582h(new b()).m14581g(new a()).m14578d();
                } catch (Exception unused) {
                }
            }
            if (WVWebView.this.f1104u != null) {
                WVWebView.this.f1104u.m53096f();
            }
        }
    }

    /* renamed from: android.taobao.windvane.webview.WVWebView$c */
    public class C0403c implements DownloadListener {
        public C0403c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVWebView", "Download start, url: " + str + " contentDisposition: " + str3 + " mimetype: " + str4 + " contentLength: " + j11);
            }
            if (!WVWebView.this.f1093j) {
                AbstractC14671l.m51739u("WVWebView", "DownloadListener is not support for webview.");
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            try {
                WVWebView.this.f1087d.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(WVWebView.this.f1087d, "对不起，您的设备找不到相应的程序", 1).show();
                AbstractC14671l.m51722d("WVWebView", "DownloadListener not found activity to open this url.");
            }
        }
    }

    public WVWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1084a = "";
        this.f1085b = 1000;
        this.f1086c = true;
        this.f1088e = null;
        this.f1092i = null;
        this.f1093j = true;
        this.f1094k = false;
        this.f1095l = AbstractC14664e.m51693d();
        this.f1096m = null;
        this.f1097n = null;
        this.f1098o = "?wvFackUrlState=";
        this.f1100q = null;
        this.f1101r = null;
        this.f1102s = null;
        this.f1103t = 0L;
        this.f1104u = null;
        this.f1105v = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save picture to album"};
        this.f1107x = new ViewOnClickListenerC0402b();
        this.f1082A = true;
        this.f1083B = new SparseArray();
        this.f1087d = context;
        m1115h();
    }

    /* renamed from: h */
    private void m1115h() {
        if (AbstractC14664e.m51693d()) {
            C13871d.m49175c().m49178d(3008);
        }
        this.f1088e = new Handler(Looper.getMainLooper(), this);
        C17377j c17377j = new C17377j(this.f1087d);
        this.f1089f = c17377j;
        super.setWebViewClient(c17377j);
        C17376i c17376i = new C17376i(this.f1087d);
        this.f1090g = c17376i;
        super.setWebChromeClient(c17376i);
        this.f1090g.f50330c = this;
        setVerticalScrollBarEnabled(false);
        requestFocus();
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        AbstractC17371d.m56549a(this.f1087d);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        String strM50508b = C14319a.m50505e().m50508b();
        String strM50509c = C14319a.m50505e().m50509c();
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(strM50508b) && !TextUtils.isEmpty(strM50509c)) {
                userAgentString = userAgentString + " AliApp(" + strM50508b + "/" + strM50509c + ")";
            }
            if (!userAgentString.contains("TTID/") && !TextUtils.isEmpty(C14319a.m50505e().m50511g())) {
                userAgentString = userAgentString + " TTID/" + C14319a.m50505e().m50511g();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setDatabaseEnabled(false);
        String str = "/data/data/" + this.f1087d.getPackageName() + "/databases";
        settings.setDatabasePath(str);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(str);
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        Context context = this.f1087d;
        if (context != null && context.getCacheDir() != null) {
            settings.setAppCachePath(this.f1087d.getCacheDir().getAbsolutePath());
        }
        settings.setTextZoom(100);
        if (AbstractC14671l.m51726h()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        WVJsBridge.getInstance().init();
        this.f1099p = new WVPluginEntryManager(this.f1087d, this);
        WVAppEvent wVAppEvent = new WVAppEvent();
        wVAppEvent.initialize(this.f1087d, this);
        addJsObject("AppEvent", wVAppEvent);
        this.f1100q = new C19529a();
        C13871d.m49175c().m49177b(this.f1100q, C13871d.f41220e);
        this.f1101r = new C19996b(this);
        C13871d.m49175c().m49177b(this.f1101r, C13871d.f41222g);
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.f1087d.getSystemService("clipboard");
            if (clipboardManager != null) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null || "intent:#Intent;S.K_1171477665=;end".equals(primaryClip.getItemAt(0).coerceToText(this.f1087d).toString())) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("初始化", ""));
                }
            }
        } catch (Exception unused) {
        }
        this.f1092i = new C17375h(this.f1087d, this);
        View.OnLongClickListener viewOnLongClickListenerC0401a = new ViewOnLongClickListenerC0401a();
        this.f1102s = viewOnLongClickListenerC0401a;
        setOnLongClickListener(viewOnLongClickListenerC0401a);
        setDownloadListener(new C0403c());
        AbstractC17374g.m56552a();
        this.f1091h = true;
        if (C20327n.getPackageMonitorInterface() != null) {
            C20327n.getPerformanceMonitor().didWebViewInitAtTime(System.currentTimeMillis());
        }
        if (AbstractC17371d.m56550b()) {
            try {
                setLayerType(1, null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        addJavascriptInterface(new WVBridgeEngine(this), "__windvane__");
    }

    @Override // p317j0.InterfaceC17370c
    public Context _getContext() {
        return getContext();
    }

    @Override // p317j0.InterfaceC17370c
    public boolean _post(Runnable runnable) {
        if (isAttachedToWindow() || Build.VERSION.SDK_INT >= 24) {
            return post(runnable);
        }
        AbstractC14671l.m51719a("WVWebView", " webview has not attach to window");
        InterfaceC17370c.f50316j0.add(runnable);
        return true;
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if ("accessibility".equals(str) || "accessibilityTraversal".equals(str)) {
            return;
        }
        super.addJavascriptInterface(obj, str);
    }

    @Override // p317j0.InterfaceC17370c
    public void addJsObject(String str, Object obj) {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.addEntry(str, obj);
        }
    }

    @Override // android.webkit.WebView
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

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f1091h) {
            this.f1091h = false;
            InputMethodManager inputMethodManager = (InputMethodManager) this.f1087d.getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getApplicationWindowToken(), 0);
            }
            super.setWebViewClient(null);
            super.setWebChromeClient(null);
            this.f1089f = null;
            this.f1090g = null;
            WVJsBridge.getInstance().tryToRunTailBridges();
            this.f1099p.onDestroy();
            Handler handler = this.f1088e;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f1088e = null;
            }
            C13871d.m49175c().m49178d(3003);
            C13871d.m49175c().m49182h(this.f1100q);
            C13871d.m49175c().m49182h(this.f1101r);
            removeAllViews();
            this.f1104u = null;
            this.f1107x = null;
            this.f1102s = null;
            setOnLongClickListener(null);
            ConcurrentHashMap concurrentHashMap = InterfaceC17370c.f50315i0;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            try {
                super.destroy();
            } catch (Exception unused) {
            }
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void evaluateJavascript(String str) {
        evaluateJavascript(str, null);
    }

    @Override // p317j0.InterfaceC17370c
    public void fireEvent(String str, String str2) {
        getWVCallBackContext().fireEvent(str, str2);
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        return (int) (super.getContentHeight() * super.getScale());
    }

    public String getCurrentUrl() {
        String url = super.getUrl();
        if (url == null) {
            AbstractC14671l.m51737s("WVWebView", "getUrl by currentUrl: " + this.f1096m);
            return this.f1096m;
        }
        AbstractC14671l.m51737s("WVWebView", "getUrl by webview: " + url);
        return url;
    }

    @Override // p317j0.InterfaceC17370c
    public String getDataOnActive() {
        return this.f1097n;
    }

    @Override // p317j0.InterfaceC17370c
    public Object getJsObject(String str) {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager == null) {
            return null;
        }
        return wVPluginEntryManager.getEntry(str);
    }

    @Override // android.webkit.WebView, p317j0.InterfaceC17370c
    public String getUrl() {
        return getCurrentUrl();
    }

    @Override // p317j0.InterfaceC17370c
    public String getUserAgentString() {
        return getSettings().getUserAgentString();
    }

    @Override // p317j0.InterfaceC17370c
    public View getView() {
        return this;
    }

    @Deprecated
    public WVCallBackContext getWVCallBackContext() {
        return new WVCallBackContext(this);
    }

    public Handler getWVHandler() {
        return this.f1088e;
    }

    public C17375h getWvUIModel() {
        return this.f1092i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 400:
                C17375h c17375h = this.f1092i;
                if (c17375h.m56556d() & (c17375h != null)) {
                    this.f1092i.m56562j();
                    this.f1092i.m56563k(1);
                }
                return true;
            case 401:
                C17375h c17375h2 = this.f1092i;
                if (c17375h2.m56556d() & (c17375h2 != null)) {
                    this.f1092i.m56555c();
                    this.f1092i.m56558f();
                }
                if (this.f1103t != 0 && System.currentTimeMillis() - this.f1103t > DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS) {
                    this.f1092i.m56554b();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY /* 402 */:
                this.f1092i.m56557e();
                this.f1103t = System.currentTimeMillis();
                C17375h c17375h3 = this.f1092i;
                if (c17375h3.m56556d() & (c17375h3 != null)) {
                    this.f1092i.m56555c();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED /* 403 */:
                C17375h c17375h4 = this.f1092i;
                if (c17375h4.m56556d() & (c17375h4 != null)) {
                    this.f1092i.m56555c();
                }
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED /* 404 */:
                Toast.makeText(this.f1087d, AbstractC14664e.m51692c() ? "图片保存到相册成功" : "Success to save picture", 1).show();
                return true;
            case SecExceptionCode.SEC_ERROR_DYN_ENC_GET_ENCRYPT_KEY_FAILED /* 405 */:
                Toast.makeText(this.f1087d, AbstractC14664e.m51692c() ? "图片保存到相册失败" : "Failed to save picture", 1).show();
                return true;
            default:
                return false;
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void hideLoadingView() {
        C17375h c17375h = this.f1092i;
        if (c17375h != null) {
            c17375h.m56555c();
        }
    }

    /* renamed from: i */
    public void m1116i(int i11, int i12, Intent intent) {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onActivityResult(i11, i12, intent);
        }
    }

    /* renamed from: j */
    public void m1117j(int i11, Object obj) {
        if (this.f1088e != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.obj = obj;
            this.f1088e.sendMessage(messageObtain);
        }
    }

    /* renamed from: k */
    public void m1118k(String str, ValueCallback valueCallback) {
        int i11 = this.f1085b + 1;
        this.f1085b = i11;
        AbstractC14672m.m51744c(String.valueOf(i11), valueCallback);
        loadUrl("javascript:console.log('wvNativeCallback/" + i11 + "/'+function(){var s = " + str + "; return (typeof s === 'object' ? JSON.stringify(s) : typeof s === 'string' ? '\"' + s + '\"' : s);}())");
    }

    /* renamed from: l */
    public void m1119l(String str, String str2) {
        this.f1096m = str;
        AbstractC14671l.m51737s("WVWebView", "setCurrentUrl: " + str + " state : " + str2);
    }

    @Override // android.webkit.WebView
    public void loadData(String str, String str2, String str3) {
        if (this.f1091h) {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.f1091h) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVWebView", "loadDataWithBaseURL: baseUrl=" + str);
            }
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, p317j0.InterfaceC17370c
    public void loadUrl(String str) {
        if (AbstractC14673n.m51750f(str) && AbstractC14329k.m50547b(str)) {
            String strM963b = C0302b.m962c().m963b();
            if (TextUtils.isEmpty(strM963b)) {
                HashMap map = new HashMap(2);
                map.put("cause", "GET_ACCESS_FORBIDDEN");
                map.put("url", str);
                m1117j(SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY, map);
                return;
            }
            try {
                super.loadUrl(strM963b);
                return;
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVWebView", e11.getMessage());
                return;
            }
        }
        C13871d.m49175c().m49178d(3010);
        if (!this.f1091h || str == null) {
            return;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVWebView", "loadUrl: url=" + str);
        }
        AbstractC17372e.m56551a();
        try {
            AbstractC14332b.m50567a();
            super.loadUrl(str);
        } catch (Exception e12) {
            AbstractC14671l.m51722d("WVWebView", e12.getMessage());
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Iterator it = InterfaceC17370c.f50316j0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        InterfaceC17370c.f50316j0.clear();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        List list = InterfaceC17370c.f50316j0;
        if (list.size() != 0) {
            list.clear();
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onPause();
        }
        super.onPause();
        C13871d.m49175c().m49178d(3001);
    }

    @Override // android.webkit.WebView
    public void onResume() {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onResume();
        }
        super.onResume();
        C13871d.m49175c().m49179e(3002, this, getUrl(), new Object[0]);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        WVPluginEntryManager wVPluginEntryManager = this.f1099p;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onScrollChanged(i11, i12, i13, i14);
        }
        try {
            super.onScrollChanged(i11, i12, i13, i14);
        } catch (NullPointerException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (action == 0) {
            this.f1108y = motionEvent.getX();
            this.f1109z = motionEvent.getY();
            if (!this.f1082A) {
                this.f1083B.put(pointerId, MotionEvent.obtain(motionEvent));
                return true;
            }
        } else if (action == 2) {
            if (!this.f1082A && Math.abs(motionEvent.getY() - this.f1109z) > 5.0f) {
                return true;
            }
        } else if (action == 1) {
            if (!this.f1082A && Math.abs(motionEvent.getY() - this.f1109z) > 5.0f) {
                this.f1082A = true;
                return true;
            }
            MotionEvent motionEvent2 = (MotionEvent) this.f1083B.get(pointerId);
            if (motionEvent2 != null) {
                super.onTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.f1083B.remove(pointerId);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        super.pauseTimers();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d("WVWebView", "You  must be careful  to Call pauseTimers ,It's Global");
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (!this.f1091h || str == null) {
            return;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVWebView", "postUrl: url=" + str);
        }
        super.postUrl(str, bArr);
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        super.resumeTimers();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51722d("WVWebView", "You  must be careful  to Call resumeTimers ,It's Global");
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void setDataOnActive(String str) {
        this.f1097n = str;
    }

    public void setSupportDownload(boolean z11) {
        this.f1093j = z11;
    }

    public void setSupportFileSchema(boolean z11) {
        this.f1095l = z11;
    }

    public void setUserAgentString(String str) {
        getSettings().setUserAgentString(str);
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient instanceof C17376i) {
            C17376i c17376i = (C17376i) webChromeClient;
            this.f1090g = c17376i;
            c17376i.f50330c = this;
            super.setWebChromeClient(webChromeClient);
            return;
        }
        C17376i c17376i2 = this.f1090g;
        if (c17376i2 != null) {
            c17376i2.f50328a = webChromeClient;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient instanceof C17377j) {
            this.f1089f = (C17377j) webViewClient;
            super.setWebViewClient(webViewClient);
        } else {
            C17377j c17377j = this.f1089f;
            if (c17377j != null) {
                c17377j.f50336e = webViewClient;
            }
        }
    }

    @Override // p317j0.InterfaceC17370c
    public void showLoadingView() {
        C17375h c17375h = this.f1092i;
        if (c17375h != null) {
            c17375h.m56562j();
        }
    }

    @Override // android.webkit.WebView, p317j0.InterfaceC17370c
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (str != null && str.length() > 10 && "javascript:".equals(str.substring(0, 11).toLowerCase())) {
            str = str.substring(11);
        }
        if (f1081C) {
            try {
                super.evaluateJavascript(str, valueCallback);
                return;
            } catch (IllegalStateException unused) {
                f1081C = false;
                evaluateJavascript(str, valueCallback);
                return;
            } catch (NoSuchMethodError unused2) {
                f1081C = false;
                evaluateJavascript(str, valueCallback);
                return;
            }
        }
        if (valueCallback != null) {
            m1118k(str, valueCallback);
            return;
        }
        loadUrl("javascript:" + str);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map map) {
        if (!this.f1091h || str == null) {
            return;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVWebView", "loadUrl with headers: url=" + str);
        }
        super.loadUrl(str, map);
    }

    public WVWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1084a = "";
        this.f1085b = 1000;
        this.f1086c = true;
        this.f1088e = null;
        this.f1092i = null;
        this.f1093j = true;
        this.f1094k = false;
        this.f1095l = AbstractC14664e.m51693d();
        this.f1096m = null;
        this.f1097n = null;
        this.f1098o = "?wvFackUrlState=";
        this.f1100q = null;
        this.f1101r = null;
        this.f1102s = null;
        this.f1103t = 0L;
        this.f1104u = null;
        this.f1105v = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save picture to album"};
        this.f1107x = new ViewOnClickListenerC0402b();
        this.f1082A = true;
        this.f1083B = new SparseArray();
        this.f1087d = context;
        m1115h();
    }

    public WVWebView(Context context) {
        super(context);
        this.f1084a = "";
        this.f1085b = 1000;
        this.f1086c = true;
        this.f1088e = null;
        this.f1092i = null;
        this.f1093j = true;
        this.f1094k = false;
        this.f1095l = AbstractC14664e.m51693d();
        this.f1096m = null;
        this.f1097n = null;
        this.f1098o = "?wvFackUrlState=";
        this.f1100q = null;
        this.f1101r = null;
        this.f1102s = null;
        this.f1103t = 0L;
        this.f1104u = null;
        this.f1105v = new String[]{AbstractC14664e.m51692c() ? "保存到相册" : "Save picture to album"};
        this.f1107x = new ViewOnClickListenerC0402b();
        this.f1082A = true;
        this.f1083B = new SparseArray();
        this.f1087d = context;
        m1115h();
    }
}
