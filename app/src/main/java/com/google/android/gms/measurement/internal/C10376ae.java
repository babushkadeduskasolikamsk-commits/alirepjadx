package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9264d2;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ae */
/* loaded from: classes.dex */
public final class C10376ae implements InterfaceC10610p8 {

    /* renamed from: a */
    public final InterfaceC9264d2 f31439a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f31440b;

    public C10376ae(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9264d2 interfaceC9264d2) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f31440b = appMeasurementDynamiteService;
        this.f31439a = interfaceC9264d2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10610p8
    /* renamed from: a */
    public final void mo36712a(String str, String str2, Bundle bundle, long j11) {
        try {
            this.f31439a.mo34740p(str, str2, bundle, j11);
        } catch (RemoteException e11) {
            C10433e7 c10433e7 = this.f31440b.f31391a;
            if (c10433e7 != null) {
                c10433e7.mo36887a().m37583r().m37557b("Event interceptor threw exception", e11);
            }
        }
    }
}
