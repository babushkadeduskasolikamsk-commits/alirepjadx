package yg0;

import android.content.Context;
import hh0.AbstractC15131a;
import java.util.HashMap;
import java.util.Map;
import rg0.InterfaceC20816a;
import uf0.AbstractC22235n;

/* renamed from: yg0.i */
/* loaded from: classes6.dex */
public final class C23220i extends AbstractC22235n {

    /* renamed from: c */
    public static final HashMap f69198c;

    /* renamed from: b */
    public final Context f69199b;

    static {
        HashMap map = new HashMap();
        f69198c = map;
        Boolean bool = Boolean.TRUE;
        map.put("instance_broadcast_on_demand", bool);
        Boolean bool2 = Boolean.FALSE;
        map.put("instance_intercept_sms", bool2);
        map.put("instance_single_fetcher", bool);
        map.put("instance_safety_net", bool);
        map.put("instance_account_check_sms", bool2);
        map.put("instance_track_package", bool2);
        map.put("instance_send_call_stats", bool);
        map.put("instance_update_alarms", bool);
        map.put("instance_background_verify", bool);
        map.put("instance_write_history", bool);
        map.put("instance_add_shortcut", bool2);
    }

    public C23220i(InterfaceC20816a interfaceC20816a, Context context) {
        super(interfaceC20816a);
        this.f69199b = context;
    }

    @Override // uf0.AbstractC22235n
    /* renamed from: a */
    public final HashMap mo70870a() {
        return f69198c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e  */
    @Override // uf0.AbstractC22235n
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo70872c(java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yg0.C23220i.mo70872c(java.lang.String, boolean):void");
    }

    /* renamed from: e */
    public final void m73564e() {
        HashMap map = new HashMap();
        for (Map.Entry entry : f69198c.entrySet()) {
            String str = (String) entry.getKey();
            boolean zM70873d = m70873d((String) entry.getKey());
            mo70872c(str, zM70873d);
            map.put(str, Boolean.valueOf(zM70873d));
        }
        AbstractC15131a.m52863l("VerifyFeatures", "current features:\n %s", map);
    }
}
