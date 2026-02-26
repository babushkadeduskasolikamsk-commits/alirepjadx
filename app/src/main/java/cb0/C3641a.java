package cb0;

import ab0.C0172a;
import android.content.Context;
import bb0.InterfaceC3342a;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import hb0.AbstractC15092a;
import ib0.InterfaceC15350a;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: cb0.a */
/* loaded from: classes3.dex */
public class C3641a implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopResponse mtopResponse = c0172a.f431c;
        if (419 != mtopResponse.getResponseCode()) {
            return "CONTINUE";
        }
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        String strM73452b = AbstractC23169a.m73452b(headerFields, "Bx-action");
        MtopBuilder mtopBuilder = c0172a.f443o;
        Mtop mtop = c0172a.f429a;
        String str = mtopBuilder.mtopProp.userInfo;
        if ("login".equals(strM73452b) && (mtopBuilder instanceof MtopBusiness)) {
            RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str, (MtopBusiness) mtopBuilder);
            RemoteLogin.login(mtop, str, true, mtopBuilder);
            return "STOP";
        }
        String strM73452b2 = AbstractC23169a.m73452b(headerFields, "location");
        String strM73452b3 = AbstractC23169a.m73452b(headerFields, "x-location-ext");
        InterfaceC15350a interfaceC15350a = c0172a.f429a.m61607h().f56999x;
        Context contextM61572e = c0172a.f429a.m61607h() != null ? c0172a.f429a.m61607h().f56980e : AbstractC19213c.m61572e();
        if (interfaceC15350a == null || !AbstractC23171c.m73458e(strM73452b2) || AbstractC19213c.m61577j(contextM61572e)) {
            TBSdkLog.m61547e("mtopsdk.AntiAttackAfterFilter", c0172a.f436h, "didn't register AntiAttackHandler.");
        } else {
            interfaceC15350a.mo53399a(strM73452b2, strM73452b3);
            if (mtopBuilder instanceof MtopBusiness) {
                RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).addToRequestPool(mtop, "", (MtopBusiness) mtopBuilder);
                return "STOP";
            }
        }
        mtopResponse.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
        mtopResponse.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
            TBSdkLog.m61560r("mtopsdk.AntiAttackAfterFilter", c0172a.f436h, "[doAfter] execute AntiAttackAfterFilter apiKey=" + c0172a.f430b.getKey());
        }
        AbstractC15092a.m52687b(c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.AntiAttackAfterFilter";
    }
}
