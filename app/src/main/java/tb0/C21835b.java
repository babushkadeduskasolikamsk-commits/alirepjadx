package tb0;

import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: tb0.b */
/* loaded from: classes3.dex */
public class C21835b extends AbstractC21834a {

    /* renamed from: a */
    public static final Map f64862a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(64);
        f64862a = concurrentHashMap;
        concurrentHashMap.put("x-sid", Constants.KEY_SID);
        concurrentHashMap.put("x-t", "t");
        concurrentHashMap.put("x-appkey", "appKey");
        concurrentHashMap.put("x-ttid", "ttid");
        concurrentHashMap.put("x-devid", "deviceId");
        concurrentHashMap.put("x-utdid", "utdid");
        concurrentHashMap.put("x-sign", Constants.KEY_SECURITY_SIGN);
        concurrentHashMap.put("x-nq", "nq");
        concurrentHashMap.put("x-nettype", "netType");
        concurrentHashMap.put("x-pv", "pv");
        concurrentHashMap.put("x-uid", "uid");
        concurrentHashMap.put("x-umt", "umt");
        concurrentHashMap.put("x-reqbiz-ext", "reqbiz-ext");
        concurrentHashMap.put("x-router-id", "routerId");
        concurrentHashMap.put("x-place-id", "placeId");
        concurrentHashMap.put("x-open-biz", "open-biz");
        concurrentHashMap.put("x-mini-appkey", "mini-appkey");
        concurrentHashMap.put("x-req-appkey", "req-appkey");
        concurrentHashMap.put("x-open-biz-data", "open-biz-data");
        concurrentHashMap.put("x-act", "accessToken");
        concurrentHashMap.put("x-mini-wua", "x-mini-wua");
        concurrentHashMap.put("x-app-conf-v", "x-app-conf-v");
        concurrentHashMap.put("x-exttype", "exttype");
        concurrentHashMap.put("x-extdata", "extdata");
        concurrentHashMap.put("x-features", "x-features");
        concurrentHashMap.put("x-page-name", "x-page-name");
        concurrentHashMap.put("x-page-url", "x-page-url");
        concurrentHashMap.put("x-page-mab", "x-page-mab");
        concurrentHashMap.put("x-app-ver", "x-app-ver");
        concurrentHashMap.put("x-orange-q", "x-orange-q");
        concurrentHashMap.put(MtopJSBridge.MtopJSParam.USER_AGENT, MtopJSBridge.MtopJSParam.USER_AGENT);
        concurrentHashMap.put("x-c-traceid", "x-c-traceid");
        concurrentHashMap.put("x-falco-id", "x-falco-id");
        concurrentHashMap.put("f-refer", "f-refer");
        concurrentHashMap.put("x-netinfo", "x-netinfo");
        concurrentHashMap.put("x-s-c", "x-s-c");
        concurrentHashMap.put("x-sgext", "x-sgext");
    }

    @Override // tb0.AbstractC21834a
    /* renamed from: f */
    public Map mo69775f() {
        return f64862a;
    }
}
