package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.Constants;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.x9 */
/* loaded from: classes5.dex */
public final class RunnableC10739x9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f32447a;

    /* renamed from: b */
    public final /* synthetic */ Uri f32448b;

    /* renamed from: c */
    public final /* synthetic */ String f32449c;

    /* renamed from: d */
    public final /* synthetic */ String f32450d;

    /* renamed from: e */
    public final /* synthetic */ C10755y9 f32451e;

    public RunnableC10739x9(C10755y9 c10755y9, boolean z11, Uri uri, String str, String str2) {
        this.f32447a = z11;
        this.f32448b = uri;
        this.f32449c = str;
        this.f32450d = str2;
        Objects.requireNonNull(c10755y9);
        this.f32451e = c10755y9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleM37445s0;
        C10433e7 c10433e7;
        Bundle bundleM37445s02;
        C10755y9 c10755y9 = this.f32451e;
        C10580na c10580na = c10755y9.f32490a;
        c10580na.mo36698h();
        String str = this.f32450d;
        Uri uri = this.f32448b;
        try {
            C10433e7 c10433e72 = c10580na.f31753a;
            C10616pe c10616peM36874C = c10433e72.m36874C();
            if (TextUtils.isEmpty(str)) {
                bundleM37445s0 = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleM37445s0 = c10616peM36874C.m37445s0(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleM37445s0 != null) {
                    bundleM37445s0.putString("_cis", Constants.REFERRER);
                }
            } else {
                c10616peM36874C.f31753a.mo36887a().m37587v().m37556a("Activity created with data 'referrer' without required params");
                bundleM37445s0 = null;
            }
            String str2 = this.f32449c;
            if (!this.f32447a || (bundleM37445s02 = c10433e72.m36874C().m37445s0(uri)) == null) {
                c10433e7 = c10433e72;
            } else {
                bundleM37445s02.putString("_cis", "intent");
                if (bundleM37445s02.containsKey("gclid") || bundleM37445s0 == null || !bundleM37445s0.containsKey("gclid")) {
                    c10433e7 = c10433e72;
                } else {
                    c10433e7 = c10433e72;
                    bundleM37445s02.putString("_cer", String.format("gclid=%s", bundleM37445s0.getString("gclid")));
                }
                c10580na.m37318t(str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleM37445s02);
                c10580na.f31982r.m37639b(str2, bundleM37445s02);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c10433e7.mo36887a().m37587v().m37557b("Activity created with referrer", str);
            if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32335H0)) {
                if (bundleM37445s0 != null) {
                    c10580na.m37318t(str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleM37445s0);
                    c10580na.f31982r.m37639b(str2, bundleM37445s0);
                } else {
                    c10433e7.mo36887a().m37587v().m37557b("Referrer does not contain valid parameters", str);
                }
                c10580na.m37327y("auto", "_ldl", null, true);
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                c10433e7.mo36887a().m37587v().m37556a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                c10580na.m37327y("auto", "_ldl", str, true);
            }
        } catch (RuntimeException e11) {
            c10755y9.f32490a.f31753a.mo36887a().m37580o().m37557b("Throwable caught in handleReferrerForOnActivityCreated", e11);
        }
    }
}
