package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.legacy.channel.C5634f;
import com.aliexpress.aer.legacy.channel.InterfaceC5630b;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.module.traffic.ReferrerBroadcast;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.android.installreferrer.api.ReferrerDetails;
import com.taobao.statistic.TBS;
import dk.C14059a;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p607sp.AbstractC21584a;

/* loaded from: classes.dex */
public class ActiveManager {

    /* renamed from: c */
    public static volatile ActiveManager f24921c = null;

    /* renamed from: d */
    public static volatile boolean f24922d = false;

    /* renamed from: e */
    public static Handler f24923e = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public boolean f24924a;

    /* renamed from: b */
    public InterfaceRunnableC8102e f24925b;

    public enum BroadcastEntrySource {
        AIDL_NOT_SUPPORT_SOURCE,
        AIDL_GET_REFERRER_FAILED_SOURCE
    }

    public enum ReferrerReceivedSource {
        AIDL_SUCCESS_SOURCE,
        BROADCAST_SOURCE,
        BROADCAST_TIMEOUT_SOURCE,
        BROADCAST_REFERRER_RECEIVED_LISTENER_SOURCE
    }

    /* renamed from: com.aliexpress.module.traffic.ActiveManager$a */
    public class C8098a implements InterfaceRunnableC8102e {
        public C8098a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActiveManager.this.m30419o();
        }
    }

    /* renamed from: com.aliexpress.module.traffic.ActiveManager$b */
    /* loaded from: classes4.dex */
    public class C8099b implements InterfaceC8113i {
        public C8099b() {
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8113i
        /* renamed from: a */
        public void mo30421a() {
            C8118n.m30554e("Traffic.Traffic", "onGetInstallReferrerFailed", new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_AIDL_GET_REFERRER_FAILED, AbstractC8130v.m30587b());
            ActiveManager.this.m30414h(BroadcastEntrySource.AIDL_GET_REFERRER_FAILED_SOURCE);
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8113i
        /* renamed from: b */
        public void mo30422b(ReferrerDetails referrerDetails) throws UnsupportedEncodingException {
            String strDecode;
            C8118n.m30554e("Traffic.Traffic", "onGetInstallReferrerSuccess referrerDetails: " + referrerDetails, new Object[0]);
            String strM30436g = ReferrerSdk.m30430e().m30436g();
            if (strM30436g != null) {
                try {
                    strDecode = URLDecoder.decode(strM30436g, Constants.ENCODING);
                } catch (Exception e11) {
                    C8118n.m30552b("Traffic.Traffic", e11, new Object[0]);
                }
            } else {
                strDecode = "";
            }
            C8118n.m30554e("Traffic.Traffic", "The install referrer obtained through the aidl interface is : " + strDecode, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_AIDL_GET_REFERRER_SUCCESS, AbstractC8130v.m30587b());
            C8123s.m30564c().m30572i(strDecode, IReferrerManager$Source.AIDL);
            C8118n.m30554e("Traffic.Traffic", "Cache install referrer to disk", new Object[0]);
            ActiveManager.this.m30415k(ReferrerReceivedSource.AIDL_SUCCESS_SOURCE, strDecode);
            C8118n.m30554e("Traffic.Traffic", "Send activation request via aidl success source", new Object[0]);
            ActiveManager.m30412q(ActiveSource.AIDL_GET_REFERRER_SUCCESS, ReferrerSrc.AIDL);
        }
    }

    /* renamed from: com.aliexpress.module.traffic.ActiveManager$c */
    public class C8100c implements ReferrerBroadcast.InterfaceC8103a {

        /* renamed from: a */
        public final /* synthetic */ BroadcastEntrySource f24928a;

        public C8100c(BroadcastEntrySource broadcastEntrySource) {
            this.f24928a = broadcastEntrySource;
        }

        @Override // com.aliexpress.module.traffic.ReferrerBroadcast.InterfaceC8103a
        /* renamed from: a */
        public void mo30423a(Context context, String str) {
            C8118n.m30554e("Traffic.Traffic", "Remove the broadcast referrer receiver listener timeout timer " + ActiveManager.this + ", source: " + this.f24928a, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DOWNGRADE_BROADCAST_REFERRER_LISTENER_RECEIEVED_REFERRER, AbstractC8130v.m30587b());
            ActiveManager.f24923e.removeCallbacks(ActiveManager.this.f24925b);
            ActiveManager.this.m30415k(ReferrerReceivedSource.BROADCAST_REFERRER_RECEIVED_LISTENER_SOURCE, str);
            C8118n.m30554e("Traffic.Traffic", "Send activation request via broadcast referrer receiver listener source, source: " + this.f24928a, new Object[0]);
            ActiveManager.m30412q(ActiveSource.DOWNGRADE_BROADCAST_REFERRER_LISTENER_RECEIVED_REFERRER, ReferrerSrc.BROADCAST);
        }
    }

    /* renamed from: com.aliexpress.module.traffic.ActiveManager$d */
    public class RunnableC8101d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ActiveSource f24930a;

        /* renamed from: b */
        public final /* synthetic */ ReferrerSrc f24931b;

        public RunnableC8101d(ActiveSource activeSource, ReferrerSrc referrerSrc) {
            this.f24930a = activeSource;
            this.f24931b = referrerSrc;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActiveManager.m30413r(this.f24930a, this.f24931b);
        }
    }

    /* renamed from: com.aliexpress.module.traffic.ActiveManager$e */
    public interface InterfaceRunnableC8102e extends Runnable {
    }

    public ActiveManager() {
        this.f24924a = false;
        this.f24924a = C14059a.m49704b().m49706a("actived", false);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("read active status from disk, status: ");
        sb2.append(this.f24924a ? "activated" : "inactivated");
        C8118n.m30554e("Traffic.Traffic", sb2.toString(), new Object[0]);
        this.f24925b = new C8098a();
    }

    /* renamed from: i */
    public static ActiveManager m30410i() {
        if (f24921c == null) {
            synchronized (ActiveManager.class) {
                try {
                    if (f24921c == null) {
                        f24921c = new ActiveManager();
                    }
                } finally {
                }
            }
        }
        return f24921c;
    }

    /* renamed from: j */
    public static Map m30411j() {
        Map mapM30587b = AbstractC8130v.m30587b();
        String strM30535b = C8116l.m30533d().m30535b();
        mapM30587b.put("aidl_referrer", C8116l.m30533d().m30534a());
        mapM30587b.put("broadcast_referrer", strM30535b);
        return mapM30587b;
    }

    /* renamed from: q */
    public static void m30412q(ActiveSource activeSource, ReferrerSrc referrerSrc) {
        C8118n.m30554e("Traffic.Traffic", "track active event, installReferrerSource: " + ReferrerSdk.m30430e().m30435d() + " referrerSrc: " + referrerSrc, new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "track active event, final referrer: " + ReferrerSdk.m30430e().m30433b() + " actived: " + m30410i().m30418n() + " broadcastReferrerReceived: " + ReferrerSdk.m30430e().m30440k(), new Object[0]);
        f24923e.postDelayed(new RunnableC8101d(activeSource, referrerSrc), DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
    }

    /* renamed from: r */
    public static void m30413r(ActiveSource activeSource, ReferrerSrc referrerSrc) {
        AbstractC8109e.m30466d(activeSource, "active", referrerSrc);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_RESULT, m30411j());
        String strM30536c = C8116l.m30533d().m30536c();
        String strM30535b = C8116l.m30533d().m30535b();
        String strM30534a = C8116l.m30533d().m30534a();
        if (TextUtils.isEmpty(strM30536c)) {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_EMPTY_REFERRER, m30411j());
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER, m30411j());
        if (strM30534a.equals(strM30535b)) {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_SAME_REFERRER, m30411j());
            if (strM30536c.equals(strM30534a)) {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_FROM_AIDL, m30411j());
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_SAME_REFERRER_FROM_AIDL, m30411j());
            } else {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_SAME_REFERRER_FROM_UNKNOWN, m30411j());
            }
        } else {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_NOT_SAME_REFERRER, m30411j());
            if (strM30536c.equals(strM30534a)) {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_FROM_AIDL, m30411j());
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_NOT_SAME_REFERRER_FROM_AIDL, m30411j());
            } else if (strM30536c.equals(strM30535b)) {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_FROM_BROADCAST, m30411j());
            } else {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_VALID_REFERRER_NOT_SAME_REFERRER_FROM_UNKNOWN, m30411j());
            }
        }
        if (TextUtils.isEmpty(strM30534a) || TextUtils.isEmpty(strM30535b) || strM30534a.equals(strM30535b)) {
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_INSTALL_REFERRER_HIJACK, m30411j());
    }

    /* renamed from: h */
    public final void m30414h(BroadcastEntrySource broadcastEntrySource) {
        if (broadcastEntrySource == BroadcastEntrySource.AIDL_NOT_SUPPORT_SOURCE) {
            C8118n.m30554e("Traffic.Traffic", "The Google Play store does not support getting the install referrer via the aidl interface.downgrade use broadcaster's referrer", new Object[0]);
        } else if (broadcastEntrySource == BroadcastEntrySource.AIDL_GET_REFERRER_FAILED_SOURCE) {
            C8118n.m30554e("Traffic.Traffic", "The Google Play store support getting the install referrer via the aidl interface,but get install referrer faild via aidl call, downgrade use broadcaster's referrer", new Object[0]);
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DOWNGRADE_BROADCAST, AbstractC8130v.m30587b());
        if (!ReferrerSdk.m30430e().m30440k()) {
            C8118n.m30554e("Traffic.Traffic", "The broadcast has not yet received the install referrer, source: " + broadcastEntrySource, new Object[0]);
            C8118n.m30554e("Traffic.Traffic", "Set the broadcast referrer receiver listener timeout timer, source: " + broadcastEntrySource, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DOWNGRADE_BROADCAST_DID_NOT_RECEIVED_REFERRER, AbstractC8130v.m30587b());
            f24923e.postDelayed(this.f24925b, 5000L);
            C8118n.m30554e("Traffic.Traffic", "Register the broadcast referrer receiver listener, source: " + broadcastEntrySource, new Object[0]);
            ReferrerSdk.m30430e().m30443n(new C8100c(broadcastEntrySource));
            return;
        }
        C8118n.m30554e("Traffic.Traffic", "The broadcast has received the install referrer source: " + broadcastEntrySource, new Object[0]);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DOWNGRADE_BROADCAST_ALREADY_RECEIVED_REFERRER, AbstractC8130v.m30587b());
        String strM30434c = ReferrerSdk.m30430e().m30434c();
        C8118n.m30554e("Traffic.Traffic", "The install referrer obtained through the broadcast is : " + strM30434c + ", source: " + broadcastEntrySource, new Object[0]);
        m30415k(ReferrerReceivedSource.BROADCAST_SOURCE, strM30434c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Send activation request via broadcast source, source: ");
        sb2.append(broadcastEntrySource);
        C8118n.m30554e("Traffic.Traffic", sb2.toString(), new Object[0]);
        m30412q(ActiveSource.DOWNGRADE_BROADCAST_ALREADY_RECEIVED_REFERRER, ReferrerSrc.BROADCAST);
    }

    /* renamed from: k */
    public final void m30415k(ReferrerReceivedSource referrerReceivedSource, String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        HashMap mapM29441c = AbstractC7863e.m29441c(str);
        String str2 = (String) mapM29441c.get("channel");
        String str3 = (String) mapM29441c.get("utm_source");
        if (TextUtils.isEmpty(str2)) {
            str2 = str3;
        } else {
            C8118n.m30554e("Traffic.Traffic", "saved CHANNEL_KEY:" + str2, new Object[0]);
        }
        C8118n.m30554e("Traffic.Traffic", "Notify ChannelSdk to update channel via " + referrerReceivedSource + ", channelKey: " + str2, new Object[0]);
        InterfaceC5630b interfaceC5630bM22660c = C5634f.m22659d(C8117m.m30545h().m30547g()).m22660c();
        if (interfaceC5630bM22660c != null) {
            interfaceC5630bM22660c.mo22639a(str2);
        }
        TBS.setChannel(AbstractC21584a.m69232a());
    }

    /* renamed from: l */
    public void m30416l() {
        if (f24922d) {
            return;
        }
        synchronized (this) {
            try {
                if (!f24922d) {
                    m30417m();
                    f24922d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public final void m30417m() {
        if (this.f24924a) {
            C8118n.m30554e("Traffic.Traffic", "The device has been activated", new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DEVICE_ACTIVATED, AbstractC8130v.m30587b());
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DEVICE_INACTIVATED, AbstractC8130v.m30587b());
        C8118n.m30554e("Traffic.Traffic", "The device has not been activated yet", new Object[0]);
        if (!ReferrerSdk.m30430e().m30441l()) {
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_PLAY_NOT_SUPPORT_AIDL_CALL, AbstractC8130v.m30587b());
            m30414h(BroadcastEntrySource.AIDL_NOT_SUPPORT_SOURCE);
            return;
        }
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_PLAY_SUPPORT_AIDL_CALL, AbstractC8130v.m30587b());
        C8118n.m30554e("Traffic.Traffic", "The Google Play store supports getting the install referrer via the aidl interface.", new Object[0]);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_AIDL_GET_REFERRER, AbstractC8130v.m30587b());
        if (ReferrerSdk.m30430e().m30439j()) {
            C8118n.m30554e("Traffic.Traffic", "Aidl already obtained referrer", new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_AIDL_ALREADY_RECEIVED_REFERRER, AbstractC8130v.m30587b());
            C8118n.m30554e("Traffic.Traffic", "Send activation request via aidl success source", new Object[0]);
            m30412q(ActiveSource.AIDL_GET_REFERRER_SUCCESS, ReferrerSrc.AIDL);
            return;
        }
        C8118n.m30554e("Traffic.Traffic", "Aidl has not obtained referrer", new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "Async get InstallReferrer via the aidl interface.", new Object[0]);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_AIDL_DID_NOT_RECEIVED_REFERRER, AbstractC8130v.m30587b());
        ReferrerSdk.m30430e().m30437h(new C8099b());
    }

    /* renamed from: n */
    public boolean m30418n() {
        C8118n.m30554e("Traffic.Traffic", "get actived status from memory, actived: " + this.f24924a, new Object[0]);
        return this.f24924a;
    }

    /* renamed from: o */
    public final void m30419o() {
        C8118n.m30554e("Traffic.Traffic", "Unregister the broadcast referrer receiver listener", new Object[0]);
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_DOWNGRADE_BROADCAST_REFERRER_LISTENER_TIMEOUT, AbstractC8130v.m30587b());
        ReferrerSdk.m30430e().m30443n(null);
        C8123s.m30564c().m30572i("", IReferrerManager$Source.AIDL_NOT_SUPPORT_AND_BROADCAST_TIMEOUT);
        m30415k(ReferrerReceivedSource.BROADCAST_TIMEOUT_SOURCE, "");
        C8118n.m30554e("Traffic.Traffic", "Send activation request via broadcast referrer receiver listener timeout source", new Object[0]);
        m30412q(ActiveSource.DOWNGRADE_BROADCAST_REFERRER_LISTENER_TIMEOUT, ReferrerSrc.UNKNOWN);
    }

    /* renamed from: p */
    public void m30420p(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("track active event ");
        sb2.append(z11 ? "success" : "failed");
        C8118n.m30554e("Traffic.Traffic", sb2.toString(), new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "Cache actived status to memory, actived: " + z11, new Object[0]);
        C8118n.m30554e("Traffic.Traffic", "Cache actived status to disk, actived: " + z11, new Object[0]);
        if (z11 != this.f24924a) {
            synchronized (this) {
                try {
                    if (z11 != this.f24924a) {
                        this.f24924a = z11;
                        C14059a.m49704b().m49712i("actived", z11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
