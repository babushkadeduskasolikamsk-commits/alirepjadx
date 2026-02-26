package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* renamed from: com.my.tracker.obfuscated.p */
/* loaded from: classes5.dex */
public final class C12703p {

    /* renamed from: a */
    boolean f38289a = false;

    /* renamed from: b */
    boolean f38290b = true;

    /* renamed from: c */
    String f38291c;

    /* renamed from: a */
    public void m46348a(Context context) {
        if (this.f38289a) {
            return;
        }
        m46350b(context);
        this.f38289a = true;
    }

    /* renamed from: b */
    public void m46350b(Context context) {
        C12728v0.m46439a("get google AId");
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            this.f38291c = advertisingIdInfo.getId();
            C12728v0.m46439a("AId: " + this.f38291c);
            this.f38290b = advertisingIdInfo.isLimitAdTrackingEnabled() ^ true;
            C12728v0.m46439a("AId ad tracking enabled: " + this.f38290b);
        } catch (Throwable th2) {
            C12728v0.m46444b("failed to get google AId", th2);
        }
    }

    /* renamed from: c */
    public void m46351c(Context context) {
    }

    /* renamed from: a */
    public void m46349a(C12696n0 c12696n0, Context context) {
        if (TextUtils.isEmpty(this.f38291c)) {
            return;
        }
        c12696n0.m46267a(this.f38291c, this.f38290b);
    }
}
