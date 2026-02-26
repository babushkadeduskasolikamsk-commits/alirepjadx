package android.taobao.windvane.jsbridge;

import android.os.Looper;
import android.text.TextUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13871d;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;
import p502q.C20327n;

/* loaded from: classes3.dex */
public class WVCallBackContext {
    private static final String TAG = "WVCallBackContext";
    private IJsApiFailedCallBack failedCallBack;
    private String instancename;
    private String methodname;
    private String objectname;
    private IJsApiSucceedCallBack succeedCallBack;
    private String token;
    private InterfaceC17370c webview;
    private boolean mNotiNavtive = false;
    private String mAction = null;

    /* renamed from: android.taobao.windvane.jsbridge.WVCallBackContext$a */
    public static class RunnableC0357a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC17370c f966a;

        /* renamed from: b */
        public final /* synthetic */ String f967b;

        public RunnableC0357a(InterfaceC17370c interfaceC17370c, String str) {
            this.f966a = interfaceC17370c;
            this.f967b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f966a.evaluateJavascript(this.f967b);
        }
    }

    public WVCallBackContext(InterfaceC17370c interfaceC17370c) {
        this.webview = interfaceC17370c;
    }

    private static void callback(InterfaceC17370c interfaceC17370c, String str, String str2) {
        if (AbstractC14671l.m51726h() && AbstractC14664e.m51693d() && !TextUtils.isEmpty(str2)) {
            try {
                new JSONObject(str2);
            } catch (JSONException unused) {
                AbstractC14671l.m51722d(TAG, "return param is not a valid json!\n" + str + "\n" + str2);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "{}";
        }
        try {
            try {
                runOnUiThread(interfaceC17370c, new RunnableC0357a(interfaceC17370c, String.format(str, formatJsonString(str2))));
            } catch (Exception e11) {
                AbstractC14671l.m51739u(TAG, e11.getMessage());
            }
        } catch (Exception e12) {
            AbstractC14671l.m51722d(TAG, "callback error. " + e12.getMessage());
        }
    }

    private static String formatJsonString(String str) {
        if (str.contains("\u2028")) {
            try {
                str = str.replace("\u2028", "\\u2028");
            } catch (Exception unused) {
            }
        }
        if (str.contains("\u2029")) {
            try {
                str = str.replace("\u2029", "\\u2029");
            } catch (Exception unused2) {
            }
        }
        return str.replace("\\", "\\\\").replace("'", "\\'");
    }

    private static void runOnUiThread(InterfaceC17370c interfaceC17370c, Runnable runnable) {
        if (interfaceC17370c == null || interfaceC17370c.getView() == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        try {
            interfaceC17370c._post(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void commitJsBridgeReturn(WVResult wVResult) {
        try {
            String str = "" + this.objectname + "." + this.methodname;
            String str2 = this.instancename;
            String str3 = wVResult.get(ANetBridge.RESULT_KEY, "HY_FAILED_EMPTY");
            String str4 = wVResult.get("msg", "");
            InterfaceC17370c interfaceC17370c = this.webview;
            C20327n.getJsBridgeMonitor().onJsBridgeReturn(str, str2, str3, str4, interfaceC17370c == null ? "unknown" : interfaceC17370c.getUrl());
        } catch (Throwable unused) {
        }
    }

    public void error() {
        error("{}");
    }

    public void fireEvent(String str, String str2) {
        AbstractC14671l.m51719a(TAG, "call fireEvent ");
        C13871d.m49175c().m49180f(3013, this.mAction, str, str2);
        callback(this.webview, String.format("window.WindVane && window.WindVane.fireEvent('%s', '%%s', %s);", str, null), str2);
    }

    public String getToken() {
        return this.token;
    }

    public InterfaceC17370c getWebview() {
        return this.webview;
    }

    public void setInstancename(String str) {
        this.instancename = str;
    }

    public void setNeedfireNativeEvent(String str, boolean z11) {
        this.mAction = str;
        this.mNotiNavtive = z11;
        AbstractC14671l.m51722d(TAG, "setNeedfireNativeEvent : " + str);
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setWebview(InterfaceC17370c interfaceC17370c) {
        this.webview = interfaceC17370c;
    }

    public void success() {
        success(WVResult.RET_SUCCESS);
    }

    public void successAndKeepAlive(String str) {
        AbstractC14671l.m51719a(TAG, "call success and keep alive");
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack == null || !(iJsApiSucceedCallBack instanceof IExtJsApiSuccessCallBack)) {
            callback(this.webview, String.format("javascript:window.WindVane&&window.WindVane.onSuccess('%s','%%s', true);", this.token), str);
        } else {
            ((IExtJsApiSuccessCallBack) iJsApiSucceedCallBack).successAndKeepAlive(str);
        }
    }

    public void error(WVResult wVResult) {
        if (wVResult != null) {
            error(wVResult.toJsonString());
            commitJsBridgeReturn(wVResult);
        }
    }

    public void success(WVResult wVResult) {
        if (wVResult != null) {
            wVResult.setSuccess();
            success(wVResult.toJsonString());
            commitJsBridgeReturn(wVResult);
        }
    }

    public static void fireEvent(InterfaceC17370c interfaceC17370c, String str, String str2) {
        AbstractC14671l.m51719a(TAG, "call fireEvent ");
        C13871d.m49175c().m49179e(3013, null, str, str2);
        callback(interfaceC17370c, String.format("window.WindVane && window.WindVane.fireEvent('%s', '%%s', %s);", str, null), str2);
    }

    public WVCallBackContext(InterfaceC17370c interfaceC17370c, String str, String str2, String str3) {
        this.webview = interfaceC17370c;
        this.token = str;
        this.objectname = str2;
        this.methodname = str3;
    }

    public void error(String str) {
        AbstractC14671l.m51719a(TAG, "call error ");
        IJsApiFailedCallBack iJsApiFailedCallBack = this.failedCallBack;
        if (iJsApiFailedCallBack != null) {
            iJsApiFailedCallBack.fail(str);
            return;
        }
        if (this.mNotiNavtive) {
            C13871d.m49175c().m49179e(3012, null, this.webview.getUrl(), this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        callback(this.webview, String.format("javascript:window.WindVane&&window.WindVane.onFailure(%s,'%%s');", this.token), str);
    }

    public void success(String str) {
        AbstractC14671l.m51719a(TAG, "call success ");
        IJsApiSucceedCallBack iJsApiSucceedCallBack = this.succeedCallBack;
        if (iJsApiSucceedCallBack != null) {
            iJsApiSucceedCallBack.succeed(str);
            return;
        }
        if (this.mNotiNavtive) {
            C13871d.m49175c().m49179e(3011, null, this.webview.getUrl(), this.mAction, str);
            this.mNotiNavtive = false;
            this.mAction = null;
        }
        callback(this.webview, String.format("javascript:window.WindVane&&window.WindVane.onSuccess(%s,'%%s');", this.token), str);
    }

    public void fireEvent(String str) {
        fireEvent(str, "{}");
    }

    public WVCallBackContext(InterfaceC17370c interfaceC17370c, String str, String str2, String str3, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack) {
        this.webview = interfaceC17370c;
        this.token = str;
        this.objectname = str2;
        this.methodname = str3;
        this.failedCallBack = iJsApiFailedCallBack;
        this.succeedCallBack = iJsApiSucceedCallBack;
    }
}
