package cb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import db0.C14007d;
import dc0.AbstractC14009a;
import fb0.InterfaceC14463a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: cb0.g */
/* loaded from: classes3.dex */
public class C3647g implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopResponse mtopResponse = c0172a.f431c;
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        if (!mtopResponse.isExpiredRequest() || mtopNetworkProp.timeCalibrated) {
            return "CONTINUE";
        }
        mtopNetworkProp.timeCalibrated = true;
        mtopNetworkProp.skipCacheCallback = true;
        try {
            String strM73452b = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-systime");
            if (!AbstractC23171c.m73458e(strM73452b)) {
                return "CONTINUE";
            }
            AbstractC14009a.m49583i("t_offset", String.valueOf(Long.parseLong(strM73452b) - (System.currentTimeMillis() / 1000)));
            InterfaceC14463a interfaceC14463a = c0172a.f429a.m61607h().f56974K;
            if (interfaceC14463a == null) {
                return "CONTINUE";
            }
            interfaceC14463a.mo50923a(new C14007d(null).getName(), c0172a);
            return "STOP";
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.TimeCalibrationAfterFilter", c0172a.f436h, "parse x-systime from mtop response header error", e11);
            return "CONTINUE";
        }
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.TimeCalibrationAfterFilter";
    }
}
