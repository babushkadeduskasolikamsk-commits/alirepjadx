package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9264d2;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.qe */
/* loaded from: classes.dex */
public final class C10632qe implements InterfaceC10626q8 {

    /* renamed from: a */
    public final InterfaceC9264d2 f32091a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f32092b;

    public C10632qe(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC9264d2 interfaceC9264d2) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f32092b = appMeasurementDynamiteService;
        this.f32091a = interfaceC9264d2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10626q8
    /* renamed from: a */
    public final void mo37464a(String str, String str2, Bundle bundle, long j11) {
        try {
            this.f32091a.mo34740p(str, str2, bundle, j11);
        } catch (RemoteException e11) {
            C10433e7 c10433e7 = this.f32092b.f31391a;
            if (c10433e7 != null) {
                c10433e7.mo36887a().m37583r().m37557b("Event listener threw exception", e11);
            }
        }
    }
}
