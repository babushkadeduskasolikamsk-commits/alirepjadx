package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;

/* renamed from: com.my.tracker.obfuscated.u */
/* loaded from: classes5.dex */
public final class C12723u {

    /* renamed from: b */
    String f38362b;

    /* renamed from: a */
    boolean f38361a = false;

    /* renamed from: c */
    boolean f38363c = true;

    /* renamed from: a */
    public void m46427a(Context context) {
        if (this.f38361a) {
            return;
        }
        this.f38361a = true;
        m46429b(context);
    }

    /* renamed from: b */
    public void m46429b(Context context) {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            this.f38362b = advertisingIdInfo.getId();
            C12728v0.m46439a("HuaweiAIdDataProvider: oaid: " + this.f38362b);
            this.f38363c = advertisingIdInfo.isLimitAdTrackingEnabled() ^ true;
            C12728v0.m46439a("HuaweiAIdDataProvider: oaid tracking enabled: " + this.f38363c);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m46430c(Context context) {
    }

    /* renamed from: a */
    public void m46428a(C12696n0 c12696n0, Context context) {
        if (TextUtils.isEmpty(this.f38362b)) {
            return;
        }
        c12696n0.m46279b(this.f38362b, this.f38363c);
    }
}
