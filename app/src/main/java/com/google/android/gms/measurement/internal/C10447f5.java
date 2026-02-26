package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC9448o0;
import com.google.android.gms.internal.measurement.AbstractC9482q0;

/* renamed from: com.google.android.gms.measurement.internal.f5 */
/* loaded from: classes5.dex */
public final class C10447f5 extends AbstractC9448o0 implements InterfaceC10479h5 {
    public C10447f5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10479h5
    /* renamed from: m2 */
    public final void mo36932m2(zzop zzopVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzopVar);
        m35272D2(2, parcelM35270B2);
    }
}
