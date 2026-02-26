package android.taobao.windvane.jsbridge.api;

import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.weaver.prefetch.GetPrefetchCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.util.Map;
import org.json.JSONException;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* loaded from: classes.dex */
public class WVPrefetch extends WVApiPlugin {

    /* renamed from: android.taobao.windvane.jsbridge.api.WVPrefetch$a */
    /* loaded from: classes3.dex */
    public class C0390a implements GetPrefetchCallback {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1043a;

        public C0390a(WVCallBackContext wVCallBackContext) {
            this.f1043a = wVCallBackContext;
        }

        @Override // com.taobao.weaver.prefetch.GetPrefetchCallback
        public void onComplete(PrefetchDataResponse prefetchDataResponse) {
            try {
                if (!TextUtils.isEmpty(prefetchDataResponse.jsonData)) {
                    this.f1043a.success(prefetchDataResponse.jsonData);
                    return;
                }
            } catch (Throwable unused) {
            }
            Map<String, Object> map = prefetchDataResponse.data;
            if (map instanceof JSONObject) {
                this.f1043a.success(((JSONObject) map).toJSONString());
            } else {
                this.f1043a.success(new JSONObject(prefetchDataResponse.data).toJSONString());
            }
        }

        @Override // com.taobao.weaver.prefetch.GetPrefetchCallback
        public void onError(PrefetchDataResponse prefetchDataResponse) throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", prefetchDataResponse.performanceData.getStatus().getMsg());
            wVResult.addData("code", prefetchDataResponse.performanceData.getStatus().getCode());
            this.f1043a.error(wVResult);
        }
    }

    private String getMatchingUrl(String str) {
        Uri uri = Uri.parse(str);
        return uri.getHost() + uri.getPath();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("getData".equals(str)) {
            getData(str2, wVCallBackContext);
            return true;
        }
        if (!"requestData".equals(str)) {
            return false;
        }
        requestData(str2, wVCallBackContext);
        return true;
    }

    public void getData(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        try {
            JSONObject object = JSON.parseObject(str);
            InterfaceC17370c webview = wVCallBackContext.getWebview();
            if (webview == null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_WEBVIEW");
                wVCallBackContext.error(wVResult);
                return;
            }
            String string = object.getString("externalKey");
            String string2 = object.getString("url");
            if (TextUtils.isEmpty(string2)) {
                string2 = webview.getUrl();
            }
            String matchingUrl = getMatchingUrl(string2);
            if (!TextUtils.isEmpty(string)) {
                matchingUrl = matchingUrl + "#" + string;
            }
            AbstractC14671l.m51719a("WVPrefetch", "getData: " + matchingUrl);
            WMLPrefetch.getInstance().getData(matchingUrl, new C0390a(wVCallBackContext));
        } catch (Throwable th2) {
            th2.printStackTrace();
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", UCCore.EVENT_EXCEPTION);
            wVResult2.addData("code", ShareConstants.PARAMS_INVALID);
            wVCallBackContext.error(wVResult2);
        }
    }

    public void requestData(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString("url");
            if (TextUtils.isEmpty(string)) {
                wVCallBackContext.error(WVResult.RET_PARAM_ERR);
                return;
            }
            object.put("userAgent", (Object) this.mWebView.getUserAgentString());
            AbstractC14671l.m51719a("WVPrefetch", "requestData: " + string + " with params: " + object.toJSONString());
            WMLPrefetch.getInstance().prefetchData(string, object);
        } catch (Throwable th2) {
            th2.printStackTrace();
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", UCCore.EVENT_EXCEPTION);
            wVResult.addData("code", ShareConstants.PARAMS_INVALID);
            wVCallBackContext.error(wVResult);
        }
    }
}
