package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C9377je;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public final class zzw extends BroadcastReceiver {

    /* renamed from: a */
    public final C10433e7 f32606a;

    public zzw(C10433e7 c10433e7) {
        this.f32606a = c10433e7;
    }

    /* renamed from: a */
    public final /* synthetic */ void m37713a() {
        this.f32606a.m36885N().m37591o(((Long) AbstractC10734x4.f32326D.m37656b(null)).longValue());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.f32606a.mo36887a().m37583r().m37556a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.f32606a.mo36887a().m37583r().m37556a("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                C10433e7 c10433e7 = this.f32606a;
                c10433e7.mo36887a().m37588w().m37556a("[sgtm] App Receiver notified batches are available");
                c10433e7.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.se
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f32164a.m37713a();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final C10433e7 c10433e72 = this.f32606a;
            C9377je.m35061a();
            if (c10433e72.m36904w().m37142H(null, AbstractC10734x4.f32355R0)) {
                c10433e72.mo36887a().m37588w().m37556a("App receiver notified triggers are available");
                c10433e72.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.te
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C10433e7 c10433e73 = c10433e72;
                        if (!c10433e73.m36874C().m37410G()) {
                            c10433e73.mo36887a().m37583r().m37556a("registerTrigger called but app not eligible");
                            return;
                        }
                        c10433e73.m36873B().m37317s0();
                        final C10580na c10580naM36873B = c10433e73.m36873B();
                        Objects.requireNonNull(c10580naM36873B);
                        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.ue
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                c10580naM36873B.m37319t0();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.f32606a.mo36887a().m37583r().m37556a("App receiver called with unknown action");
    }
}
