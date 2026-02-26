package eb0;

import ab0.C0172a;
import android.os.Bundle;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import nb0.C19421d;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: eb0.d */
/* loaded from: classes3.dex */
public class C14214d implements InterfaceC3343b, InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopBuilder mtopBuilder = c0172a.f443o;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = c0172a.f430b;
        Mtop mtop = c0172a.f429a;
        MtopResponse mtopResponse = c0172a.f431c;
        if (mtop.m61607h().f56964A) {
            String strM73452b = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-session-ret");
            if (AbstractC23171c.m73458e(strM73452b)) {
                Bundle bundle = new Bundle();
                bundle.putString("x-session-ret", strM73452b);
                bundle.putString("Date", AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "Date"));
                RemoteLogin.setSessionInvalid(mtop, bundle);
            }
        }
        boolean zIsSessionInvalid = mtopResponse.isSessionInvalid();
        if (!C19421d.m62241o().m62249H()) {
            zIsSessionInvalid = zIsSessionInvalid && mtopRequest.isNeedEcode();
        }
        if (!zIsSessionInvalid || mtopBusiness.getRetryTime() != 0) {
            return "CONTINUE";
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m61547e("mtopsdk.CheckSessionDuplexFilter", c0172a.f436h, "execute CheckSessionAfterFilter.");
        }
        String str = mtopBusiness.mtopProp.userInfo;
        RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
        RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopResponse);
        return "STOP";
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        String str;
        MtopBuilder mtopBuilder = c0172a.f443o;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return "CONTINUE";
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = c0172a.f430b;
        Mtop mtop = c0172a.f429a;
        boolean zIsNeedEcode = mtopRequest.isNeedEcode();
        try {
            str = mtopBusiness.mtopProp.userInfo;
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.CheckSessionDuplexFilter", c0172a.f436h, " execute CheckSessionBeforeFilter error.", e11);
        }
        if (zIsNeedEcode && !RemoteLogin.isSessionValid(mtop, str)) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61547e("mtopsdk.CheckSessionDuplexFilter", c0172a.f436h, "execute CheckSessionBeforeFilter.isSessionInvalid = false");
            }
            RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
            RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
            return "STOP";
        }
        if (zIsNeedEcode && AbstractC23171c.m73456c(mtop.m61608j(str))) {
            LoginContext loginContext = RemoteLogin.getLoginContext(mtop, str);
            if (loginContext == null || AbstractC23171c.m73456c(loginContext.sid)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m61547e("mtopsdk.CheckSessionDuplexFilter", c0172a.f436h, "execute CheckSessionBeforeFilter.isSessionInvalid = true,getLoginContext = null");
                }
                RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, mtopBusiness);
                RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
                return "STOP";
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61547e("mtopsdk.CheckSessionDuplexFilter", c0172a.f436h, "session in loginContext is valid but mtopInstance's sid is null");
            }
            mtop.m61621w(str, loginContext.sid, loginContext.userId);
        }
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.CheckSessionDuplexFilter";
    }
}
