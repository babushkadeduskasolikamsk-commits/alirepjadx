package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import p212f9.AbstractC14458c;
import p293i9.InterfaceC15334d;
import p326j9.AbstractC17461k;
import p773y8.C23156d;
import p808z8.AbstractC23354e;

/* loaded from: classes4.dex */
public abstract class UploadLog {

    /* renamed from: a */
    public int f14374a = 3;

    /* renamed from: b */
    public InterfaceC15334d f14375b = null;

    /* renamed from: c */
    public NetworkStatus f14376c = NetworkStatus.ALL;

    public enum NetworkStatus {
        ALL,
        WIFI,
        TWO_GENERATION,
        THRID_GENERATION,
        FOUR_GENERATION,
        NONE
    }

    /* renamed from: a */
    public NetworkStatus m17862a() {
        String strM50908h = AbstractC14458c.m50908h();
        return "2G".equalsIgnoreCase(strM50908h) ? NetworkStatus.TWO_GENERATION : "3G".equalsIgnoreCase(strM50908h) ? NetworkStatus.THRID_GENERATION : "4G".equalsIgnoreCase(strM50908h) ? NetworkStatus.FOUR_GENERATION : "Wi-Fi".equalsIgnoreCase(strM50908h) ? NetworkStatus.WIFI : NetworkStatus.NONE;
    }

    /* renamed from: b */
    public void m17863b(String str) {
        JSONObject jSONObject;
        Iterator<String> itKeys;
        String str2;
        if (TextUtils.isEmpty(str)) {
            AbstractC17461k.m57063t(null, "Config Is Empty");
            return;
        }
        try {
            AbstractC23354e abstractC23354eM73371j = C23156d.m73331o().m73371j();
            if (abstractC23354eM73371j == null || (jSONObject = new JSONObject(str).getJSONObject("config")) == null) {
                return;
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            if (itKeys2 == null || !itKeys2.hasNext()) {
                AbstractC17461k.m57056m(null, "No Config Update");
                return;
            }
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                if (!TextUtils.isEmpty(next)) {
                    HashMap map = new HashMap();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next2 = itKeys.next();
                            if (jSONObject2.get(next2) == null) {
                                str2 = null;
                            } else {
                                str2 = jSONObject2.get(next2) + "";
                            }
                            map.put(next2, str2);
                        }
                    }
                    AbstractC17461k.m57049f("Config Update", "namespace", next, "configs", map);
                    abstractC23354eM73371j.m73925o(next, map);
                }
            }
            AbstractC23354e.m73911m("1");
        } catch (Throwable th2) {
            AbstractC17461k.m57051h("", th2, new Object[0]);
        }
    }

    /* renamed from: c */
    public void m17864c(NetworkStatus networkStatus) {
        this.f14376c = networkStatus;
    }

    /* renamed from: d */
    public void m17865d(InterfaceC15334d interfaceC15334d) {
        this.f14375b = interfaceC15334d;
    }
}
