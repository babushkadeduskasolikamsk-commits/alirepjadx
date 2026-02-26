package eb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.auth.AuthParam;
import com.taobao.tao.remotebusiness.auth.RemoteAuth;
import dc0.AbstractC14009a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import nb0.C19421d;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: eb0.c */
/* loaded from: classes3.dex */
public class C14213c implements InterfaceC3343b, InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopBuilder mtopBuilder = c0172a.f443o;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        Mtop mtop = c0172a.f429a;
        MtopResponse mtopResponse = c0172a.f431c;
        String retCode = mtopResponse.getRetCode();
        try {
            if (mtopBusiness.isNeedAuth() && mtopBusiness.getRetryTime() < 3 && C19421d.f57010r.contains(retCode)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.CheckAuthDuplexFilter", c0172a.f436h, " execute CheckAuthAfterFilter.");
                }
                AuthParam authParam = new AuthParam(mtopBusiness.mtopProp.openAppKey, mtopBusiness.authParam, mtopBusiness.showAuthUI);
                authParam.apiInfo = mtopBusiness.request.getKey();
                if (mtopBusiness.mtopProp.isInnerOpen) {
                    authParam.failInfo = retCode;
                } else {
                    authParam.failInfo = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-act-hint");
                }
                RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).addToRequestPool(mtop, authParam.openAppKey, mtopBusiness);
                RemoteAuth.authorize(mtop, authParam);
                return "STOP";
            }
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.CheckAuthDuplexFilter", c0172a.f436h, " execute CheckAuthAfterFilter error.", e11);
        }
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        MtopBuilder mtopBuilder = c0172a.f443o;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = c0172a.f430b;
        Mtop mtop = c0172a.f429a;
        boolean zIsNeedEcode = mtopRequest.isNeedEcode();
        boolean zIsNeedAuth = mtopBusiness.isNeedAuth();
        if (zIsNeedEcode && zIsNeedAuth) {
            try {
                if (mtopBusiness.getRetryTime() < 3) {
                    AuthParam authParam = new AuthParam(mtopBusiness.mtopProp.openAppKey, mtopBusiness.authParam, mtopBusiness.showAuthUI);
                    if (!RemoteAuth.isAuthInfoValid(mtop, authParam)) {
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m61551i("mtopsdk.CheckAuthDuplexFilter", c0172a.f436h, " execute CheckAuthBeforeFilter.isAuthInfoValid = false");
                        }
                        RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).addToRequestPool(mtop, authParam.openAppKey, mtopBusiness);
                        RemoteAuth.authorize(mtop, authParam);
                        return "STOP";
                    }
                    String strM73454a = AbstractC23171c.m73454a(mtop.m61606g(), authParam.openAppKey);
                    if (AbstractC23171c.m73456c(AbstractC14009a.m49578d(strM73454a, "accessToken"))) {
                        String authToken = RemoteAuth.getAuthToken(mtop, authParam);
                        if (!AbstractC23171c.m73458e(authToken)) {
                            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                                TBSdkLog.m61551i("mtopsdk.CheckAuthDuplexFilter", c0172a.f436h, " execute CheckAuthBeforeFilter.isAuthInfoValid = true,getAuthToken is null.");
                            }
                            RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).addToRequestPool(mtop, authParam.openAppKey, mtopBusiness);
                            RemoteAuth.authorize(mtop, authParam);
                            return "STOP";
                        }
                        AbstractC14009a.m49584j(strM73454a, "accessToken", authToken);
                    }
                }
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.CheckAuthDuplexFilter", c0172a.f436h, " execute CheckAuthBeforeFilter error.", e11);
            }
        }
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.CheckAuthDuplexFilter";
    }
}
