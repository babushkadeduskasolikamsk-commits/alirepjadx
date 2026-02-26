package p004a0;

import android.net.Uri;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.jsbridge.api.WVAPI;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.orange.OConstant;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.weaver.prefetch.PrefetchDataCallback;
import com.taobao.weaver.prefetch.PrefetchDataResponse;
import com.taobao.weaver.prefetch.PrefetchHandler;
import com.taobao.weaver.prefetch.PrefetchType;
import com.taobao.weaver.prefetch.WMLPrefetchDecision;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: a0.a */
/* loaded from: classes.dex */
public class C0006a implements PrefetchHandler {

    /* renamed from: a */
    public static String f3a = "Prefetch.getData";

    /* renamed from: b */
    public static String f4b = "Prefetch.requestData";

    /* renamed from: c */
    public static String f5c = "test";

    /* renamed from: a0.a$a */
    /* loaded from: classes3.dex */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ PrefetchDataCallback f6a;

        public a(PrefetchDataCallback prefetchDataCallback) {
            this.f6a = prefetchDataCallback;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (c0306d == null || c0306d.m988b().length == 0) {
                this.f6a.onError(ShareConstants.SHARE_CANCELLED, "getData Error");
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
                prefetchDataResponse.data = JSON.parseObject(str);
                prefetchDataResponse.maxAge = 500;
                prefetchDataResponse.usageLimit = 10;
                this.f6a.onComplete(prefetchDataResponse);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.taobao.weaver.prefetch.PrefetchHandler
    public WMLPrefetchDecision isSupported(String str, Map map) {
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        boolean zBooleanValue = jSONObject.getBoolean("isSupport") != null ? jSONObject.getBoolean("isSupport").booleanValue() : false;
        String queryParameter = Uri.parse(str).getQueryParameter(MonitorContants.MonitorConstantsCallName);
        WMLPrefetchDecision wMLPrefetchDecision = new WMLPrefetchDecision();
        if (!f3a.equals(queryParameter) && !f4b.equals(queryParameter) && !zBooleanValue) {
            return wMLPrefetchDecision;
        }
        wMLPrefetchDecision.externalKey = f5c;
        if (map.containsKey("externalKey")) {
            wMLPrefetchDecision.externalKey = jSONObject.getString("externalKey");
        }
        wMLPrefetchDecision.status = PrefetchType.SUPPORTED;
        return wMLPrefetchDecision;
    }

    @Override // com.taobao.weaver.prefetch.PrefetchHandler
    public String prefetchData(String str, Map map, PrefetchDataCallback prefetchDataCallback) {
        JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
        if (!(jSONObject.getBoolean("isLocal") != null ? jSONObject.getBoolean("isLocal").booleanValue() : true)) {
            C0303a.m971d().m972a(str, new a(prefetchDataCallback));
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("client", "TBClient");
        map2.put(MonitorContants.MonitorConstantsCallName, WVAPI.PluginName.API_PREFETCH);
        map2.put("type", "Local");
        PrefetchDataResponse prefetchDataResponse = new PrefetchDataResponse();
        prefetchDataResponse.data = map2;
        prefetchDataResponse.usageLimit = 10;
        prefetchDataResponse.maxAge = 500;
        prefetchDataCallback.onComplete(prefetchDataResponse);
        return null;
    }
}
