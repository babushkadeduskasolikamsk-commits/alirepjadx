package com.p125uc.webview.export.internal.setup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.ILocationManager;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.C13143d;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.p127uc.CoreFactory;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13152ae.a;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.utility.Utils;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.uc.webview.export.internal.setup.j */
/* loaded from: classes5.dex */
public final class C13211j {

    /* renamed from: a */
    private static AtomicBoolean f39323a = new AtomicBoolean(false);

    /* renamed from: com.uc.webview.export.internal.setup.j$a */
    public static class a implements ILocationManager {

        /* renamed from: a */
        private LocationManager f39324a;

        public a(Context context) {
            this.f39324a = (LocationManager) context.getSystemService("location");
        }

        @Override // com.p125uc.webview.export.extension.ILocationManager
        public final void removeUpdates(LocationListener locationListener) {
            LocationManager locationManager = this.f39324a;
            if (locationManager != null) {
                locationManager.removeUpdates(locationListener);
            }
        }

        @Override // com.p125uc.webview.export.extension.ILocationManager
        @SuppressLint({"MissingPermission"})
        public final void requestLocationUpdates(String str, long j11, float f11, LocationListener locationListener) {
            LocationManager locationManager = this.f39324a;
            if (locationManager != null) {
                try {
                    locationManager.requestLocationUpdates(str, j11, f11, locationListener);
                } catch (Throwable unused) {
                    Criteria criteria = new Criteria();
                    if ("gps".equals(str)) {
                        criteria.setAccuracy(1);
                    }
                    this.f39324a.requestLocationUpdates(0L, 0.0f, criteria, locationListener, Looper.getMainLooper());
                }
            }
        }

        @Override // com.p125uc.webview.export.extension.ILocationManager
        public final void requestLocationUpdatesWithUrl(String str, long j11, float f11, LocationListener locationListener, String str2) {
            requestLocationUpdates(str, j11, f11, locationListener);
        }
    }

    /* renamed from: a */
    public static void m47109a() {
        SDKFactory.f38979c = C13153af.m47026e();
        long jM47174d = C13233b.m47174d();
        C13232a.m47164a();
        C13233b.m47170a(SecExceptionCode.SEC_ERROR_STA_DECRYPT_MISMATCH_KEY_DATA, C13233b.m47174d() - jM47174d);
        C13152ae c13152aeM47002a = C13152ae.m47002a();
        int i11 = C13152ae.d.f39131a;
        C13152ae.b bVar = C13152ae.b.SETUP_CORE_FACTORY;
        C13152ae c13152aeM47002a2 = C13152ae.m47002a();
        c13152aeM47002a2.getClass();
        c13152aeM47002a.m47005a(i11, bVar, c13152aeM47002a2.new a(new CallableC13212k(), null), null);
    }

    /* renamed from: b */
    public static void m47111b() {
        long jM47174d = C13233b.m47174d();
        SDKFactory.m46944f(CoreFactory.getCoreType().intValue());
        C13233b.m47170a(SecExceptionCode.SEC_ERROR_STA_NO_MEMORY, C13233b.m47174d() - jM47174d);
    }

    /* renamed from: c */
    public static void m47112c() {
        UCMobileWebKit uCMobileWebKit;
        if (!C13153af.f39140b || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return;
        }
        uCMobileWebKit.setLocationManagerUC(new a(C13153af.f39139a));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m47113d() throws java.io.IOException {
        /*
            java.lang.String r0 = "initVideoSetting begin"
            java.lang.String r1 = "InitUtil"
            com.p125uc.webview.export.internal.utility.Log.m47245i(r1, r0)
            android.content.Context r0 = com.p125uc.webview.export.internal.setup.C13153af.f39139a
            boolean r2 = com.p125uc.webview.export.internal.setup.C13153af.f39140b
            if (r2 == 0) goto L5b
            r2 = 235(0xeb, float:3.3E-43)
            com.p125uc.webview.export.internal.p127uc.startup.C13233b.m47169a(r2)
            boolean r2 = com.p125uc.webview.export.internal.setup.C13153af.f39143e
            int r3 = m47114e()
            r4 = -1
            r5 = 0
            if (r3 == r4) goto L24
            int r3 = m47114e()
            r4 = 1
            if (r3 != r4) goto L24
            goto L25
        L24:
            r4 = 0
        L25:
            if (r2 != 0) goto L2f
            if (r4 == 0) goto L2f
            java.lang.String r2 = "UC Core not support Hardware accelerated."
            com.p125uc.webview.export.internal.utility.Log.m47245i(r1, r2)
            goto L30
        L2f:
            r5 = r4
        L30:
            com.uc.webview.export.internal.interfaces.IGlobalSettings r2 = com.p125uc.webview.export.internal.p127uc.CoreFactory.m47148b()
            java.lang.String r3 = "video_hardward_accelerate"
            r2.setBoolValue(r3, r5)
            if (r5 == 0) goto L45
            r2 = 1048576(0x100000, double:5.180654E-318)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            com.p125uc.webview.export.internal.SDKFactory.m46924a(r2)
        L45:
            com.p125uc.webview.export.internal.SDKFactory.m46950j()
            j$.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r2 = com.p125uc.webview.export.internal.setup.C13153af.f39142d
            com.p125uc.webview.export.internal.update.C13240a.m47220a(r2)
            com.p125uc.webview.export.internal.update.C13240a.m47218a(r0)
            com.p125uc.webview.export.internal.SDKFactory.m46955o()
            com.p125uc.webview.export.internal.SDKFactory.m46951k()
            r0 = 236(0xec, float:3.31E-43)
            com.p125uc.webview.export.internal.p127uc.startup.C13233b.m47169a(r0)
        L5b:
            java.lang.String r0 = "initVideoSetting end"
            com.p125uc.webview.export.internal.utility.Log.m47245i(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.setup.C13211j.m47113d():void");
    }

    /* renamed from: e */
    private static int m47114e() {
        Integer num = (Integer) C13257i.m47307a().m47308a(UCCore.OPTION_VIDEO_HARDWARE_ACCELERATED);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public static boolean m47110a(Boolean bool) {
        if (bool == null) {
            return Utils.checkSupportSamplerExternalOES();
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    public static UCMobileWebKit m47108a(Context context) {
        synchronized (f39323a) {
            try {
                if (f39323a.get()) {
                    return SDKFactory.f38980d;
                }
                C13233b.m47169a(231);
                UCMobileWebKit uCMobileWebKitInitUCMobileWebKit = CoreFactory.initUCMobileWebKit(context, C13153af.f39143e, false);
                SDKFactory.f38980d = uCMobileWebKitInitUCMobileWebKit;
                C13143d.m46976a(uCMobileWebKitInitUCMobileWebKit);
                C13233b.m47169a(232);
                f39323a.set(true);
                return SDKFactory.f38980d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
