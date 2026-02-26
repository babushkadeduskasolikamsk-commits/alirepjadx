package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.WVWebView;
import android.webkit.WebView;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.AbstractC14329k;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p252h.AbstractC14983c;
import p253h0.C14984a;
import p317j0.InterfaceC17370c;
import p502q.C20320g;
import p538r.C20570g;
import p538r.C20571h;
import p538r.C20572i;
import p610t.C21655c;
import p662v.C22314f;
import p692w.C22606e;

/* loaded from: classes.dex */
public class WVDevelopTool extends WVApiPlugin {
    private static final String TAG = "WVDevelopTool";
    private static int mLastMode;
    private boolean mIsDebugOpen = false;

    private void cleanUp(WVCallBackContext wVCallBackContext, String str) throws IllegalAccessException, JSONException, IllegalArgumentException, InvocationTargetException {
        List<String> listCleanUp = C21655c.getInstance().cleanUp(1);
        WVResult wVResult = new WVResult();
        if (listCleanUp != null) {
            wVResult.addData("validApps", new JSONArray((Collection) listCleanUp));
        }
        wVCallBackContext.success(wVResult);
    }

    private void getConfigVersions(WVCallBackContext wVCallBackContext, String str) throws JSONException, NumberFormatException {
        HashMap mapM944l = WVConfigManager.m939m().m944l();
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        if (mapM944l != null) {
            for (String str2 : mapM944l.keySet()) {
                wVResult.addData(str2, (String) mapM944l.get(str2));
            }
        }
        wVCallBackContext.success(wVResult);
    }

