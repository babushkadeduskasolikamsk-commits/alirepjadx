package android.taobao.windvane.jsbridge.api;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.jsbridge.IJsApiFailedCallBack;
import android.taobao.windvane.jsbridge.IJsApiSucceedCallBack;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVAPI;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.orange.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.C14319a;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p502q.C20315b;

/* loaded from: classes.dex */
public class WVBase extends WVApiPlugin {

    /* renamed from: android.taobao.windvane.jsbridge.api.WVBase$a */
    /* loaded from: classes3.dex */
    public class C0361a implements IJsApiSucceedCallBack {
        public C0361a() {
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiSucceedCallBack
        public void succeed(String str) {
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVBase$b */
    /* loaded from: classes3.dex */
    public class C0362b implements IJsApiFailedCallBack {
        public C0362b() {
        }

        @Override // android.taobao.windvane.jsbridge.IJsApiFailedCallBack
        public void fail(String str) {
        }
    }

    private void copyToClipboard(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult("HY_PARAM_ERR");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("text")) {
                    String string = jSONObject.getString("text");
                    ((ClipboardManager) this.mWebView.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(string, string));
                    WVResult wVResult2 = new WVResult(WVResult.SUCCESS);
                    try {
                        wVCallBackContext.success(wVResult2);
                        return;
                    } catch (JSONException e11) {
                        e = e11;
                        wVResult = wVResult2;
                        e.printStackTrace();
                        wVResult.addData("msg", "HY_PARAM_ERR");
                        wVCallBackContext.error(wVResult);
                    }
                }
            } catch (JSONException e12) {
                e = e12;
            }
        }
        wVResult.addData("msg", "HY_PARAM_ERR");
        wVCallBackContext.error(wVResult);
    }

