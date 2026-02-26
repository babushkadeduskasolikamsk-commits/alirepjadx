package eb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import cb0.C3641a;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.p066fc.FCAction;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPool;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import hb0.AbstractC15092a;
import ib0.AbstractC15352c;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.mtop.util.C19231e;
import nb0.AbstractC19420c;
import nb0.C19421d;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: eb0.e */
/* loaded from: classes3.dex */
public class C14215e implements InterfaceC3343b, InterfaceC3342a {

    /* renamed from: a */
    public C14216f f42025a = new C14216f();

    /* renamed from: b */
    public C3641a f42026b = new C3641a();

    /* renamed from: eb0.e$a */
    /* loaded from: classes6.dex */
    public class a implements IFCActionCallback {

        /* renamed from: a */
        public final /* synthetic */ C0172a f42027a;

        /* renamed from: b */
        public final /* synthetic */ MtopBuilder f42028b;

        /* renamed from: c */
        public final /* synthetic */ Mtop f42029c;

        /* renamed from: d */
        public final /* synthetic */ MtopResponse f42030d;

        /* renamed from: eb0.e$a$a, reason: collision with other inner class name */
        public class RunnableC23711a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ long f42032a;

            /* renamed from: b */
            public final /* synthetic */ FCAction.FCMainAction f42033b;

            /* renamed from: c */
            public final /* synthetic */ long f42034c;

            /* renamed from: d */
            public final /* synthetic */ HashMap f42035d;

