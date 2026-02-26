package com.alibaba.aliexpress.gundam.ocean.net;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4060b;
import com.alibaba.aliexpress.gundam.ocean.C4061c;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.GdmHttpItemCache;
import com.alibaba.aliexpress.gundam.ocean.GdmNetworkProtocol;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4066a;
import com.alibaba.aliexpress.gundam.ocean.mtop.MtopRequestBusiness;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4074b;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4075c;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4076d;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4080h;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.LinkedList;
import java.util.Map;
import java.util.Properties;
import mtopsdk.mtop.domain.MtopResponse;
import p035b7.AbstractC3313d;
import p035b7.AbstractC3320k;
import p035b7.C3310a;
import p035b7.C3314e;
import p035b7.C3316g;
import p035b7.C3317h;
import p035b7.C3319j;
import p035b7.C3321l;
import p035b7.C3322m;
import p210f7.C14450a;
import p242g7.AbstractC14769a;
import p242g7.AbstractC14771c;
import p260h7.InterfaceC15052a;
import p324j7.AbstractC17444a;
import p357k7.C17695b;
import p357k7.InterfaceC17694a;
import p374ku.C18780e;

/* loaded from: classes.dex */
public class GdmNetApiImpl implements InterfaceC15052a {

    /* renamed from: a */
    public boolean f13888a;

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.net.GdmNetApiImpl$a */
    public class C4072a implements C3314e.b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4077e f13889a;

        public C4072a(AbstractC4077e abstractC4077e) {
            this.f13889a = abstractC4077e;
        }

