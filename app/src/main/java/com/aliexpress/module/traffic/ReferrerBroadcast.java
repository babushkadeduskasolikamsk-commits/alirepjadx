package com.aliexpress.module.traffic;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.app.AbstractC8160a;
import dk.C14059a;
import java.util.HashMap;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21584a;

/* loaded from: classes.dex */
public class ReferrerBroadcast {

    /* renamed from: d */
    public static volatile ReferrerBroadcast f24932d;

    /* renamed from: a */
    public InterfaceC8103a f24933a;

    /* renamed from: b */
    public boolean f24934b = C14059a.m49704b().m49706a(TrafficConstants.TRAFFIC_BROADCAST_INSTALL_REFERRER_RECEIVED, false);

    /* renamed from: c */
    public String f24935c = C8123s.m30564c().m30567b();

    /* loaded from: classes4.dex */
    public enum Source {
        PLAY_NOT_SUPPORT_AIDL,
        PLAY_SUPPORT_AIDL_BUT_GET_REFERRER_FAILED
    }

    /* renamed from: com.aliexpress.module.traffic.ReferrerBroadcast$a */
    public interface InterfaceC8103a {
        /* renamed from: a */
        void mo30423a(Context context, String str);
    }

    public ReferrerBroadcast() {
        C8118n.m30554e("Traffic.Traffic", "read install referrer received flag from disk, mReferrerReceived: " + this.f24934b, new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "read install referrer from disk, mReferrer: " + this.f24935c, new Object[0]);
    }

    /* renamed from: b */
    public static ReferrerBroadcast m30424b() {
        if (f24932d == null) {
            synchronized (ReferrerBroadcast.class) {
                try {
                    if (f24932d == null) {
                        f24932d = new ReferrerBroadcast();
                    }
                } finally {
                }
            }
        }
        return f24932d;
    }

    /* renamed from: a */
    public String m30425a() {
        C8118n.m30554e("Traffic.Traffic", "getInstallReferrerByBroadcastMethod mReferrer: " + this.f24935c, new Object[0]);
        return this.f24935c;
    }

    /* renamed from: c */
    public void m30426c(Source source, Context context, String str) {
        if (source == Source.PLAY_NOT_SUPPORT_AIDL) {
            C8118n.m30554e("Traffic.Traffic", "The Google play store does not support getting the referrer through the aidl interface call, so it only receives the broadcasted referrer.", new Object[0]);
        } else if (source == Source.PLAY_SUPPORT_AIDL_BUT_GET_REFERRER_FAILED) {
            C8118n.m30554e("Traffic.Traffic", "The Google play store support getting the referrer through the aidl interface call, but aidl maybe failed, so receives the broadcasted referrer.", new Object[0]);
        }
        if (this.f24934b) {
            C8118n.m30555g("Traffic.Traffic", "The broadcast has received the referrer,may be malware fraud, ignore source: " + source, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_ALREADY_RECEIVED_REFERRER, AbstractC8130v.m30587b());
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_DID_NOT_RECEIVED_REFERRER, AbstractC8130v.m30587b());
        if (ActiveManager.m30410i().m30418n()) {
            C8118n.m30554e("Traffic.Traffic", "Broadcast first receives referrer, but the device is activated, ignore source: " + source, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_DEVICE_ACTIVATED, AbstractC8130v.m30587b());
            return;
        }
        C8118n.m30554e("Traffic.Traffic", "Broadcast first receives referrer, device not activated, source: " + source, new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "Broadcast first receives referrer, update referrer received flag as true to memory and disk, source: " + source, new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "Broadcast first receives referrer, update referrer to memory and disk, source: " + source, new Object[0]);
        AbstractC8130v.m30589d(str);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_DEVICE_INACTIVATED, AbstractC8130v.m30587b());
        this.f24934b = true;
        C14059a.m49704b().m49712i(TrafficConstants.TRAFFIC_BROADCAST_INSTALL_REFERRER_RECEIVED, true);
        this.f24935c = str;
        C8123s.m30564c().m30572i(str, IReferrerManager$Source.BROADCAST);
        C8118n.m30554e("Traffic.Traffic", "Broadcast first receives referrer, notify referrer receiver listener that has received the referrer, mReferrerReceiverListener: " + this.f24933a + ", source: " + source, new Object[0]);
        InterfaceC8103a interfaceC8103a = this.f24933a;
        if (interfaceC8103a == null) {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_REFERRER_LISTENER_IS_NULL, AbstractC8130v.m30587b());
        } else {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_NOTIFY_REFERRER_LISTENER_REFERRER_RECEIVED, AbstractC8130v.m30587b());
            interfaceC8103a.mo30423a(context, str);
        }
    }

    /* renamed from: d */
    public boolean m30427d() {
        C8118n.m30554e("Traffic.Traffic", "isBroadcastReferrerReceived mReferrerReceived: " + this.f24934b, new Object[0]);
        return this.f24934b;
    }

    /* renamed from: e */
    public void m30428e(Context context, String str) {
        C8118n.m30554e("Traffic.Traffic", "onBroadcastReferrerReceived referrer: " + str, new Object[0]);
        HashMap map = new HashMap();
        map.put("utdid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
        map.put("adid", TrackUtil.advertId);
        map.put(Constants.REFERRER, str);
        map.put("channel", AbstractC21584a.m69232a());
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_REFERRER_RECEIVED, map);
        if (!ReferrerSdk.m30430e().m30441l()) {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_PLAY_NOT_SUPPORT_AIDL_CALL, AbstractC8130v.m30587b());
            m30426c(Source.PLAY_NOT_SUPPORT_AIDL, context, str);
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_PLAY_SUPPORT_AIDL_CALL, AbstractC8130v.m30587b());
        if (ReferrerSdk.m30430e().m30439j()) {
            C8118n.m30554e("Traffic.Traffic", "The Google play store supports getting refererers through the aidl interface call, and get install referrer success via aidl call,so it does not receive broadcast referrers.", new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_AIDL_CALL_SUCCESS, AbstractC8130v.m30587b());
        } else {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_BROADCAST_AIDL_CALL_MAY_BE_FAILED, AbstractC8130v.m30587b());
            m30426c(Source.PLAY_SUPPORT_AIDL_BUT_GET_REFERRER_FAILED, context, str);
        }
    }

    /* renamed from: f */
    public void m30429f(InterfaceC8103a interfaceC8103a) {
        this.f24933a = interfaceC8103a;
    }
}
