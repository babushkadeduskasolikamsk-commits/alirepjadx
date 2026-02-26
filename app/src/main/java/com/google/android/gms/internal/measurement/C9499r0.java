package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.r0 */
/* loaded from: classes.dex */
public final class C9499r0 extends AbstractC9448o0 implements InterfaceC9533t0 {
    public C9499r0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9533t0
    /* renamed from: q1 */
    public final Bundle mo35472q1(Bundle bundle) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        Parcel parcelM35273u = m35273u(1, parcelM35270B2);
        Bundle bundle2 = (Bundle) AbstractC9482q0.m35415b(parcelM35273u, Bundle.CREATOR);
        parcelM35273u.recycle();
        return bundle2;
    }
}
