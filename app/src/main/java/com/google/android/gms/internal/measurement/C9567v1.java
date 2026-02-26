package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.v1 */
/* loaded from: classes5.dex */
public final class C9567v1 extends AbstractC9448o0 implements InterfaceC9599x1 {
    public C9567v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9599x1
    /* renamed from: a */
    public final void mo35477a(Bundle bundle) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        m35271C2(1, parcelM35270B2);
    }
}
