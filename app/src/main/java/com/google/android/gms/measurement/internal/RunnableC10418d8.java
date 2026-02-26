package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.d8 */
/* loaded from: classes5.dex */
public final class RunnableC10418d8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31557a;

    /* renamed from: b */
    public final /* synthetic */ zzbg f31558b;

    /* renamed from: c */
    public final /* synthetic */ String f31559c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f31560d;

    public RunnableC10418d8(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9599x1 interfaceC9599x1, zzbg zzbgVar, String str) {
        this.f31557a = interfaceC9599x1;
        this.f31558b = zzbgVar;
        this.f31559c = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31560d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31560d.f31391a.m36881J().m37344B(this.f31557a, this.f31558b, this.f31559c);
    }
}
