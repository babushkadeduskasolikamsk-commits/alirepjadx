package gu;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import anetwork.channel.statist.StatisticData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.windvane.plugin.mtop.AeMtopWvPlugin;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.Pack;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import mtopsdk.mtop.domain.MtopResponse;
import org.json.JSONArray;
import org.json.JSONException;
import p042bq.C3443a;
import p138cq.AbstractC13830a;
import p180e7.C14178e;
import p473ou.InterfaceC19972b;

/* renamed from: gu.a */
/* loaded from: classes4.dex */
public class C14960a implements InterfaceC19972b {

    /* renamed from: l */
    public static ScheduledExecutorService f44195l = Executors.newScheduledThreadPool(1);

    /* renamed from: j */
    public WeakReference f44205j;

    /* renamed from: a */
    public final String f44196a = MtopJSBridge.MtopJSParam.API;

    /* renamed from: b */
    public final String f44197b = MtopJSBridge.MtopJSParam.f38572V;

    /* renamed from: c */
    public final String f44198c = "needLogin";

    /* renamed from: d */
    public final String f44199d = "needMteeHeader";

    /* renamed from: e */
    public final String f44200e = "combineRequest";

    /* renamed from: f */
    public final String f44201f = "prefetchKey";

    /* renamed from: g */
    public final String f44202g = "param";

    /* renamed from: h */
    public final String f44203h = "asac";

    /* renamed from: i */
    public final String f44204i = "type";

    /* renamed from: k */
    public Handler f44206k = new a(Looper.getMainLooper());

    /* renamed from: gu.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 500 && (message.obj instanceof C14961b)) {
                AbstractC8190i.m30863a("AeMtopWVBridge", "call result, retString: " + ((C14961b) message.obj).toString(), new Object[0]);
                if (C14960a.this.f44205j.get() != null) {
                    ((AeMtopWvPlugin) C14960a.this.f44205j.get()).wvCallback((C14961b) message.obj);
                }
            }
        }
    }

    /* renamed from: gu.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f44208a;

        /* renamed from: b */
        public final /* synthetic */ String f44209b;

        /* renamed from: c */
        public final /* synthetic */ WVCallBackContext f44210c;

