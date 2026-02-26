package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.InterfaceC9533t0;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m00.C19009a;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.j6 */
/* loaded from: classes.dex */
public final class RunnableC10512j6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9533t0 f31841a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnection f31842b;

    /* renamed from: c */
    public final /* synthetic */ ServiceConnectionC10528k6 f31843c;

    public RunnableC10512j6(ServiceConnectionC10528k6 serviceConnectionC10528k6, InterfaceC9533t0 interfaceC9533t0, ServiceConnection serviceConnection) {
        this.f31841a = interfaceC9533t0;
        this.f31842b = serviceConnection;
        Objects.requireNonNull(serviceConnectionC10528k6);
        this.f31843c = serviceConnectionC10528k6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleMo35472q1;
        ServiceConnectionC10528k6 serviceConnectionC10528k6 = this.f31843c;
        C10544l6 c10544l6 = serviceConnectionC10528k6.f31878b;
        C10433e7 c10433e7 = c10544l6.f31901a;
        c10433e7.mo36888b().mo36698h();
        Bundle bundle = new Bundle();
        String strM37166a = serviceConnectionC10528k6.m37166a();
        bundle.putString("package_name", strM37166a);
        try {
            bundleMo35472q1 = this.f31841a.mo35472q1(bundle);
        } catch (Exception e11) {
            c10544l6.f31901a.mo36887a().m37580o().m37557b("Exception occurred while retrieving the Install Referrer", e11.getMessage());
        }
        if (bundleMo35472q1 == null) {
            c10433e7.mo36887a().m37580o().m37556a("Install Referrer Service returned a null response");
            bundleMo35472q1 = null;
        }
        C10433e7 c10433e72 = c10544l6.f31901a;
        c10433e72.mo36888b().mo36698h();
        C10433e7.m36867q();
        if (bundleMo35472q1 != null) {
            long j11 = bundleMo35472q1.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j11 == 0) {
                c10433e72.mo36887a().m37583r().m37556a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleMo35472q1.getString(Constants.INSTALL_REFERRER);
                if (string == null || string.isEmpty()) {
                    c10433e72.mo36887a().m37580o().m37556a("No referrer defined in Install Referrer response");
                } else {
                    c10433e72.mo36887a().m37588w().m37557b("InstallReferrer API result", string);
                    Bundle bundleM37445s0 = c10433e72.m36874C().m37445s0(Uri.parse(WVUtils.URL_DATA_CHAR.concat(string)));
                    if (bundleM37445s0 == null) {
                        c10433e72.mo36887a().m37580o().m37556a("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) AbstractC10734x4.f32398i1.m37656b(null)).split(","));
                        Iterator<String> it = bundleM37445s0.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (listAsList.contains(it.next())) {
                                long j12 = bundleMo35472q1.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j12 > 0) {
                                    bundleM37445s0.putLong("click_timestamp", j12);
                                }
                            }
                        }
                        if (j11 == c10433e72.m36905x().f31790g.m36933a()) {
                            c10433e72.mo36887a().m37588w().m37556a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (c10433e72.m36893g()) {
                            c10433e72.m36905x().f31790g.m36934b(j11);
                            c10433e72.mo36887a().m37588w().m37557b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleM37445s0.putString("_cis", "referrer API v2");
                            c10433e72.m36873B().m37324w("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleM37445s0, strM37166a);
                        }
                    }
                }
            }
        }
        C19009a.m60967b().m60972c(c10433e72.mo36890d(), this.f31842b);
    }
}
