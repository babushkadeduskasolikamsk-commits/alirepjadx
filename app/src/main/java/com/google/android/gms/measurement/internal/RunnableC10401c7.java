package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.c7 */
/* loaded from: classes5.dex */
public final class RunnableC10401c7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31528a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f31529b;

    public RunnableC10401c7(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9599x1 interfaceC9599x1) {
        this.f31528a = interfaceC9599x1;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31529b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31529b.f31391a.m36881J().m37383r(this.f31528a);
    }
}
