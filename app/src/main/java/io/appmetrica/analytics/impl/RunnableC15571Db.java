package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;

/* renamed from: io.appmetrica.analytics.impl.Db */
/* loaded from: classes6.dex */
public final class RunnableC15571Db implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15596Eb f46001a;

    /* renamed from: b */
    public final /* synthetic */ LocationControllerObserver f46002b;

    /* renamed from: c */
    public final /* synthetic */ boolean f46003c;

    public RunnableC15571Db(C15596Eb c15596Eb, LocationControllerObserver locationControllerObserver, boolean z11) {
        this.f46001a = c15596Eb;
        this.f46002b = locationControllerObserver;
        this.f46003c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46001a.f46057a.add(this.f46002b);
        if (this.f46003c) {
            if (this.f46001a.f46060d) {
                this.f46002b.startLocationTracking();
            } else {
                this.f46002b.stopLocationTracking();
            }
        }
    }
}
