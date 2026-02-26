package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.db */
/* loaded from: classes.dex */
public final class RunnableC10421db implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31571a;

    /* renamed from: b */
    public final /* synthetic */ String f31572b;

    /* renamed from: c */
    public final /* synthetic */ String f31573c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f31574d;

    public RunnableC10421db(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9599x1 interfaceC9599x1, String str, String str2) {
        this.f31571a = interfaceC9599x1;
        this.f31572b = str;
        this.f31573c = str2;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31574d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31574d.f31391a.m36881J().m37373f0(this.f31571a, this.f31572b, this.f31573c);
    }
}
