package p326j9;

import android.content.Context;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.securitybody.SecurityBodyDefine;
import java.util.HashMap;
import p773y8.C23156d;

/* renamed from: j9.a0 */
/* loaded from: classes4.dex */
public abstract class AbstractC17450a0 {
    /* renamed from: a */
    public static String m56997a() {
        try {
            long jCurrentTimeMillis = AbstractC17461k.m57057n() ? System.currentTimeMillis() : 0L;
            int i11 = SecurityGuardManager.f16512i;
            Object objInvoke = SecurityGuardManager.class.getMethod("getInterface", Class.class).invoke(SecurityGuardManager.class.getMethod("getInstance", Context.class).invoke(null, C23156d.m73331o().m73373k()), ISecurityBodyComponent.class);
            int i12 = SecurityBodyDefine.class.getField("OPEN_SECURITYBODY_FLAG_FORMAT_MINI").getInt(SecurityBodyDefine.class);
            int i13 = SecurityBodyDefine.class.getField("OPEN_SECURITYBODY_ENV_ONLINE").getInt(SecurityBodyDefine.class);
            AbstractC17461k.m57049f("OPEN_SECURITYBODY_FLAG_FORMAT_MINI:" + i12, new Object[0]);
            AbstractC17461k.m57049f("OPEN_SECURITYBODY_ENV_ONLINE:" + i13, new Object[0]);
            Class cls = Integer.TYPE;
            String str = (String) ISecurityBodyComponent.class.getMethod("getSecurityBodyDataEx", String.class, String.class, String.class, HashMap.class, cls, cls).invoke(objInvoke, null, null, null, null, Integer.valueOf(i12), Integer.valueOf(i13));
            if (AbstractC17461k.m57057n()) {
                AbstractC17461k.m57049f("Mini Wua: " + str + ",waste time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            }
            return str;
        } catch (Throwable th2) {
            AbstractC17461k.m57049f("", th2.toString());
            return null;
        }
    }
}