        public b(String str, String str2, WVCallBackContext wVCallBackContext) {
            this.f44208a = str;
            this.f44209b = str2;
            this.f44210c = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC13830a abstractC13830aM52347e = C14960a.this.m52347e(this.f44208a, this.f44209b);
                if (abstractC13830aM52347e == null) {
                    C14961b c14961b = new C14961b(this.f44210c);
                    c14961b.m52353b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_PARAM_ERR"));
                    C14960a.this.m52348f(c14961b);
                    return;
                }
                C14178e c14178e = new C14178e(0);
                if (this.f44210c != null) {
                    Pack pack = new Pack();
                    pack.put("callback", this.f44210c);
                    pack.put("netscene", abstractC13830aM52347e);
                    c14178e.m50150i(pack);
                }
                c14178e.m50152k(abstractC13830aM52347e).m50148g(C14960a.this);
                C3443a.m15325f().m50131d(c14178e.mo50147f());
            } catch (Exception e11) {
                AbstractC8190i.m30865c("AeMtopWVBridge", "send Request failed" + e11, new Object[0]);
                C14961b c14961b2 = new C14961b(this.f44210c);
                c14961b2.m52353b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_FAILED"));
                C14960a.this.m52348f(c14961b2);
            }
        }
    }

    /* renamed from: gu.a$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f44212a;

        /* renamed from: b */
        public final /* synthetic */ MtopResponse f44213b;

        public c(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse) {
            this.f44212a = wVCallBackContext;
            this.f44213b = mtopResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14960a c14960a = C14960a.this;
            c14960a.m52348f(c14960a.m52350h(this.f44212a, this.f44213b));
        }
    }

    /* renamed from: gu.a$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f44215a;

        /* renamed from: b */
        public final /* synthetic */ MtopResponse f44216b;

        public d(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse) {
            this.f44215a = wVCallBackContext;
            this.f44216b = mtopResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14960a c14960a = C14960a.this;
            c14960a.m52348f(c14960a.m52350h(this.f44215a, this.f44216b));
        }
    }

    public C14960a(AeMtopWvPlugin aeMtopWvPlugin) {
        this.f44205j = null;
        this.f44205j = new WeakReference(aeMtopWvPlugin);
    }

    @Override // p473ou.InterfaceC19972b
    /* renamed from: Z */
    public void mo29843Z(BusinessResult businessResult) {
        if (businessResult.f25195id != 0) {
            return;
        }
        m52349g(businessResult);
    }

    /* renamed from: e */
    public final AbstractC13830a m52347e(String str, String str2) {
        AbstractC13830a abstractC13830a;
        try {
            AbstractC8190i.m30863a("AeMtopWVBridge", "buildRequest", new Object[0]);
            JSONObject object = JSON.parseObject(str);
            String string = object.getString(MtopJSBridge.MtopJSParam.API);
            String string2 = object.getString(MtopJSBridge.MtopJSParam.f38572V);
            String str3 = object.getIntValue("post") == 1 ? "POST" : "GET";
            TextUtils.isEmpty(object.getString("sessionOption"));
            boolean booleanValue = object.getBooleanValue("needLogin");
            boolean booleanValue2 = object.getBooleanValue("needMteeHeader");
            String string3 = object.getString("asac");
            if (!TextUtils.isEmpty(string3)) {
                booleanValue2 = true;
            }
            boolean booleanValue3 = object.getBooleanValue("combineRequest");
            String string4 = object.getString("prefetchKey");
            JSONObject jSONObject = object.getJSONObject("param");
            HashMap map = new HashMap();
            if (jSONObject != null) {
                for (String str4 : jSONObject.keySet()) {
                    abstractC13830a = null;
                    try {
                        String string5 = jSONObject.get(str4) != null ? jSONObject.get(str4).toString() : null;
                        map.put(str4, string5);
                        if (TextUtils.isEmpty(string3) && str4.equalsIgnoreCase("asac") && !TextUtils.isEmpty(string5)) {
                            string3 = string5;
                            booleanValue2 = true;
                        }
                    } catch (Exception unused) {
                        AbstractC8190i.m30865c("AeMtopWVBridge", "parseParams error, param=" + str, new Object[0]);
                        return abstractC13830a;
                    }
                }
            }
            abstractC13830a = null;
            String str5 = string3;
            boolean z11 = booleanValue2;
            if (!TextUtils.isEmpty(str5)) {
                map.put("asac", str5);
            }
            C14962c c14962c = new C14962c(string, string2, str3, booleanValue, z11, map);
            c14962c.setNeedCombineDuplicatedReqs(booleanValue3);
            c14962c.m52358g(string4);
            return c14962c;
        } catch (Exception unused2) {
            abstractC13830a = null;
        }
    }

    /* renamed from: f */
    public final void m52348f(C14961b c14961b) {
        this.f44206k.obtainMessage(500, c14961b).sendToTarget();
    }

    /* renamed from: g */
    public void m52349g(BusinessResult businessResult) {
        MtopResponse mtopResponse;
        AbstractC8190i.m30863a("AeMtopWVBridge", "handleBusinessCallback, " + businessResult.get("optionsStr"), new Object[0]);
        WVCallBackContext wVCallBackContext = (WVCallBackContext) businessResult.get("callback");
        AbstractC13830a abstractC13830a = (AbstractC13830a) businessResult.get("netscene");
        int i11 = businessResult.mResultCode;
        if (i11 == 0) {
            MtopResponse mtopResponse2 = abstractC13830a.f13900rr.f13894b.f13899c;
            if (mtopResponse2 != null) {
                f44195l.submit(new c(wVCallBackContext, mtopResponse2));
            }
        } else if (i11 == 1 && (mtopResponse = abstractC13830a.f13900rr.f13894b.f13899c) != null) {
            AbstractC8190i.m30863a("AeMtopWVBridge", "RemoteBusiness callback onError", new Object[0]);
            f44195l.submit(new d(wVCallBackContext, mtopResponse));
        }
        AbstractC8190i.m30863a("AeMtopWVBridge", "handleBusinessCallback end", new Object[0]);
    }

    /* renamed from: h */
    public final C14961b m52350h(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse) throws JSONException {
        System.currentTimeMillis();
        C14961b c14961b = new C14961b(wVCallBackContext);
        c14961b.m52353b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_FAILED"));
        if (mtopResponse == null) {
            c14961b.m52352a("code", ShareConstants.PARAMS_INVALID);
            AbstractC8190i.m30863a("AeMtopWVBridge", "parseResult: time out", new Object[0]);
            return c14961b;
        }
        c14961b.m52352a("code", String.valueOf(mtopResponse.getResponseCode()));
        if (mtopResponse.isSessionInvalid()) {
            c14961b.m52353b(ANetBridge.RESULT_KEY, new JSONArray().put("ERR_SID_INVALID"));
            return c14961b;
        }
        try {
            if (mtopResponse.getBytedata() != null) {
                org.json.JSONObject jSONObject = new org.json.JSONObject(new String(new String(mtopResponse.getBytedata(), OConstant.UTF_8)));
                jSONObject.put("code", String.valueOf(mtopResponse.getResponseCode()));
                org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                if (mtopResponse.getMtopStat() == null || mtopResponse.getMtopStat().m61699o() == null) {
                    jSONObject2.put("oneWayTime", 0);
                    jSONObject2.put("recDataSize", 0);
                } else {
                    StatisticData statisticDataM61699o = mtopResponse.getMtopStat().m61699o();
                    jSONObject2.put("oneWayTime", statisticDataM61699o.oneWayTime_AEngine);
                    jSONObject2.put("recDataSize", statisticDataM61699o.totalSize);
                }
                jSONObject.put(UCCore.EVENT_STAT, jSONObject2);
                c14961b.m52356e(jSONObject);
            }
            if (mtopResponse.isApiSuccess()) {
                c14961b.m52357f(true);
            }
            return c14961b;
        } catch (Exception unused) {
            AbstractC8190i.m30865c("AeMtopWVBridge", "parseResult mtop response parse fail, content: " + mtopResponse.toString(), new Object[0]);
            return c14961b;
        }
    }

    /* renamed from: i */
    public void m52351i(WVCallBackContext wVCallBackContext, String str) {
        AbstractC8190i.m30863a("AeMtopWVBridge", "Send Params: " + str, new Object[0]);
        f44195l.submit(new b(str, ((AeMtopWvPlugin) this.f44205j.get()).getUserAgent(), wVCallBackContext));
    }
}
