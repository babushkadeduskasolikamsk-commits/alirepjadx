package io.appmetrica.analytics.impl;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Dd */
/* loaded from: classes6.dex */
public final class C15573Dd {

    /* renamed from: a */
    public final HashMap f46007a;

    public C15573Dd() {
        HashMap map = new HashMap();
        this.f46007a = map;
        map.put("google_aid", "g");
        map.put("huawei_oaid", "h");
        map.put("sim_info", "si");
        map.put("features_collecting", "fc");
        map.put("permissions_collecting", "pc");
        map.put("retry_policy", "rp");
        map.put("cache_control", IWaStat.KEY_CHECK_COMPRESS);
        map.put("auto_inapp_collecting", "aic");
        map.put("attribution", "at");
        map.put("startup_update", "su");
        map.put("ssl_pinning", "sp");
        map.put("external_attribution", "exta");
    }

    /* renamed from: a */
    public final String m53736a(String str) {
        return this.f46007a.containsKey(str) ? (String) this.f46007a.get(str) : str;
    }
}
