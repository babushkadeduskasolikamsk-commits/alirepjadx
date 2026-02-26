package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.hc */
/* loaded from: classes5.dex */
public final class RunnableC10486hc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ConnectionResult f31760a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC10502ic f31761b;

    public RunnableC10486hc(ServiceConnectionC10502ic serviceConnectionC10502ic, ConnectionResult connectionResult) {
        this.f31760a = connectionResult;
        Objects.requireNonNull(serviceConnectionC10502ic);
        this.f31761b = serviceConnectionC10502ic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10598oc c10598oc = this.f31761b.f31825c;
        c10598oc.m37357O(null);
        if (this.f31760a.m33986i() != 7777) {
            c10598oc.m37354L();
            return;
        }
        if (c10598oc.m37358P() == null) {
            c10598oc.m37359Q(Executors.newScheduledThreadPool(1));
        }
        c10598oc.m37358P().schedule(new Runnable() { // from class: com.google.android.gms.measurement.internal.fc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final C10598oc c10598oc2 = this.f31677a.f31761b.f31825c;
                c10598oc2.f31753a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.gc
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c10598oc2.m37388w();
                    }
                });
            }
        }, ((Long) AbstractC10734x4.f32373a0.m37656b(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
