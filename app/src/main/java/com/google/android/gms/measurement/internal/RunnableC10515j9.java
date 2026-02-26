package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.j9 */
/* loaded from: classes.dex */
public final class RunnableC10515j9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f31847a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31848b;

    public RunnableC10515j9(C10580na c10580na, Bundle bundle) {
        this.f31847a = bundle;
        Objects.requireNonNull(c10580na);
        this.f31848b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f31848b;
        c10580na.mo36698h();
        c10580na.m36686j();
        Bundle bundle = this.f31847a;
        AbstractC13910m.m49335l(bundle);
        String strM49329f = AbstractC13910m.m49329f(bundle.getString("name"));
        if (!c10580na.f31753a.m36893g()) {
            c10580na.f31753a.mo36887a().m37588w().m37556a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            c10580na.f31753a.m36881J().m37371d0(new zzah(bundle.getString(CommonUrlParts.APP_ID), "", new zzpk(strM49329f, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), c10580na.f31753a.m36874C().m37419R(bundle.getString(CommonUrlParts.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