    public void addTailJSBridge(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("className");
            String string2 = jSONObject.getString("handlerName");
            String string3 = jSONObject.getString("params");
            WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
            wVCallMethodContext.objectName = string;
            wVCallMethodContext.methodName = string2;
            wVCallMethodContext.params = string3;
            wVCallMethodContext.webview = this.mWebView;
            wVCallMethodContext.succeedCallBack = new C0361a();
            wVCallMethodContext.failedCallBack = new C0362b();
            if (WVJsBridge.getInstance().mTailBridges == null) {
                WVJsBridge.getInstance().mTailBridges = new ArrayList<>();
            }
            WVJsBridge.getInstance().mTailBridges.add(wVCallMethodContext);
            AbstractC14671l.m51727i(WVAPI.PluginName.API_BASE, "addTailJSBridge : " + str);
        } catch (Exception unused) {
        }
    }

    public void commitUTEvent(WVCallBackContext wVCallBackContext, String str) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String[] strArr;
        boolean z11 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("eventId");
            String string = jSONObject.getString("arg1");
            String string2 = jSONObject.getString("arg2");
            String string3 = jSONObject.getString("arg3");
            JSONObject jSONObject2 = jSONObject.getJSONObject("args");
            if (jSONObject2 != null) {
                strArr = new String[jSONObject2.length()];
                Iterator<String> itKeys = jSONObject2.keys();
                int i12 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i12] = String.format("%s=%s", next, jSONObject2.getString(next));
                    i12++;
                }
            } else {
                strArr = null;
            }
            if (64403 == i11) {
                try {
                    C20315b.commitEvent(i11, string, string2, string3, strArr);
                } catch (JSONException unused) {
                }
                z11 = true;
            }
        } catch (JSONException unused2) {
        }
        WVResult wVResult = new WVResult();
        if (!z11) {
            AbstractC14671l.m51722d(WVAPI.PluginName.API_BASE, "commitUTEvent: parameter error, param=" + str);
            wVResult.setResult("HY_PARAM_ERR");
            wVCallBackContext.error(wVResult);
            return;
        }
        wVCallBackContext.success(wVResult);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(WVAPI.PluginName.API_BASE, "commitUTEvent: param=" + str);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException, IllegalAccessException, PackageManager.NameNotFoundException, IllegalArgumentException, InvocationTargetException {
        if ("isWindVaneSDK".equals(str)) {
            isWindVaneSDK(wVCallBackContext, str2);
            return true;
        }
        if ("plusUT".equals(str)) {
            plusUT(wVCallBackContext, str2);
            return true;
        }
        if ("commitUTEvent".equals(str)) {
            commitUTEvent(wVCallBackContext, str2);
            return true;
        }
        if ("isInstall".equals(str)) {
            isInstall(wVCallBackContext, str2);
            return true;
        }
        if ("isAppsInstalled".equals(str)) {
            isAppsInstalled(wVCallBackContext, str2);
            return true;
        }
        if ("copyToClipboard".equals(str)) {
            copyToClipboard(wVCallBackContext, str2);
            return true;
        }
        if (!"addTailJSBridge".equals(str)) {
            return false;
        }
        addTailJSBridge(wVCallBackContext, str2);
        return true;
    }

    public void isAppsInstalled(WVCallBackContext wVCallBackContext, String str) throws JSONException, PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            WVResult wVResult = new WVResult();
            PackageManager packageManager = this.mWebView.getContext().getPackageManager();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    try {
                        packageInfo = packageManager.getPackageInfo(jSONObject.getJSONObject(next).optString(ConstantDeviceInfo.APP_PLATFORM), 0);
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                    wVResult.addData(next, packageInfo == null ? "0" : "1");
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    wVResult.addData(next, "0");
                }
            }
            wVResult.setSuccess();
            wVCallBackContext.success(wVResult);
        } catch (JSONException e12) {
            e12.printStackTrace();
            wVCallBackContext.error();
        }
    }

    public void isInstall(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        String string;
        try {
            string = new JSONObject(str).getString(ConstantDeviceInfo.APP_PLATFORM);
        } catch (JSONException unused) {
            AbstractC14671l.m51722d(WVAPI.PluginName.API_BASE, "isInstall parse params error, params: " + str);
            string = null;
        }
        WVResult wVResult = new WVResult();
        boolean zM51666c = AbstractC14660a.m51666c(this.mWebView.getContext(), string);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(WVAPI.PluginName.API_BASE, "isInstall " + zM51666c + " for package " + string);
        }
        if (zM51666c) {
            wVCallBackContext.success(wVResult);
        } else {
            wVCallBackContext.error(wVResult);
        }
    }

    public void isWindVaneSDK(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        wVResult.addData(Constants.KEY_OS_VERSION, ConstantDeviceInfo.APP_PLATFORM);
        wVResult.addData("version", "8.5.0");
        wVResult.addData(BuildConfig.BUILD_TYPE, Boolean.valueOf(AbstractC14664e.m51691b()));
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(WVAPI.PluginName.API_BASE, "isWindVaneSDK: version=8.5.0");
        }
        wVResult.addData("env", EnvEnum.DAILY.equals(C14319a.f42264v) ? "daily" : EnvEnum.PRE.equals(C14319a.f42264v) ? "pre" : "release");
        wVResult.addData("container", this.mWebView instanceof WVWebView ? "WVWebView" : "WVUCWebView");
        wVCallBackContext.success(wVResult);
    }

    public void plusUT(WVCallBackContext wVCallBackContext, String str) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSONObject jSONObject;
        boolean z11 = false;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int i11 = jSONObject2.getInt("eid");
            String string = jSONObject2.getString("a1");
            String string2 = jSONObject2.getString("a2");
            String string3 = jSONObject2.getString("a3");
            String[] strArr = new String[0];
            if (jSONObject2.has("args") && (jSONObject = jSONObject2.getJSONObject("args")) != null) {
                strArr = new String[jSONObject.length()];
                Iterator<String> itKeys = jSONObject.keys();
                int i12 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    strArr[i12] = String.format("%s=%s", next, jSONObject.getString(next));
                    i12++;
                }
            }
            if ((i11 >= 9100 && i11 < 9200) || i11 == 19999) {
                try {
                    C20315b.commitEvent(i11, string, string2, string3, strArr);
                } catch (JSONException unused) {
                }
                z11 = true;
            }
        } catch (JSONException unused2) {
        }
        WVResult wVResult = new WVResult();
        if (!z11) {
            AbstractC14671l.m51722d(WVAPI.PluginName.API_BASE, "plusUT: parameter error, param=" + str);
            wVResult.setResult("HY_PARAM_ERR");
            wVCallBackContext.error(wVResult);
            return;
        }
        wVCallBackContext.success(wVResult);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(WVAPI.PluginName.API_BASE, "plusUT: param=" + str);
        }
    }
}
