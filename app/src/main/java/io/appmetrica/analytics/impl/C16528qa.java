package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.HashSet;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.qa */
/* loaded from: classes6.dex */
public final class C16528qa {

    /* renamed from: a */
    public static final HashSet f48390a;

    static {
        HashSet hashSet = new HashSet();
        f48390a = hashSet;
        hashSet.add("get_ad");
        hashSet.add(AgooConstants.MESSAGE_REPORT);
        hashSet.add("report_ad");
        hashSet.add("startup");
        hashSet.add("diagnostic");
    }

    /* renamed from: a */
    public static ArrayList m55262a(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return AbstractC16055Xa.m54432a(jSONObjectOptJSONObject.getJSONArray("urls"));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
