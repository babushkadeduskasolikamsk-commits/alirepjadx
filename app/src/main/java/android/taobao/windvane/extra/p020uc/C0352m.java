package android.taobao.windvane.extra.p020uc;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.widget.EditText;
import com.p125uc.webview.export.GeolocationPermissions;
import com.p125uc.webview.export.JsPromptResult;
import com.p125uc.webview.export.JsResult;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebView;
import p028b0.AbstractC3127a;
import p142d0.C13871d;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14672m;
import p235g0.AbstractC14673n;
import p317j0.InterfaceC17370c;

/* renamed from: android.taobao.windvane.extra.uc.m */
/* loaded from: classes3.dex */
public class C0352m extends WebChromeClient {

    /* renamed from: d */
    public static final String f919d;

    /* renamed from: e */
    public static final String f920e;

    /* renamed from: f */
    public static final String f921f;

    /* renamed from: a */
    public Context f922a;

    /* renamed from: b */
    public InterfaceC17370c f923b = null;

    /* renamed from: c */
    public ValueCallback f924c = null;

    /* renamed from: android.taobao.windvane.extra.uc.m$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsPromptResult f925a;

        public a(JsPromptResult jsPromptResult) {
            this.f925a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f925a.confirm();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f927a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f927a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f927a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f927a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f927a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f927a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14671l.m51719a("WVUCWebChromeClient", " openFileChooser permission denied");
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f929a;

        public d(ValueCallback valueCallback) {
            this.f929a = valueCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14671l.m51719a("WVUCWebChromeClient", " openFileChooser permission granted");
            C0352m.super.openFileChooser(this.f929a);
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f931a;

        public e(JsResult jsResult) {
            this.f931a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f931a.confirm();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$f */
    public class f implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f933a;

        public f(JsResult jsResult) {
            this.f933a = jsResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f933a.cancel();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f935a;

        public g(JsResult jsResult) {
            this.f935a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f935a.cancel();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f937a;

        public h(JsResult jsResult) {
            this.f937a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f937a.confirm();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$i */
    public class i implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f939a;

        public i(JsResult jsResult) {
            this.f939a = jsResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f939a.cancel();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$j */
    public class j implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        public final /* synthetic */ JsPromptResult f941a;

        public j(JsPromptResult jsPromptResult) {
            this.f941a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f941a.cancel();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.m$k */
    public class k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsPromptResult f943a;

        public k(JsPromptResult jsPromptResult) {
            this.f943a = jsPromptResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f943a.cancel();
        }
    }

    static {
        f919d = AbstractC14664e.m51692c() ? "来自于：" : "From: ";
        f920e = AbstractC14664e.m51692c() ? "确定" : "OK";
        f921f = AbstractC14664e.m51692c() ? "取消" : "Cancel";
    }

    public C0352m() {
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (C13871d.m49175c().m49178d(2001).f41218a) {
            return true;
        }
        String strMessage = consoleMessage.message();
        if (strMessage != null) {
            if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("hybrid://")) {
                AbstractC14671l.m51719a("WVUCWebChromeClient", "Call from console.log");
                if (this.f923b != null) {
                    WVJsBridge.getInstance().callMethod(this.f923b, strMessage);
                    return true;
                }
            }
            if (strMessage.startsWith("wvNativeCallback")) {
                String strSubstring = strMessage.substring(strMessage.indexOf("/") + 1);
                int iIndexOf = strSubstring.indexOf("/");
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                ValueCallback valueCallbackM51743b = AbstractC14672m.m51743b(strSubstring2);
                if (valueCallbackM51743b != null) {
                    valueCallbackM51743b.onReceiveValue(strSubstring3);
                    AbstractC14672m.m51742a(strSubstring2);
                } else {
                    AbstractC14671l.m51722d("WVUCWebChromeClient", "NativeCallback failed: " + strSubstring3);
                }
                return true;
            }
        }
        if (AbstractC14671l.m51726h()) {
            int i11 = b.f927a[consoleMessage.messageLevel().ordinal()];
            if (i11 == 1) {
                AbstractC14671l.m51721c("WVUCWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else if (i11 == 2) {
                AbstractC14671l.m51724f("WVUCWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else if (i11 != 3) {
                AbstractC14671l.m51721c("WVUCWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            } else {
                AbstractC14671l.m51741w("WVUCWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, true, false);
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (webView.isDestroied()) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", "cannot call [onJsAlert], for webview has been destroyed");
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
            builder.setTitle(f919d + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(f920e, new e(jsResult));
            builder.setOnCancelListener(new f(jsResult));
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th2) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", th2.getMessage());
            jsResult.confirm();
        }
        return true;
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (webView.isDestroied()) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", "cannot call [onJsConfirm], for webview has been destroyed");
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsResult.confirm();
            return true;
        }
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
            builder.setTitle(f919d + Uri.parse(str).getHost()).setMessage(str2).setPositiveButton(f920e, new h(jsResult)).setNeutralButton(f921f, new g(jsResult));
            builder.setOnCancelListener(new i(jsResult));
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th2) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", th2.getMessage());
            jsResult.confirm();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p125uc.webview.export.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (webView.isDestroied()) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", "cannot call [onJsPrompt], for webview has been destroyed");
            return true;
        }
        Context context_getContext = ((WVUCWebView) webView)._getContext();
        if ((context_getContext instanceof Activity) && ((Activity) context_getContext).isFinishing()) {
            jsPromptResult.confirm();
            return true;
        }
        if (str3 != null && str3.equals("wv_hybrid:")) {
            WVJsBridge.getInstance().callMethod((InterfaceC17370c) webView, str2);
            jsPromptResult.confirm("");
            return true;
        }
        try {
            EditText editText = new EditText(webView.getContext());
            editText.setText(str3);
            String host = Uri.parse(str).getHost();
            AlertDialog alertDialogCreate = new AlertDialog.Builder(webView.getContext()).setTitle(f919d + host).setView(editText).setMessage(str2).setPositiveButton(f920e, new a(jsPromptResult)).setNegativeButton(f921f, new k(jsPromptResult)).setOnCancelListener(new j(jsPromptResult)).create();
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Throwable th2) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", th2.getMessage());
            jsPromptResult.confirm();
        }
        return true;
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        if (!AbstractC14673n.m51750f(str)) {
            super.onReceivedTitle(webView, str);
            return;
        }
        AbstractC14671l.m51727i("WVUCWebChromeClient", "ignore default title : " + str);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        AbstractC14671l.m51719a("WVUCWebChromeClient", " onShowFileChooser");
        if (fileChooserParams != null && valueCallback != null) {
            this.f924c = valueCallback;
            try {
                ((Activity) ((WVUCWebView) webView)._getContext()).startActivityForResult(Intent.createChooser(fileChooserParams.createIntent(), "choose"), 15);
                return true;
            } catch (Throwable th2) {
                AbstractC14671l.m51722d("WVUCWebChromeClient", th2.getMessage());
                th2.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void openFileChooser(ValueCallback valueCallback) {
        AbstractC14671l.m51719a("WVUCWebChromeClient", " openFileChooser");
        Context context = this.f922a;
        if (context == null) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", "context is null");
            return;
        }
        try {
            AbstractC3127a.m14571b(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}).m14582h(new d(valueCallback)).m14581g(new c()).m14578d();
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVUCWebChromeClient", e11.getMessage());
        }
    }

    public C0352m(Context context) {
        this.f922a = context;
    }
}
