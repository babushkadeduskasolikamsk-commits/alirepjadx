package com.alibaba.aliexpress.gundam.ocean.mtop;

import ab0.C0172a;
import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.header.SetCookieHeaderUtil;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4080h;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.aliexpress.service.utils.NetWorkUtil;
import db0.C14006c;
import db0.C14007d;
import gb0.AbstractC14808a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jb0.C17482b;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import org.json.JSONException;
import p035b7.C3316g;
import p241g6.InterfaceC14758b;
import p242g7.AbstractC14771c;
import p601s5.AbstractC21441n;
import rb0.C20724a;
import tb0.C21835b;

/* loaded from: classes.dex */
public class MtopRequestBusiness {

    /* renamed from: e */
    public static String f13870e = "Network.MtopRequestBusiness";

    /* renamed from: a */
    public MtopListenerImpl f13871a;

    /* renamed from: b */
    public MtopBuilder f13872b;

    /* renamed from: c */
    public GdmOceanNetScene f13873c;

    /* renamed from: d */
    public boolean f13874d = false;

    /* loaded from: classes3.dex */
    public enum MtopCallbackType {
        NONE,
        OnCached,
        OnFinished
    }

    /* loaded from: classes3.dex */
    public class MtopListenerImpl implements MtopCallback$MtopFinishListener, MtopCallback$MtopCacheListener {
        public Boolean hasCallbackAlready = Boolean.FALSE;
        private MtopCallbackType lastCallbackType = MtopCallbackType.NONE;
        public MtopResponse mtopResponse;
        public Boolean useCache;

        public MtopListenerImpl(boolean z11) {
            this.useCache = Boolean.valueOf(z11);
        }

