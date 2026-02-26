package com.aliexpress.module.navigation;

import android.app.Activity;
import android.text.TextUtils;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import s30.C21415i;

/* renamed from: com.aliexpress.module.navigation.c */
/* loaded from: classes4.dex */
public abstract class AbstractC8025c {
    /* renamed from: b */
    public static final Map m30193b(Map map) {
        HashMap map2 = new HashMap(map);
        map2.put("isNeedDisplayTabbar", Boolean.FALSE);
        return map2;
    }

    /* renamed from: c */
    public static final String m30194c(String str, Map map, Map map2) {
        C5296h c5296hM21563b = C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(new C5296h("aliexpress://mixer/open/flow/fullscreen"), "path", str, false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null), "method", "post", false, 4, null);
        String string = new JSONObject(map).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C5296h c5296hM21563b2 = C5296h.m21563b(c5296hM21563b, "params", string, false, 4, null);
        String string2 = new JSONObject(map2).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return C5296h.m21563b(c5296hM21563b2, AgooConstants.MESSAGE_BODY, string2, false, 4, null).m21565c();
    }

    /* renamed from: d */
    public static final void m30195d(Activity activity, String str, String str2, Map map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Nav.m30740h(activity).m30750D(m30194c("mobile-layout/" + str2, m30193b(map), map));
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(new OpenHitsDeeplinkException(str2, e11));
        }
    }
}
