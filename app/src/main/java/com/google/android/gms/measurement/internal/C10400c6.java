package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.c6 */
/* loaded from: classes.dex */
public final class C10400c6 extends BroadcastReceiver {

    /* renamed from: a */
    public final C10472ge f31525a;

    /* renamed from: b */
    public boolean f31526b;

    /* renamed from: c */
    public boolean f31527c;

    public C10400c6(C10472ge c10472ge) {
        AbstractC13910m.m49335l(c10472ge);
        this.f31525a = c10472ge;
    }

    /* renamed from: a */
    public final void m36845a() {
        C10472ge c10472ge = this.f31525a;
        c10472ge.m37001O0();
        c10472ge.mo36888b().mo36698h();
        if (this.f31526b) {
            return;
        }
        c10472ge.mo36890d().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f31527c = c10472ge.m36983E0().m37698m();
        c10472ge.mo36887a().m37588w().m37557b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f31527c));
        this.f31526b = true;
    }

    /* renamed from: b */
    public final void m36846b() {
        C10472ge c10472ge = this.f31525a;
        c10472ge.m37001O0();
        c10472ge.mo36888b().mo36698h();
        c10472ge.mo36888b().mo36698h();
        if (this.f31526b) {
            c10472ge.mo36887a().m37588w().m37556a("Unregistering connectivity change receiver");
            this.f31526b = false;
            this.f31527c = false;
            try {
                c10472ge.mo36890d().unregisterReceiver(this);
            } catch (IllegalArgumentException e11) {
                this.f31525a.mo36887a().m37580o().m37557b("Failed to unregister the network broadcast receiver", e11);
            }
        }
    }

    /* renamed from: c */
    public final /* synthetic */ C10472ge m36847c() {
        return this.f31525a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C10472ge c10472ge = this.f31525a;
        c10472ge.m37001O0();
        String action = intent.getAction();
        c10472ge.mo36887a().m37588w().m37557b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            c10472ge.mo36887a().m37583r().m37557b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM37698m = c10472ge.m36983E0().m37698m();
        if (this.f31527c != zM37698m) {
            this.f31527c = zM37698m;
            c10472ge.mo36888b().m36705t(new RunnableC10368a6(this, zM37698m));
        }
    }
}
