package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.b9 */
/* loaded from: classes.dex */
public final class RunnableC10387b9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9599x1 f31500a;

    /* renamed from: b */
    public final /* synthetic */ String f31501b;

    /* renamed from: c */
    public final /* synthetic */ String f31502c;

    /* renamed from: d */
    public final /* synthetic */ boolean f31503d;

    /* renamed from: e */
    public final /* synthetic */ AppMeasurementDynamiteService f31504e;

    public RunnableC10387b9(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9599x1 interfaceC9599x1, String str, String str2, boolean z11) {
        this.f31500a = interfaceC9599x1;
        this.f31501b = str;
        this.f31502c = str2;
        this.f31503d = z11;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31504e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31504e.f31391a.m36881J().m37375h0(this.f31500a, this.f31501b, this.f31502c, this.f31503d);
    }
}