        @Override // p035b7.C3314e.b
        /* renamed from: a */
        public void mo15022a(AbstractC3320k abstractC3320k, C3314e c3314e, C3317h.a aVar) {
            AbstractC14769a.m51923a(abstractC3320k.m15045b(), c3314e.m14995a().f11748j ? c3314e.m14995a().f11745g : c3314e.m14995a().f11744f.getHost(), abstractC3320k instanceof C3322m ? GdmNetworkProtocol.accs : GdmNetworkProtocol.https, aVar);
            c3314e.m15003i(GdmHttpItemCache.m17051e(aVar, this.f13889a.getReqId()));
            C3314e.b bVarM50872b = C14450a.m50870c().m50872b();
            if (bVarM50872b != null) {
                bVarM50872b.mo15022a(abstractC3320k, c3314e, aVar);
            }
            C3317h extraHeaders = this.f13889a.getExtraHeaders();
            if (extraHeaders != null) {
                for (int i11 = 0; i11 < extraHeaders.m15031f(); i11++) {
                    aVar.m15034b(extraHeaders.m15029c(i11), extraHeaders.m15032g(i11));
                }
            }
            if (this.f13889a.isNeedAddMteeHeader()) {
                AbstractC14771c.m51931a(aVar);
            }
        }
    }

    public GdmNetApiImpl() {
        this.f13888a = false;
        this.f13888a = AbstractC8160a.m30717b().getSharedPreferences("com.alibaba.aliexpresshd", 4).getBoolean("is_mtop_extended_logging_enabled", false);
    }

    @Override // p260h7.InterfaceC15052a
    /* renamed from: a */
    public Object mo17112a(AbstractC4077e abstractC4077e) throws GdmBaseException {
        String strM17093b;
        boolean zIsMtopForce;
        C3316g c3316gM17119h;
        String strM17052a = AbstractC4060b.m17052a();
        abstractC4077e.setReqId(strM17052a);
        AbstractC8190i.m30867e("Network.OceanNetApiImpl[" + strM17052a + "]", "request api " + abstractC4077e.getApiName(), new Object[0]);
        C3314e.a aVarM17120i = m17120i(abstractC4077e);
        boolean z11 = abstractC4077e instanceof GdmOceanNetScene;
        if (z11) {
            strM17093b = C4066a.m17090c().m17093b(abstractC4077e.getApiName(), abstractC4077e.getApiVersion());
            zIsMtopForce = ((GdmOceanNetScene) abstractC4077e).isMtopForce();
        } else {
            strM17093b = null;
            zIsMtopForce = false;
        }
        if (strM17093b != null || C4066a.m17091f(abstractC4077e.getApiName(), abstractC4077e.getApiVersion()) || zIsMtopForce) {
            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "mtop request", new Object[0]);
            abstractC4077e.putRequest("NETWORK_TYPE", "MTOP");
            c3316gM17119h = m17119h(abstractC4077e, this.f13888a);
            if (c3316gM17119h != null && c3316gM17119h.m15025c()) {
                m17115d(c3316gM17119h);
            }
        } else {
            abstractC4077e.putRequest("NETWORK_TYPE", "COSMOS");
            c3316gM17119h = m17118g(abstractC4077e, aVarM17120i);
        }
        C4080h.m17142e().mo17140b(abstractC4077e, c3316gM17119h);
        m17121j(abstractC4077e, c3316gM17119h);
        C4076d c4076d = abstractC4077e.f13900rr.f13894b;
        c4076d.f13898b = c3316gM17119h.f11770c;
        c4076d.f13899c = (MtopResponse) c3316gM17119h.f11780m;
        m17129r(c3316gM17119h);
        if (z11) {
            GdmOceanNetScene gdmOceanNetScene = (GdmOceanNetScene) abstractC4077e;
            m17123l(gdmOceanNetScene, c3316gM17119h);
            m17124m(gdmOceanNetScene, c3316gM17119h);
        }
        if (c3316gM17119h.m15025c()) {
            if (c3316gM17119h.f11770c != null) {
                m17128q(c3316gM17119h);
            }
            try {
                Object response = abstractC4077e.parseResponse(c3316gM17119h.f11775h);
                C3321l c3321l = c3316gM17119h.f11770c;
                if (c3321l != null) {
                    c3321l.f11812u = System.currentTimeMillis();
                }
                C4080h.m17142e().mo17141c(abstractC4077e, response);
                return response;
            } catch (GdmBaseException e11) {
                e11.setTrackURL(abstractC4077e.getApiName() + "/" + abstractC4077e.getApiVersion());
                throw e11;
            }
        }
        if (c3316gM17119h.f11770c != null) {
            m17125n(abstractC4077e, c3316gM17119h);
        }
        if (!c3316gM17119h.m15023a() || c3316gM17119h.m15024b()) {
            GdmRequestException gdmRequestException = new GdmRequestException(c3316gM17119h.f11772e, c3316gM17119h.f11774g, abstractC4077e.getApiName());
            gdmRequestException.setTrackURL(abstractC4077e.getApiName() + "/" + abstractC4077e.getApiVersion());
            throw gdmRequestException;
        }
        GdmServerStatusException gdmServerStatusException = new GdmServerStatusException(c3316gM17119h.f11771d, c3316gM17119h.f11774g, abstractC4077e.getCustomUrl() == null ? abstractC4077e.getApiName() : abstractC4077e.getCustomUrl());
        if (c3316gM17119h.f11771d == 401) {
            gdmServerStatusException.setNeedRefreshToken(true);
        }
        gdmServerStatusException.setTrackURL(abstractC4077e.getApiName() + "/" + abstractC4077e.getApiVersion());
        throw gdmServerStatusException;
    }

    @Override // p260h7.InterfaceC15052a
    /* renamed from: b */
    public boolean mo17113b(AbstractC4077e abstractC4077e) {
        return new MtopRequestBusiness((GdmOceanNetScene) abstractC4077e, this.f13888a).m17086h();
    }

    /* renamed from: c */
    public final void m17114c(C3314e c3314e, C3316g c3316g) {
        if (c3314e.m14999e() != null) {
            if ((c3316g.f11768a & 2) != 2) {
                GdmHttpItemCache.m17047a(c3314e.m14999e(), c3316g.f11770c.f11797f, c3316g.f11771d);
                return;
            }
            String strM14999e = c3314e.m14999e();
            C3321l c3321l = c3316g.f11770c;
            GdmHttpItemCache.m17048b(strM14999e, c3321l.f11797f, c3316g.f11771d, c3321l.f11801j);
        }
    }

    /* renamed from: d */
    public final void m17115d(C3316g c3316g) {
        if (c3316g.f11770c != null) {
            GdmHttpItemCache.m17047a(AbstractC4060b.m17052a(), c3316g.f11770c.f11797f, c3316g.f11771d);
        }
    }

    /* renamed from: e */
    public final void m17116e(Properties properties, C3316g c3316g) {
        Object obj = c3316g.f11780m;
        if (obj instanceof MtopResponse) {
            String retCode = ((MtopResponse) obj).getRetCode();
            String str = c3316g.f11770c.f11807p;
            if (!TextUtils.isEmpty(retCode)) {
                properties.put("mtopRetCode", retCode);
            }
            if (!TextUtils.isEmpty(str)) {
                properties.put("eagleEyeTraceId", str);
            }
            if ("ANDROID_SYS_JSONDATA_PARSE_ERROR".equals(retCode)) {
                properties.put("mtopResp", c3316g.f11780m.toString());
                properties.put("mtopByteData", new String(((MtopResponse) c3316g.f11780m).getBytedata()));
            }
        }
    }

    /* renamed from: f */
    public final C3316g m17117f(String str, String str2) {
        C3316g c3316g = new C3316g(8, "");
        C3321l c3321l = new C3321l();
        c3316g.f11770c = c3321l;
        c3321l.f11792a = str;
        c3321l.f11796e = GdmEngineMode.MtopEngine;
        c3321l.f11794c = str2;
        return c3316g;
    }

    /* renamed from: g */
    public final C3316g m17118g(AbstractC4077e abstractC4077e, C3314e.a aVar) {
        C3316g c3316gM14993a;
        C3314e c3314eM15014j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C4080h.m17142e().mo17139a(abstractC4077e);
        if (AbstractC8194m.m30883d(abstractC4077e.getCustomUrl())) {
            aVar.m15021q(abstractC4077e.getUrl());
        } else {
            aVar.m15021q(abstractC4077e.getCustomUrl());
        }
        C3310a c3310aM15015k = aVar.m15015k();
        if ("POST".equalsIgnoreCase(abstractC4077e.getNetType())) {
            aVar.m15019o(Method.POST);
        } else {
            aVar.m15019o(Method.GET);
        }
        AbstractC8190i.m30868f("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "cosmos " + abstractC4077e.getApiName() + " request start", new Object[0]);
        m17122k(abstractC4077e, c3310aM15015k, aVar);
        LinkedList linkedListM17040c = GdmDnsDispatcher.m17037d().m17040c(c3310aM15015k.f11739a);
        StringBuilder sb2 = new StringBuilder();
        if (c3310aM15015k.f11741c) {
            c3316gM14993a = null;
            if (linkedListM17040c != null && linkedListM17040c.size() > 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= linkedListM17040c.size()) {
                        break;
                    }
                    C4061c c4061c = (C4061c) linkedListM17040c.get(i11);
                    c3310aM15015k.f11745g = c4061c.f13848a;
                    c3310aM15015k.f11747i = c4061c.f13851d;
                    C3317h.a aVar2 = new C3317h.a();
                    AbstractC14769a.m51926d(AbstractC8160a.m30717b(), c3310aM15015k.f11739a, aVar2);
                    aVar.m15018n(aVar2);
                    if (GdmNetConfig.m16987v().m16995H()) {
                        c3314eM15014j = aVar.m15014j();
                        if (c3310aM15015k.f11747i && c4061c.f13851d) {
                            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "Router tnet engine", new Object[0]);
                            aVar.m15017m(0);
                        } else {
                            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "Router http engine", new Object[0]);
                            aVar.m15017m(1);
                        }
                    } else {
                        if (c3310aM15015k.f11747i && c4061c.f13851d) {
                            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "Router tnet engine", new Object[0]);
                            aVar.m15017m(0);
                        } else {
                            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + "Router http engine", new Object[0]);
                            aVar.m15017m(1);
                        }
                        c3314eM15014j = aVar.m15014j();
                    }
                    c3316gM14993a = AbstractC3313d.m14993a(c3314eM15014j);
                    if ((c3316gM14993a.f11768a & 2) == 2) {
                        sb2.append(c3316gM14993a.f11769b);
                        sb2.append(":accs|");
                    } else {
                        if (c3314eM15014j.m14996b() == 0) {
                            sb2.append(c3316gM14993a.f11769b);
                            sb2.append(":accs|");
                        }
                        sb2.append(c3316gM14993a.f11769b);
                        sb2.append("|");
                    }
                    if (c3316gM14993a.m15025c()) {
                        GdmDnsDispatcher.m17037d().m17042f(c3316gM14993a.f11769b, true);
                        m17114c(c3314eM15014j, c3316gM14993a);
                        break;
                    }
                    GdmDnsDispatcher.m17037d().m17042f(c3316gM14993a.f11769b, false);
                    i11++;
                }
            }
            m17127p(abstractC4077e, "cosmos");
        } else {
            if (C18780e.m60429b().m60430a().mo30726d()) {
                C3317h.a aVar3 = new C3317h.a();
                AbstractC14769a.m51926d(AbstractC8160a.m30717b(), c3310aM15015k.f11739a, aVar3);
                aVar.m15018n(aVar3);
            }
            aVar.m15017m(1);
            C3314e c3314eM15014j2 = aVar.m15014j();
            c3316gM14993a = AbstractC3313d.m14993a(c3314eM15014j2);
            if (c3316gM14993a.m15025c()) {
                m17114c(c3314eM15014j2, c3316gM14993a);
            }
            m17127p(abstractC4077e, "null");
        }
        C3321l c3321l = c3316gM14993a.f11770c;
        if (c3321l != null) {
            c3321l.f11799h = sb2.toString();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            c3316gM14993a.f11770c.f11798g = jCurrentTimeMillis2;
            AbstractC8190i.m30867e("Network.OceanNetApiImpl", abstractC4077e.getLogReqId() + c3310aM15015k.f11739a + " take time:" + jCurrentTimeMillis2, new Object[0]);
        }
        return c3316gM14993a;
    }

    /* renamed from: h */
    public final C3316g m17119h(AbstractC4077e abstractC4077e, boolean z11) {
        C3316g c3316gM17117f;
        MtopRequestBusiness mtopRequestBusiness = new MtopRequestBusiness((GdmOceanNetScene) abstractC4077e, z11);
        if (abstractC4077e instanceof GdmOceanNetScene) {
            try {
                c3316gM17117f = mtopRequestBusiness.m17087i();
            } catch (IllegalArgumentException e11) {
                AbstractC8190i.m30865c("Network.OceanNetApiImpl", "some else for NetScene define", new Object[0]);
                c3316gM17117f = m17117f(abstractC4077e.getApiName(), "mtop request IllegalArgumentException: " + e11.getMessage());
            }
        } else {
            c3316gM17117f = m17117f(abstractC4077e.getApiName(), "mtop request IllegalArgumentException: scene is not instanceof GdmOceanNetScene");
        }
        m17127p(abstractC4077e, "mtop");
        return c3316gM17117f;
    }

    /* renamed from: i */
    public final C3314e.a m17120i(AbstractC4077e abstractC4077e) {
        C3314e.a aVar = new C3314e.a();
        aVar.m15020p(new C4072a(abstractC4077e));
        return aVar;
    }

    /* renamed from: j */
    public final void m17121j(AbstractC4077e abstractC4077e, C3316g c3316g) {
        String str;
        Object obj;
        if (c3316g.f11775h != null) {
            AbstractC8190i.m30867e("Network.OceanNetApiImpl" + abstractC4077e.getLogReqId() + "api ", abstractC4077e.getApiName() + "/" + abstractC4077e.getApiVersion(), new Object[0]);
            if (this.f13888a && (obj = c3316g.f11780m) != null && (obj instanceof MtopResponse)) {
                MtopResponse mtopResponse = (MtopResponse) obj;
                if (mtopResponse.getHeaderFields() != null) {
                    AbstractC8190i.m30867e("Network.OceanNetApiImpl" + abstractC4077e.getLogReqId() + "Headers", abstractC4077e.getApiName() + " " + mtopResponse.getHeaderFields().toString(), new Object[0]);
                }
            }
            int i11 = c3316g.f11768a;
            if ((i11 & 2) == 2) {
                str = "Network.TnetEngine";
            } else if (i11 == 1) {
                str = C3319j.f11783c;
            } else if (i11 == 8) {
                str = "Network." + GdmEngineMode.MtopEngine.name();
            } else {
                str = "Network.NoEngine";
            }
            if (this.f13888a && c3316g.m15025c()) {
                if (abstractC4077e.isResponseTrackToTLog() || GdmNetConfig.m16987v().m16993F()) {
                    AbstractC8190i.m30867e(str, abstractC4077e.getLogReqId() + "response: statusCode:", Integer.valueOf(c3316g.f11771d));
                    return;
                }
                return;
            }
            if (abstractC4077e.isResponseTrackToTLog()) {
                AbstractC8190i.m30865c(str, abstractC4077e.getLogReqId() + "response: statusCode:" + c3316g.f11771d, new Object[0]);
            }
        }
    }

    /* renamed from: k */
    public final void m17122k(AbstractC4077e abstractC4077e, C3310a c3310a, C3314e.a aVar) {
        String strM56984b;
        if (abstractC4077e.f13900rr.f13893a.m17132b().size() > 0) {
            for (Map.Entry entry : abstractC4077e.f13900rr.f13893a.m17133c().entrySet()) {
                if (entry.getValue() != null) {
                    aVar.m15013i((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (c3310a.f11741c) {
            aVar.m15013i("_aop_nonce", AbstractC4060b.m17052a());
            if (!abstractC4077e.isNeedSignature() || (strM56984b = AbstractC17444a.m56984b(AbstractC8160a.m30717b(), C18780e.m60429b().m60431c().mo60414a(), c3310a.f11739a, aVar.m15016l())) == null || strM56984b.length() <= 0) {
                return;
            }
            aVar.m15013i(AbstractC17444a.m56983a(), strM56984b);
        }
    }

    /* renamed from: l */
    public final void m17123l(GdmOceanNetScene gdmOceanNetScene, C3316g c3316g) {
        try {
            if (gdmOceanNetScene.getCachePolicyType() != GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.NONE) {
                Properties properties = new Properties();
                String apiName = gdmOceanNetScene.getApiName();
                if (AbstractC8194m.m30886g(gdmOceanNetScene.getMtopApiName())) {
                    apiName = gdmOceanNetScene.getMtopApiName();
                }
                properties.put(MtopJSBridge.MtopJSParam.API, apiName);
                properties.put("apiVersion", gdmOceanNetScene.getApiVersion());
                if (c3316g.f11770c.f11805n) {
                    properties.put("isFromCache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                } else {
                    properties.put("isFromCache", "false");
                }
                TrackUtil.commitEvent("APICache", properties);
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30865c("Network.OceanNetApiImpl", "trackAPICache error" + th2.toString(), new Object[0]);
        }
    }

    /* renamed from: m */
    public final void m17124m(GdmOceanNetScene gdmOceanNetScene, C3316g c3316g) {
        try {
            if (gdmOceanNetScene.isNeedCombineDuplicatedReqs()) {
                Properties properties = new Properties();
                String apiName = gdmOceanNetScene.getApiName();
                if (AbstractC8194m.m30886g(gdmOceanNetScene.getMtopApiName())) {
                    apiName = gdmOceanNetScene.getMtopApiName();
                }
                properties.put(MtopJSBridge.MtopJSParam.API, apiName);
                properties.put("apiVersion", gdmOceanNetScene.getApiVersion());
                if (c3316g.f11770c.f11806o) {
                    properties.put("hasSentRequest", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                } else {
                    properties.put("hasSentRequest", "false");
                }
                TrackUtil.commitEvent("APICombineRequest", properties);
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30865c("Network.OceanNetApiImpl", "trackCombineRequest error" + th2.toString(), new Object[0]);
        }
    }

    /* renamed from: n */
    public final void m17125n(AbstractC4077e abstractC4077e, C3316g c3316g) {
        String customUrl = c3316g.f11770c.f11792a;
        if (customUrl == null) {
            customUrl = abstractC4077e.getCustomUrl();
        }
        String str = c3316g.f11771d + "";
        String str2 = c3316g.f11774g;
        try {
            Properties properties = new Properties();
            properties.put(MtopJSBridge.MtopJSParam.API, customUrl);
            properties.put("errorCode", str);
            if (!TextUtils.isEmpty(str2)) {
                properties.put("errorMsg", str2);
            }
            m17116e(properties, c3316g);
            TrackUtil.commitEvent("Network_Error", properties);
        } catch (Throwable th2) {
            AbstractC8190i.m30865c("Network.OceanNetApiImpl", "trackError error" + th2.toString(), new Object[0]);
        }
        m17126o(customUrl, str, str2);
    }

    /* renamed from: o */
    public final void m17126o(String str, String str2, String str3) {
        InterfaceC17694a interfaceC17694aM50874e = C14450a.m50870c().m50874e();
        if (interfaceC17694aM50874e != null) {
            interfaceC17694aM50874e.mo29226a("network", "resultError", str, str2, str3);
        }
    }

    /* renamed from: p */
    public final void m17127p(AbstractC4077e abstractC4077e, String str) {
        C4075c c4075c;
        Map mapM17132b;
        try {
            Properties properties = new Properties();
            C4074b c4074b = abstractC4077e.f13900rr;
            if (c4074b != null && (c4075c = c4074b.f13893a) != null && (mapM17132b = c4075c.m17132b()) != null) {
                for (Map.Entry entry : mapM17132b.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (str2 != null && str3 != null) {
                        properties.put(str2, str3);
                    }
                }
            }
            String apiName = abstractC4077e.getApiName();
            if ((abstractC4077e instanceof GdmOceanNetScene) && AbstractC8194m.m30886g(((GdmOceanNetScene) abstractC4077e).getMtopApiName())) {
                apiName = ((GdmOceanNetScene) abstractC4077e).getMtopApiName();
            }
            properties.put(MtopJSBridge.MtopJSParam.API, apiName);
            if (AbstractC8194m.m30883d(str)) {
                str = "none";
            }
            properties.put("gateway", str);
            if (AbstractC8160a.m30716a() != null) {
                properties.put("accountId", AbstractC8160a.m30716a());
            }
            TrackUtil.commitEvent("Network_Start", properties);
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("Network.OceanNetApiImpl", th2, new Object[0]);
        }
    }

    /* renamed from: q */
    public final void m17128q(C3316g c3316g) {
        InterfaceC17694a interfaceC17694aM50874e = C14450a.m50870c().m50874e();
        if (interfaceC17694aM50874e != null) {
            interfaceC17694aM50874e.mo29227b("network", "resultError", c3316g.f11770c.f11792a);
        }
        try {
            Properties properties = new Properties();
            properties.put(MtopJSBridge.MtopJSParam.API, c3316g.f11770c.f11792a);
            properties.put("isFromCache", Boolean.valueOf(c3316g.f11770c.f11805n));
            properties.put("hasSentRequest", Boolean.valueOf(c3316g.f11770c.f11806o));
            m17116e(properties, c3316g);
            TrackUtil.commitEvent("Network_Success", properties);
        } catch (Throwable th2) {
            AbstractC8190i.m30865c("Network.OceanNetApiImpl", "trackSuccess error" + th2.toString(), new Object[0]);
        }
    }

    /* renamed from: r */
    public final void m17129r(C3316g c3316g) {
        try {
            InterfaceC17694a interfaceC17694aM50874e = C14450a.m50870c().m50874e();
            if (interfaceC17694aM50874e == null || c3316g.f11770c == null) {
                return;
            }
            C17695b c17695b = new C17695b();
            C3321l c3321l = c3316g.f11770c;
            String str = c3321l.f11792a;
            if (str == null) {
                str = c3316g.f11778k;
            }
            c17695b.f52528a = str;
            c17695b.f52530c = c3321l.f11795d;
            c17695b.f52529b = c3316g.f11769b;
            c17695b.f52531d = c3321l.f11798g;
            c17695b.f52535h = c3321l.f11799h;
            c17695b.f52532e = c3321l.f11797f;
            c17695b.f52534g = c3321l.f11803l;
            c17695b.f52533f = c3321l.f11802k;
            GdmEngineMode gdmEngineMode = c3321l.f11796e;
            if (gdmEngineMode != null) {
                c17695b.f52536i = gdmEngineMode.name();
            }
            C3321l c3321l2 = c3316g.f11770c;
            c17695b.f52537j = c3321l2.f11794c;
            c17695b.f52538k = c3321l2.f11805n;
            c17695b.f52539l = c3321l2.f11806o;
            interfaceC17694aM50874e.mo29228c(c17695b);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Network.OceanNetApiImpl", e11, new Object[0]);
        }
    }
}
