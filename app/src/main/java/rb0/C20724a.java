package rb0;

import ab0.C0172a;
import android.text.TextUtils;
import bc0.InterfaceC3348b;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dc0.AbstractC14009a;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.C19231e;
import mtopsdk.xstate.network.NetworkStateReceiver;
import nb0.AbstractC19420c;
import nb0.C19418a;
import nb0.C19421d;
import org.json.JSONException;
import org.json.JSONObject;
import qb0.InterfaceC20442a;
import ya0.AbstractC23171c;

/* renamed from: rb0.a */
/* loaded from: classes3.dex */
public class C20724a implements InterfaceC20442a {

    /* renamed from: a */
    public C19418a f61297a = null;

    @Override // qb0.InterfaceC20442a
    /* renamed from: a */
    public Map mo65390a(C0172a c0172a) throws JSONException {
        String str;
        HashMap map;
        String str2;
        String str3;
        Object obj;
        String str4;
        InterfaceC3348b interfaceC3348b;
        Object obj2;
        Mtop mtop;
        Object obj3;
        Object obj4;
        MtopNetworkProp mtopNetworkProp;
        C20724a c20724a;
        HashMap map2;
        Object obj5;
        boolean z11;
        HashMap map3;
        String str5;
        boolean zContains;
        Object obj6;
        boolean z12;
        HashMap map4;
        C19231e c19231e = c0172a.f435g;
        c19231e.f56242k = c19231e.m61695j();
        Mtop mtop2 = c0172a.f429a;
        C19418a c19418aM61607h = mtop2.m61607h();
        this.f61297a = c19418aM61607h;
        InterfaceC3348b interfaceC3348b2 = c19418aM61607h.f56986k;
        if (interfaceC3348b2 == null) {
            TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "ISign of mtopConfig in mtopInstance is null");
            return null;
        }
        MtopRequest mtopRequest = c0172a.f430b;
        MtopNetworkProp mtopNetworkProp2 = c0172a.f432d;
        HashMap map5 = new HashMap(64);
        map5.put("utdid", mtop2.m61614p());
        map5.put("uid", AbstractC23171c.m73458e(mtopNetworkProp2.reqUserId) ? mtopNetworkProp2.reqUserId : mtop2.m61609k(mtopNetworkProp2.userInfo));
        if (AbstractC23171c.m73458e(mtopNetworkProp2.reqBizExt)) {
            map5.put("reqbiz-ext", mtopNetworkProp2.reqBizExt);
        }
        if (AbstractC23171c.m73456c(mtopNetworkProp2.reqAppKey)) {
            C19418a c19418a = this.f61297a;
            mtopNetworkProp2.reqAppKey = c19418a.f56984i;
            mtopNetworkProp2.authCode = c19418a.f56983h;
        }
        String str6 = mtopNetworkProp2.reqAppKey;
        String str7 = mtopNetworkProp2.authCode;
        if (AbstractC23171c.m73458e(this.f61297a.f56992q)) {
            map5.put("routerId", this.f61297a.f56992q);
        }
        if (AbstractC23171c.m73458e(mtopNetworkProp2.routerId)) {
            map5.put("routerId", mtopNetworkProp2.routerId);
        }
        if (AbstractC23171c.m73458e(this.f61297a.f56993r)) {
            map5.put("placeId", this.f61297a.f56993r);
        }
        if (AbstractC23171c.m73458e(mtopNetworkProp2.placeId)) {
            map5.put("placeId", mtopNetworkProp2.placeId);
        }
        map5.put("appKey", str6);
        String data = mtopRequest.getData();
        if (mtopNetworkProp2.priorityFlag && mtopNetworkProp2.priorityData != null) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                jSONObject.putOpt("x-priority-data", JSON.toJSONString(mtopNetworkProp2.priorityData));
                data = jSONObject.toString();
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "set api priority data error, priorityData:" + mtopNetworkProp2.priorityData, e11);
            }
        }
        map5.put("data", data);
        String strValueOf = String.valueOf(AbstractC19420c.m62239a());
        map5.put("t", strValueOf);
        String apiName = mtopRequest.getApiName();
        Locale locale = Locale.US;
        map5.put(MtopJSBridge.MtopJSParam.API, apiName.toLowerCase(locale));
        map5.put(MtopJSBridge.MtopJSParam.f38572V, mtopRequest.getVersion().toLowerCase(locale));
        map5.put(Constants.KEY_SID, mtop2.m61608j(mtopNetworkProp2.userInfo));
        map5.put("ttid", mtopNetworkProp2.ttid);
        map5.put("deviceId", mtop2.m61605e());
        String strM49577c = AbstractC14009a.m49577c(AddressConverterKt.EXTRA_LATITUDE);
        if (AbstractC23171c.m73458e(strM49577c)) {
            String strM49577c2 = AbstractC14009a.m49577c("lng");
            if (AbstractC23171c.m73458e(strM49577c2)) {
                map5.put(AddressConverterKt.EXTRA_LATITUDE, strM49577c);
                map5.put("lng", strM49577c2);
            }
        }
        long jM61595b = MtopFeatureManager.m61595b(mtop2);
        if (mtopNetworkProp2.reqSource == 1) {
            jM61595b |= MtopFeatureManager.m61594a(11);
        }
        if (mtopNetworkProp2.priorityFlag) {
            jM61595b |= MtopFeatureManager.m61594a(12);
        }
        map5.put("x-features", String.valueOf(jM61595b));
        if (C19421d.m62241o().m62255f() && (C19421d.m62241o().m62266r() & 4) == 4) {
            ApiTypeEnum apiTypeEnum = mtopNetworkProp2.apiType;
            if (apiTypeEnum != null) {
                map5.put("exttype", apiTypeEnum.getApiType());
            }
            if (mtopNetworkProp2.isInnerOpen) {
                mtopNetworkProp2.accessToken = AbstractC14009a.m49578d(AbstractC23171c.m73454a(mtop2.m61606g(), mtopNetworkProp2.openAppKey), "accessToken");
            }
            StringBuilder sb2 = new StringBuilder(64);
            str = strValueOf;
            if (AbstractC23171c.m73458e(mtopNetworkProp2.openAppKey)) {
                sb2.append("openappkey");
                sb2.append("=");
                sb2.append(mtopNetworkProp2.openAppKey);
            }
            if (AbstractC23171c.m73458e(mtopNetworkProp2.accessToken)) {
                sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
                sb2.append("accesstoken");
                sb2.append("=");
                sb2.append(mtopNetworkProp2.accessToken);
            }
            map5.put("extdata", sb2.toString());
        } else {
            str = strValueOf;
            m66325c(mtop2, mtopNetworkProp2, map5);
        }
        if (!TextUtils.isEmpty(mtopNetworkProp2.openBiz)) {
            map5.put("open-biz", mtopNetworkProp2.openBiz);
            if (!TextUtils.isEmpty(mtopNetworkProp2.miniAppKey)) {
                map5.put("mini-appkey", mtopNetworkProp2.miniAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp2.reqAppKey)) {
                map5.put("req-appkey", mtopNetworkProp2.requestSourceAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp2.openBizData)) {
                map5.put("open-biz-data", mtopNetworkProp2.openBizData);
            }
            String strM49578d = AbstractC14009a.m49578d(AbstractC23171c.m73454a(mtop2.m61606g(), mtopNetworkProp2.miniAppKey), "accessToken");
            mtopNetworkProp2.accessToken = strM49578d;
            if (!TextUtils.isEmpty(strM49578d)) {
                map5.put("accessToken", mtopNetworkProp2.accessToken);
            }
        }
        HashMap map6 = new HashMap();
        map6.put("pageId", TextUtils.isEmpty(mtopNetworkProp2.pageUrl) ? "" : mtopNetworkProp2.pageUrl);
        map6.put(DictionaryKeys.V2_PAGENAME, TextUtils.isEmpty(mtopNetworkProp2.pageName) ? "" : mtopNetworkProp2.pageName);
        TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]request sign start , apiKey=" + mtopRequest.getKey());
        AbstractC19228b.m61671f(c0172a.f435g);
        if ((C19421d.m62241o().m62266r() & 4) == 4) {
            if (mtopNetworkProp2.wuaFlag >= 0 || mtopNetworkProp2.wuaRetry) {
                obj5 = Constants.KEY_SECURITY_SIGN;
                z11 = true;
            } else {
                obj5 = Constants.KEY_SECURITY_SIGN;
                z11 = false;
            }
            long jM61695j = c0172a.f435g.m61695j();
            String str8 = c0172a.f443o.requestId;
            Object obj7 = obj5;
            HashMap map7 = new HashMap();
            if (C19421d.m62241o().f57019i != null) {
                map3 = map6;
                str5 = str6;
                zContains = C19421d.m62241o().f57019i.contains("*") ? true : C19421d.m62241o().f57019i.contains(c0172a.f430b.getKey());
            } else {
                map3 = map6;
                str5 = str6;
                zContains = false;
            }
            if (C19421d.m62241o().m62242A() && zContains && !c0172a.f435g.f56233c1) {
                map7.put("x-sign", UUID.randomUUID().toString().replaceAll("-", ""));
                map5.put("x-s-c", "1");
                c0172a.f435g.f56230b1 = true;
                str3 = str7;
                z12 = z11;
                str4 = "";
                interfaceC3348b = interfaceC3348b2;
                obj3 = obj7;
                map = map3;
                mtop = mtop2;
                obj = "extdata";
                map4 = map7;
                obj4 = "exttype";
                obj2 = "pv";
                mtopNetworkProp = mtopNetworkProp2;
                obj6 = "x-sign";
                str2 = str5;
            } else {
                map5.put("mtopBusiness", String.valueOf(c0172a.f443o instanceof MtopBusiness));
                mtop = mtop2;
                interfaceC3348b = interfaceC3348b2;
                str4 = "";
                obj2 = "pv";
                obj3 = obj7;
                String str9 = str5;
                mtopNetworkProp = mtopNetworkProp2;
                obj = "extdata";
                obj6 = "x-sign";
                obj4 = "exttype";
                HashMap map8 = map3;
                HashMap mapMo15118b = interfaceC3348b.mo15118b(map5, map8, str9, str7, z11, str8);
                map = map8;
                str2 = str9;
                str3 = str7;
                map5.remove("mtopBusiness");
                C19231e c19231e2 = c0172a.f435g;
                z12 = z11;
                c19231e2.f56245m = c19231e2.m61695j() - jM61695j;
                map4 = mapMo15118b;
            }
            if (map4 != null) {
                String str10 = (String) map4.get(obj6);
                if (AbstractC23171c.m73456c(str10)) {
                    TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]get sign failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str3);
                    return map5;
                }
                map5.put(obj3, str10);
                if (z12) {
                    String str11 = (String) map4.get("wua");
                    map5.put("wua", str11);
                    if (AbstractC23171c.m73456c(str11)) {
                        TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]get wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str3);
                    }
                }
                String str12 = (String) map4.get("x-mini-wua");
                map5.put("x-mini-wua", str12);
                if (AbstractC23171c.m73456c(str12)) {
                    TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]get mini wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str3);
                }
                String str13 = (String) map4.get("x-umt");
                map5.put("umt", str13);
                if (AbstractC23171c.m73456c(str13)) {
                    TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]get umt failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str3);
                }
                String str14 = (String) map4.get("x-sgext");
                if (AbstractC23171c.m73458e(str14)) {
                    map5.put("x-sgext", str14);
                }
                map5.put(obj2, "6.3");
                c20724a = this;
                map2 = map5;
            }
            AbstractC19228b.m61670e(c0172a.f435g);
            TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]request sign finish.");
            c20724a.m66324b(c0172a, map2);
            C19231e c19231e3 = c0172a.f435g;
            c19231e3.f56244l = c19231e3.m61695j();
            C19231e c19231e4 = c0172a.f435g;
            c19231e4.f56241j = c19231e4.f56244l - c19231e4.f56242k;
            return map2;
        }
        map = map6;
        str2 = str6;
        str3 = str7;
        obj = "extdata";
        str4 = "";
        interfaceC3348b = interfaceC3348b2;
        obj2 = "pv";
        mtop = mtop2;
        obj3 = Constants.KEY_SECURITY_SIGN;
        obj4 = "exttype";
        mtopNetworkProp = mtopNetworkProp2;
        map5.remove(obj4);
        map5.remove(obj);
        c20724a = this;
        MtopNetworkProp mtopNetworkProp3 = mtopNetworkProp;
        c20724a.m66325c(mtop, mtopNetworkProp3, map5);
        map5.put(obj2, "6.2");
        long jM61695j2 = c0172a.f435g.m61695j();
        String strMo15121e = interfaceC3348b.mo15121e(map5, str2, str3);
        C19231e c19231e5 = c0172a.f435g;
        c19231e5.f56245m = c19231e5.m61695j() - jM61695j2;
        if (AbstractC23171c.m73456c(strMo15121e)) {
            StringBuilder sb3 = new StringBuilder(128);
            sb3.append("apiKey=");
            sb3.append(mtopRequest.getKey());
            sb3.append(" call getMtopApiSign failed.[appKey=");
            sb3.append(str2);
            sb3.append(", authCode=");
            sb3.append(str3);
            sb3.append("]");
            TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, sb3.toString());
            return map5;
        }
        map5.put(obj3, strMo15121e);
        if (mtopNetworkProp3.wuaFlag >= 0 || mtopNetworkProp3.wuaRetry) {
            long jM61695j3 = c0172a.f435g.m61695j();
            String strMo15122f = (C19421d.m62241o().m62266r() & 1) == 1 ? interfaceC3348b.mo15122f(map5, str2) : str4;
            if (AbstractC23171c.m73456c(strMo15122f)) {
                strMo15122f = interfaceC3348b.mo15119c(strMo15121e, str3, mtopNetworkProp3.wuaFlag);
            }
            C19231e c19231e6 = c0172a.f435g;
            c19231e6.f56246n = c19231e6.m61695j() - jM61695j3;
            if (AbstractC23171c.m73456c(strMo15122f)) {
                TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, mtopRequest.getKey() + " call getAvmpSign for wua fail.");
            } else {
                map5.put("wua", strMo15122f);
            }
        }
        long jM61695j4 = c0172a.f435g.m61695j();
        String strMo15117a = (C19421d.m62241o().m62266r() & 1) == 1 ? interfaceC3348b.mo15117a(map5, map) : str4;
        if (AbstractC23171c.m73456c(strMo15117a)) {
            map2 = map5;
            strMo15117a = interfaceC3348b.mo15120d(str, str2, str3, map, 8);
        } else {
            map2 = map5;
        }
        C19231e c19231e7 = c0172a.f435g;
        c19231e7.f56247o = c19231e7.m61695j() - jM61695j4;
        map2.put("x-mini-wua", strMo15117a);
        if (AbstractC23171c.m73456c(strMo15117a)) {
            TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, mtopRequest.getKey() + " call getSecurityBodyDataEx for mini_wua failed.");
        }
        AbstractC19228b.m61670e(c0172a.f435g);
        TBSdkLog.m61547e("mtopsdk.InnerProtocolParamBuilderImpl", c0172a.f436h, "[buildParams]request sign finish.");
        c20724a.m66324b(c0172a, map2);
        C19231e c19231e32 = c0172a.f435g;
        c19231e32.f56244l = c19231e32.m61695j();
        C19231e c19231e42 = c0172a.f435g;
        c19231e42.f56241j = c19231e42.f56244l - c19231e42.f56242k;
        return map2;
    }

    /* renamed from: b */
    public final void m66324b(C0172a c0172a, Map map) throws JSONException {
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        map.put("netType", AbstractC14009a.m49577c("netType"));
        map.put("nq", AbstractC14009a.m49577c("nq"));
        if (map.get("umt") == null) {
            map.put("umt", AbstractC14009a.m49578d(c0172a.f429a.m61606g(), "umt"));
        }
        String str = this.f61297a.f56989n;
        if (AbstractC23171c.m73458e(str)) {
            map.put("x-app-ver", str);
        }
        String str2 = this.f61297a.f56994s;
        if (AbstractC23171c.m73458e(str2)) {
            map.put("x-orange-q", str2);
        }
        map.put("x-app-conf-v", String.valueOf(this.f61297a.f56995t));
        String strM49577c = AbstractC14009a.m49577c("ua");
        if (strM49577c != null) {
            map.put(MtopJSBridge.MtopJSParam.USER_AGENT, strM49577c);
        }
        map.put("x-c-traceid", mtopNetworkProp.clientTraceId);
        if (C19421d.m62241o().m62256g()) {
            map.put("x-falco-id", mtopNetworkProp.falcoId);
        }
        map.put("f-refer", "mtop");
        if (mtopNetworkProp.netParam > 0) {
            JSONObject jSONObject = new JSONObject();
            if ((mtopNetworkProp.netParam & 1) != 0) {
                String str3 = NetworkStateReceiver.f56294c;
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        jSONObject.put("SSID", str3);
                    } catch (JSONException e11) {
                        TBSdkLog.m61562t("mtopsdk.InnerProtocolParamBuilderImpl", "set wifi ssid error.", e11);
                    }
                }
            }
            if ((mtopNetworkProp.netParam & 2) != 0) {
                String str4 = NetworkStateReceiver.f56295d;
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        jSONObject.put("BSSID", str4);
                    } catch (JSONException e12) {
                        TBSdkLog.m61562t("mtopsdk.InnerProtocolParamBuilderImpl", "set wifi bssid error.", e12);
                    }
                }
            }
            if (jSONObject.length() > 0) {
                map.put("x-netinfo", jSONObject.toString());
            }
        }
        String str5 = mtopNetworkProp.pageName;
        if (str5 != null) {
            map.put("x-page-name", str5);
        }
        String str6 = mtopNetworkProp.pageUrl;
        if (str6 != null) {
            map.put("x-page-url", str6);
            String str7 = (String) this.f61297a.f56971H.get(mtopNetworkProp.pageUrl);
            if (str7 != null) {
                map.put("x-page-mab", str7);
            }
        }
    }

    /* renamed from: c */
    public final void m66325c(Mtop mtop, MtopNetworkProp mtopNetworkProp, HashMap map) {
        if (mtopNetworkProp.apiType != null) {
            if (mtopNetworkProp.isInnerOpen) {
                mtopNetworkProp.accessToken = AbstractC14009a.m49578d(AbstractC23171c.m73454a(mtop.m61606g(), mtopNetworkProp.openAppKey), "accessToken");
            }
            map.put("exttype", mtopNetworkProp.apiType.getApiType());
            StringBuilder sb2 = new StringBuilder(64);
            if (AbstractC23171c.m73458e(mtopNetworkProp.openAppKey)) {
                sb2.append("openappkey");
                sb2.append("=");
                sb2.append(mtopNetworkProp.openAppKey);
            }
            if (AbstractC23171c.m73458e(mtopNetworkProp.accessToken)) {
                sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
                sb2.append("accesstoken");
                sb2.append("=");
                sb2.append(mtopNetworkProp.accessToken);
            }
            map.put("extdata", sb2.toString());
        }
    }
}
