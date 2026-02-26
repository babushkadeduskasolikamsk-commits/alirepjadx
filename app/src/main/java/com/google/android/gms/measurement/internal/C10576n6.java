package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.n6 */
/* loaded from: classes5.dex */
public final class C10576n6 {

    /* renamed from: a */
    public final InterfaceC10560m6 f31957a;

    public C10576n6(InterfaceC10560m6 interfaceC10560m6) {
        AbstractC13910m.m49335l(interfaceC10560m6);
        this.f31957a = interfaceC10560m6;
    }

    /* renamed from: a */
    public final void m37267a(Context context, Intent intent) {
        C10433e7 c10433e7M36866O = C10433e7.m36866O(context, null, null);
        C10687u5 c10687u5Mo36887a = c10433e7M36866O.mo36887a();
        if (intent == null) {
            c10687u5Mo36887a.m37583r().m37556a("Receiver called with null intent");
            return;
        }
        c10433e7M36866O.mo36889c();
        String action = intent.getAction();
        c10687u5Mo36887a.m37588w().m37557b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c10687u5Mo36887a.m37583r().m37556a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c10687u5Mo36887a.m37588w().m37556a("Starting wakeful intent.");
            this.f31957a.mo36678a(context, className);
        }
    }
}
