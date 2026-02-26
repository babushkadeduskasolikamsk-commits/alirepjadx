package p740xc;

import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABTest;
import java.util.HashMap;
import p551rc.AbstractC20728d;
import vb0.InterfaceC22478a;

/* renamed from: xc.b */
/* loaded from: classes4.dex */
public class C22962b implements InterfaceC22478a {
    @Override // vb0.InterfaceC22478a
    /* renamed from: a */
    public void mo71755a(String str, HashMap map) {
        AbstractC20728d.m66349g("TrackMtopMonitor", "接收到MTOP响应信息, type=" + str + ", data=" + map);
        try {
            if (!TextUtils.equals("TYPE_RESPONSE", str) || map == null) {
                return;
            }
            String str2 = (String) map.get("MTOP-x-ali-ab");
            if (!TextUtils.isEmpty(str2)) {
                UTABTest.activateServer(str2);
                return;
            }
            String str3 = (String) map.get("mtop-x-ali-ab");
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            UTABTest.activateServer(str3);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TrackMtopMonitor", th2.getMessage(), th2);
        }
    }
}
