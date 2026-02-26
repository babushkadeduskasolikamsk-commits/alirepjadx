package com.aliexpress.module.windvane.plugin;

import android.app.Activity;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.InterfaceC4083b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.p129ut.mini.UTHybridHelper;
import com.p129ut.mini.internal.UTTeamWork;
import com.taobao.statistic.TBS;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p163dq.C14074a;
import p326j9.AbstractC17472v;
import p426n7.AbstractC19397a;
import p546r7.AbstractC20679a;

/* loaded from: classes.dex */
public class WVUserTrack extends WVApiPlugin {
    public static final String PLUGINNAME = "WVTBUserTrack";

    /* renamed from: com.aliexpress.module.windvane.plugin.WVUserTrack$a */
    /* loaded from: classes4.dex */
    public class C8145a implements InterfaceC4083b {

        /* renamed from: a */
        public String f25111a;

        public C8145a() {
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: H0 */
        public Map mo17146H0() {
            return null;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: N1 */
        public Activity mo17147N1() {
            if (((WVApiPlugin) WVUserTrack.this).mContext instanceof Activity) {
                return (Activity) ((WVApiPlugin) WVUserTrack.this).mContext;
            }
            return null;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: S0 */
        public String mo17148S0() {
            if (AbstractC8194m.m30883d(this.f25111a)) {
                mo17150w1();
            }
            return this.f25111a;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public String getPage() {
            return "h5url";
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: n1 */
        public /* synthetic */ Object mo17149n1() {
            return AbstractC4082a.m17145a(this);
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        public boolean needTrack() {
            return true;
        }

        @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
        /* renamed from: w1 */
        public void mo17150w1() {
            this.f25111a = AbstractC20679a.m66168b(AbstractC8160a.m30717b());
        }
    }

    private String getUrlPath(String str) {
        int iIndexOf;
        return (!TextUtils.isEmpty(str) && str.contains(WVUtils.URL_DATA_CHAR) && (iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR)) > 0) ? str.substring(0, iIndexOf) : str;
    }

    private boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }

    private Map<String, String> transStringToMap(String str) throws JSONException {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!AbstractC17472v.m57098f(next)) {
                    String string = jSONObject.getString(next);
                    if (!AbstractC17472v.m57098f(string)) {
                        map.put(next, string);
                    }
                }
            }
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException, IllegalAccessException, InstantiationException, NumberFormatException {
        if ("toUT".equals(str)) {
            toUT(str2, wVCallBackContext);
            return true;
        }
        if ("toUT2".equals(str)) {
            toUT2(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnUTRealtimeDebug".equals(str)) {
            turnOnUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffUTRealtimeDebug".equals(str)) {
            turnOffUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnRealtimeDebug".equals(str)) {
            turnOnRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffRealtimeDebug".equals(str)) {
            turnOffRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if (!"turnOffAppMonitorRealtimeDebug".equals(str)) {
            return false;
        }
        turnOffRealtimeDebug(str2, wVCallBackContext);
        return true;
    }

    public final void toUT(String str, WVCallBackContext wVCallBackContext) throws JSONException, IllegalAccessException, InstantiationException, NumberFormatException {
        TBS.h5UT(str, wVCallBackContext.getWebview().getContext());
        wVCallBackContext.success();
    }

    public final void toUT2(String str, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException, NumberFormatException {
        Map<String, String> mapTransStringToMap;
        if (this.mContext != null && (mapTransStringToMap = transStringToMap(str)) != null) {
            String str2 = mapTransStringToMap.get("funcId");
            String str3 = mapTransStringToMap.get("functype");
            boolean z11 = "2201".equals(str2) && "ctrl".equals(str3);
            boolean z12 = "2001".equals(str2) && "page".equals(str3);
            Map<String, String> affMap = TrackUtil.getAffMap();
            if (affMap != null && !affMap.isEmpty()) {
                mapTransStringToMap.putAll(affMap);
            }
            Map<String, String> pushMap = TrackUtil.getPushMap();
            if (pushMap != null && !pushMap.isEmpty()) {
                mapTransStringToMap.putAll(pushMap);
            }
            String str4 = TrackUtil.advertId;
            if (str4 != null && !TextUtils.isEmpty(str4)) {
                mapTransStringToMap.put("adId", TrackUtil.advertId);
            }
            if (z11) {
                mapTransStringToMap = TrackUtil.getPageIdMap(mapTransStringToMap);
            }
            if (z12) {
                Object obj = this.mContext;
                if (obj instanceof InterfaceC4083b) {
                    Map mapMo17146H0 = ((InterfaceC4083b) obj).mo17146H0();
                    if (mapMo17146H0 != null) {
                        for (Map.Entry entry : mapMo17146H0.entrySet()) {
                            if (!mapTransStringToMap.containsKey(entry.getKey())) {
                                mapTransStringToMap.put((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                    }
                } else {
                    TrackUtil.onFakePageEnter(new C8145a(), mapTransStringToMap);
                }
                try {
                    C14074a.m49734c().put("H5UTPARAMS", getUrlPath(this.mWebView.getUrl()), AbstractC19397a.m62159c(mapTransStringToMap));
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("WVUserTrack", e11, new Object[0]);
                }
            }
            UTHybridHelper.getInstance().h5UT2(mapTransStringToMap, this.mContext);
        }
        wVCallBackContext.success();
    }

    public final void turnOffRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            UTTeamWork.getInstance().turnOffRealTimeDebug();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOffUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            UTTeamWork.getInstance().turnOffRealTimeDebug();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOnRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    UTTeamWork.getInstance().turnOnRealTimeDebug(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }

    public final void turnOnUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                TrackUtil.setCloseWdmTrack(false);
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    UTTeamWork.getInstance().turnOnRealTimeDebug(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }
}
