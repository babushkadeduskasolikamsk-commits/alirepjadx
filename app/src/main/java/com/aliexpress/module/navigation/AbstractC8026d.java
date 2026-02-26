package com.aliexpress.module.navigation;

import android.app.Activity;
import android.text.TextUtils;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import s30.C21415i;

/* renamed from: com.aliexpress.module.navigation.d */
/* loaded from: classes4.dex */
public abstract class AbstractC8026d {
    /* renamed from: a */
    public static final Map m30196a(Map map, String str) {
        HashMap map2 = new HashMap(map);
        map2.put("analyticsPageName", str);
        map2.put("isNeedDisplayTabbar", Boolean.FALSE);
        return map2;
    }

    /* renamed from: b */
    public static final String m30197b(String str, Map map, Map map2, MixerArgs.Builder.ScreenType screenType) {
        C5296h c5296h = new C5296h("aliexpress://mixer/open/" + screenType.getPathUrl());
        Object obj = map.get("spmC");
        if (obj != null) {
            C5296h.m21563b(c5296h, "spmC", obj.toString(), false, 4, null);
        }
        Object obj2 = map.get("spmD");
        if (obj2 != null) {
            C5296h.m21563b(c5296h, "spmD", obj2.toString(), false, 4, null);
        }
        C5296h c5296hM21563b = C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(c5296h, "path", str, false, 4, null), "interceptors", "[\"mtop\",\"mixer\"]", false, 4, null), "method", "post", false, 4, null);
        String string = new JSONObject(map).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C5296h c5296hM21563b2 = C5296h.m21563b(c5296hM21563b, "params", string, false, 4, null);
        String string2 = new JSONObject(map2).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return C5296h.m21563b(c5296hM21563b2, AgooConstants.MESSAGE_BODY, string2, false, 4, null).m21565c();
    }

    /* renamed from: c */
    public static final void m30198c(Activity activity, String str, String str2, String str3, MixerArgs.Builder.ScreenType screenType, Map map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Map mapM29441c = AbstractC7863e.m29441c(str);
            if (mapM29441c == null) {
                mapM29441c = MapsKt.emptyMap();
            }
            Nav.m30740h(activity).m30750D(m30197b("mobile-layout/" + str2, MapsKt.plus(m30196a(mapM29441c, str3), map), MapsKt.plus(mapM29441c, map), screenType));
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(new OpenLocalChannelException(str2, e11));
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m30199d(Activity activity, String str, String str2, String str3, MixerArgs.Builder.ScreenType screenType, Map map, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            screenType = MixerArgs.Builder.ScreenType.FULLSCREEN;
        }
        MixerArgs.Builder.ScreenType screenType2 = screenType;
        if ((i11 & 16) != 0) {
            map = MapsKt.emptyMap();
        }
        m30198c(activity, str, str2, str3, screenType2, map);
    }
}
