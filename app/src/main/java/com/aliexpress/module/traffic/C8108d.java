package com.aliexpress.module.traffic;

import aq.AbstractC3081a;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8193l;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import mr.AbstractC19203a;
import p180e7.C14175b;
import p473ou.AbstractC19973c;
import p473ou.AbstractC19974d;
import p546r7.AbstractC20679a;

/* renamed from: com.aliexpress.module.traffic.d */
/* loaded from: classes.dex */
public class C8108d extends AbstractC3081a {

    /* renamed from: b */
    public static AbstractC8193l f24952b = new a();

    /* renamed from: a */
    public SimpleDateFormat f24953a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: com.aliexpress.module.traffic.d$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C8108d mo15328a() {
            return new C8108d();
        }
    }

    /* renamed from: com.aliexpress.module.traffic.d$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24954a;

        static {
            int[] iArr = new int[ActiveSource.values().length];
            f24954a = iArr;
            try {
                iArr[ActiveSource.DOWNGRADE_BROADCAST_ALREADY_RECEIVED_REFERRER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24954a[ActiveSource.DOWNGRADE_BROADCAST_REFERRER_LISTENER_RECEIVED_REFERRER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24954a[ActiveSource.DOWNGRADE_BROADCAST_REFERRER_LISTENER_TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: f */
    public static C8108d m30453f() {
        return (C8108d) f24952b.m30879b();
    }

    @Override // p180e7.C14174a, p473ou.InterfaceC19975e
    /* renamed from: a */
    public void mo15326a(AbstractC19974d abstractC19974d) {
        if (abstractC19974d.m64229i() == 2005) {
            m30454g((AbstractC19973c) abstractC19974d);
        }
        super.mo15326a(abstractC19974d);
    }

    /* renamed from: g */
    public final void m30454g(AbstractC19973c abstractC19973c) {
        C14175b c14175b = (C14175b) abstractC19973c.m64228h();
        String string = abstractC19973c.m64217u().getString("LIFE_CYCLE");
        Object obj = abstractC19973c.m64217u().get("ACTIVE_SOURCE");
        Object obj2 = abstractC19973c.m64217u().get("referrer_src");
        ActiveSource activeSource = obj instanceof ActiveSource ? (ActiveSource) obj : null;
        ReferrerSrc referrerSrc = obj2 instanceof ReferrerSrc ? (ReferrerSrc) obj2 : null;
        if (c14175b.m50135c() != null || (c14175b.m50135c() == null && c14175b.m50133a() == null)) {
            m30460m(activeSource, referrerSrc, string);
            return;
        }
        GdmBaseException gdmBaseExceptionM50133a = c14175b.m50133a();
        try {
            m30459l(activeSource, referrerSrc, string);
            AbstractC19203a.m61508a("AFFILIATE_MODULE", "DeviceInfoTool", gdmBaseExceptionM50133a);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }

    /* renamed from: h */
    public final void m30455h(ActiveSource activeSource, ReferrerSrc referrerSrc) {
        C8118n.m30554e("Traffic.Traffic", "onTrackActiveEvent source: " + activeSource, new Object[0]);
        if (activeSource == ActiveSource.AIDL_GET_REFERRER_SUCCESS) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_BY_AIDL, AbstractC8130v.m30586a(referrerSrc));
            return;
        }
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_BY_BROADCAST, AbstractC8130v.m30586a(referrerSrc));
        int i11 = b.f24954a[activeSource.ordinal()];
        if (i11 == 1) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_BROADCAST_ALREADY_RECEIVED_REFERRER, AbstractC8130v.m30586a(referrerSrc));
        } else if (i11 == 2) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25012x53870c35, AbstractC8130v.m30586a(referrerSrc));
        } else {
            if (i11 != 3) {
                return;
            }
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_BROADCAST_REFERRER_LISTENER_TIMEOUT, AbstractC8130v.m30586a(referrerSrc));
        }
    }

    /* renamed from: i */
    public final void m30456i(ActiveSource activeSource, ReferrerSrc referrerSrc) {
        C8118n.m30554e("Traffic.Traffic", "onTrackActiveEventFailed source: " + activeSource, new Object[0]);
        if (activeSource == ActiveSource.AIDL_GET_REFERRER_SUCCESS) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_FAILED_BY_AIDL, AbstractC8130v.m30586a(referrerSrc));
            return;
        }
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_FAILED_BY_BROADCAST, AbstractC8130v.m30586a(referrerSrc));
        int i11 = b.f24954a[activeSource.ordinal()];
        if (i11 == 1) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25013x8c59a035, AbstractC8130v.m30586a(referrerSrc));
        } else if (i11 == 2) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25014x320e3f11, AbstractC8130v.m30586a(referrerSrc));
        } else {
            if (i11 != 3) {
                return;
            }
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25015xed82e095, AbstractC8130v.m30586a(referrerSrc));
        }
    }

    /* renamed from: j */
    public final void m30457j(ActiveSource activeSource, ReferrerSrc referrerSrc) {
        C8118n.m30554e("Traffic.Traffic", "onTrackActiveEventSuccess source: " + activeSource, new Object[0]);
        if (activeSource == ActiveSource.AIDL_GET_REFERRER_SUCCESS) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_SUCCESS_BY_AIDL, AbstractC8130v.m30586a(referrerSrc));
            return;
        }
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_SUCCESS_BY_BROADCAST, AbstractC8130v.m30586a(referrerSrc));
        int i11 = b.f24954a[activeSource.ordinal()];
        if (i11 == 1) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25016x1dfffafd, AbstractC8130v.m30586a(referrerSrc));
        } else if (i11 == 2) {
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25017x25b7bfd9, AbstractC8130v.m30586a(referrerSrc));
        } else {
            if (i11 != 3) {
                return;
            }
            TrackUtil.onCommitEvent(TrafficTrackEventId.f25018x7f293b5d, AbstractC8130v.m30586a(referrerSrc));
        }
    }

    /* renamed from: k */
    public final void m30458k(ActiveSource activeSource, ReferrerSrc referrerSrc, String str) {
        try {
            if ("open".equals(str)) {
                HashMap map = new HashMap();
                map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map.put("adid", TrackUtil.advertId);
                map.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_SHOULD_PPC_ACTIVE_ACTION", map);
            }
            if ("active".equals(str)) {
                HashMap map2 = new HashMap();
                map2.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map2.put("adid", TrackUtil.advertId);
                map2.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_SHOULD_ACTIVE_ACTION", map2);
                TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE, AbstractC8130v.m30587b());
                m30455h(activeSource, referrerSrc);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }

    /* renamed from: l */
    public final void m30459l(ActiveSource activeSource, ReferrerSrc referrerSrc, String str) {
        try {
            if (str.equals("active")) {
                ActiveManager.m30410i().m30420p(false);
                HashMap map = new HashMap();
                map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map.put("adid", TrackUtil.advertId);
                map.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_ACTIVE_FAILED_ACTION", map);
                TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_FAILED, AbstractC8130v.m30587b());
                m30456i(activeSource, referrerSrc);
            }
            if (str.equals("open")) {
                HashMap map2 = new HashMap();
                map2.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map2.put("adid", TrackUtil.advertId);
                map2.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_PPC_ACTIVE_FAILED_ACTION", map2);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }

    /* renamed from: m */
    public final void m30460m(ActiveSource activeSource, ReferrerSrc referrerSrc, String str) {
        try {
            if (str.equals("active")) {
                ActiveManager.m30410i().m30420p(true);
                HashMap map = new HashMap();
                map.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map.put("adid", TrackUtil.advertId);
                map.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_ACTIVE_ACTION", map);
                TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ACTIVATE_DEVICE_SUCCESS, AbstractC8130v.m30587b());
                m30457j(activeSource, referrerSrc);
            }
            if (str.equals("open")) {
                HashMap map2 = new HashMap();
                map2.put("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
                map2.put("adid", TrackUtil.advertId);
                map2.put(Constants.REFERRER, C8123s.m30564c().m30567b());
                TrackUtil.onCommitEvent("EVENT_PPC_ACTIVE_SUCC_ACTION", map2);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.Traffic", e11, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009b  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m30461n(com.aliexpress.module.traffic.ActiveSource r24, com.aliexpress.module.traffic.ReferrerSrc r25, java.lang.String r26, java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.traffic.C8108d.m30461n(com.aliexpress.module.traffic.ActiveSource, com.aliexpress.module.traffic.ReferrerSrc, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
