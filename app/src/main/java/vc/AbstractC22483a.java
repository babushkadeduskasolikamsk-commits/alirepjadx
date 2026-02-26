package vc;

import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentResponseData;
import com.alibaba.p065ut.abtest.pipeline.RequestMethod;
import com.p129ut.device.UTDevice;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mc.C19089b;
import p514qc.C20446d;
import p551rc.C20735k;
import p773y8.C23153a;
import tc.C21838c;

/* renamed from: vc.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22483a {
    /* renamed from: a */
    public static C21838c m71764a() {
        HashMap map = new HashMap();
        map.put("platform", ConstantDeviceInfo.APP_PLATFORM);
        map.put("utdid", UTDevice.getUtdid(C19089b.m61191i().m61193b()));
        map.put("appKey", C23153a.m73312c().m73313a());
        map.put("configVersion", String.valueOf(C19089b.m61191i().m61196e().mo52697e()));
        map.put("userId", C19089b.m61191i().m61204n());
        map.put("userNick", C19089b.m61191i().m61205o());
        map.put("appVersion", C20735k.m66399c().m66400a());
        map.put("channel", C20735k.m66399c().m66401b());
        return new C21838c.a("/v3.0/api/experiment/allocate").m69794c(RequestMethod.POST).m69795d(C22484b.m71767b(map)).m69796e(ExperimentResponseData.class).m69792a();
    }

    /* renamed from: b */
    public static C21838c m71765b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C20446d c20446d = (C20446d) it.next();
            HashMap map = new HashMap();
            map.put("level", c20446d.m65401b());
            map.put("content", c20446d.m65400a());
            map.put("platform", ConstantDeviceInfo.APP_PLATFORM);
            map.put("source", "ab");
            map.put("type", c20446d.m65403d());
            map.put("createTime", String.valueOf(c20446d.m65402c()));
            arrayList.add(map);
        }
        C22484b c22484bM71766a = C22484b.m71766a(arrayList);
        HashMap map2 = new HashMap();
        map2.put("ab-debug-key", str);
        return new C21838c.a("/v2.0/api/experiment/uploadDebugLogs").m69794c(RequestMethod.POST).m69795d(c22484bM71766a).m69793b(map2).m69792a();
    }
}
