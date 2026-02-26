package com.aliexpress.module.traffic;

import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import java.util.Map;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21584a;

/* renamed from: com.aliexpress.module.traffic.v */
/* loaded from: classes.dex */
public abstract class AbstractC8130v {
    /* renamed from: a */
    public static Map m30586a(ReferrerSrc referrerSrc) {
        HashMap map = new HashMap();
        map.put("utdid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
        map.put("adid", TrackUtil.advertId);
        map.put(Constants.REFERRER, C8123s.m30564c().m30567b());
        map.put("channel", AbstractC21584a.m69232a());
        return map;
    }

    /* renamed from: b */
    public static Map m30587b() {
        HashMap map = new HashMap();
        map.put("utdid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
        map.put("adid", TrackUtil.advertId);
        map.put(Constants.REFERRER, C8123s.m30564c().m30567b());
        map.put("channel", AbstractC21584a.m69232a());
        return map;
    }

    /* renamed from: c */
    public static void m30588c(String str) {
        try {
            HashMap map = new HashMap();
            map.put(Constants.REFERRER, str);
            map.put("utdid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
            TrackUtil.onCommitEvent(TrafficTrackEventId.BROADCAST_REFERRER_RECEIVED, map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }

    /* renamed from: d */
    public static void m30589d(String str) {
        try {
            HashMap map = new HashMap();
            map.put(Constants.REFERRER, str);
            map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
            TrackUtil.onCommitEvent("referrer_receiver", map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }
}
