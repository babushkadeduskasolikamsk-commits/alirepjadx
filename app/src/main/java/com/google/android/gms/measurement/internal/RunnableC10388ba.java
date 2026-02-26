package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ba */
/* loaded from: classes5.dex */
public final class RunnableC10388ba implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10376ae f31505a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f31506b;

    public RunnableC10388ba(AppMeasurementDynamiteService appMeasurementDynamiteService, C10376ae c10376ae) {
        this.f31505a = c10376ae;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31506b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31506b.f31391a.m36873B().m37276I(this.f31505a);
    }
}
