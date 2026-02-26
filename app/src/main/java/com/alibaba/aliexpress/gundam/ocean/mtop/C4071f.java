package com.alibaba.aliexpress.gundam.ocean.mtop;

import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Date;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.AbstractC19227a;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p035b7.C3316g;
import p035b7.C3321l;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.f */
/* loaded from: classes.dex */
public class C4071f {

    /* renamed from: a */
    public String f13886a = "AE_DEFAULT_BIZ_ERROR_CODE";

    /* renamed from: b */
    public String f13887b = "AE_DEFAULT_BIZ_ERROR_MSG";

    /* renamed from: a */
    public C3316g m17107a(MtopResponse mtopResponse, String str) throws JSONException {
        C3316g c3316g = new C3316g(8, mtopResponse.getMtopStat() != null ? mtopResponse.getMtopStat().f56266y : "");
        c3316g.f11780m = mtopResponse;
        c3316g.f11772e = 0;
        if (mtopResponse.isApiSuccess()) {
            AbstractC8190i.m30867e("Network.MtopResponseParser", str + "mtopResponse success " + mtopResponse.getRetCode() + " : " + mtopResponse.getRetMsg(), new Object[0]);
            c3316g.f11771d = 200;
            c3316g.f11779l = mtopResponse.getDataJsonObject();
        } else {
            AbstractC8190i.m30867e("Network.MtopResponseParser", str + "mtopResponse fail code : msg " + mtopResponse.getRetCode() + " : " + mtopResponse.getRetMsg(), new Object[0]);
            if (mtopResponse.isSessionInvalid()) {
                c3316g.f11771d = 401;
            } else {
                c3316g.f11771d = mtopResponse.getResponseCode();
                c3316g.f11774g = mtopResponse.getRetMsg();
            }
        }
        JSONObject jSONObjectM17110d = m17110d(mtopResponse);
        JSONObject jSONObjectM17109c = m17109c(mtopResponse);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("head", jSONObjectM17110d);
            jSONObject.put(AgooConstants.MESSAGE_BODY, jSONObjectM17109c);
            c3316g.f11775h = jSONObject.toString();
        } catch (JSONException e11) {
            AbstractC8190i.m30865c("Network.MtopResponseParser", "construct original head & body error ", new Object[0]);
            e11.printStackTrace();
        }
        C3321l c3321l = new C3321l();
        c3316g.f11770c = c3321l;
        c3321l.f11792a = mtopResponse.getApi();
        if (mtopResponse.getMtopStat() != null) {
            long jM61695j = mtopResponse.getMtopStat().m61695j();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c3316g.f11770c.f11810s = jCurrentTimeMillis - (jM61695j - mtopResponse.getMtopStat().f56268z);
            c3316g.f11770c.f11811t = jCurrentTimeMillis - (jM61695j - mtopResponse.getMtopStat().f56189G);
            c3316g.f11770c.f11798g = mtopResponse.getMtopStat().f56231c;
            c3316g.f11770c.f11797f = mtopResponse.getMtopStat().f56234d;
            if (mtopResponse.getMtopStat().m61700p() != null) {
                c3316g.f11770c.f11795d = mtopResponse.getMtopStat().m61700p().connectionType;
                c3316g.f11770c.f11799h = mtopResponse.getMtopStat().m61700p().ip_port;
            }
            if (mtopResponse.getHeaderFields() != null) {
                try {
                    Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
                    if (headerFields.containsKey(NetworkRequestError.EAGLEEYE_TRACE_ID)) {
                        c3316g.f11770c.f11807p = headerFields.get(NetworkRequestError.EAGLEEYE_TRACE_ID).get(0);
                    } else if (headerFields.containsKey("x-eagleeye-id")) {
                        c3316g.f11770c.f11807p = headerFields.get("x-eagleeye-id").get(0);
                    } else if (headerFields.containsKey("EagleEye-TraceId")) {
                        c3316g.f11770c.f11807p = headerFields.get("EagleEye-TraceId").get(0);
                    }
                    c3316g.f11770c.f11808q = mtopResponse.getHeaderFields().get("s-rt").get(0);
                    List<String> list = mtopResponse.getHeaderFields().get("s-rt2");
                    if (list != null) {
                        if (list.size() == 1) {
                            c3316g.f11770c.f11809r = list.get(0);
                            c3316g.f11770c.f11813v = list.get(0);
                        } else if (list.size() == 2) {
                            c3316g.f11770c.f11809r = list.get(0) + "," + list.get(1);
                            c3316g.f11770c.f11813v = list.get(0);
                            c3316g.f11770c.f11814w = list.get(1);
                        }
                    }
                } catch (Exception e12) {
                    AbstractC8190i.m30866d("Network.MtopResponseParser", e12, new Object[0]);
                }
            }
        }
        c3316g.f11770c.f11796e = GdmEngineMode.MtopEngine;
        if (mtopResponse.getSource() == MtopResponse.ResponseSource.FRESH_CACHE || mtopResponse.getSource() == MtopResponse.ResponseSource.EXPIRED_CACHE) {
            c3316g.f11770c.f11805n = true;
        } else {
            c3316g.f11770c.f11805n = false;
        }
        return c3316g;
    }

    /* renamed from: b */
    public final String m17108b(String str) {
        return str == null ? "500" : str;
    }

    /* renamed from: c */
    public final JSONObject m17109c(MtopResponse mtopResponse) {
        return mtopResponse.getDataJsonObject();
    }

    /* renamed from: d */
    public final JSONObject m17110d(MtopResponse mtopResponse) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!mtopResponse.isMtopSdkError() && !mtopResponse.isApiSuccess()) {
                AbstractC8190i.m30867e("Network.MtopResponseParser", "error message " + mtopResponse.getRetMsg(), new Object[0]);
                if (!AbstractC8194m.m30880a(mtopResponse.getRetMsg(), this.f13887b)) {
                    jSONObject.put("message", mtopResponse.getRetMsg());
                }
            }
            String strM17108b = "200";
            String strValueOf = String.valueOf(mtopResponse.isApiSuccess() ? "200" : m17111e(mtopResponse.getRetCode()));
            if (!mtopResponse.isApiSuccess()) {
                strM17108b = m17108b(mtopResponse.getRetCode());
            }
            jSONObject.put("code", strValueOf);
            jSONObject.put("serverErrorCode", strM17108b);
            if (mtopResponse.getHeaderFields() != null) {
                if (mtopResponse.getHeaderFields().get("Date") != null) {
                    try {
                        jSONObject.put("serverTime", Date.parse(mtopResponse.getHeaderFields().get("Date").get(0)));
                    } catch (Exception e11) {
                        AbstractC8190i.m30866d("Network.MtopResponseParser", e11, new Object[0]);
                    }
                } else if (mtopResponse.getHeaderFields().get("date") != null) {
                    try {
                        jSONObject.put("serverTime", Date.parse(mtopResponse.getHeaderFields().get("date").get(0)));
                    } catch (Exception e12) {
                        AbstractC8190i.m30866d("Network.MtopResponseParser", e12, new Object[0]);
                    }
                }
                if (mtopResponse.getHeaderFields().get("MTOP-utab") != null && !mtopResponse.getHeaderFields().get("MTOP-utab").isEmpty()) {
                    try {
                        jSONObject.put("ab", mtopResponse.getHeaderFields().get("MTOP-utab").get(0));
                        AbstractC8190i.m30863a("ut-ab", "header has ut-ab" + mtopResponse.getHeaderFields().get("MTOP-utab").get(0), new Object[0]);
                    } catch (Exception e13) {
                        AbstractC8190i.m30866d("Network.MtopResponseParser", e13, new Object[0]);
                    }
                } else if (mtopResponse.getHeaderFields().get("mtop-utab") != null && !mtopResponse.getHeaderFields().get("mtop-utab").isEmpty()) {
                    try {
                        jSONObject.put("ab", mtopResponse.getHeaderFields().get("mtop-utab").get(0));
                        AbstractC8190i.m30863a("ut-ab", "header has ut-ab" + mtopResponse.getHeaderFields().get("mtop-utab").get(0), new Object[0]);
                    } catch (Exception e14) {
                        AbstractC8190i.m30866d("Network.MtopResponseParser", e14, new Object[0]);
                    }
                }
            }
        } catch (Exception e15) {
            AbstractC8190i.m30866d("Network.MtopResponseParser", e15, new Object[0]);
        }
        return jSONObject;
    }

    /* renamed from: e */
    public final String m17111e(String str) {
        return AbstractC19227a.m61659g(str) ? "1000" : "500";
    }
}
