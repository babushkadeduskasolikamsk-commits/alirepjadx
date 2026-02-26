package cb0;

import ab0.C0172a;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import bb0.InterfaceC3342a;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.C19231e;
import nb0.C19421d;
import vb0.AbstractC22480c;
import vb0.InterfaceC22478a;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: cb0.d */
/* loaded from: classes3.dex */
public class C3644d implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        C19231e c19231e = c0172a.f435g;
        MtopResponse mtopResponse = c0172a.f431c;
        AbstractC19228b.m61673h(c19231e);
        String str = c0172a.f436h;
        MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
        mtopFinishEvent.seqNo = str;
        c19231e.f56225Z = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-s-traceid");
        c19231e.f56232c0 = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), NetworkRequestError.EAGLEEYE_TRACE_ID);
        c19231e.f56258u = mtopResponse.getRetCode();
        c19231e.f56256t = mtopResponse.getResponseCode();
        c19231e.f56264x = mtopResponse.getMappingCode();
        InterfaceC19218b interfaceC19218b = c0172a.f433e;
        try {
            boolean z11 = false;
            if (c0172a.f443o instanceof MtopBusiness) {
                Handler handler = c0172a.f432d.handler;
                if (handler != null) {
                    c19231e.f56253r0 = handler.getLooper().equals(Looper.getMainLooper());
                }
            } else {
                c19231e.f56253r0 = false;
                z11 = true;
            }
            c19231e.m61703s();
            if (z11) {
                AbstractC19228b.m61675j(c19231e);
            }
            if (interfaceC19218b instanceof MtopCallback$MtopFinishListener) {
                ((MtopCallback$MtopFinishListener) interfaceC19218b).onFinished(mtopFinishEvent, c0172a.f432d.reqContext);
            }
            if (AbstractC22480c.m71760c() != null) {
                HashMap map = new HashMap();
                map.put("key_data_response", c0172a.f431c.getResponseLog());
                map.put("key_data_seq", c0172a.f436h);
                AbstractC22480c.m71760c().mo71755a("TYPE_RESPONSE", map);
            }
            if (AbstractC22480c.m71759b() != null) {
                String strM73452b = AbstractC23169a.m73452b(c0172a.f431c.getHeaderFields(), "MTOP-x-ali-ab");
                if (!TextUtils.isEmpty(strM73452b)) {
                    HashMap map2 = new HashMap();
                    map2.put("MTOP-x-ali-ab", strM73452b);
                    map2.put("key_data_seq", c0172a.f436h);
                    AbstractC22480c.m71759b().mo71755a("TYPE_RESPONSE", map2);
                }
            }
            if (C19421d.m62241o().m62258i() && AbstractC22480c.m71761d() != null) {
                for (Map.Entry entry : AbstractC22480c.m71761d().entrySet()) {
                    String strM73452b2 = AbstractC23169a.m73452b(c0172a.f431c.getHeaderFields(), (String) entry.getKey());
                    if (AbstractC23171c.m73458e(strM73452b2)) {
                        HashMap map3 = new HashMap();
                        map3.put(entry.getKey(), strM73452b2);
                        map3.put("key_data_seq", c0172a.f436h);
                        ((InterfaceC22478a) entry.getValue()).mo71755a("TYPE_RESPONSE", map3);
                    }
                }
            }
            if (!z11) {
                return "CONTINUE";
            }
            AbstractC19228b.m61674i(c19231e);
            c19231e.m61691d();
            return "CONTINUE";
        } catch (Throwable th2) {
            TBSdkLog.m61548f("mtopsdk.ExecuteCallbackAfterFilter", str, "call MtopFinishListener error,apiKey=" + c0172a.f430b.getKey(), th2);
            return "CONTINUE";
        }
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.ExecuteCallbackAfterFilter";
    }
}
