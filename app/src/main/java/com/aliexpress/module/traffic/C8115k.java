package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.RemoteException;
import com.adjust.sdk.Constants;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import dk.C14059a;
import java.util.Map;

/* renamed from: com.aliexpress.module.traffic.k */
/* loaded from: classes.dex */
public class C8115k {

    /* renamed from: f */
    public static boolean f24983f = false;

    /* renamed from: a */
    public final Context f24984a;

    /* renamed from: b */
    public InstallReferrerClient f24985b;

    /* renamed from: c */
    public ReferrerDetails f24986c;

    /* renamed from: d */
    public boolean f24987d;

    /* renamed from: e */
    public volatile boolean f24988e;

    /* renamed from: com.aliexpress.module.traffic.k$a */
    /* loaded from: classes4.dex */
    public class a implements InstallReferrerStateListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8113i f24989a;

        public a(InterfaceC8113i interfaceC8113i) {
            this.f24989a = interfaceC8113i;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            C8118n.m30554e("Traffic.Traffic", "onInstallReferrerServiceDisconnected", new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_REFERRER_SERVICE_DISCONNECTED, AbstractC8130v.m30587b());
            InterfaceC8113i interfaceC8113i = this.f24989a;
            if (interfaceC8113i != null) {
                interfaceC8113i.mo30421a();
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i11) {
            C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished responseCode: " + i11, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FINISHED, AbstractC8130v.m30587b());
            if (i11 != 0) {
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED, AbstractC8130v.m30587b());
            }
            if (i11 == -1) {
                C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished Service disconnected", new Object[0]);
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_SERVICE_DISCONNECTED, AbstractC8130v.m30587b());
                InterfaceC8113i interfaceC8113i = this.f24989a;
                if (interfaceC8113i != null) {
                    interfaceC8113i.mo30421a();
                    return;
                }
                return;
            }
            if (i11 != 0) {
                if (i11 == 1) {
                    C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished Can't establish a connection with Google Play Store", new Object[0]);
                    C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_SERVICE_UNAVAILABLE, AbstractC8130v.m30587b());
                    InterfaceC8113i interfaceC8113i2 = this.f24989a;
                    if (interfaceC8113i2 != null) {
                        interfaceC8113i2.mo30421a();
                        return;
                    }
                    return;
                }
                if (i11 == 2) {
                    C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished Google Play Store not support this API", new Object[0]);
                    C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_PLAY_NOT_SUPPORT, AbstractC8130v.m30587b());
                    InterfaceC8113i interfaceC8113i3 = this.f24989a;
                    if (interfaceC8113i3 != null) {
                        interfaceC8113i3.mo30421a();
                        return;
                    }
                    return;
                }
                if (i11 != 3) {
                    C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished Other Error, should never run here", new Object[0]);
                    C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_OTHER_ERROR, AbstractC8130v.m30587b());
                    InterfaceC8113i interfaceC8113i4 = this.f24989a;
                    if (interfaceC8113i4 != null) {
                        interfaceC8113i4.mo30421a();
                        return;
                    }
                    return;
                }
                C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished General errors caused by incorrect usage", new Object[0]);
                C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_DEVELOPER_ERROR, AbstractC8130v.m30587b());
                InterfaceC8113i interfaceC8113i5 = this.f24989a;
                if (interfaceC8113i5 != null) {
                    interfaceC8113i5.mo30421a();
                    return;
                }
                return;
            }
            try {
                C8115k c8115k = C8115k.this;
                c8115k.f24986c = c8115k.f24985b.getInstallReferrer();
            } catch (RemoteException e11) {
                e11.printStackTrace();
            }
            C8115k.this.f24988e = true;
            C14059a.m49704b().m49712i(TrafficConstants.TRAFFIC_AIDL_INSTALL_REFERRER_RECEIVED, true);
            ReferrerDetails referrerDetails = C8115k.this.f24986c;
            C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished success mReferrerDetails: " + referrerDetails, new Object[0]);
            if (referrerDetails != null) {
                C8118n.m30554e("Traffic.Traffic", "onInstallReferrerSetupFinished \ninstallReferrer: " + referrerDetails.getInstallReferrer() + "\nreferrer_click_timestamp_seconds: " + referrerDetails.getReferrerClickTimestampSeconds() + "\ninstall_begin_timestamp_seconds: " + referrerDetails.getInstallBeginTimestampSeconds(), new Object[0]);
            }
            Map mapM30587b = AbstractC8130v.m30587b();
            if (referrerDetails != null) {
                mapM30587b.put(Constants.REFERRER, referrerDetails.getInstallReferrer());
                mapM30587b.put("referrer_click_timestamp_seconds", String.valueOf(referrerDetails.getReferrerClickTimestampSeconds()));
                mapM30587b.put("install_begin_timestamp_seconds", String.valueOf(referrerDetails.getInstallBeginTimestampSeconds()));
            }
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_SUCCESS, mapM30587b);
            InterfaceC8113i interfaceC8113i6 = this.f24989a;
            if (interfaceC8113i6 != null) {
                interfaceC8113i6.mo30422b(referrerDetails);
            }
        }
    }

    public C8115k(Context context) {
        this.f24988e = false;
        Context applicationContext = context.getApplicationContext();
        this.f24984a = applicationContext;
        this.f24988e = C14059a.m49704b().m49706a(TrafficConstants.TRAFFIC_AIDL_INSTALL_REFERRER_RECEIVED, false);
        this.f24985b = InstallReferrerClient.newBuilder(applicationContext).build();
        C8118n.m30554e("Traffic.Traffic", "build referrer client mReferrerClient: " + this.f24985b, new Object[0]);
    }

    /* renamed from: e */
    public long m30527e() {
        C8118n.m30554e("Traffic.Traffic", "getInstallBeginTimestampSeconds", new Object[0]);
        ReferrerDetails referrerDetails = this.f24986c;
        long installBeginTimestampSeconds = referrerDetails != null ? referrerDetails.getInstallBeginTimestampSeconds() : 0L;
        C8118n.m30554e("Traffic.Traffic", "getInstallBeginTimestampSeconds install_begin_timestamp_seconds: " + installBeginTimestampSeconds, new Object[0]);
        return installBeginTimestampSeconds;
    }

    /* renamed from: f */
    public String m30528f() {
        C8118n.m30554e("Traffic.Traffic", "getRawInstallReferrerByAidlMethod", new Object[0]);
        ReferrerDetails referrerDetails = this.f24986c;
        String installReferrer = referrerDetails != null ? referrerDetails.getInstallReferrer() : "";
        C8118n.m30554e("Traffic.Traffic", "getRawInstallReferrerByAidlMethod referrer: " + installReferrer, new Object[0]);
        return installReferrer;
    }

    /* renamed from: g */
    public void m30529g(InterfaceC8113i interfaceC8113i) {
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER, AbstractC8130v.m30587b());
        C8118n.m30554e("Traffic.Traffic", "getRawInstallReferrerByAidlMethodAsync listener: " + interfaceC8113i, new Object[0]);
        try {
            this.f24985b.startConnection(new a(interfaceC8113i));
        } catch (Exception e11) {
            C8118n.m30551a("Traffic.Traffic", "getRawInstallReferrerByAidlMethodAsync exception:" + e11, new Object[0]);
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED, AbstractC8130v.m30587b());
            C8125t.m30578c(TrafficTrackEventId.TRAFFIC_REFERRER_CLIENT_GET_REFERRER_FAILED_API_EXCEPTION, AbstractC8130v.m30587b());
            if (interfaceC8113i != null) {
                interfaceC8113i.mo30421a();
            }
        }
    }

    /* renamed from: h */
    public long m30530h() {
        C8118n.m30554e("Traffic.Traffic", "getReferrerClickTimestampSeconds", new Object[0]);
        ReferrerDetails referrerDetails = this.f24986c;
        long referrerClickTimestampSeconds = referrerDetails != null ? referrerDetails.getReferrerClickTimestampSeconds() : 0L;
        C8118n.m30554e("Traffic.Traffic", "getReferrerClickTimestampSeconds referrer_click_timestamp_seconds: " + referrerClickTimestampSeconds, new Object[0]);
        return referrerClickTimestampSeconds;
    }

    /* renamed from: i */
    public boolean m30531i() {
        return this.f24988e;
    }

    /* renamed from: j */
    public boolean m30532j() {
        if (!f24983f) {
            synchronized (C8115k.class) {
                if (!f24983f) {
                    try {
                        this.f24987d = this.f24984a.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
                    } catch (Exception unused) {
                    }
                    f24983f = true;
                }
            }
        }
        C8118n.m30554e("Traffic.Traffic", "isPlayStoreCompatible flag: " + this.f24987d, new Object[0]);
        return this.f24987d;
    }
}