        @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
        public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
            AbstractC8190i.m30867e(MtopRequestBusiness.f13870e, "AsyncReq: [onCached]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (!this.useCache.booleanValue()) {
                AbstractC8190i.m30865c(MtopRequestBusiness.f13870e, "AsyncReq: [onCached] don't use cache", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnFinished) {
                AbstractC8190i.m30865c(MtopRequestBusiness.f13870e, "AsyncReq: [onCached] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopCacheEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        AbstractC8190i.m30867e(MtopRequestBusiness.f13870e, "AsyncReq: [onCached] notify[fromCache] " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnFinished || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnCached;
                    } catch (Exception unused) {
                        AbstractC8190i.m30865c(MtopRequestBusiness.f13870e, "AsyncReq: [onCached] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // mtopsdk.mtop.common.MtopCallback$MtopFinishListener
        public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
            AbstractC8190i.m30867e(MtopRequestBusiness.f13870e, "AsyncReq: [onFinished]lastCallbackType: " + this.lastCallbackType, new Object[0]);
            if (this.hasCallbackAlready.booleanValue() && this.lastCallbackType == MtopCallbackType.OnCached) {
                AbstractC8190i.m30865c(MtopRequestBusiness.f13870e, "AsyncReq: [onFinished] hasCallbackAlready", new Object[0]);
                this.hasCallbackAlready = Boolean.FALSE;
                this.lastCallbackType = MtopCallbackType.NONE;
                this.mtopResponse = null;
                return;
            }
            this.mtopResponse = mtopFinishEvent.getMtopResponse();
            synchronized (this) {
                try {
                    try {
                        AbstractC8190i.m30867e(MtopRequestBusiness.f13870e, "AsyncReq: [onFinished] notify from: " + this.mtopResponse.getSource(), new Object[0]);
                        notifyAll();
                        MtopCallbackType mtopCallbackType = this.lastCallbackType;
                        if (mtopCallbackType == MtopCallbackType.OnCached || mtopCallbackType == MtopCallbackType.NONE) {
                            this.hasCallbackAlready = Boolean.TRUE;
                        }
                        this.lastCallbackType = MtopCallbackType.OnFinished;
                    } catch (Exception unused) {
                        AbstractC8190i.m30865c(MtopRequestBusiness.f13870e, "AsyncReq: [onFinished] notify error", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.mtop.MtopRequestBusiness$a */
    /* loaded from: classes3.dex */
    public class C4065a extends AbstractC14808a {
        public C4065a() {
            m52013d(new C14007d(new C20724a()));
            m52013d(new C14006c(new C21835b()));
        }
    }

    public MtopRequestBusiness(GdmOceanNetScene gdmOceanNetScene, boolean z11) {
        this.f13873c = gdmOceanNetScene;
        AbstractC14771c.m51932b(gdmOceanNetScene);
        C4070e c4070e = new C4070e();
        m17084f();
        C4080h.m17142e().mo17139a(gdmOceanNetScene);
        this.f13872b = m17082d(gdmOceanNetScene, c4070e.m17106b(gdmOceanNetScene, z11));
    }

    /* renamed from: b */
    public final MtopResponse m17080b(MtopBuilder mtopBuilder) {
        boolean z11;
        MtopListenerImpl mtopListenerImpl;
        AbstractC8190i.m30867e(f13870e, "AsyncReq: start", new Object[0]);
        if (this.f13871a == null) {
            AbstractC8190i.m30867e(f13870e, "AsyncReq: new mtopListener", new Object[0]);
            if (this.f13873c.isNeedCombineDuplicatedReqs() && GdmNetConfig.m16987v().m16994G()) {
                AbstractC8190i.m30867e(f13870e, "AsyncReq: Need Combine Duplicated Requests", new Object[0]);
                MtopListenerImpl mtopListenerImpl2 = (MtopListenerImpl) C4068c.m17100a().m17101b(this.f13873c);
                this.f13871a = mtopListenerImpl2;
                if (mtopListenerImpl2 == null) {
                    this.f13871a = new MtopListenerImpl(mtopBuilder.mtopProp.useCache);
                    C4068c.m17100a().m17102c(this.f13873c, this.f13871a);
                    AbstractC8190i.m30867e(f13870e, "AsyncReq: new mtopListener from local", new Object[0]);
                } else {
                    AbstractC8190i.m30867e(f13870e, "AsyncReq: has mtopListener already", new Object[0]);
                    z11 = false;
                }
            } else {
                this.f13871a = new MtopListenerImpl(mtopBuilder.mtopProp.useCache);
                AbstractC8190i.m30867e(f13870e, "AsyncReq: new mtopListener from local", new Object[0]);
            }
            z11 = true;
        } else {
            z11 = true;
        }
        if (z11) {
            AbstractC8190i.m30867e(f13870e, "AsyncReq: start asyncRequest", new Object[0]);
            mtopBuilder.addListener(this.f13871a).asyncRequest();
            this.f13874d = true;
        }
        synchronized (this.f13871a) {
            try {
                mtopListenerImpl = this.f13871a;
            } catch (Exception e11) {
                AbstractC8190i.m30866d(f13870e, e11, new Object[0]);
            }
            if (mtopListenerImpl.mtopResponse == null) {
                mtopListenerImpl.wait(30000L);
            }
        }
        MtopResponse mtopResponse = this.f13871a.mtopResponse;
        C4068c.m17100a().m17103d(this.f13873c);
        if (!z11) {
            mtopResponse.setSource(MtopResponse.ResponseSource.FRESH_CACHE);
        }
        AbstractC8190i.m30867e(f13870e, "AsyncReq: [callback] from: " + mtopResponse.getSource(), new Object[0]);
        return mtopResponse;
    }

    /* renamed from: c */
    public final C3316g m17081c(GdmOceanNetScene gdmOceanNetScene, MtopResponse mtopResponse, MtopBuilder mtopBuilder) throws JSONException {
        try {
            AbstractC8190i.m30867e(f13870e, "[" + mtopResponse.getMtopStat().f56217V + " mtop response retCode " + mtopResponse.getRetCode(), new Object[0]);
            if (AbstractC8194m.m30880a(mtopResponse.getRetCode(), "ANDROID_SYS_NETWORK_ERROR")) {
                return m17088j(gdmOceanNetScene.getReqId(), mtopBuilder);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d(f13870e, e11, new Object[0]);
        }
        C3316g c3316gM17107a = new C4071f().m17107a(mtopResponse, gdmOceanNetScene.getLogReqId());
        c3316gM17107a.f11770c.f11806o = this.f13874d;
        return c3316gM17107a;
    }

    /* renamed from: d */
    public final MtopBuilder m17082d(GdmOceanNetScene gdmOceanNetScene, MtopRequest mtopRequest) {
        String strM62235a;
        Mtop mtopInstance = Mtop.instance("INNER", AbstractC3018e.m14179c(), AbstractC3018e.m14182f());
        MethodEnum methodEnum = AbstractC8194m.m30880a(gdmOceanNetScene.getNetType(), "POST") ? MethodEnum.POST : MethodEnum.GET;
        HashMap map = new HashMap(C4067b.m17097c().m17098a(gdmOceanNetScene));
        try {
            Context contextM14179c = AbstractC3018e.m14179c();
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(contextM14179c).getInterface(IFCComponent.class);
            if (iFCComponent != null) {
                iFCComponent.setUp(contextM14179c, new HashMap());
                map.put("x-bx-version", iFCComponent.getFCPluginVersion());
            }
        } catch (SecException e11) {
            e11.printStackTrace();
        }
        int iM17017y = GdmNetConfig.m16987v().m17017y();
        int iM17018z = GdmNetConfig.m16987v().m17018z();
        MtopBuilder mtopBuilderReqMethod = mtopInstance.build(mtopRequest, AbstractC3018e.m14182f()).headers(map).reqMethod(methodEnum);
        if (gdmOceanNetScene.getCachePolicyType().equals(GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.SERVER_SETTING)) {
            mtopBuilderReqMethod.useCache();
        }
        if (TextUtils.isEmpty(gdmOceanNetScene.getHost())) {
            strM62235a = mtopInstance.m61607h().f56975L.m62235a(mtopInstance.m61607h().f56978c);
        } else {
            strM62235a = gdmOceanNetScene.getHost();
            mtopBuilderReqMethod.setCustomDomain(strM62235a);
        }
        mtopBuilderReqMethod.setReqBizExt(C4067b.m17097c().m17099b(gdmOceanNetScene.getApiName(), strM62235a));
        boolean z11 = false;
        try {
            if (NetWorkUtil.m30799d(GdmNetConfig.m16987v().m17014u()) != NetWorkUtil.ConnectType.CONNECT_TYPE_WIFI) {
                z11 = true;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (iM17017y != 0) {
            if (z11) {
                iM17017y += SecExceptionCode.SEC_ERROR_ORANGE;
            }
            mtopBuilderReqMethod.setConnectionTimeoutMilliSecond(iM17017y);
        }
        if (iM17018z != 0) {
            if (z11) {
                iM17018z += 5000;
            }
            mtopBuilderReqMethod.setSocketTimeoutMilliSecond(iM17018z);
        }
        if (gdmOceanNetScene.isDataImportApi()) {
            mtopBuilderReqMethod.retryTime(3);
        }
        if (GdmNetConfig.m16987v().m16996I()) {
            String strM17016x = GdmNetConfig.m16987v().m17016x();
            if (AbstractC8194m.m30883d(strM17016x)) {
                strM17016x = "default-ide-project-staging1";
            }
            mtopBuilderReqMethod.addHttpQueryParameter("tb_eagleeyex_scm_project", strM17016x);
            String strSubstring = strM17016x.substring(strM17016x.length() - 1);
            if (AbstractC21441n.m68858g("6", strSubstring)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append("AE_staging");
                sb2.append(strSubstring);
                sb2.append("_hz");
                mtopBuilderReqMethod.addHttpQueryParameter("tb_eagleeyex_dpath_env", sb2.toString());
                StringBuilder sb3 = new StringBuilder(64);
                sb3.append("AE_Staging");
                sb3.append(strSubstring);
                sb3.append("_HZ");
                mtopBuilderReqMethod.addHttpQueryParameter("EagleEye-UserData:dpath_env", sb3.toString());
            }
            HashMap map2 = new HashMap();
            StringBuilder sb4 = new StringBuilder(128);
            sb4.append("scm_project=");
            sb4.append(strM17016x);
            if (AbstractC21441n.m68858g("6", strSubstring)) {
                sb4.append("&tb_eagleeyex_dpath_env=");
                sb4.append("AE_staging");
                sb4.append(strSubstring);
                sb4.append("_hz");
                sb4.append("&dpath_env=");
                sb4.append("AE_Staging");
                sb4.append(strSubstring);
                sb4.append("_HZ");
            }
            map2.put("EagleEye-UserData", sb4.toString());
            mtopBuilderReqMethod.headers(map2);
        }
        return mtopBuilderReqMethod;
    }

    /* renamed from: e */
    public final void m17083e(MtopResponse mtopResponse) {
        try {
            String apiName = this.f13872b.request.getApiName();
            Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
            if (headerFields == null) {
                return;
            }
            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                SetCookieHeaderUtil.m17074d(entry.getKey(), entry.getValue(), apiName);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public final void m17084f() {
        String apiName;
        String apiVersion;
        String strM17093b = C4066a.m17090c().m17093b(this.f13873c.getApiName(), this.f13873c.getApiVersion());
        if (strM17093b != null) {
            String[] strArrM17085g = m17085g(strM17093b);
            apiName = strArrM17085g[0];
            apiVersion = strArrM17085g[1];
        } else {
            apiName = this.f13873c.getApiName();
            apiVersion = this.f13873c.getApiVersion();
        }
        if (AbstractC8194m.m30883d(apiVersion)) {
            apiVersion = "1.0";
        }
        this.f13873c.setMtopApiName(apiName);
        this.f13873c.setMtopApiVersion(apiVersion);
    }

    /* renamed from: g */
    public final String[] m17085g(String str) {
        if (str.contains("/")) {
            return str.split("/");
        }
        AbstractC8190i.m30865c(f13870e, "error for orange api config", new Object[0]);
        throw new IllegalArgumentException("api config value not with /");
    }

    /* renamed from: h */
    public boolean m17086h() {
        MtopBuilder mtopBuilder = this.f13872b;
        if (mtopBuilder == null) {
            return false;
        }
        C0172a c0172aCreateMtopContext = mtopBuilder.createMtopContext(this.f13871a);
        new C4065a().mo50923a(null, c0172aCreateMtopContext);
        InterfaceC14758b interfaceC14758b = c0172aCreateMtopContext.f429a.m61607h().f56997v;
        if (interfaceC14758b == null) {
            return false;
        }
        C17482b c17482b = new C17482b(interfaceC14758b);
        return interfaceC14758b.mo51918a(c17482b.mo57135b(c0172aCreateMtopContext.f430b.getKey()), c17482b.mo57134a(c0172aCreateMtopContext));
    }

    /* renamed from: i */
    public C3316g m17087i() {
        try {
            MtopResponse mtopResponseM17080b = (this.f13873c.getCachePolicyType().equals(GdmOceanNetScene.GdmOceanNetSceneCachePolicyTypeEnum.SERVER_SETTING) || this.f13873c.isNeedCombineDuplicatedReqs()) ? m17080b(this.f13872b) : m17089k(this.f13872b);
            m17083e(mtopResponseM17080b);
            return m17081c(this.f13873c, mtopResponseM17080b, this.f13872b);
        } catch (Exception unused) {
            return new C3316g(8, "", 1000, 500);
        } catch (NoClassDefFoundError unused2) {
            return new C3316g(8, "", 1000, 500);
        } catch (NoSuchFieldError unused3) {
            return new C3316g(8, "", 1000, 500);
        }
    }

    /* renamed from: j */
    public final C3316g m17088j(String str, MtopBuilder mtopBuilder) {
        try {
            mtopBuilder.setConnectionTimeoutMilliSecond(15);
            mtopBuilder.setSocketTimeoutMilliSecond(15);
            return new C4071f().m17107a(mtopBuilder.syncRequest(), str);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(f13870e, e11, new Object[0]);
            return new C3316g(8, "", 1000, 500);
        } catch (NoClassDefFoundError unused) {
            return new C3316g(8, "", 1000, 500);
        } catch (NoSuchFieldError unused2) {
            return new C3316g(8, "", 1000, 500);
        }
    }

    /* renamed from: k */
    public final MtopResponse m17089k(MtopBuilder mtopBuilder) {
        MtopResponse mtopResponseSyncRequest = mtopBuilder.syncRequest();
        this.f13874d = true;
        return mtopResponseSyncRequest;
    }
}
