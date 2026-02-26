package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.hl */
/* loaded from: classes6.dex */
public final class C16314hl {

    /* renamed from: a */
    public final C16528qa f47842a;

    /* renamed from: b */
    public final C15887Q9 f47843b;

    /* renamed from: c */
    public final C16186ci f47844c;

    /* renamed from: d */
    public final C15986Ud f47845d;

    /* renamed from: e */
    public final C15946Sl f47846e;

    /* renamed from: f */
    public final C16695x2 f47847f;

    /* renamed from: g */
    public final C15638G3 f47848g;

    /* renamed from: h */
    public final C16645v2 f47849h;

    /* renamed from: i */
    public final C16079Ya f47850i;

    /* renamed from: j */
    public final C15875Pl f47851j;

    /* renamed from: k */
    public final C16009Vc f47852k;

    /* renamed from: l */
    public final C15494A9 f47853l;

    public C16314hl() {
        this(new C16079Ya(), new C16528qa(), new C15887Q9(), new C16186ci(), new C15986Ud(), new C15946Sl(), new C15638G3(), new C16695x2(), new C16645v2(), new C15875Pl(), new C16009Vc(), new C15494A9());
    }

    /* renamed from: a */
    public final void m54936a(C16439ml c16439ml, C16031Wa c16031Wa) {
        long jOptLong;
        long jOptLong2;
        String string;
        ArrayList arrayListM55262a;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = c16031Wa.optJSONObject("queries");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("list")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(Constants.KEY_HOST)) != null) {
            c16439ml.f48173g = jSONObjectOptJSONObject3.optString("url", null);
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = c16031Wa.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject5 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject5 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                if (jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.has("value")) {
                    map.put(next, jSONObjectOptJSONObject6.getString("value"));
                }
            }
            c16439ml.f48176j = AbstractC15899Ql.m54160a((Map) map);
        }
        JSONObject jSONObjectOptJSONObject7 = c16031Wa.optJSONObject(CommonUrlParts.LOCALE);
        String string2 = "";
        c16439ml.f48179m = (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject("country")) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", "");
        JSONObject jSONObjectOptJSONObject8 = c16031Wa.optJSONObject("time");
        if (jSONObjectOptJSONObject8 != null) {
            try {
                c16439ml.f48178l = Long.valueOf(jSONObjectOptJSONObject8.getLong("max_valid_difference_seconds"));
            } catch (Throwable unused2) {
            }
        }
        C15681Hl c15681Hl = new C15681Hl();
        JSONObject jSONObjectOptJSONObject9 = c16031Wa.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject9 != null) {
            c15681Hl.f46223a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject9, "disabled_reporting_interval_seconds", c15681Hl.f46223a);
        }
        this.f47846e.getClass();
        c16439ml.f48182p = new C15922Rl(c15681Hl.f46223a);
        this.f47843b.getClass();
        C15581Dl c15581Dl = new C15581Dl();
        try {
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = c16031Wa.get("features");
            } catch (Throwable unused3) {
            }
            JSONObject jSONObjectOptJSONObject10 = ((JSONObject) jSONObject2).optJSONObject("list");
            if (jSONObjectOptJSONObject10 != null) {
                C15489A4 c15489a4 = new C15489A4();
                c15489a4.f45864a = C15887Q9.m54146a(jSONObjectOptJSONObject10, "permissions_collecting", c15581Dl.f46028a);
                c15489a4.f45865b = C15887Q9.m54146a(jSONObjectOptJSONObject10, "features_collecting", c15581Dl.f46029b);
                c15489a4.f45866c = C15887Q9.m54146a(jSONObjectOptJSONObject10, "google_aid", c15581Dl.f46030c);
                c15489a4.f45867d = C15887Q9.m54146a(jSONObjectOptJSONObject10, "sim_info", c15581Dl.f46031d);
                c15489a4.f45868e = C15887Q9.m54146a(jSONObjectOptJSONObject10, "huawei_oaid", c15581Dl.f46032e);
                c15489a4.f45869f = jSONObjectOptJSONObject10.has("ssl_pinning") ? Boolean.valueOf(jSONObjectOptJSONObject10.getJSONObject("ssl_pinning").getBoolean("enabled")) : null;
                c16439ml.f48168b = new C15539C4(c15489a4);
            }
        } catch (Throwable unused4) {
        }
        this.f47842a.getClass();
        try {
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = c16031Wa.get("query_hosts");
            } catch (Throwable unused5) {
            }
            JSONObject jSONObjectOptJSONObject11 = ((JSONObject) jSONObject3).optJSONObject("list");
            if (jSONObjectOptJSONObject11 != null) {
                try {
                    string = jSONObjectOptJSONObject11.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused6) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    c16439ml.f48170d = string;
                }
                ArrayList arrayListM55262a2 = C16528qa.m55262a(jSONObjectOptJSONObject11, AgooConstants.MESSAGE_REPORT);
                if (!AbstractC16391kn.m55074a((Collection) arrayListM55262a2)) {
                    c16439ml.f48171e = arrayListM55262a2;
                }
                try {
                    string2 = jSONObjectOptJSONObject11.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    c16439ml.f48172f = string2;
                }
                ArrayList arrayListM55262a3 = C16528qa.m55262a(jSONObjectOptJSONObject11, "startup");
                if (!AbstractC16391kn.m55074a((Collection) arrayListM55262a3)) {
                    c16439ml.f48169c = arrayListM55262a3;
                }
                ArrayList arrayListM55262a4 = C16528qa.m55262a(jSONObjectOptJSONObject11, "diagnostic");
                if (!AbstractC16391kn.m55074a((Collection) arrayListM55262a4)) {
                    c16439ml.f48180n = arrayListM55262a4;
                }
                HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject11.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!C16528qa.f48390a.contains(next2) && (arrayListM55262a = C16528qa.m55262a(jSONObjectOptJSONObject11, next2)) != null) {
                        map2.put(next2, arrayListM55262a);
                    }
                }
                c16439ml.f48181o = map2;
            }
        } catch (Throwable unused8) {
        }
        this.f47844c.getClass();
        C15706Il c15706Il = new C15706Il();
        JSONObject jSONObjectOptJSONObject12 = c16031Wa.optJSONObject("retry_policy");
        int iOptInt = c15706Il.f46294w;
        int iOptInt2 = c15706Il.f46295x;
        if (jSONObjectOptJSONObject12 != null) {
            iOptInt = jSONObjectOptJSONObject12.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject12.optInt("exponential_multiplier", c15706Il.f46295x);
        }
        c16439ml.f48183q = new RetryPolicyConfig(iOptInt, iOptInt2);
        this.f47845d.getClass();
        if (c16439ml.f48168b.f45952a) {
            JSONObject jSONObjectOptJSONObject13 = c16031Wa.optJSONObject("permissions_collecting");
            C15631Fl c15631Fl = new C15631Fl();
            if (jSONObjectOptJSONObject13 != null) {
                jOptLong = jSONObjectOptJSONObject13.optLong("check_interval_seconds", c15631Fl.f46119a);
                jOptLong2 = jSONObjectOptJSONObject13.optLong("force_send_interval_seconds", c15631Fl.f46120b);
            } else {
                jOptLong = c15631Fl.f46119a;
                jOptLong2 = c15631Fl.f46120b;
            }
            c16439ml.f48177k = new C15938Sd(jOptLong, jOptLong2);
        }
        C16670w2 c16670w2 = this.f47847f.f48846a;
        C16764zl c16764zl = new C16764zl();
        JSONObject jSONObjectOptJSONObject14 = c16031Wa.optJSONObject("auto_inapp_collecting");
        if (jSONObjectOptJSONObject14 != null) {
            c16764zl.f48937a = jSONObjectOptJSONObject14.optInt("send_frequency_seconds", c16764zl.f48937a);
            c16764zl.f48938b = jSONObjectOptJSONObject14.optInt("first_collecting_inapp_max_age_seconds", c16764zl.f48938b);
        }
        c16670w2.getClass();
        c16439ml.f48184r = new BillingConfig(c16764zl.f48937a, c16764zl.f48938b);
        C15638G3 c15638g3 = this.f47848g;
        c15638g3.getClass();
        C15506Al c15506Al = new C15506Al();
        JSONObject jSONObjectOptJSONObject15 = c16031Wa.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject15 != null) {
            c15506Al.f45896a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject15, "last_known_location_ttl", c15506Al.f45896a);
        }
        c15638g3.f46136a.getClass();
        c16439ml.f48185s = new C15563D3(c15506Al.f45896a);
        this.f47849h.getClass();
        C16645v2.m55485a(c16439ml, c16031Wa);
        C15875Pl c15875Pl = this.f47851j;
        c15875Pl.getClass();
        JSONObject jSONObjectOptJSONObject16 = c16031Wa.optJSONObject("startup_update");
        C15656Gl c15656Gl = new C15656Gl();
        Integer numM54427a = AbstractC16055Xa.m54427a(jSONObjectOptJSONObject16, "interval_seconds", null);
        if (numM54427a != null) {
            c15656Gl.f46161a = numM54427a.intValue();
        }
        c15875Pl.f46692a.getClass();
        c16439ml.f48187u = new C15827Nl(c15656Gl.f46161a);
        Map<String, C15647Gc> mapMo54095b = this.f47852k.f46968a.mo54095b();
        C15985Uc c15985Uc = new C15985Uc(c16031Wa);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C15647Gc> entry : mapMo54095b.entrySet()) {
            Object objInvoke = c15985Uc.invoke(entry);
            if (objInvoke != null) {
                linkedHashMap.put(entry.getKey(), objInvoke);
            }
        }
        c16439ml.f48188v = linkedHashMap;
        C16752z9 c16752z9 = this.f47853l.f45875a;
        C15556Cl c15556Cl = new C15556Cl();
        JSONObject jSONObjectOptJSONObject17 = c16031Wa.optJSONObject("external_attribution");
        if (jSONObjectOptJSONObject17 != null) {
            c15556Cl.f45973a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject17, "collecting_interval_seconds", c15556Cl.f45973a);
        }
        c16752z9.getClass();
        c16439ml.f48189w = new C16727y9(c15556Cl.f45973a);
    }

    public C16314hl(C16079Ya c16079Ya, C16528qa c16528qa, C15887Q9 c15887q9, C16186ci c16186ci, C15986Ud c15986Ud, C15946Sl c15946Sl, C15638G3 c15638g3, C16695x2 c16695x2, C16645v2 c16645v2, C15875Pl c15875Pl, C16009Vc c16009Vc, C15494A9 c15494a9) {
        this.f47842a = c16528qa;
        this.f47843b = c15887q9;
        this.f47844c = c16186ci;
        this.f47845d = c15986Ud;
        this.f47846e = c15946Sl;
        this.f47848g = c15638g3;
        this.f47847f = c16695x2;
        this.f47849h = c16645v2;
        this.f47850i = c16079Ya;
        this.f47851j = c15875Pl;
        this.f47852k = c16009Vc;
        this.f47853l = c15494a9;
    }
}