            public RunnableC23711a(long j11, FCAction.FCMainAction fCMainAction, long j12, HashMap map) {
                this.f42032a = j11;
                this.f42033b = fCMainAction;
                this.f42034c = j12;
                this.f42035d = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                TBSdkLog.m61546d("mtopsdk.FCDuplexFilter", " [IFCActionCallback] onAction: " + ("--->###sessionId = " + this.f42032a + ", MainAction = " + this.f42033b + ", subAction = " + this.f42034c + ", extraInfo = " + this.f42035d.toString() + "### ") + a.this.f42027a.f436h);
                C19231e c19231e = a.this.f42027a.f435g;
                c19231e.f56206O0 = c19231e.m61695j();
                a.this.f42027a.f435g.f56192H0 = this.f42033b.ordinal();
                C19231e c19231e2 = a.this.f42027a.f435g;
                long j11 = this.f42034c;
                c19231e2.f56194I0 = j11;
                FCAction.FCMainAction fCMainAction = this.f42033b;
                if (fCMainAction == FCAction.FCMainAction.RETRY) {
                    c19231e2.f56196J0 = 1;
                    String str = (String) this.f42035d.get("x-bx-resend");
                    if (AbstractC23171c.m73458e(str)) {
                        HashMap map = new HashMap();
                        try {
                            map.put("x-bx-resend", URLEncoder.encode(str, OConstant.UTF_8));
                            a.this.f42028b.headers(map);
                        } catch (UnsupportedEncodingException unused) {
                            TBSdkLog.m61546d("mtopsdk.FCDuplexFilter", "[IFCActionCallback]urlEncode x-bx-resend=" + str + "error");
                        }
                    }
                    if ((this.f42034c & FCAction.FCSubAction.LOGIN.getValue()) > 0) {
                        RequestPool pool = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                        a aVar = a.this;
                        pool.removeRequest(aVar.f42029c, "", (MtopBusiness) aVar.f42028b);
                        String str2 = a.this.f42028b.mtopProp.userInfo;
                        RequestPool pool2 = RequestPoolManager.getPool(RequestPoolManager.Type.SESSION);
                        a aVar2 = a.this;
                        pool2.addToRequestPool(aVar2.f42029c, str2, (MtopBusiness) aVar2.f42028b);
                        a aVar3 = a.this;
                        RemoteLogin.login(aVar3.f42029c, str2, true, aVar3.f42028b);
                        return;
                    }
                    if ((this.f42034c & FCAction.FCSubAction.WUA.getValue()) <= 0) {
                        RequestPool pool3 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                        a aVar4 = a.this;
                        pool3.retryRequest(aVar4.f42029c, "", (MtopBusiness) aVar4.f42028b);
                        return;
                    } else {
                        a.this.f42027a.f432d.wuaRetry = true;
                        RequestPool pool4 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                        a aVar5 = a.this;
                        pool4.retryRequest(aVar5.f42029c, "", (MtopBusiness) aVar5.f42028b);
                        return;
                    }
                }
                if (fCMainAction != FCAction.FCMainAction.FAIL) {
                    RequestPool pool5 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                    a aVar6 = a.this;
                    pool5.removeRequest(aVar6.f42029c, "", (MtopBusiness) aVar6.f42028b);
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.m61560r("mtopsdk.FCDuplexFilter", a.this.f42027a.f436h, "[IFCActionCallback][SUCCESS/CANCEL/TIMEOUT] execute FCDuplexFilter apiKey=" + a.this.f42027a.f430b.getKey());
                    }
                    a.this.f42027a.f431c.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    a.this.f42027a.f431c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    AbstractC15092a.m52687b(a.this.f42027a);
                    return;
                }
                if ((j11 & FCAction.FCSubAction.LOGIN.getValue()) > 0) {
                    a aVar7 = a.this;
                    MtopBuilder mtopBuilder = aVar7.f42028b;
                    RemoteLogin.login(aVar7.f42029c, mtopBuilder.mtopProp.userInfo, true, mtopBuilder);
                    RequestPool pool6 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                    a aVar8 = a.this;
                    pool6.removeRequest(aVar8.f42029c, "", (MtopBusiness) aVar8.f42028b);
                    a.this.f42030d.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    a.this.f42030d.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.m61560r("mtopsdk.FCDuplexFilter", a.this.f42027a.f436h, "[IFCActionCallback] execute FCDuplexFilter apiKey=" + a.this.f42027a.f430b.getKey());
                    }
                    AbstractC15092a.m52687b(a.this.f42027a);
                    return;
                }
                if ((this.f42034c & FCAction.FCSubAction.FL.getValue()) <= 0) {
                    RequestPool pool7 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                    a aVar9 = a.this;
                    pool7.removeRequest(aVar9.f42029c, "", (MtopBusiness) aVar9.f42028b);
                    a.this.f42027a.f431c.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
                    a.this.f42027a.f431c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                        TBSdkLog.m61560r("mtopsdk.FCDuplexFilter", a.this.f42027a.f436h, "[IFCActionCallback][FAIL] execute FCDuplexFilter apiKey=" + a.this.f42027a.f430b.getKey());
                    }
                    AbstractC15092a.m52687b(a.this.f42027a);
                    return;
                }
                RequestPool pool8 = RequestPoolManager.getPool(RequestPoolManager.Type.ANTI);
                a aVar10 = a.this;
                pool8.removeRequest(aVar10.f42029c, "", (MtopBusiness) aVar10.f42028b);
                String key = a.this.f42027a.f430b.getKey();
                long jLongValue = ((Long) this.f42035d.get(IFCComponent.KEY_BX_SLEEP)).longValue();
                AbstractC15352c.m53403b(key, AbstractC19420c.m62239a(), jLongValue);
                a aVar11 = a.this;
                aVar11.f42027a.f435g.f56198K0 = jLongValue;
                AbstractC15092a.m52688c(aVar11.f42030d);
                if (AbstractC23171c.m73456c(a.this.f42030d.getRetCode())) {
                    a.this.f42027a.f431c.setRetCode("ANDROID_SYS_API_FLOW_LIMIT_LOCKED");
                    a.this.f42027a.f431c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(420)");
                }
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.m61560r("mtopsdk.FCDuplexFilter", a.this.f42027a.f436h, "[IFCActionCallback] doAfter execute FlowLimitDuplexFilter apiKey=" + key + " ,retCode=" + a.this.f42030d.getRetCode());
                }
                AbstractC15092a.m52687b(a.this.f42027a);
            }
        }

        public a(C0172a c0172a, MtopBuilder mtopBuilder, Mtop mtop, MtopResponse mtopResponse) {
            this.f42027a = c0172a;
            this.f42028b = mtopBuilder;
            this.f42029c = mtop;
            this.f42030d = mtopResponse;
        }

        @Override // com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback
        public void onAction(long j11, FCAction.FCMainAction fCMainAction, long j12, HashMap map) {
            String str = this.f42027a.f436h;
            AbstractC19230d.m61687f(str != null ? str.hashCode() : hashCode(), new RunnableC23711a(j11, fCMainAction, j12, map));
        }

        @Override // com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback
        public void onPreAction(long j11, boolean z11) {
            this.f42027a.f435g.f56188F0 = String.valueOf(j11);
            this.f42027a.f435g.f56190G0 = z11;
        }
    }

    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        if ((C19421d.m62241o().m62266r() & 2) != 2) {
            return m50272c(c0172a);
        }
        MtopResponse mtopResponse = c0172a.f431c;
        int responseCode = mtopResponse.getResponseCode();
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.FCDuplexFilter", " [doAfter]response code " + responseCode);
        }
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        String strM73452b = AbstractC23169a.m73452b(headerFields, "bx-usesg");
        if (AbstractC23171c.m73458e(strM73452b) && !Boolean.parseBoolean(strM73452b)) {
            return m50272c(c0172a);
        }
        if (!(c0172a.f443o instanceof MtopBusiness)) {
            return m50272c(c0172a);
        }
        if (headerFields == null) {
            return "CONTINUE";
        }
        try {
            HashMap map = new HashMap(headerFields);
            map.put("requestId", Arrays.asList(c0172a.f443o.requestId));
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(c0172a.f429a.m61607h().f56980e).getInterface(IFCComponent.class);
            C19231e c19231e = c0172a.f435g;
            c19231e.f56200L0 = c19231e.m61695j();
            if (iFCComponent != null) {
                IFCComponent.ResponseHeaderType responseHeaderType = IFCComponent.ResponseHeaderType.KVL;
                if (iFCComponent.needFCProcessOrNot(responseCode, map, responseHeaderType)) {
                    C19231e c19231e2 = c0172a.f435g;
                    c19231e2.f56202M0 = c19231e2.m61695j();
                    MtopBuilder mtopBuilder = c0172a.f443o;
                    Mtop mtop = c0172a.f429a;
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).addToRequestPool(mtop, "", (MtopBusiness) mtopBuilder);
                    a aVar = new a(c0172a, mtopBuilder, mtop, mtopResponse);
                    C19231e c19231e3 = c0172a.f435g;
                    c19231e3.f56204N0 = c19231e3.m61695j();
                    TBSdkLog.m61547e("mtopsdk.FCDuplexFilter", "[IFCActionCallback]start process fc ", c0172a.f436h);
                    iFCComponent.processFCContent(responseCode, map, aVar, responseHeaderType);
                    return "STOP";
                }
            }
            C19231e c19231e4 = c0172a.f435g;
            c19231e4.f56202M0 = c19231e4.m61695j();
            return "CONTINUE";
        } catch (SecException e11) {
            TBSdkLog.m61546d("mtopsdk.FCDuplexFilter", "[IFCActionCallback] fc component exception , err code = " + e11.getErrorCode());
            return "CONTINUE";
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.FCDuplexFilter", "[IFCActionCallback] fc component exception , msg = " + th2.getMessage());
            return "CONTINUE";
        }
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        C14216f c14216f = this.f42025a;
        return c14216f != null ? c14216f.mo15107b(c0172a) : "CONTINUE";
    }

    /* renamed from: c */
    public final String m50272c(C0172a c0172a) {
        if (this.f42025a == null || this.f42026b == null) {
            TBSdkLog.m61550h("mtopsdk.FCDuplexFilter", " [doAfter]flowLimitDuplexFilter or antiAttackAfterFilter create fail ");
            return "STOP";
        }
        TBSdkLog.m61546d("mtopsdk.FCDuplexFilter", " [doOldFCAndAntiFilter] use old to do flow control, " + c0172a.f436h);
        String strMo15106a = this.f42026b.mo15106a(c0172a);
        return (strMo15106a == null || "STOP".equals(strMo15106a)) ? strMo15106a : this.f42025a.mo15106a(c0172a);
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.FCDuplexFilter";
    }
}
