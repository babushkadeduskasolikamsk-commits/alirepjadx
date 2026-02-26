package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.packageapp.zipapp.ZipAppDownloaderQueue;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p173e0.C14105c;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;
import p538r.C20568e;
import p538r.C20569f;
import p610t.C21653a;
import p610t.C21655c;
import p662v.C22309a;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23082f;
import p764y.C23084h;

/* loaded from: classes.dex */
public class WVPackageAppInfo extends WVApiPlugin {
    private static final String TAG = "WVPackageAppInfo";

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVPackageAppInfo$a */
    /* loaded from: classes3.dex */
    public class RunnableC0309a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f799a;

        /* renamed from: b */
        public final /* synthetic */ WVCallBackContext f800b;

        /* renamed from: android.taobao.windvane.extra.jsbridge.WVPackageAppInfo$a$a */
        public class a extends AbstractC0304b {
            public a() {
            }

            @Override // android.taobao.windvane.connect.AbstractC0304b
            public void onError(int i11, String str) {
                ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app-prefix 下载失败\"}");
                super.onError(i11, str);
            }

            @Override // android.taobao.windvane.connect.AbstractC0304b
            public void onFinish(C0306d c0306d, int i11) {
                byte[] bArrM988b = c0306d.m988b();
                if (bArrM988b == null) {
                    return;
                }
                try {
                    if (C20568e.getInstance().parseConfig(new String(bArrM988b, OConstant.UTF_8))) {
                        ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app-prefix 解析成功\"}");
                        return;
                    }
                } catch (Exception unused) {
                }
                ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app-prefix 解析失败\"}");
            }
        }

        /* renamed from: android.taobao.windvane.extra.jsbridge.WVPackageAppInfo$a$b */
        public class b extends AbstractC0304b {

            /* renamed from: a */
            public final /* synthetic */ C22606e f803a;

            public b(C22606e c22606e) {
                this.f803a = c22606e;
            }

            @Override // android.taobao.windvane.connect.AbstractC0304b
            public void onError(int i11, String str) {
                ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app.json 下载失败\"}");
                super.onError(i11, str);
            }

            @Override // android.taobao.windvane.connect.AbstractC0304b
            public void onFinish(C0306d c0306d, int i11) throws JSONException {
                byte[] bArrM988b = c0306d.m988b();
                if (bArrM988b == null) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArrM988b, OConstant.UTF_8));
                    String next = jSONObject.keys().next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 == null) {
                        return;
                    }
                    String strOptString = jSONObject2.optString(MtopJSBridge.MtopJSParam.f38572V, "");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    C22604c appInfo = this.f803a.getAppInfo(next);
                    if (appInfo == null) {
                        appInfo = new C22604c();
                        this.f803a.putAppInfo2Table(next, appInfo);
                    }
                    appInfo.isPreViewApp = true;
                    appInfo.f67218v = strOptString;
                    appInfo.name = next;
                    appInfo.status = C23082f.ZIP_NEWEST;
                    appInfo.f67216s = jSONObject2.optLong("s", 0L);
                    appInfo.f67215f = jSONObject2.optLong("f", 5L);
                    appInfo.f67217t = jSONObject2.optLong("t", 0L);
                    appInfo.f67219z = jSONObject2.optString("z", "");
                    appInfo.installedSeq = 0L;
                    appInfo.installedVersion = "0.0";
                    ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app.json 解析成功\"}");
                    ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"准备下载(如长时间未开始下载，请刷新本页面)\"}");
                    ZipAppDownloaderQueue.getInstance().startUpdateAppsTask();
                } catch (Exception unused) {
                    ((WVApiPlugin) WVPackageAppInfo.this).mWebView.fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"app.json 解析失败\"}");
                }
            }
        }

        public RunnableC0309a(String str, WVCallBackContext wVCallBackContext) {
            this.f799a = str;
            this.f800b = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            AbstractC14671l.m51739u(WVPackageAppInfo.TAG, "exec preview task");
            WVResult wVResult = new WVResult();
            try {
                String strOptString = new JSONObject(this.f799a).optString("appName");
                C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
                String str = "http://wapp." + C14319a.f42264v.getValue() + ".taobao.com/app/";
                C20568e.getInstance().preViewMode = true;
                C0303a.m971d().m974c(str + strOptString + "/app-prefix.wvc", new a());
                C0303a.m971d().m974c(str + strOptString + "/config/app.json", new b(locGlobalConfig));
                C20568e.getInstance().preViewMode = false;
                this.f800b.success();
            } catch (JSONException unused) {
                AbstractC14671l.m51722d(WVPackageAppInfo.TAG, "param parse to JSON error, param=" + this.f799a);
                wVResult.setResult("HY_PARAM_ERR");
                this.f800b.error(wVResult);
            }
        }
    }

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVPackageAppInfo$b */
    /* loaded from: classes3.dex */
    public static class C0310b implements InterfaceC13869b {

        /* renamed from: a */
        public WeakReference f805a;

        public C0310b(InterfaceC17370c interfaceC17370c) {
            this.f805a = new WeakReference(interfaceC17370c);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            if (this.f805a.get() == null) {
                return null;
            }
            if (i11 != 6001) {
                switch (i11) {
                    case 6004:
                        Integer num = (Integer) objArr[0];
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装进度 : +" + num + "%\"}");
                        break;
                    case 6005:
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"解压状态 : " + objArr[0] + "\"}");
                        break;
                    case 6006:
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"校验结果 : " + objArr[0] + "\"}");
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装流程完成已安装seq : +" + objArr[1] + "\"}");
                        break;
                    case 6007:
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"安装失败 : " + objArr[0] + "\"}");
                        ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"失败信息 : " + objArr[1] + "\"}");
                        break;
                }
            } else {
                ((InterfaceC17370c) this.f805a.get()).fireEvent("WV.Event.Package.PreviewProgress", "{\"msg\":\"全部app安装完成\"}");
                AbstractC14671l.m51719a(WVPackageAppInfo.TAG, "PACKAGE_UPLOAD_COMPLETE");
            }
            return null;
        }
    }

    private void localPathForURL(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            String locPathByUrl = C23084h.getLocPathByUrl(new JSONObject(str).optString("url", "").replaceAll("^((?i)https:)?//", "http://"));
            if (TextUtils.isEmpty(locPathByUrl)) {
                wVResult.setResult("HY_FAILED");
                wVCallBackContext.error(wVResult);
            } else {
                wVResult.addData("localPath", locPathByUrl);
                wVCallBackContext.success(wVResult);
            }
        } catch (Exception unused) {
            AbstractC14671l.m51722d(TAG, "param parse to JSON error, param=" + str);
            wVResult.setResult("HY_PARAM_ERR");
            wVCallBackContext.error(wVResult);
        }
    }

    private void previewApp(WVCallBackContext wVCallBackContext, String str) {
        C14105c.m49823d().m49824a(new RunnableC0309a(str, wVCallBackContext));
    }

    private void readMemoryStatisitcs(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        double d11;
        WVResult wVResult = new WVResult();
        HashMap<String, C21653a> infoMap = C21655c.getInstance().getInfoMap();
        if (infoMap != null) {
            for (Map.Entry<String, C21653a> entry : infoMap.entrySet()) {
                String key = entry.getKey();
                C21653a value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                try {
                    d11 = value.count;
                } catch (Exception unused) {
                }
                if (d11 != 0.0d || value.failCount != 0) {
                    jSONObject.put("accessCount", d11);
                    jSONObject.put("errorCount", value.failCount);
                    jSONObject.put("needReinstall", value.needReinstall);
                    wVResult.addData(key, jSONObject);
                }
            }
        }
        wVCallBackContext.success(wVResult);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("localPathForURL".equals(str)) {
            localPathForURL(wVCallBackContext, str2);
            return true;
        }
        if ("registerApp".equals(str)) {
            C20569f.registerApp(wVCallBackContext, str2);
            return true;
        }
        if ("previewApp".equals(str)) {
            previewApp(wVCallBackContext, str2);
            return true;
        }
        if (!"readMemoryStatisitcs".equals(str)) {
            return false;
        }
        readMemoryStatisitcs(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, InterfaceC17370c interfaceC17370c) {
        C13871d.m49175c().m49176a(new C0310b(interfaceC17370c));
        super.initialize(context, interfaceC17370c);
    }
}
