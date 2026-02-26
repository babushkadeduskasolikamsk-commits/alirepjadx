package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.dc */
/* loaded from: classes5.dex */
public final class RunnableC10422dc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31575a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f31576b;

    public RunnableC10422dc(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9599x1 interfaceC9599x1) {
        this.f31575a = interfaceC9599x1;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31576b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f31576b;
        appMeasurementDynamiteService.f31391a.m36874C().m37431e0(this.f31575a, appMeasurementDynamiteService.f31391a.m36892f());
    }
}
