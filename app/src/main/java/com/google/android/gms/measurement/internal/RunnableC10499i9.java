package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.aliexpress.aer.webview.data.pojo.Headers;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.i9 */
/* loaded from: classes.dex */
public final class RunnableC10499i9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f31816a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31817b;

    public RunnableC10499i9(C10580na c10580na, Bundle bundle) {
        this.f31816a = bundle;
        Objects.requireNonNull(c10580na);
        this.f31817b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f31817b;
        c10580na.mo36698h();
        c10580na.m36686j();
        Bundle bundle = this.f31816a;
        AbstractC13910m.m49335l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString(Headers.HEADER_KEY_ORIGIN);
        AbstractC13910m.m49329f(string);
        AbstractC13910m.m49329f(string2);
        AbstractC13910m.m49335l(bundle.get("value"));
        if (!c10580na.f31753a.m36893g()) {
            c10580na.f31753a.mo36887a().m37588w().m37556a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzpk zzpkVar = new zzpk(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C10433e7 c10433e7 = c10580na.f31753a;
            zzbg zzbgVarM37419R = c10433e7.m36874C().m37419R(bundle.getString(CommonUrlParts.APP_ID), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            c10580na.f31753a.m36881J().m37371d0(new zzah(bundle.getString(CommonUrlParts.APP_ID), string2, zzpkVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), c10433e7.m36874C().m37419R(bundle.getString(CommonUrlParts.APP_ID), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzbgVarM37419R, bundle.getLong("time_to_live"), c10433e7.m36874C().m37419R(bundle.getString(CommonUrlParts.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
