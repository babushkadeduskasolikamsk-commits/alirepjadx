package com.aliexpress.module.traffic;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.aliexpress.module.traffic.w */
/* loaded from: classes4.dex */
public abstract class AbstractC8131w {
    /* renamed from: a */
    public static void m30590a(Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        synchronized (AbstractC8131w.class) {
            try {
                Map affMap = TrackUtil.getAffMap();
                if (affMap == null) {
                    affMap = new HashMap();
                }
                affMap.putAll(map);
                TrackUtil.setAffMap(affMap);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