    private void getURLContentType(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            String strOptString = new JSONObject(str).optString("url", "");
            if (AbstractC14329k.m50547b(strOptString)) {
                wVResult.addData("type", (Object) (-1));
            } else if (AbstractC14329k.m50549d(strOptString)) {
                wVResult.addData("type", (Object) 8);
            } else if (AbstractC14329k.m50548c(strOptString)) {
                wVResult.addData("type", (Object) 2);
            } else {
                wVResult.addData("type", (Object) 1);
            }
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to getURLContentType");
            wVCallBackContext.error(wVResult);
        }
    }

    private void openRemoteLog(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("id", "123");
            jSONObject.optString("server", "http://h5.alibaba-inc.com");
            new String();
            wVCallBackContext.success(wVResult);
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to openRemoteLog");
            wVCallBackContext.error(wVResult);
        }
    }

    private void readMemoryStatisitcs(WVCallBackContext wVCallBackContext, String str) {
        wVCallBackContext.success();
    }

    private void resetConfig(WVCallBackContext wVCallBackContext, String str) {
        WVConfigManager.m939m().m947p();
        WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
        wVCallBackContext.success();
    }

    private void setDebugEnabled(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            if (new JSONObject(str).optBoolean("logLevel", true)) {
                AbstractC14671l.m51730l(new C14984a());
                AbstractC14671l.m51731m(true);
            } else {
                AbstractC14671l.m51731m(false);
            }
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to setDebugEnabled");
            wVCallBackContext.error(wVResult);
        }
    }

    private void updateConfig(WVCallBackContext wVCallBackContext, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            WVConfigManager.m939m().m950s(jSONObject.optString(OConstant.DIMEN_CONFIG_NAME, ""), String.valueOf(LongCompanionObject.MAX_VALUE), jSONObject.optString("configUrl", ""), WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        }
    }

    public final void clearPackageApp(String str, WVCallBackContext wVCallBackContext) {
        C20571h.uninstallAll();
        wVCallBackContext.success();
    }

    public final void clearWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            AbstractC14983c.m52395c();
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable clearWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void clearWindVaneCache(String str, WVCallBackContext wVCallBackContext) {
        this.mWebView.clearCache();
        wVCallBackContext.success();
    }

    public void closeLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        C20320g.setOpenLocPerformanceMonitor(false);
    }

    public void closeSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
        AbstractC14664e.m51695f(false);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if ("isDebugEnabled".equals(str)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("global", String.valueOf(AbstractC14664e.m51693d()));
            wVCallBackContext.success(wVResult);
            return true;
        }
        if ("clearWindVaneCache".equals(str)) {
            clearWindVaneCache(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewDebugEnabled".equals(str)) {
            setWebViewDebugEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("setWebViewFinishJs".equals(str)) {
            setWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("clearWebViewFinishJs".equals(str)) {
            clearWebViewFinishJs(str2, wVCallBackContext);
            return true;
        }
        if ("setPackageAppEnabled".equals(str)) {
            setPackageAppEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("isPackageAppEnabled".equals(str)) {
            isPackageAppEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("setUCEnabled".equals(str)) {
            setUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("isUCEnabled".equals(str)) {
            isUCEnabled(str2, wVCallBackContext);
            return true;
        }
        if ("readPackageAppMemoryInfo".equals(str)) {
            readPackageAppMemoryInfo(str2, wVCallBackContext);
            return true;
        }
        if ("readMemoryZCacheMap".equals(str)) {
            readMemoryZCacheMap(str2, wVCallBackContext);
            return true;
        }
        if ("readMemoryPrefixes".equals(str)) {
            readMemoryPrefixes(str2, wVCallBackContext);
            return true;
        }
        if ("readPackageAppDiskConfig".equals(str)) {
            readPackageAppDiskConfig(str2, wVCallBackContext);
            return true;
        }
        if ("readPackageAppDiskFileList".equals(str)) {
            readPackageAppDiskFileList(str2, wVCallBackContext);
            return true;
        }
        if ("clearPackageApp".equals(str)) {
            clearPackageApp(str2, wVCallBackContext);
            return true;
        }
        if ("updatePackageApp".equals(str)) {
            updatePackageApp(str2, wVCallBackContext);
            return true;
        }
        if ("getLocPerformanceData".equals(str)) {
            getLocPerformanceData(str2, wVCallBackContext);
            return true;
        }
        if ("openSpdyforDebug".equals(str)) {
            openSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("closeSpdyforDebug".equals(str)) {
            closeSpdyforDebug(str2, wVCallBackContext);
            return true;
        }
        if ("openLocPerformanceMonitor".equals(str)) {
            openLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("closeLocPerformanceMonitor".equals(str)) {
            closeLocPerformanceMonitor(str2, wVCallBackContext);
            return true;
        }
        if ("resetConfig".equals(str)) {
            resetConfig(wVCallBackContext, str2);
            return true;
        }
        if ("updateConfig".equals(str)) {
            updateConfig(wVCallBackContext, str2);
            return true;
        }
        if ("getConfigVersions".equals(str)) {
            getConfigVersions(wVCallBackContext, str2);
            return true;
        }
        if ("setDebugEnabled".equals(str)) {
            setDebugEnabled(wVCallBackContext, str2);
            return true;
        }
        if ("cleanUp".equals(str)) {
            cleanUp(wVCallBackContext, str2);
            return true;
        }
        if ("readMemoryStatisitcs".equals(str)) {
            readMemoryStatisitcs(wVCallBackContext, str2);
            return true;
        }
        if ("getURLContentType".equals(str)) {
            getURLContentType(wVCallBackContext, str2);
            return true;
        }
        if (!"openRemoteLog".equals(str)) {
            return false;
        }
        openRemoteLog(wVCallBackContext, str2);
        return true;
    }

    public void getLocPerformanceData(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        try {
            wVResult.setData(new JSONObject(C20320g.getInstance().getMonitorData().toString()));
            wVCallBackContext.success(wVResult);
        } catch (Exception e11) {
            wVCallBackContext.error(e11.getMessage());
        }
    }

    public final void isPackageAppEnabled(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        C0301a.m956b();
        if (C0301a.f761b.f42371d == 0) {
            wVResult.addData("enabled", "false");
        } else {
            wVResult.addData("enabled", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        }
        wVCallBackContext.success(wVResult);
    }

    public final void isUCEnabled(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        C0301a.m956b();
        if (C0301a.f761b.f42382o) {
            wVResult.addData("enabled", "false");
        } else {
            wVResult.addData("enabled", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        }
        wVCallBackContext.success(wVResult);
    }

    public void openLocPerformanceMonitor(String str, WVCallBackContext wVCallBackContext) {
        C20320g.setOpenLocPerformanceMonitor(true);
    }

    public void openSpdyforDebug(String str, WVCallBackContext wVCallBackContext) {
        AbstractC14664e.m51695f(true);
    }

    public final void readMemoryPrefixes(String str, WVCallBackContext wVCallBackContext) {
        String strM51680j = AbstractC14661b.m51680j(C22314f.SPNAME, C22314f.DATA_KEY, "");
        if (strM51680j == null) {
            wVCallBackContext.error();
        } else {
            wVCallBackContext.success(strM51680j);
        }
    }

    public final void readMemoryZCacheMap(String str, WVCallBackContext wVCallBackContext) {
        C22606e globalConfig = C20570g.getWvPackageAppConfig() != null ? C20570g.getWvPackageAppConfig().getGlobalConfig() : null;
        if (globalConfig == null) {
            wVCallBackContext.error();
        } else {
            wVCallBackContext.success(JSON.toJSONString(globalConfig.getZcacheResConfig()));
        }
    }

    public final void readPackageAppDiskConfig(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        String globalConfig = C20572i.getInstance().readGlobalConfig(false);
        WVResult wVResult = new WVResult();
        wVResult.addData("text", globalConfig);
        wVCallBackContext.success(wVResult);
    }

    public final void readPackageAppDiskFileList(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        List<String> appsFileList = C20571h.getAppsFileList();
        WVResult wVResult = new WVResult();
        wVResult.addData("list", new JSONArray((Collection) appsFileList));
        wVCallBackContext.success(wVResult);
    }

    public final void readPackageAppMemoryInfo(String str, WVCallBackContext wVCallBackContext) {
        C22606e globalConfig = C20570g.getWvPackageAppConfig() != null ? C20570g.getWvPackageAppConfig().getGlobalConfig() : null;
        if (globalConfig == null) {
            wVCallBackContext.error();
        } else {
            wVCallBackContext.success(JSON.toJSONString(globalConfig));
        }
    }

    public final void setPackageAppEnabled(String str, WVCallBackContext wVCallBackContext) {
        try {
            if (new JSONObject(str).optBoolean("enable", false)) {
                C0301a.m956b();
                C0301a.f761b.f42371d = 2;
            } else {
                C0301a.m956b();
                C0301a.f761b.f42371d = 0;
            }
            wVCallBackContext.success();
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public final void setUCEnabled(String str, WVCallBackContext wVCallBackContext) {
        try {
            if (new JSONObject(str).optBoolean("enable", false)) {
                C0301a.m956b();
                C0301a.f761b.f42382o = false;
                Toast.makeText(this.mContext, "启用UC, 重启后生效", 1).show();
            } else {
                C0301a.m956b();
                C0301a.f761b.f42382o = true;
                Toast.makeText(this.mContext, "关闭UC, 重启后生效", 1).show();
            }
            wVCallBackContext.success();
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    public final void setWebViewDebugEnabled(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            boolean zOptBoolean = new JSONObject(str).optBoolean("enabled", false);
            InterfaceC17370c interfaceC17370c = this.mWebView;
            if (interfaceC17370c instanceof WVWebView) {
                WebView.setWebContentsDebuggingEnabled(zOptBoolean);
            }
            this.mIsDebugOpen = zOptBoolean;
            wVCallBackContext.success();
        } catch (Throwable unused) {
            wVResult.addData("error", "failed to enable debugging");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void setWebViewFinishJs(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            AbstractC14983c.m52396d(new JSONObject(str).optString("js"));
            wVCallBackContext.success();
        } catch (JSONException unused) {
            wVCallBackContext.error(WVResult.RET_PARAM_ERR);
        } catch (Throwable unused2) {
            wVResult.addData("error", "failed to enable setWebViewFinishJs");
            wVCallBackContext.error(wVResult);
        }
    }

    public final void updatePackageApp(String str, WVCallBackContext wVCallBackContext) {
        WVConfigManager.m939m().m947p();
        WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
        wVCallBackContext.success();
    }
}
