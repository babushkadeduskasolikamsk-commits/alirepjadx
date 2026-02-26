package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.HashMap;
import p163dq.C14074a;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21584a;

/* renamed from: com.aliexpress.module.traffic.g */
/* loaded from: classes.dex */
public final class RunnableC8111g implements InterfaceC8112h, Runnable {

    /* renamed from: e */
    public static volatile RunnableC8111g f24976e;

    /* renamed from: f */
    public static Handler f24977f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public Context f24978a;

    /* renamed from: b */
    public boolean f24979b = false;

    /* renamed from: c */
    public String f24980c = "";

    /* renamed from: d */
    public boolean f24981d = false;

    /* renamed from: com.aliexpress.module.traffic.g$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (RunnableC8111g.this) {
                RunnableC8111g.this.m30483g();
            }
        }
    }

    public RunnableC8111g(Context context) {
        this.f24978a = context.getApplicationContext();
        m30484h();
    }

    /* renamed from: f */
    public static RunnableC8111g m30480f(Context context) {
        if (f24976e == null) {
            synchronized (RunnableC8111g.class) {
                try {
                    if (f24976e == null) {
                        if (context == null && (context = AbstractC8160a.m30717b()) == null) {
                            throw new Error("context can not be null");
                        }
                        f24976e = new RunnableC8111g(context);
                    }
                } finally {
                }
            }
        }
        return f24976e;
    }

    @Override // com.aliexpress.module.traffic.InterfaceC8112h
    /* renamed from: a */
    public final String mo30474a() {
        String str;
        AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "getAdid thread: " + Thread.currentThread().getName(), new Object[0]);
        if (this.f24979b) {
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "getAdid no lock mAdvertId: " + this.f24980c, new Object[0]);
            return this.f24980c;
        }
        synchronized (this) {
            m30481d();
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "getAdid locked mAdvertId: " + this.f24980c, new Object[0]);
            str = this.f24980c;
        }
        return str;
    }

    @Override // com.aliexpress.module.traffic.InterfaceC8112h
    /* renamed from: b */
    public final boolean mo30475b() {
        boolean z11;
        if (this.f24979b) {
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "isLimitAdTrackingEnabled no lock mIsLimitAdTrackingEnabled: " + this.f24981d, new Object[0]);
            return this.f24981d;
        }
        synchronized (this) {
            m30481d();
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "isLimitAdTrackingEnabled locked mIsLimitAdTrackingEnabled: " + this.f24981d, new Object[0]);
            z11 = this.f24981d;
        }
        return z11;
    }

    /* renamed from: d */
    public final void m30481d() throws InterruptedException {
        while (!this.f24979b) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: e */
    public final AdvertisingIdClient.Info m30482e(Context context) {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("Traffic.GoogleAdInfoImpl", "getAdidInfo error", th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: g */
    public final void m30483g() {
        String id2;
        if (this.f24979b) {
            return;
        }
        AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "loadFromGoogleLocked", new Object[0]);
        AdvertisingIdClient.Info infoM30482e = m30482e(this.f24978a);
        if (infoM30482e != null) {
            id2 = infoM30482e.getId();
            this.f24981d = infoM30482e.isLimitAdTrackingEnabled();
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "read advertId from google, advertId: " + id2 + ", mIsLimitAdTrackingEnabled: " + this.f24981d, new Object[0]);
            if (!TextUtils.isEmpty(id2)) {
                m30485i(id2);
                AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "write advertId to db, advertId: " + id2, new Object[0]);
                C14074a.m49734c().put("advertId", id2);
            }
        } else {
            id2 = C14074a.m49734c().get("advertId");
            AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "downgrade read advertId from db, advertId: " + id2, new Object[0]);
        }
        AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "loadFromGoogleLocked final advertId: " + id2 + ", mIsLimitAdTrackingEnabled: " + this.f24981d, new Object[0]);
        this.f24979b = true;
        if (TextUtils.isEmpty(id2)) {
            this.f24980c = "";
        } else {
            this.f24980c = id2;
        }
        f24977f.post(this);
        notifyAll();
    }

    /* renamed from: h */
    public final void m30484h() {
        AbstractC8190i.m30867e("Traffic.GoogleAdInfoImpl", "startLoadGoogleAdid callThread: " + Thread.currentThread().getName(), new Object[0]);
        synchronized (this) {
            this.f24979b = false;
        }
        new a("thread_adid_load").start();
    }

    /* renamed from: i */
    public final void m30485i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String str2 = C14074a.m49734c().get("advertId");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (str.equals(str2)) {
                HashMap map = new HashMap();
                map.put("utdid", AbstractC20679a.m66169c(this.f24978a));
                map.put("adid", str);
                map.put("channel", AbstractC21584a.m69232a());
                TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ADID_NOT_CHANGED, map);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("utdid", AbstractC20679a.m66169c(this.f24978a));
            map2.put("adid", str);
            map2.put("oldAdid", str2);
            map2.put("channel", AbstractC21584a.m69232a());
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_ADID_CHANGED, map2);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Traffic.GoogleAdInfoImpl", e11, new Object[0]);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        HashMap map = new HashMap();
        map.put("utdid", AbstractC20679a.m66169c(this.f24978a));
        map.put("adid", this.f24980c);
        map.put("channel", AbstractC21584a.m69232a());
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_GET_ADID, map);
        if (TextUtils.isEmpty(this.f24980c)) {
            HashMap map2 = new HashMap();
            map2.put("utdid", AbstractC20679a.m66169c(this.f24978a));
            map2.put("adid", this.f24980c);
            map2.put("channel", AbstractC21584a.m69232a());
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_GET_ADID_FAILED, map2);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("utdid", AbstractC20679a.m66169c(this.f24978a));
        map3.put("adid", this.f24980c);
        map3.put("channel", AbstractC21584a.m69232a());
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_GET_ADID_SUCCESS, map3);
    }
}
